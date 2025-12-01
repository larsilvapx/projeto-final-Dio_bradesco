package com.example.beerapi.exception;
public class BeerStockExceededException extends Exception{
 public BeerStockExceededException(Long id,int inc){
  super("Beer "+id+" stock exceeded with increment "+inc);
 }
}