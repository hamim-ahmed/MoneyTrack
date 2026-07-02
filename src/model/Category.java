package model;

/**
 * ------------------------------------------------------------
 * MoneyFlow - Personal Finance Tracker
 * ------------------------------------------------------------
 * Represents an income or expense category.
 * ------------------------------------------------------------
 */
public class Category {

    private String type;
    private String name;

    public Category() {
    }

    public Category(String type, String name) {
        this.type = type;
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
