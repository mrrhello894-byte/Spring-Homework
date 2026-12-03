package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.CreateUserRequest;
import kh.edu.istad.restapi.dto.UserResponse;
import kh.edu.istad.restapi.dto.UserUpdateRequest;
import kh.edu.istad.restapi.model.User;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    void deleteById(UUID id);

    void delete(UUID id);

    UserResponse updateById(UUID id , UserUpdateRequest userUpdateRequest);

    List<UserResponse> getAll();

    UserResponse getById(UUID id);

    User create(User user);

    User createNew(CreateUserRequest createUserRequest);

    Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize);


}
