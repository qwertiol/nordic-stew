/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.decoratorpractice;

/**
 *
 * @author test2023
 */
public class FireSauce extends DishDecorator {
    public FireSauce (Dish dish){
        super(dish);
    }
    
    @Override
    public String getDescription(){
        return decoratedDish.getDescription() + " с огненным соусом";
    }
    
    @Override
    public int getCost(){
        return decoratedDish.getCost() + 10;
    }
}
