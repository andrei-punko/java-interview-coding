package by.andd3dfx.core.predict;

/**
 * <pre>
 * Что выведется в консоль? Объяснить
 *
 * public class StaticField {
 *
 *     public static int field = 5;
 *
 *     public static void main(String[] args) {
 *         StaticField test1 = new StaticField();
 *         test1.field++;
 *         StaticField test2 = new StaticField();
 *         test2.field++;
 *         StaticField test3 = new StaticField();
 *         test3.field++;
 *         StaticField.field++;
 *         ++StaticField.field;
 *         System.out.println(++StaticField.field);
 *     }
 * }
 * </pre>
 */
public class StaticField {

    public static int field = 5;

    public static void main(String[] args) {
        StaticField test1 = new StaticField();
        test1.field++;
        StaticField test2 = new StaticField();
        test2.field++;
        StaticField test3 = new StaticField();
        test3.field++;
        StaticField.field++;
        ++StaticField.field;
        System.out.println(++StaticField.field);

        /*
         * Выводится 11, т.к. из-за префиксной записи выражения внутри println -
         * значение поля вначале инкрементируется, а затем передается в println
         */
    }
}
