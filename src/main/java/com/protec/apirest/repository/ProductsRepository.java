package com.protec.apirest.repository;

import com.protec.apirest.entitys.Products;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductsRepository extends CrudRepository<Products,Long> {
}
