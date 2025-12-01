package com.example.beerapi.dto;
import lombok.*; @Data @Builder public class BeerDTO{
 private Long id; private String name; private String brand;
 private Integer max; private Integer quantity;
}