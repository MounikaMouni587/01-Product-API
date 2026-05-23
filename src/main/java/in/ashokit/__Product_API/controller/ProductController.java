package in.ashokit.__Product_API.controller;

import in.ashokit.__Product_API.Service.ProductService;
import in.ashokit.__Product_API.dto.ProductCategoryDto;
import in.ashokit.__Product_API.dto.ProductDto;
import in.ashokit.__Product_API.exception.NoProductCategoriesFound;
import in.ashokit.__Product_API.exception.NoProductsFoundException;
import in.ashokit.__Product_API.response.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/categories")
    public ResponseEntity<ApiResponse<List<ProductCategoryDto>>> listOfCategories(){
        log.debug("method execution started");

        ApiResponse<List<ProductCategoryDto>> response=new ApiResponse<>();
        List<ProductCategoryDto> allCategories=productService.getAllCategories();

        if(allCategories.isEmpty()){
//            log.warn("product categories not available");
//            response.setStatus(200);
//            response.setMessage("No product categories available");
//            response.setData(null);
//
//            return new ResponseEntity<>(response, HttpStatus.OK);
            throw new NoProductCategoriesFound("No categories found");

        }
        else{
            response.setStatus(200);
            response.setMessage("fetched all categories");
            response.setData(allCategories);
            log.debug("method excution completed");
            log.info("fetched product categories successfully");
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
    }

    @GetMapping("/products/{categoryId}")
    public ResponseEntity<ApiResponse<List<ProductDto>>> productsByCategory(@PathVariable Long categoryId){
        log.debug("method execution started");
        ApiResponse<List<ProductDto>> response=new ApiResponse<>();

       List<ProductDto> productsByCategory= productService.getProductsByCategory(categoryId);
       if(productsByCategory.isEmpty()){
//           log.warn("products not available based on categories id");
//           response.setStatus(200);
//           response.setMessage("failed to fetch products by  categories");
//           response.setData(null);
//           return new ResponseEntity<>(response, HttpStatus.OK);
           throw new NoProductsFoundException("No products found with categoryId");

       }
       else{
           response.setStatus(200);
           response.setMessage("fetched all products by categories");
           response.setData(productsByCategory);
           log.debug("method execution completed");
           log.info("fetched products based on categories id");
           return new ResponseEntity<>(response,HttpStatus.OK);
       }
    }

    @GetMapping("/products/name/{name}")
    public ResponseEntity<ApiResponse<List<ProductDto>>> productsByProductName(@PathVariable String productName){
        ApiResponse<List<ProductDto>> response=new ApiResponse<>();

        List<ProductDto> productsByName= productService.getProductsBasedOnProductName(productName);
        if(productsByName.isEmpty()){
//            log.warn("products not available based on productName");
//            response.setStatus(200);
//            response.setMessage("failed to fetch products by  productName");
//            response.setData(null);
//            return new ResponseEntity<>(response, HttpStatus.OK);
            throw new NoProductsFoundException("No products found with productName");
        }
        else{
            response.setStatus(200);
            response.setMessage("fetched all products by productName");
            response.setData(productsByName);
            log.debug("execution completed");
            log.info("fetched products based on product name");
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
    }


    @GetMapping("products/productId/{productId}")
    public ResponseEntity<ApiResponse<List<ProductDto>>> productsByproductId(@PathVariable Long productId){
        ApiResponse<List<ProductDto>> response=new ApiResponse<>();
        log.debug("method execution started");

        List<ProductDto> productsById= productService.getProductsByCategory(productId);
        if(productsById.isEmpty()){
//            log.warn("products not available based on productId");
//            response.setStatus(200);
//            response.setMessage("failed to fetch product by  Id");
//            response.setData(null);
//            return new ResponseEntity<>(response, HttpStatus.OK);
            throw new NoProductsFoundException("No products found with productId");
        }
        else{
            response.setStatus(200);
            response.setMessage("fetched  product by Id");
            response.setData(productsById);
            log.debug("method execution completed");
            log.info("fetched products based on product id");
            return new ResponseEntity<>(response,HttpStatus.OK);

        }
    }


}
