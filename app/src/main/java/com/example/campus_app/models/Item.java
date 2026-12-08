
package com.example.campus_app.models;

public class Item {

    private String itemName;
    private String description;
    private String status;
    private String location;
    private String emoji;

    // Constructor
    public Item(String itemName, String description,
                String status, String location, String emoji) {

        this.itemName = itemName;
        this.description = description;
        this.status = status;
        this.location = location;
        this.emoji = emoji;
    }

    // Getters

    public String getItemName() {
        return itemName;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getLocation() {
        return location;
    }

    public String getEmoji() {
        return emoji;
    }
}
