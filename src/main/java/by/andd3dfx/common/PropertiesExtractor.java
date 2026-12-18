package by.andd3dfx.common;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

/**
 * Write a function that accept one argument of object type and print all values of own properties (that are not
 * inherited from prototype) except functions. If some properties are objects, then the function should print values of
 * the object’s keys. {key1: ‘A’, key2: ‘B’, key3: {deepKey1: ‘C’, deepKey2: ‘D’}, key4: function(){}} -> ‘A B C D’.
 */
public class PropertiesExtractor {

    public static String extract(Object obj) throws IllegalAccessException {
        return extract(obj, Collections.newSetFromMap(new IdentityHashMap<>()));
    }

    private static String extract(Object obj, Set<Object> visited) throws IllegalAccessException {
        if (!visited.add(obj)) {
            return "";
        }
        List<String> result = new ArrayList<>();

        Field[] fields = obj.getClass().getDeclaredFields();
        for (Field field : fields) {
            if (field.isSynthetic() || isStaticField(field)) {
                continue;
            }

            Object value = extractValue(field, obj);
            if (value == null) {
                continue;
            }

            if (isPrimitiveOrString(field)) {
                result.add(String.valueOf(value));
            } else {
                var nested = extract(value, visited);
                if (!nested.isEmpty()) {
                    result.add(nested);
                }
            }
        }
        visited.remove(obj);
        return String.join(" ", result);
    }

    private static Object extractValue(Field field, Object obj) throws IllegalAccessException {
        boolean accessibleFlag = field.canAccess(obj);
        field.setAccessible(true);
        Object value = field.get(obj);
        field.setAccessible(accessibleFlag);
        return value;
    }

    private static boolean isStaticField(Field field) {
        return java.lang.reflect.Modifier.isStatic(field.getModifiers());
    }

    private static boolean isPrimitiveOrString(Field field) {
        return field.getType().isPrimitive() || field.getType().getName().equals("java.lang.String");
    }
}
