package by.andd3dfx.sorting;

import lombok.Data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Решить задачу о нахождении цикла в графе.
 * <p>
 * See "Rod Stephens - Essential Algorithms: A Practical Approach to Computer Algorithms"
 *
 * @see <a href="https://youtu.be/FiNIYTJO0qM">Video solution</a>
 */
public class TopologicalSorting {

    @Data
    public static class Dependency {
        private String task;
        private List<String> prerequisites;

        public Dependency(String task, List<String> prerequisites) {
            this.task = task;
            this.prerequisites = new ArrayList<>(prerequisites);
        }
    }

    public List<String> sort(List<String> tasks, List<Dependency> dependencies) {
        List<String> result = new ArrayList<>();
        tasks = new ArrayList<>(tasks);
        Map<String, List<String>> prerequisites = new HashMap<>();
        for (var dep : dependencies) {
            prerequisites.computeIfAbsent(dep.task, key -> new ArrayList<>()).addAll(dep.prerequisites);
        }

        while (!tasks.isEmpty()) {
            var taskWithoutPrerequisites = findTaskWithoutPrerequisites(tasks, prerequisites);
            if (taskWithoutPrerequisites == null) {
                return null;
            }

            result.add(taskWithoutPrerequisites);
            tasks.remove(taskWithoutPrerequisites);
            prerequisites.values().forEach(list -> list.remove(taskWithoutPrerequisites));
        }
        return result;
    }

    /**
     * Нахождение цикла в графе
     */
    public boolean isCyclePresent(List<String> tasks, List<Dependency> dependencies) {
        return sort(tasks, dependencies) == null;
    }

    private String findTaskWithoutPrerequisites(List<String> tasks, Map<String, List<String>> prerequisites) {
        for (var task : tasks) {
            var taskPrerequisites = prerequisites.get(task);
            if (taskPrerequisites == null || taskPrerequisites.isEmpty()) {
                return task;
            }
        }
        return null;
    }
}
