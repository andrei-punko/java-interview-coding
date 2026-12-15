package by.andd3dfx.multithreading;

import org.junit.jupiter.api.Test;

import java.lang.management.ManagementFactory;
import java.util.Arrays;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;

public class DeadlockTest {

    @Test
    public void makeDeadlock() {
        var deadlock = new Deadlock();
        var alphonse = deadlock.new Friend("Alphonse");
        var gaston = deadlock.new Friend("Gaston");
        var locksAcquired = new CyclicBarrier(2);

        var thread1 = new Thread(() -> {
            synchronized (alphonse) {
                awaitBarrier(locksAcquired);
                alphonse.bow(gaston);
            }
        });
        var thread2 = new Thread(() -> {
            synchronized (gaston) {
                awaitBarrier(locksAcquired);
                gaston.bow(alphonse);
            }
        });
        thread1.setDaemon(true);
        thread2.setDaemon(true);
        thread1.start();
        thread2.start();

        var mxBean = ManagementFactory.getThreadMXBean();
        await().atMost(5, TimeUnit.SECONDS)
            .until(() -> {
                long[] deadlockedThreadIds = mxBean.findDeadlockedThreads();
                return deadlockedThreadIds != null
                    && Arrays.stream(deadlockedThreadIds).anyMatch(id -> id == thread1.threadId())
                    && Arrays.stream(deadlockedThreadIds).anyMatch(id -> id == thread2.threadId());
            });

        assertThat(thread1.isAlive()).isTrue();
        assertThat(thread2.isAlive()).isTrue();
    }

    private static void awaitBarrier(CyclicBarrier barrier) {
        try {
            barrier.await(5, TimeUnit.SECONDS);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }
}
