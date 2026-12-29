package org.example;

import org.example.facade.Facade;
import org.example.singleton.SingletonEager;
import org.example.singleton.SingletonLazy;
import org.example.singleton.SingletonLazyHolder;
import org.example.strategy.ComportamentoAgressivo;
import org.example.strategy.ComportamentoDefensivo;
import org.example.strategy.ComportamentoNormal;
import org.example.strategy.Robo;


public class Main {
    public static void main(String[] args) {
        System.out.println("Singleton");
        SingletonLazy singleton1 = SingletonLazy.getInstance();
        SingletonLazy singleton2 = SingletonLazy.getInstance();
        System.out.println(singleton1 == singleton2);
        SingletonEager singletonEager1 = SingletonEager.getInstance();
        System.out.println(singletonEager1);
        SingletonLazyHolder singletonLazyHolder1 = SingletonLazyHolder.getInstance();
        System.out.println(singletonLazyHolder1);
        System.out.println("===============================");
        System.out.println("Strategy");

        Robo robo = new Robo(new ComportamentoNormal());
        robo.mover();

        robo.setComportamento(new ComportamentoDefensivo());
        robo.mover();

        robo.setComportamento(new ComportamentoAgressivo());
        robo.mover();

        System.out.println("===============================");
        System.out.println("Facade");

        Facade facade = new Facade();
        facade.migrarCliente("Ernesto Medeiros", "12345678");

    }
}