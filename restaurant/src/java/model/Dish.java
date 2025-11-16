package model;

public class Dish {
    private int id;
    private String name;
    private float price;
    private String description;
    private String category;
    private int tblDish; 

    public Dish(String name, float price, String description, String category) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.category = category;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getCategory() {
        return category;
    }

    public void setCategory(String Category) {
        this.category = category;
    }

    public int getTblDish() {
        return tblDish;
    }

    public void setTblDish(int tblDish) {
        this.tblDish = tblDish;
    }
}