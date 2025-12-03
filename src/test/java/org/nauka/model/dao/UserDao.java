package org.nauka.model.dao;

import static org.junit.jupiter.api.Assertions.*;

public class UserDao {
    public static User janWithoutId(){
       return new User(null, "Jan", "jan@test.pl", "test123");
    }

    public static User janWithId(){
        return new User(1L, "Jan", "jan@test.pl", "test123");
    }

}