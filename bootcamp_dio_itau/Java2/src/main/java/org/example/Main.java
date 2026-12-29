package org.example;

import org.example.model.Person;
import org.example.model.User;
import org.example.processor.SerializerProcessor;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        var processor= new SerializerProcessor();
        System.out.println(processor.serializer(new Person(1,"João da silva",26)));
        System.out.println(processor.serializer(new User(2,"Ernestogo dalva",24,1000)));

    }
}