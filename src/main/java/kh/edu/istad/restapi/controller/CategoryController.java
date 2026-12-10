package kh.edu.istad.restapi.controller;

import kh.edu.istad.restapi.dto.CategoryResponse;
import kh.edu.istad.restapi.dto.UpdateCategoryIcon;
import kh.edu.istad.restapi.dto.UpdateCategoryName;
import kh.edu.istad.restapi.model.Category;
import kh.edu.istad.restapi.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/filter")
    public List<CategoryResponse> filterCategories(
            @RequestParam String name,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "ASC") Sort.Direction direction
    ) {
        Sort sort = Sort.by(direction, sortBy);
        return categoryService.filterCategories(name, sort);
    }
    @PostMapping("/icon")
    public void updateCategoryIcon(@RequestBody UpdateCategoryIcon icon){
        categoryService.updateCategoryIcon(icon.id(), icon.icon());
    }
    @PostMapping("/name")
    public void updateCategoryName(@RequestBody UpdateCategoryName name){
        categoryService.updateCategoryName(name.id(), name.name());
    }
}
