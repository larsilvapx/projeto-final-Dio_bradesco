package com.example.beerapi.service;
import com.example.beerapi.dto.*; import com.example.beerapi.entity.*;
import com.example.beerapi.exception.*; import com.example.beerapi.mapper.*;
import com.example.beerapi.repository.*; import org.springframework.stereotype.Service;
import java.util.*; import java.util.stream.Collectors;
@Service
public class BeerService{
 private final BeerRepository repo; private final BeerMapper mapper;
 public BeerService(BeerRepository repo,BeerMapper mapper){this.repo=repo;this.mapper=mapper;}
 public BeerDTO createBeer(BeerDTO dto) throws BeerAlreadyRegisteredException{
  repo.findByName(dto.getName()).ifPresent(b->{ throw new RuntimeException(new BeerAlreadyRegisteredException(dto.getName()));});
  Beer saved = repo.save(mapper.toModel(dto)); return mapper.toDTO(saved);
 }
 public List<BeerDTO> listAll(){ return repo.findAll().stream().map(mapper::toDTO).collect(Collectors.toList());}
 public BeerDTO getByName(String name) throws BeerNotFoundException{
  Beer beer = repo.findByName(name).orElseThrow(()->new RuntimeException(new BeerNotFoundException(-1L)));
  return mapper.toDTO(beer);
 }
 public void deleteById(Long id) throws BeerNotFoundException{
  Beer b = repo.findById(id).orElseThrow(()->new RuntimeException(new BeerNotFoundException(id)));
  repo.delete(b);
 }
 public BeerDTO increment(Long id,int qty) throws BeerNotFoundException,BeerStockExceededException{
  Beer b = repo.findById(id).orElseThrow(()->new RuntimeException(new BeerNotFoundException(id)));
  int newQ = b.getQuantity()+qty; if(newQ>b.getMax()) throw new RuntimeException(new BeerStockExceededException(id,qty));
  b.setQuantity(newQ); return mapper.toDTO(repo.save(b));
 }
 public BeerDTO decrement(Long id,int qty) throws BeerNotFoundException{
  Beer b = repo.findById(id).orElseThrow(()->new RuntimeException(new BeerNotFoundException(id)));
  int newQ=b.getQuantity()-qty; if(newQ<0)newQ=0; b.setQuantity(newQ); return mapper.toDTO(repo.save(b));
 }
}