package by.andd3dfx.multithreading.lock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;
import static org.awaitility.Durations.ONE_HUNDRED_MILLISECONDS;
import static org.awaitility.Durations.ONE_SECOND;

public class CustomReentrantLockTest {

    private Lock lock;

    @BeforeEach
    public void setUp() throws Exception {
        lock = new CustomReentrantLock();
    }

    @Test
    public void testLockConcurrency() throws InterruptedException {
        var lockWrapper = new LockWrapper(lock);

        AtomicInteger counter1 = new AtomicInteger();
        var thread1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                lockWrapper.lock();
                counter1.getAndIncrement();
            }
        });

        AtomicInteger counter2 = new AtomicInteger();
        var thread2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                lockWrapper.lock();
                counter2.getAndIncrement();
            }
        });

        thread1.start();
        thread2.start();
        Thread.sleep(200);

        assertThat(counter1.get()).isEqualTo(5);
        assertThat(counter2.get()).isEqualTo(0);
    }

    @Test
    public void doubleUnlockDoesNotBreakLock() throws InterruptedException {
        lock.lock();
        lock.unlock();
        lock.unlock();
        lock.lock();
        lock.unlock();

        var future = CompletableFuture.runAsync(() -> {
            try {
                lock.lock();
                lock.unlock();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        await().atMost(ONE_SECOND)
            .pollInterval(ONE_HUNDRED_MILLISECONDS)
            .until(future::isDone);
    }

    @Test
    public void testLockReentrancy() {
        var future = CompletableFuture.runAsync(
            () -> new ReentrantLockWrapper(lock).outer()
        );

        await().atMost(ONE_SECOND)
            .pollInterval(ONE_HUNDRED_MILLISECONDS)
            .until(() -> future.isDone());
    }
}
