/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.decoratorpractice;

/**
 *
 * @author test2023
 */
public class Stew implements Dish {
    private String description = "Нордское рагу";
    private int cost = 50;
    
    @Override
    public String getDescription(){
        return description;
    }
    
    @Override
    public int getCost(){
        return cost;
    }
}
