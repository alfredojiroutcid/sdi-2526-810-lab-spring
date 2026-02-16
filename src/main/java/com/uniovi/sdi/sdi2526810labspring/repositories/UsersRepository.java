package com.uniovi.sdi.sdi2526810labspring.repositories;

import com.uniovi.sdi.sdi2526810labspring.entities.User;
import org.springframework.data.repository.CrudRepository;
public interface UsersRepository extends CrudRepository<User, Long>{
    User findByDni(String dni);


}
