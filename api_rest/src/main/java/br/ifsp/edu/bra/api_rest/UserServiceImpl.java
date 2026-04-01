package br.ifsp.edu.bra.api_rest;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private ArrayList<User> users = new ArrayList<>();

    @Override
    public void add(User newUser) {
        users.add(newUser);
    }

    @Override
    public User find(String login) {
        List<User> filterResult = users.stream()
            .filter(user -> user.getLogin().equals(login))
            .toList();
        
        if (filterResult.size() > 0) {
            return filterResult.getFirst();
        }
        return null;
    }

    @Override
    public boolean remove(String login) {
        User userToRemove = find(login);
        if (userToRemove != null) {
            users.remove(userToRemove);
            return true;
        }
        return false;
    }
    
    public List<User> getAll() {
        return new ArrayList<>(users);
    }
}
