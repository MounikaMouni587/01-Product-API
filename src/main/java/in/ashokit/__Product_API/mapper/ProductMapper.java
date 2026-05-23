package in.ashokit.__Product_API.mapper;

import in.ashokit.__Product_API.dto.ProductCategoryDto;
import in.ashokit.__Product_API.dto.ProductDto;
import in.ashokit.__Product_API.entity.Product;
import in.ashokit.__Product_API.entity.ProductCategory;
import org.modelmapper.ModelMapper;

public class ProductMapper {

    public static final ModelMapper mapper = new ModelMapper();

    public static ProductDto convertToDto(Product entity){
        return mapper.map(entity,ProductDto.class);

    }

    public static Product convertToEntity(ProductDto productDto){
        return mapper.map(productDto,Product.class);
    }
}
