package by.andd3dfx.common;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class PropertiesExtractorTest {

    @Test
    public void extractForPlanObject() throws IllegalAccessException {
        Person person = new Person("Andrei");
        var result = PropertiesExtractor.extract(person);

        assertThat(result).isEqualTo("Andrei");
    }

    @Test
    public void extractForComplexObject() throws IllegalAccessException {
        Person person = new Person("Andrei");
        person.setCard(new Card("VISA", "123546"));
        var result = PropertiesExtractor.extract(person);

        assertThat(result).isEqualTo("Andrei VISA 123546");
    }

    @Test
    public void extractForObjectWithPrimitiveFields() throws IllegalAccessException {
        var result = PropertiesExtractor.extract(new PrimitiveFields(42, 10000000000L));

        assertThat(result).isEqualTo("42 10000000000");
    }

    @Test
    public void extractForCyclicObject() throws IllegalAccessException {
        var node = new CyclicNode("value");
        node.next = node;

        assertThat(PropertiesExtractor.extract(node)).isEqualTo("value");
    }

    public static class CyclicNode {

        private String name;
        private CyclicNode next;

        public CyclicNode(String name) {
            this.name = name;
        }
    }

    public static class PrimitiveFields {

        private int intValue;
        private long longValue;

        public PrimitiveFields(int intValue, long longValue) {
            this.intValue = intValue;
            this.longValue = longValue;
        }
    }

    public static class Person {

        private String name;
        private Card card;

        public Person(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public Card getCard() {
            return card;
        }

        public void setCard(Card card) {
            this.card = card;
        }
    }

    public static class Card {

        private String vendor;
        private String number;

        public Card(String vendor, String number) {
            this.vendor = vendor;
            this.number = number;
        }

        public String getVendor() {
            return vendor;
        }

        public String getNumber() {
            return number;
        }
    }
}
