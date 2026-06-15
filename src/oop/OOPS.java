package oop;

public class OOPS {
	
	/*
	 * object oriented programming
	 * 
	 * oop vanko reverse of c
	 * everthing is treated as object
	 * itta ko kaam garne vaneko classss ho
	 * oop concept same in java and abc language
	 * oop principle
	 * why is it so famous??
	 * main thing is the real system, making programming. real scenario lai as it is oo patter lai use garera we can creat a software
	 * that is why it is very very famous.
	 * java follows object oriented patter so it is also object oriented programming
	 * 
	 * principles of oop
	 * 1. class and object ko concept hunxa
	 * 2. encapsulation 
	 * 3. inheritance
	 * 4. polymorphism
	 * 5. abstraction
	 *    a. abstract class
	 *    b. interface
	 *    
	 *---------------CLASS------------------
	 * everything as their own use
	 * it is used to represent real world entity/thing.
	 * class is a collection/group of objects having similar behaviors
	 * class is a blue print/ template of a object
	 * class is a user defined /referenced datatype
	 * class contains property and methods.
	 * 
	 * 
	 * syntax of class:
	 * 		class class_nam{
	 * 			//properties
	 * 
	 * 
	 * 
	 * 			//methods
	 * }
	 * 
	 * -------------------------------OBJECT------------------------
	 * IT IS ALSO KNOWN AS INSTANCE
	 * object dherai banauna milxaaa
	 * instance of a class is known as object.
	 * implement garera ke banxa object banxaa
	 * tyo term ma define garne ho vane tyo ta defination po raixa
	 * implementation 
	 * it allocated memory once it is created
	 * 
	 * syntax:
	 * class_name obj_name = new class_name();
	 *  
	 * features of oop
	 */

	
	//properties
	int id;
	String name;
	int price;
	String author;
	
	//method
	void printBook() {
		System.out.println("Id: "+id);
		System.out.println("Name: "+name);
		System.out.println("Price: "+price);
		System.out.println("Author: "+author);
	}
}
