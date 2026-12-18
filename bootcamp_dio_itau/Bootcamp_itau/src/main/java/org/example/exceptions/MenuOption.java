package org.example.exceptions;

import org.example.exceptions.dao.UserDAO;

import java.util.function.Consumer;

public enum MenuOption {
    SAVE(1),
    FIND_BY_ID(2),
    UPDATE(3),
    DELETE(4),
    FIND_ALL(5),
    EXIT(0);

   private final int option;


    MenuOption(int option) {
        this.option = option;
    }



    public int getOption() {
        return option;
    }


}
