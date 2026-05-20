package dev.habialtx3.springboot_apache_kafka.repository;

import dev.habialtx3.springboot_apache_kafka.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,String>{
}
