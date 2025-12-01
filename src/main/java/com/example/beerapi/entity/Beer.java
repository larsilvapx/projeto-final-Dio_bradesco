package com.example.beerapi.entity;
import lombok.*; import javax.persistence.*;
@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Beer{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(unique=true,nullable=false) private String name;
 private String brand; private Integer max; private Integer quantity;
}