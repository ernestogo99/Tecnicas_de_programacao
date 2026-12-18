package org.example.utils.myStream;

import org.example.utils.myStream.domain.Contact;
import org.example.utils.myStream.domain.ContactType;
import org.example.utils.myStream.domain.StreamUser;
import org.example.utils.optinal.SexEnum;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MyStream2 {
    public static  void main(String[] args) {
        List<StreamUser> users = new ArrayList<>(genenateUsers());

        users.sort(Comparator.comparing(StreamUser::name));


        users.forEach(System.out::println);
        System.out.println("---------------------------------------------------");
        users.stream()
                .filter(user -> user.age() > 30)
                .forEach(System.out::println);
        System.out.println("---------------------------------------------------");
        var contacts = users.stream()
                .flatMap(user -> user.contacts().stream())
                .toList();
        contacts.forEach(System.out::println);
    }

    private static List<StreamUser> genenateUsers(){
        var contacts1= List.of(
                new Contact("ernesto@email.com", ContactType.EMAIL),
                new Contact("(19)90665-8104 ", ContactType.PHONE)
        );
        var contacts2= List.of(
                new Contact("(11)90665-8105 ", ContactType.PHONE)
        );
        var contacts3= List.of(
                new Contact("joao@email.com", ContactType.EMAIL)
        );

        var contacts4= List.of(
                new Contact("ana@email.com", ContactType.EMAIL),
                new Contact("ana@gmail.com ", ContactType.EMAIL)
        );

        var contacts5= List.of(
                new Contact("(14)97785-1234", ContactType.PHONE),
                new Contact("(14)90665-8108 ", ContactType.PHONE)
        );

        var user1 = new StreamUser("Ernesto",24, SexEnum.MAN, new ArrayList<>(contacts1));
        var user2 = new StreamUser("Maria",30, SexEnum.WOMAN, new ArrayList<>(contacts2));
        var user3 = new StreamUser("João",20, SexEnum.MAN, new ArrayList<>(contacts3));
        var user4 = new StreamUser("Ana",28, SexEnum.WOMAN, new ArrayList<>(contacts4));
        var user5 = new StreamUser("Pedro",35, SexEnum.MAN, new ArrayList<>(contacts5));
        var user6 = new StreamUser("Lucas",35, SexEnum.MAN, new ArrayList<>());
        return List.of(user1,user2,user3,user4,user5,user6);
    }
}
