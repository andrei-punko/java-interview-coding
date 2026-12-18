package by.andd3dfx.multithreading.lock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class CustomLockTest {

    private Lock lock;

    @BeforeEach
    public void setUp() throws Exception {
        lock = new CustomLock();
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

        assertThat(counter1.get()).isEqualTo(1);
        assertThat(counter2.get()).isEqualTo(0);
    }

    @Test
    public void unlockByAnotherThreadDoesNotReleaseLock() throws InterruptedException {
        lock.lock();
        CompletableFuture.runAsync(lock::unlock).join();

        var locked = new CompletableFuture<Void>();
        CompletableFuture.runAsync(() -> {
            try {
                lock.lock();
                locked.complete(null);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        Thread.sleep(100);
        assertFalse(locked.isDone());

        lock.unlock();
        locked.join();
    }

    @Test
    public void testLockReentrancy() throws InterruptedException {
        var future = CompletableFuture.runAsync(
            () -> new ReentrantLockWrapper(lock).outer()
        );

        Thread.sleep(500);
        assertFalse(future.isDone());   // Test that after outer() call we're still in hanging state
    }
}
