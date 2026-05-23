package in.ashokit.__Product_API.mapper;

import in.ashokit.__Product_API.dto.ProductCategoryDto;
import in.ashokit.__Product_API.entity.ProductCategory;
import org.modelmapper.ModelMapper;

public class ProductCategoryMapper {

    public static final ModelMapper mapper = new ModelMapper();

    public static ProductCategoryDto  convertToDto(ProductCategory entity){
        return mapper.map(entity,ProductCategoryDto.class);

    }

    public static ProductCategory convertToEntity(ProductCategoryDto categoryDto){
        return mapper.map(categoryDto,ProductCategory.class);
    }


}
