package ru.mephi.highloaduserservice.repository;

import org.springframework.stereotype.Repository;
import ru.mephi.highloaduserservice.model.User;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class UserCacheRepository implements UserRepository<Long, User> {

    private final ConcurrentHashMap<Long, User> userCache = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    @Override
    public Optional<User> getById(Long key) {
        User user = userCache.get(key);

       return Optional.ofNullable(user);
    }

    @Override
    public User save(User value) {
        long id = idGenerator.incrementAndGet();
        value.setId(id);
        userCache.put(id, value);

        return value;
    }

    @Override
    public void delete(User value) {
        userCache.remove(value.getId());
    }

    @Override
    public User update(User value) {
        return userCache.put(value.getId(), value);
    }

    @Override
    public List<User> getAll() {
        return userCache.values().stream()
                .toList();
    }
}
