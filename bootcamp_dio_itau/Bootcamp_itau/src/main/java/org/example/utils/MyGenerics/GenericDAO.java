package org.example.utils.MyGenerics;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public abstract class GenericDAO<ID,T extends GenericDomain<ID>> {

    private final List<T> db=new ArrayList<>();

    public T save(T domain){
        db.add(domain);
        return domain;
    }

    public boolean save(T... domains){
        return db.addAll(List.of(domains));
    }

    public T update(ID id,T domain){
       var stored= this.findById(id);
        db.remove(stored);
        return save(domain);
    }

    public boolean delete(T domain){
       return db.remove(domain);
    }

    public Optional<T> find(Predicate<T> filterCallBack){
        return db.stream().filter(filterCallBack).findFirst();
    }

    public List<T> findAll(){
        return  db;
    }

    public T findById(ID id){
        return db.stream().filter(d->d.getId().equals(id)).findFirst().orElseThrow(()->new RuntimeException("Domain not found"));
    }

    public int  count(){
        return db.size();
    }



}
