package kh.edu.istad.restapi.dto;


import org.springframework.data.domain.Sort;

public record FilterByCategoryName(
        String name,
        Sort sort
) {
}
