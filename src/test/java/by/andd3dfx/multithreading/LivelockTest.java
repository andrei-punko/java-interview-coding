package by.andd3dfx.multithreading;

import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LivelockTest {

    @Test
    public void makeLivelock() throws InterruptedException {
        var husband = new Livelock.Eater("Bob");
        var wife = new Livelock.Eater("Alice");
        var spoon = new Livelock.Spoon(husband);
        var started = new CountDownLatch(2);

        var thread1 = new Thread(() -> {
            started.countDown();
            husband.eatWith(spoon, wife);
        });
        var thread2 = new Thread(() -> {
            started.countDown();
            wife.eatWith(spoon, husband);
        });
        thread1.setDaemon(true);
        thread2.setDaemon(true);
        thread1.start();
        thread2.start();

        assertTrue(started.await(5, TimeUnit.SECONDS));
        Thread.sleep(200);

        assertTrue(thread1.isAlive());
        assertTrue(thread2.isAlive());
        assertTrue(husband.isHungry());
        assertTrue(wife.isHungry());

        thread1.interrupt();
        thread2.interrupt();
        thread1.join(5000);
        thread2.join(5000);
        assertFalse(thread1.isAlive());
        assertFalse(thread2.isAlive());
    }
}
