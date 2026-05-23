package in.ashokit.__Product_API.repository;

import in.ashokit.__Product_API.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product,Long> {

    public List<Product> findByCategoryCategoryId(Long CategoryId);

    public List<Product> findByNameContainingIgnoreCase(String productName);

}
