package com.example.beerapi.exception;
public class BeerNotFoundException extends Exception{
 public BeerNotFoundException(Long id){ super("Beer id "+id+" not found."); }
}