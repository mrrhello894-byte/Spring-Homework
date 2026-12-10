package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.CategoryResponse;
import kh.edu.istad.restapi.model.Category;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface CategoryService {
    List<CategoryResponse> filterCategories(String name, Sort sort);
    void updateCategoryIcon(Integer id, String icon);
    void updateCategoryName(Integer id, String name);
}
