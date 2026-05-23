package in.ashokit.__Product_API.Service;

import in.ashokit.__Product_API.dto.ProductCategoryDto;
import in.ashokit.__Product_API.dto.ProductDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService {

    public List<ProductCategoryDto> getAllCategories();

    public List<ProductDto> getProductsByCategory(Long categoryId);

    public List<ProductDto> getProductsBasedOnProductName(String productName);

    public ProductDto getProductByPId(Long productId);

}
