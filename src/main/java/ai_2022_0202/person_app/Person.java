/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ai_2022_0202.person_app;

/**
 *
 * @author ilank
 */
public class Person {
    public String FirstName,LastName,Gender,Country;
    
    @Override public String toString(){return FirstName+","+LastName+","+Gender+","+Country;}
}
