package com.uniovi.sdi.sdi2526810labspring.repositories;

import com.uniovi.sdi.sdi2526810labspring.entities.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface UsersRepository extends CrudRepository<User, Long>{
    User findByDni(String dni);

    @Query("Select r from User r WHERE LOWER((r.name)) LIKE LOWER(CONCAT('%',:searchText,'%')) " +
            "OR  LOWER((r.lastName)) LIKE LOWER(CONCAT('%',:searchText,'%'))")
    List<User> findByText(String searchText);


}
