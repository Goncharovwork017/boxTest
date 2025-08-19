package org.example;

public class Event {
    private int id;
    private long timestamp;
    private String payload;
    private int checksum;

    public Event(int id, long timestamp, String payload, int checksum) {
        this.id = id;
        this.timestamp = timestamp;
        this.payload = payload;
        this.checksum = checksum;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    public int getChecksum() {
        return checksum;
    }

    public void setChecksum(int checksum) {
        this.checksum = checksum;
    }
}
