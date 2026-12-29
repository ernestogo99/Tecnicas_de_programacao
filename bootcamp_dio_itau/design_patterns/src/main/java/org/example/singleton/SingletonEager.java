package org.example.singleton;

public class SingletonEager {
    private static final SingletonEager instance = new SingletonEager();

    private SingletonEager() {
        // Construtor privado para evitar instanciação externa
    }

    public static SingletonEager getInstance() {
        return instance;
    }
}
