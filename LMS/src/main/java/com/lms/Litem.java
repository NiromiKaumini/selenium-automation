package com.lms;

public abstract class Litem {
    String title;
    String author;
    String serialNumber;
    protected boolean isBorrawed;
    public abstract void borrowedItem(User username);

    public Litem(String title, String author, String serialNumber) {
        this.title = title;
        this.author = author;
        this.serialNumber = serialNumber;
        this.isBorrawed = false;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public boolean isBorrawed() {
        return isBorrawed;
    }
}
