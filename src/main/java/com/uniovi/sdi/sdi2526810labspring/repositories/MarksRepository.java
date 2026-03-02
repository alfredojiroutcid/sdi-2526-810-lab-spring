package com.uniovi.sdi.sdi2526810labspring.repositories;
import com.uniovi.sdi.sdi2526810labspring.entities.User;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import com.uniovi.sdi.sdi2526810labspring.entities.Mark;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.CrudRepository;

import org.springframework.data.domain.Pageable;
import java.util.List;

public interface MarksRepository extends CrudRepository<Mark,Long> {
    @Modifying

    @Query("UPDATE Mark SET resend = ?1 WHERE id = ?2")
    void updateResend(@Param("reenvioDeNota") Boolean resend, Long id);

    Page<Mark> findAllByUserOrderByIdAsc(Pageable pageable,User user);

    @Query("SELECT r FROM Mark r WHERE (LOWER(r.description) LIKE LOWER(CONCAT('%',(:name),'%')) OR LOWER(r.user.name) LIKE LOWER(CONCAT('%',(:name),'%')))")
    Page<Mark> searchByDescriptionAndName(Pageable pageable,@Param("name") String searchtext);
    @Query("SELECT r FROM Mark r WHERE (LOWER(r.description) LIKE LOWER(CONCAT('%',(:name),'%')) OR LOWER(r.user.name) LIKE LOWER(CONCAT('%',(:name),'%')))  AND r.user = :user ")
    Page<Mark> searchByDescriptionNameAndUser(Pageable pageable, @Param("name") String searchText, @Param("user")User user);

    Page<Mark> findAll(Pageable pageable);
}
