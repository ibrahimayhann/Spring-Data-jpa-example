package com.ibrahimayhan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ibrahimayhan.entites.Home;

@Repository
public interface HomeRepository extends JpaRepository<Home, Long>{

}
