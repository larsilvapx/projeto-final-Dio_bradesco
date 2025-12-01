package com.example.beerapi.controller;
import com.example.beerapi.dto.*; import com.example.beerapi.exception.*; import com.example.beerapi.service.*;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/v1/beers")
public class BeerController{
 private final BeerService service; public BeerController(BeerService s){this.service=s;}
 @PostMapping public ResponseEntity<BeerDTO> create(@RequestBody BeerDTO dto) throws BeerAlreadyRegisteredException{
  return ResponseEntity.status(HttpStatus.CREATED).body(service.createBeer(dto)); }
 @GetMapping public ResponseEntity<List<BeerDTO>> list(){ return ResponseEntity.ok(service.listAll()); }
 @GetMapping("/name/{name}") public ResponseEntity<BeerDTO> get(@PathVariable String name) throws BeerNotFoundException{
  return ResponseEntity.ok(service.getByName(name)); }
 @DeleteMapping("/{id}") public ResponseEntity<Void> del(@PathVariable Long id) throws BeerNotFoundException{
  service.deleteById(id); return ResponseEntity.noContent().build(); }
 @PatchMapping("/{id}/increment") public ResponseEntity<BeerDTO> inc(@PathVariable Long id,@RequestParam int quantity) 
  throws BeerNotFoundException,BeerStockExceededException{ return ResponseEntity.ok(service.increment(id,quantity)); }
 @PatchMapping("/{id}/decrement") public ResponseEntity<BeerDTO> dec(@PathVariable Long id,@RequestParam int quantity)
  throws BeerNotFoundException{ return ResponseEntity.ok(service.decrement(id,quantity)); }
}