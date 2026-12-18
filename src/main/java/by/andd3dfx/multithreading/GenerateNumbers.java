package by.andd3dfx.multithreading;

import lombok.SneakyThrows;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Generate 1 million random numbers using multiple threads
 */
public class GenerateNumbers {

    private ExecutorService pool;

    public GenerateNumbers() {
        pool = Executors.newFixedThreadPool(4);
    }

    public static class RandomGeneratorTask implements Runnable {
        @Override
        public void run() {
            for (int i = 0; i < 250_000; i++) {
                System.out.println(ThreadLocalRandom.current().nextFloat());
            }
        }
    }

    @SneakyThrows
    public void generate() {
        List<Future<?>> futures = new ArrayList<>();
        int processorsCount = Runtime.getRuntime().availableProcessors();
        System.out.println("Processors available: " + processorsCount);
        for (int i = 0; i < processorsCount; i++) {
            RandomGeneratorTask randomGenerator = new RandomGeneratorTask();
            futures.add(pool.submit(randomGenerator));
        }

        try {
            for (Future<?> future : futures) {
                future.get();
            }
        } finally {
            pool.shutdown();
        }
        System.out.println("Bunch of numbers generated!");
    }
}
