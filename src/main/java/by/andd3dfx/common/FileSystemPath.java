package by.andd3dfx.common;

import lombok.Getter;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * <pre>
 * Write a function that provides change directory (cd) function for an abstract file system.
 * Notes:
 *     Root path is '/'.
 *     Path separator is '/'.
 *     Parent directory is addressable as "..".
 *     Directory names consist only of English alphabet letters (A-Z and a-z).
 *     The function should support both relative and absolute paths.
 *     The function will not be passed any invalid paths.
 *     Do not use built-in path-related functions.
 *
 * For example:
 *     Path path = new Path("/a/b/c/d");
 *     path.cd('../x');
 *     System.out.println(path.getPath());
 *
 *     should display '/a/b/c/x'.
 * </pre>
 *
 * @see <a href="https://youtu.be/HLoLoIaL--I">Video solution</a>
 */
public class FileSystemPath {

    @Getter
    private String path;
    private Deque<String> deque = new ArrayDeque<>();

    public FileSystemPath(String path) {
        this.path = path;

        String[] directories = path.split("/");
        for (String directory : directories) {
            if (!directory.isEmpty()) {
                deque.addLast(directory);
            }
        }
    }

    public void cd(String newPath) {
        path = process(newPath);
    }

    private String process(String newPath) {
        if (newPath.startsWith("/")) {
            deque.clear();
            newPath = newPath.substring(1);
        } else if (newPath.startsWith("./")) {
            newPath = newPath.substring(2);
        }

        if (!newPath.isEmpty()) {
            String[] directories = newPath.split("/");
            for (String directory : directories) {
                if (directory.equals("..")) {
                    if (!deque.isEmpty()) {
                        deque.removeLast();
                    }
                } else if (!directory.isEmpty()) {
                    deque.addLast(directory);
                }
            }
        }
        return "/" + String.join("/", deque);
    }
}
