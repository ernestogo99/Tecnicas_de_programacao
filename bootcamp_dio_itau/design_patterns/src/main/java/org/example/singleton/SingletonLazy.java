package org.example.singleton;

public class SingletonLazy {
    private static SingletonLazy instance;

    private SingletonLazy() {
        // Construtor privado para evitar instanciação externa
    }

    public static SingletonLazy getInstance() {
        if (instance == null) {
            instance = new SingletonLazy();
        }
        return instance;
    }
}
