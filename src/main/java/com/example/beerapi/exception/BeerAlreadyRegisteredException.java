package com.example.beerapi.exception;
public class BeerAlreadyRegisteredException extends Exception{
 public BeerAlreadyRegisteredException(String name){ super("Beer "+name+" already registered."); }
}