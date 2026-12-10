package kh.edu.istad.restapi.service.impl;
import kh.edu.istad.restapi.dto.CategoryResponse;
import kh.edu.istad.restapi.mapper.CategoryMapper;
import kh.edu.istad.restapi.model.Category;
import kh.edu.istad.restapi.repository.CategoryRepository;
import kh.edu.istad.restapi.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private  final CategoryMapper categoryMapper;

    @Override
    public List<CategoryResponse> filterCategories(String name, Sort sort) {
        return categoryRepository.filterCategories(name, sort).stream().map(
                categoryMapper::mapCategoryToCategoryResponse
        ).toList();
    }

    @Override
    public void updateCategoryIcon(Integer id, String icon) {
        Category updateCategory = categoryRepository.getReferenceById(id);
        updateCategory.setIcon(icon);
        categoryRepository.save(updateCategory);
    }

    @Override
    public void updateCategoryName(Integer id, String name) {
        Category updateCategory = categoryRepository.getReferenceById(id);
        updateCategory.setName(name);
        categoryRepository.save(updateCategory);
    }
}
