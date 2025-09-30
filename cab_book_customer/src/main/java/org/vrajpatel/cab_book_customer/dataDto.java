package org.vrajpatel.cab_book_customer;

public class dataDto {

    String location;
    int range;

    public dataDto() {}

    public dataDto(String location, int range) {
        this.location = location;
        this.range = range;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getRange() {
        return range;
    }

    public void setRange(int range) {
        this.range = range;
    }

    @Override
    public String toString() {
        return "dataDto{" +
                "location='" + location + '\'' +
                ", range=" + range +
                '}';
    }
}
