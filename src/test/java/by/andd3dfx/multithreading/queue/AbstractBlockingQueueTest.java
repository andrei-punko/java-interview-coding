package by.andd3dfx.multithreading.queue;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.SneakyThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;
import static org.awaitility.Durations.ONE_HUNDRED_MILLISECONDS;
import static org.awaitility.Durations.ONE_SECOND;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public abstract class AbstractBlockingQueueTest {

    private final int ITEMS_AMOUNT = 20;
    private CustomBlockingQueue<QueueItem> queue;

    @BeforeEach
    public void setUp() {
        queue = buildQueue(ITEMS_AMOUNT);
    }

    @Data
    @AllArgsConstructor
    public class QueueItem {
        String name;
        int number;
    }

    protected abstract CustomBlockingQueue<QueueItem> buildQueue(int size);

    @Test
    public void testEnqueueWaitingOfDequeue() {
        for (int i = 0; i < ITEMS_AMOUNT; i++) {
            enqueue("EnqueueDequeue", i);
        }
        var enqueueFuture = CompletableFuture.runAsync(() -> {
            enqueue("EnqueueDequeue", ITEMS_AMOUNT + 1);
        });
        sleep(500);
        assertFalse(enqueueFuture.isDone());

        dequeue();
        await()
            .atMost(ONE_SECOND)
            .pollInterval(ONE_HUNDRED_MILLISECONDS)
            .until(() -> enqueueFuture.isDone());
        assertTrue(enqueueFuture.isDone());
    }

    @Test
    public void testDequeueWaitingOfEnqueue() {
        var dequeueFuture = CompletableFuture.runAsync(() -> {
            dequeue();
        });
        sleep(500);
        assertFalse(dequeueFuture.isDone());

        enqueue("DequeueEnqueue", 1);
        await()
            .atMost(ONE_SECOND)
            .pollInterval(ONE_HUNDRED_MILLISECONDS)
            .until(() -> dequeueFuture.isDone());
        assertTrue(dequeueFuture.isDone());
    }

    @SneakyThrows
    @Test
    public void testParallelism() {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var enqueue1 = CompletableFuture.runAsync(() -> {
                for (int i = 0; i < ITEMS_AMOUNT; i++) {
                    enqueue("A", i);
                }
            }, executor);
            var enqueue2 = CompletableFuture.runAsync(() -> {
                for (int i = 0; i < ITEMS_AMOUNT; i++) {
                    enqueue("B", i);
                }
            }, executor);
            var dequeueFuture = CompletableFuture.supplyAsync(() -> {
                List<QueueItem> result = new ArrayList<>(2 * ITEMS_AMOUNT);
                for (int i = 0; i < 2 * ITEMS_AMOUNT; i++) {
                    result.add(dequeue());
                }
                return result;
            }, executor);

            CompletableFuture.allOf(enqueue1, enqueue2, dequeueFuture)
                .get(5, TimeUnit.SECONDS);

            Set<String> expectedItems = new HashSet<>();
            for (int i = 0; i < ITEMS_AMOUNT; i++) {
                expectedItems.add("A:" + i);
                expectedItems.add("B:" + i);
            }
            Set<String> actualItems = new HashSet<>();
            dequeueFuture.get().forEach(item -> actualItems.add(item.getName() + ":" + item.getNumber()));
            assertThat(actualItems).isEqualTo(expectedItems);
        }
    }

    @SneakyThrows
    private void enqueue(String name, int counter) {
        queue.enqueue(new QueueItem(name, counter));
    }

    @SneakyThrows
    private QueueItem dequeue() {
        return queue.dequeue();
    }

    @SneakyThrows
    private void sleep(long ms) {
        Thread.sleep(ms);
    }
}
