package kh.edu.istad.ecommerce.repository;

import kh.edu.istad.restfulapi.model.User;
import kh.edu.istad.restfulapi.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest

public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;


    @Test
    void testFindByFullNameStartsWith(){
        String search = "e";
        List<User> users = userRepository.findByFullNameStartsWithIgnoreCase(search);

        users.forEach(user -> {
            IO.println("Found user : " + user.getFullName());
            IO.println("-----------------------------------");
        });
    }

}