package by.andd3dfx.multithreading.executor;

import by.andd3dfx.multithreading.queue.CustomBlockingQueue;
import by.andd3dfx.multithreading.queue.SynchronizedBlocksBasedBlockingQueue;
import lombok.SneakyThrows;

import java.util.ArrayList;
import java.util.List;

/**
 * <pre>
 * Write custom implementation of ThreadPoolExecutor that support next 2 methods: submit(Runnable) and shutdown().
 *
 * ThreadPoolExecutor creates numbers of TaskExecutor instances.
 * TaskExecutor will be responsible for executing tasks.
 * TaskExecutor exposes method submit() which will be called by task generating program, to submit a task.
 *
 * Based on <a href="http://www.makeinjava.com/custom-thread-pool-example-without-using-executor-framework/">article</a>
 * </pre>
 *
 * @see <a href="https://youtu.be/FmJasJ-W-Rs">Video solution</a>
 */
public class CustomThreadPoolExecutor {

    private static final int QUEUE_SIZE = 100;
    private final CustomBlockingQueue<Runnable> queue;
    private final List<Thread> threads = new ArrayList<>();
    private volatile boolean isStopped = false;

    public CustomThreadPoolExecutor(int threadsCount) {
        queue = new SynchronizedBlocksBasedBlockingQueue<>(QUEUE_SIZE);

        for (int i = 0; i < threadsCount; i++) {
            TaskExecutor taskExecutor = new TaskExecutor(queue);
            Thread thread = new Thread(taskExecutor, "Thread-" + i);
            threads.add(thread);
            thread.start();
        }
    }

    @SneakyThrows
    public synchronized boolean submit(Runnable task) {
        if (isStopped) {
            System.out.println("Task rejected because of shutdown state");
            return false;
        }

        queue.enqueue(task);
        return true;
    }

    /**
     * In shutdown state Thread Pool stops accepting new tasks and stops worker threads
     */
    public synchronized void shutdown() {
        isStopped = true;
        threads.forEach(Thread::interrupt);
    }
}
