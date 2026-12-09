 
 
 package com.company.ems.util;

public class IdGenerator {
    private   static int nextId=1000;
    private IdGenerator()
{

} 
public static int next(){
    return nextId++;
    
}
}