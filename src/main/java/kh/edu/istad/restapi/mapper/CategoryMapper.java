package kh.edu.istad.restapi.mapper;
import kh.edu.istad.restapi.dto.CategoryResponse;
import kh.edu.istad.restapi.model.Category;
import kh.edu.istad.restapi.model.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryResponse mapCategoryToCategoryResponse(Category category);
}
