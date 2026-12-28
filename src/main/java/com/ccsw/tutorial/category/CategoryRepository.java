package com.ccsw.tutorial.category;

import org.springframework.data.repository.CrudRepository;

import com.ccsw.tutorial.category.model.Category;

/**
 * @author ccsw
 *
 */
// Hereda de CrudRepository que da los métodos básicos findAll, findById, save, deleteById
public interface CategoryRepository extends CrudRepository<Category, Long> {

}
