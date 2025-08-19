package org.example;

import java.util.ArrayDeque;
import java.util.Deque;

public class EventProcessor {
    private static final long WINDOW = 60;
    public static final Deque<Event> EVENTS = new ArrayDeque<>();
    private long totalLength = 0;
    private long windowsEnd = Long.MIN_VALUE;

    public void processEvent(Event event) {
        if (!isCheckSum(event)) {
            //todo add exception
            System.out.printf("Event %d: Invalid checksum \n", event.getId());
            return;
        }
        windowsEnd = Math.max(windowsEnd, event.getTimestamp());
        long windowStart = windowsEnd - WINDOW;

        if (event.getTimestamp() < windowStart) {
            System.out.printf("Event %d: ignored, too late received windows starts %d \n", event.getId(), windowStart);
        } else {
            EVENTS.addLast(event);
            totalLength += event.getPayload().length();
            removeOldEvents(windowStart);
            double averageLength = EVENTS.isEmpty() ? 0.0 : (double) totalLength / EVENTS.size();

            System.out.printf("Event %d: average %.1f, window ends %d%n", event.getId(), averageLength, windowsEnd);

        }
    }

    private void removeOldEvents(long windowStart) {
        while (EVENTS.isEmpty() && EVENTS.peekFirst().getTimestamp() < windowStart) {
            Event old = EVENTS.pollFirst();
            totalLength -= old.getPayload().length();
        }
    }

    private boolean isCheckSum(Event event) {
        int checksum = 0;
        for (char c : event.getPayload().toCharArray()) {
            checksum += c;
        }
        int mod = checksum % 10;
        return mod == event.getChecksum();
    }
}
