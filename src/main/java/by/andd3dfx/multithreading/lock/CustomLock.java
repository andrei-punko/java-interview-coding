package by.andd3dfx.multithreading.lock;

/**
 * Custom lock with simple implementation but without reentrancy support
 * <p>
 * See <a href="https://jenkov.com/tutorials/java-concurrency/locks.html">article</a>
 *
 * @see <a href="https://youtu.be/QdvsNhf5FI4">Video solution</a>
 */
public class CustomLock implements Lock {

    private boolean isLocked = false;
    private Thread lockedBy;

    @Override
    public synchronized void lock() throws InterruptedException {
        while (isLocked) {
            wait();
        }
        isLocked = true;
        lockedBy = Thread.currentThread();
        System.out.println("Locked...");
    }

    @Override
    public synchronized void unlock() {
        if (lockedBy == Thread.currentThread()) {
            isLocked = false;
            lockedBy = null;
            System.out.println("Unlocked...");
            notifyAll();
        }
    }
}
