package org.example.utils.myStream.domain;

import org.example.utils.optinal.SexEnum;

import java.util.List;

public record StreamUser(
        String name,
        int age,
        SexEnum sex,
        List<Contact> contacts
) {
}
