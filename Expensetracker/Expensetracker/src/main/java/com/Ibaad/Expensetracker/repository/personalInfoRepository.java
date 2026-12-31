package com.Ibaad.Expensetracker.repository;

import com.Ibaad.Expensetracker.model.personalinfo;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface personalInfoRepository extends JpaRepository<personalinfo,Integer> {
    @Query("Select s From personalinfo s where s.userName = :name AND s.Password = :password")

    List<personalinfo> varifyPasswordAndName(@Param("name") String name, @Param("password") String password);

    @Query("Select s.Password from personalinfo s where s.Password = :password2 ")
    String findExistingSamePassword(@Param("password2") String password2 );

    @Query("Select s From personalinfo s where s.UserID = :ID")
    personalinfo getUser(@Param("ID") int ID);

    @Query("Select s.Email From personalinfo s where s.Email = :email")
     String email(@Param("email") String email);

    @Query("Select s.Password From personalinfo s where s.Password = :Password")
    String password(@Param("Password")String Password);


    @Modifying(clearAutomatically = true)
    @Transactional
    @Query("Update personalinfo s set s.Password = :password where s.Email = :email")
    void updatePassword(@Param("password") String password, @Param("email") String email);
}
