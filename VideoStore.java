package com.videorental;

import java.util.Arrays;

public class VideoStore {
    private Video[] store;
    private int size; // number of stored videos

    public VideoStore() {
        this.store = new Video[10];
        this.size = 0;
    }

    // add a video (expand array if needed)
    public void addVideo(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Invalid video name.");
            return;
        }
        if (size == store.length) {
            store = Arrays.copyOf(store, store.length * 2);
        }
        store[size++] = new Video(name.trim());
        System.out.println("Video \"" + name + "\" added successfully.");
    }

    // helper: find by name (case-insensitive) - returns first match or null
    private Video findVideo(String name) {
        if (name == null) return null;
        for (int i = 0; i < size; i++) {
            if (store[i] != null && store[i].getName().equalsIgnoreCase(name.trim())) {
                return store[i];
            }
        }
        return null;
    }

    public void doCheckout(String name) {
        Video v = findVideo(name);
        if (v == null) {
            System.out.println("Video \"" + name + "\" not found.");
            return;
        }
        if (v.getCheckout()) {
            System.out.println("Video \"" + name + "\" is already checked out.");
            return;
        }
        v.doCheckout();
        System.out.println("Video \"" + name + "\" checked out successfully.");
    }

    public void doReturn(String name) {
        Video v = findVideo(name);
        if (v == null) {
            System.out.println("Video \"" + name + "\" not found.");
            return;
        }
        if (!v.getCheckout()) {
            System.out.println("Video \"" + name + "\" was not checked out.");
            return;
        }
        v.doReturn();
        System.out.println("Video \"" + name + "\" returned successfully.");
    }

    public void receiveRating(String name, int rating) {
        Video v = findVideo(name);
        if (v == null) {
            System.out.println("Video \"" + name + "\" not found.");
            return;
        }
        v.receiveRating(rating);
        System.out.println("Rating \"" + v.getRating() + "\" has been mapped to the Video \"" + name + "\".");
    }

    public void listInventory() {
        System.out.println("--------------------------------------------------------");
        System.out.printf("%-20s | %-15s | %s%n", "Video Name", "Checkout Status", "Rating");
        System.out.println("--------------------------------------------------------");
        for (int i = 0; i < size; i++) {
            Video v = store[i];
            System.out.printf("%-20s | %-15s | %d%n",
                    v.getName(),
                    String.valueOf(v.getCheckout()),
                    v.getRating());
        }
        System.out.println("--------------------------------------------------------");
    }
}
