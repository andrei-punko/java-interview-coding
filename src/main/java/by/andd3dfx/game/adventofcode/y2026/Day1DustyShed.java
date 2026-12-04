package by.andd3dfx.game.adventofcode.y2026;

import javax.annotation.Nonnull;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <pre>
 * --- Day 1: Dusty Shed ---
 *
 * "So, you know how we've been having such bad weather?" The Elf's hat is almost blown off her head as she leads you further into
 * the outskirts of the North Pole complex. "The planes haven't been able to fly for a while, which means we're getting quite low on supplies.
 * If we don't get new parts soon, we won't have time to make all the presents for Christmas!"
 *
 * She leads you around a corner and toward a building you've never been inside. "Of course, we haven't always used planes." You almost trip
 * over a long piece of metal as she slowly pushes open a rusty door on the side of the building. It takes your vision a few moments
 * to adjust to the darkness; at first, all you can make out is dust and cobwebs.
 *
 * "That brings us to our backup plan." You finally manage to resolve the large machine in the middle of the room: it's a giant Christmas train!
 * Elves are hurriedly cleaning, organizing, loading, and otherwise preparing the train for immediate departure.
 *
 * The Elf carefully leads you through the chaos. "There's an old rail network that reaches enough of the important facilities near here
 * to get us what we need, if you're quick." Clearly, the Elves have already decided that you will be going on this mission.
 *
 * To save Christmas, the Elves need you to return with the supplies they need by December 12th.
 *
 * Collect stars by solving puzzles. Two puzzles will be made available on each day; the second puzzle is unlocked when you complete the first.
 * Each puzzle grants one star. Good luck!
 *
 * There are only six more types of things that the Elves need to find and load on the train before it can depart. All of the crates, tanks,
 * boxes, and bins are labeled with the ID number of the type of thing they contain; the Elves have even found a list of each container's
 * ID number (your puzzle input) for you to reference.
 *
 * Unfortunately, although there was clearly a careful inventory management system at work here once, those records seem to have been lost,
 * and so nobody remembers what each ID actually means.
 *
 * You approach a group of Elves searching for the contraptions, gizmos, and apparatuses. They have had no luck searching through
 * the hundreds of crates, but one of the Elves seems to recall that they used to have a lot of apparatuses and gizmos and contraptions.
 *
 * Maybe there's a faster way to find what they're looking for: identify the three most common IDs in the list. For example:
 *
 * 57
 * 57
 * 55
 * 57
 * 76
 * 78
 * 57
 * 45
 * 43
 * 78
 * 43
 * 76
 * 43
 * 78
 * 57
 * 45
 * 57
 * 76
 * 43
 * 43
 * 76
 *
 * In this list, the three most common IDs are 76, 57, and 43. Surely, these are the IDs for the gizmos, contraptions, and apparatuses!
 * (Multiplying these IDs together gives 186276.)
 *
 * Analyze your list of IDs. What do you get if you multiply together the three IDs which appear most often?
 *
 * --- Part Two ---
 *
 * That worked perfectly! The Elves quickly locate all the contraptions, apparatuses, and gizmos they need.
 *
 * While they're loaded onto the train, you go to help the Elves looking for the remaining three types of things they need:
 * thingamabobs, thingamajigs, and screws. One of the Elves vaguely recalls her grandfather complaining about how he had to walk all
 * the way across the shed every time he needed a thingamajig, thingamabob, or a screw, since there were always so few containers of each.
 *
 * This time, you'll need to identify the three least common IDs in the list. In the example list above, the three least common IDs are
 * 45, 78, and 55; these multiply together to produce 193050.
 *
 * Analyze your list of IDs again. What do you get if you multiply together the three IDs which appear least often?
 * </pre>
 */
public class Day1DustyShed {

    public static long analyzePart1(String filePathName) throws IOException {
        return analyze(filePathName, (o1, o2) -> Long.compare(o2.getValue(), o1.getValue()));
    }

    public static long analyzePart2(String filePathName) throws IOException {
        return analyze(filePathName, Comparator.comparingLong(Map.Entry::getValue));
    }

    @Nonnull
    private static Long analyze(String filePathName, Comparator<Map.Entry<Long, Long>> entryComparator) throws IOException {
        InputStream inputStream = Day1DustyShed.class.getResourceAsStream(filePathName);
        List<String> lines = readFromInputStream(inputStream);

        var freqMap = lines.stream()
            .map(Long::parseLong)
            .collect(Collectors.groupingBy(
                i -> i, Collectors.counting()
            ));

        return freqMap.entrySet().stream()
            .sorted(entryComparator).limit(3)
            .map(Map.Entry::getKey)
            .reduce((key1, key2) -> key1 * key2)
            .orElseThrow();
    }

    private static List<String> readFromInputStream(InputStream inputStream) throws IOException {
        List<String> result = new ArrayList<>();
        try (var br = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = br.readLine()) != null) {
                result.add(line);
            }
        }
        return result;
    }
}
