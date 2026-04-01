package br.ifsp.edu.bra.api_rest;

import java.util.List;

public interface UserService {
    void add(User newUser);
    User find(String login);
    boolean remove(String login);
    List<User> getAll();
}
