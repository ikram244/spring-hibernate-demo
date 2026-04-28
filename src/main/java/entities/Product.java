package entities;

import javax.persistence.*;

@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private double price;
    @ManyToOne
    @JoinColumn(name="category_id")
    private Category category;
    public Product() {}

    public int getId(){return id;}
    public String getName(){return name;}

    public double getPrice() {return price;}


    public void setId(int id){this.id=id;}

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
}