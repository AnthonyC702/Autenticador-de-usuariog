package main19;

import java.util.HashMap;
import java.util.Map;

class AuthSystem {
        private Map<String, String> users = new HashMap<>();

        public void addUser(AuthApp.User user) {
            users.put(user.getUsername(), user.getPassword());
        }

        // Retorna true se username existir e a senha bater
        public boolean authenticate(String username, String password) {
            return users.containsKey(username) && users.get(username).equals(password);
        }
    }