package in.ashokit.__Product_API.ServiceImpl;

import in.ashokit.__Product_API.Service.ProductService;
import in.ashokit.__Product_API.dto.ProductCategoryDto;
import in.ashokit.__Product_API.dto.ProductDto;
import in.ashokit.__Product_API.mapper.ProductCategoryMapper;
import in.ashokit.__Product_API.mapper.ProductMapper;
import in.ashokit.__Product_API.repository.ProductCategoryRepo;
import in.ashokit.__Product_API.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {


    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private ProductCategoryRepo productCategoryRepo;
    @Override
    public List<ProductCategoryDto> getAllCategories() {

       return  productCategoryRepo.findAll()
                .stream()
                .map(ProductCategoryMapper::convertToDto)
                .collect(Collectors.toList());



    }

    @Override
    public List<ProductDto> getProductsByCategory(Long categoryId) {

       return productRepo.findByCategoryCategoryId(categoryId)
               .stream()
               .map(ProductMapper::convertToDto)
               .collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> getProductsBasedOnProductName(String productName) {
        return productRepo.findByNameContainingIgnoreCase(productName)
                .stream()
                .map(ProductMapper::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProductDto getProductByPId(Long productId) {
        return productRepo.findById(productId)
                .map(ProductMapper::convertToDto)
                .orElse(null);
    }
}
