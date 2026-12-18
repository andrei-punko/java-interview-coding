package by.andd3dfx.multithreading.executor;

import by.andd3dfx.multithreading.queue.CustomBlockingQueue;
import lombok.AllArgsConstructor;

/**
 * Dequeue the task from the queue and executes it.
 */
@AllArgsConstructor
public class TaskExecutor implements Runnable {

    private CustomBlockingQueue<Runnable> queue;

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            Runnable task;
            try {
                task = queue.dequeue();
            } catch (InterruptedException e) {
                return;
            }

            String threadName = Thread.currentThread().getName();
            System.out.println("Task started by " + threadName);
            try {
                task.run();
            } catch (RuntimeException e) {
                System.out.println("Task failed by " + threadName);
            }
            System.out.println("Task finished by " + threadName);
        }
    }
}
