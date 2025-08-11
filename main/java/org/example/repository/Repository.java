package org.example.repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class Repository <T>{
    private final Map<String,T> storage=new HashMap<>();

    public void add(String id,T object){
        storage.put(id,object);
    }

    public T getById(String id){
        return storage.get(id);
    }

    public void remove(String id){
        storage.remove(id);
    }

    public Collection<T> listAll(){
        return storage.values();
    }
}
