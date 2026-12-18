package by.andd3dfx.multithreading.executor;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CustomThreadPoolExecutorTest {

    private CustomThreadPoolExecutor executor;

    @BeforeEach
    public void setUp() throws Exception {
        executor = new CustomThreadPoolExecutor(2);
    }

    @Test
    public void testSubmitNShutdown() throws InterruptedException {
        for (int i = 1; i <= 5; i++) {
            var submitResult = executor.submit(new TestTask(i));
            assertTrue(submitResult);
        }

        Thread.sleep(100);
        executor.shutdown();

        for (int i = 1; i <= 3; i++) {
            var submitResult = executor.submit(new TestTask(i));
            assertFalse(submitResult);
        }

        Thread.sleep(500);
    }

    @Test
    public void shutdownStopsWorkerThreads() throws InterruptedException {
        var workerThread = new AtomicReference<Thread>();
        var latch = new CountDownLatch(1);
        executor.submit(() -> {
            workerThread.set(Thread.currentThread());
            latch.countDown();
        });
        assertTrue(latch.await(1, TimeUnit.SECONDS));

        executor.shutdown();
        workerThread.get().join(1000);

        assertFalse(workerThread.get().isAlive());
    }

    @Test
    public void workerSurvivesTaskRuntimeException() throws InterruptedException {
        var singleExecutor = new CustomThreadPoolExecutor(1);
        try {
            singleExecutor.submit(() -> {
                throw new RuntimeException("Task failed");
            });
            var latch = new CountDownLatch(1);
            singleExecutor.submit(latch::countDown);

            assertTrue(latch.await(1, TimeUnit.SECONDS));
        } finally {
            singleExecutor.shutdown();
        }
    }
}
