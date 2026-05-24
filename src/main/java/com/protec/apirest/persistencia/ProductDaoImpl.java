package com.protec.apirest.persistencia;

import com.protec.apirest.entitys.Products;
import com.protec.apirest.repository.ProductsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Component
public class ProductDaoImpl implements ProductDao{

    @Autowired
    private ProductsRepository productsRepository;


    @Override
    public List<Products> findAll() {
        return List.of();
    }

    @Override
    public Optional<Products> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public void save(Products products) {

    }

    @Override
    public void deleteById(Long id) {

    }

    @Override
    public List<Products> findByPriceInrange(BigDecimal miniPrecie, BigDecimal maxPrecie) {
        return List.of();
    }
}
