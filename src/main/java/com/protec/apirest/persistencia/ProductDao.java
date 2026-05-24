package com.protec.apirest.persistencia;

import com.protec.apirest.entitys.Products;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ProductDao {

    List<Products> findAll();

    Optional<Products> findById(Long id);

    void save(Products products);

    void deleteById(Long id);

    List<Products>findByPriceInrange(BigDecimal miniPrecie, BigDecimal maxPrecie);
}
