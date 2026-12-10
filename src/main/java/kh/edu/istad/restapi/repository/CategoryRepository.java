package kh.edu.istad.restapi.repository;
import kh.edu.istad.restapi.model.Category;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
    @Transactional
    @Modifying
    @Query("UPDATE Category c SET c.icon = :icon WHERE c.id = :id")
    void updateCategoryIcon(Integer id, String icon);
    @Transactional
    @Modifying
    // use :name equal ?2
    @Query("UPDATE Category c SET c.name = :name WHERE c.id = :id")
    void updateCategoryName(Integer id, String name);


    @Query("SELECT c FROM Category c WHERE lower(c.name) LIKE %?#{[0].toLowerCase()}% ")
    List<Category> filterCategories(String name, Sort sort);

}
