package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Example one
        Event firstOneEvent = new Event(4, 456, "Box", 7);
        Event secondOneEvent = new Event(5, 466, "AAA", 2);
        Event thirdOneEvent = new Event(6, 506, "xyz", 3);

        EventProcessor eventFirstProcessor = new EventProcessor();
        eventFirstProcessor.processEvent(firstOneEvent);
        eventFirstProcessor.processEvent(secondOneEvent);
        eventFirstProcessor.processEvent(thirdOneEvent);
        EventProcessor.EVENTS.clear();
        System.out.println("============================");

        //ExampleTwo
        Event firstTwoEvent = new Event(10, 456, "abcd", 4);
        Event secondTwoEvent = new Event(11, 466, "abcde", 5);
        Event thirdTwoEvent = new Event(12, 506, "abcdef", 7);
        Event fourTwoEvent = new Event(13, 520, "a", 7);
        Event fiveTwoEvent = new Event(14, 570, "abcde", 5);

        EventProcessor eventTwoProcessor = new EventProcessor();
        eventTwoProcessor.processEvent(firstTwoEvent);
        eventTwoProcessor.processEvent(secondTwoEvent);
        eventTwoProcessor.processEvent(thirdTwoEvent);
        eventTwoProcessor.processEvent(fourTwoEvent);
        eventTwoProcessor.processEvent(fiveTwoEvent);
        EventProcessor.EVENTS.clear();
        //ExampleThree

        System.out.println("============================");

        Event firstThreeEvent = new Event(21, 450, "abcd", 4);
        Event secondThreeEvent = new Event(22, 460, "abcde", 5);
        Event thirdThreeEvent = new Event(23, 530, "abcdef", 7);
        Event fourThreeEvent = new Event(24, 460, "a", 7);
        Event fiveThreeEvent = new Event(25, 570, "abcd", 4);

        EventProcessor eventThreeProcessor = new EventProcessor();
        eventThreeProcessor.processEvent(firstThreeEvent);
        eventThreeProcessor.processEvent(secondThreeEvent);
        eventThreeProcessor.processEvent(thirdThreeEvent);
        eventThreeProcessor.processEvent(fourThreeEvent);
        eventThreeProcessor.processEvent(fiveThreeEvent);

    }
}