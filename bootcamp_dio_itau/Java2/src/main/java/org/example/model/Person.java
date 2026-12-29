package org.example.model;


import org.example.annotation.Builder;
import org.example.annotation.FieldFormatEnum;
import org.example.annotation.SerializerMethod;
import org.example.annotation.SerializerType;

import java.time.LocalDateTime;

@SerializerType(
        fieldFormat = FieldFormatEnum.KEBAB_CASE,
        prettify = false
)
@Builder
public class Person {

    private long id;
    private String name;
    private int age;

    public Person() {
    }

    public Person(long id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }



    @SerializerMethod(
            value = "first_person_name"
    )
    public String firstName(){
        return name.split(" ")[0];
    }
}
