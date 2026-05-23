package in.ashokit.__Product_API.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import jakarta.persistence.*;
        import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Product {


    @GeneratedValue(strategy = GenerationType.AUTO)
    @Id
    private Long productId;
    private String name;
    private String description;
    private String title;
    private Integer unitPrice;
    private String imageUrl;
    private String isActive;
    private Integer unitsStock;
    private LocalDateTime dateCreated;
    private LocalDateTime lastUpdated;

    @ManyToOne
    @JoinColumn(name="category_Id")
    private ProductCategory category ;



}

