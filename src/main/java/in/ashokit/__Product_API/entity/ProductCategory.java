package in.ashokit.__Product_API.entity;

import jakarta.persistence.*;
import lombok.Data;
@Entity
@Data
public class ProductCategory {

        @Id
        @GeneratedValue(strategy = GenerationType.AUTO)
        private Long categoryId;


        private String categoryName;

        private String isActive;
    }


