package dtos;

import java.io.Serializable;

public class ProductDTO implements Serializable {
    private Integer id;
    private String name;
    private Double price;


    public ProductDTO(Integer id, Double price, String name) {
        this.id = id;
        this.price = price;
        this.name = name;
    }


    public ProductDTO() { }
}
