package event;

import org.example.Event;
import org.example.EventProcessor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Deque;

import static org.junit.jupiter.api.Assertions.*;

public class EventProcessorTest {

    private EventProcessor eventProcessor;

    @BeforeEach
    void setUp() {
        eventProcessor = new EventProcessor();
    }

    @Test
    void checkSumValidExampleOne() {
        Event first = new Event(4, 456, "Box", 7);
        Event second = new Event(5, 466, "AAA", 2);
        Event third = new Event(6, 506, "xyz", 3);

        eventProcessor.processEvent(first);
        eventProcessor.processEvent(second);
        eventProcessor.processEvent(third);

        Deque<Event> events = EventProcessor.EVENTS;
        int size = events.size();
        assertEquals(2, size);

        assertEquals(4, events.getFirst().getId());
        assertEquals(6, events.getLast().getId());
    }

    @BeforeEach
    void reset() {
        EventProcessor.EVENTS.clear();
    }
}
