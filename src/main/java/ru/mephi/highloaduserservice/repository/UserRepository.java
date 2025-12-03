package ru.mephi.highloaduserservice.repository;

import java.util.List;
import java.util.Optional;

public interface UserRepository<K, V> {

    Optional<V> getById(K key);

    V save(V value);

    void delete(V value);

    V update(V value);

    List<V> getAll();
}
