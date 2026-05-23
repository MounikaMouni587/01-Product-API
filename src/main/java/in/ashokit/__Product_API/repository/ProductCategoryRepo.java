package in.ashokit.__Product_API.repository;

import in.ashokit.__Product_API.entity.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductCategoryRepo extends JpaRepository<ProductCategory,Long> {
}
