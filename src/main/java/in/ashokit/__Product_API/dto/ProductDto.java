package in.ashokit.__Product_API.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductDto {

    private Integer productId;
    private String name;
    private String description;
    private String title;
    private Integer unitPrice;
    private String imageUrl;
    private boolean isActive;
    private Integer unitsStock;
    private LocalDateTime dateCreated;
    private LocalDateTime lastUpdated;
}
