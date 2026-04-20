/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.decoratorpractice;

/**
 *
 * @author test2023
 */
public abstract class DishDecorator implements Dish {
    private Dish decoratedDish;
            
    public DishDecorator (Dish dish) {
        this.decoratedDish = dish;
    }
    
    @Override
    public String getDescription(){
        return decoratedDish.getDescription();
    }
    
    @Override
    public int getCost(){
        return decoratedDish.getCost();
    }
}
