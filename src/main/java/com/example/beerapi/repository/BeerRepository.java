package com.example.beerapi.repository;
import org.springframework.data.jpa.repository.*; import com.example.beerapi.entity.*;
import java.util.Optional;
public interface BeerRepository extends JpaRepository<Beer,Long>{
 Optional<Beer> findByName(String name);
}