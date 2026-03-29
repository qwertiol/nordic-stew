/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.decoratorpractice;

/**
 *
 * @author test2023
 */
public class DoubleTofu extends DishDecorator {
    public DoubleTofu (Dish dish){
        super(dish);
    }
    
    @Override
    public String getDescription(){
        return decoratedDish.getDescription() + " с двойной порцией копченого тофу";
    }
    
    @Override
    public int getCost(){
        return decoratedDish.getCost() + 20;
    }
}
