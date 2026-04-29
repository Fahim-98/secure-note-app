package student.service;

import student.model.User;
import org.mindrot.jbcrypt.BCrypt;
import student.repository.UserRepository;

public class AuthService {

    private final UserRepository userRepository = new UserRepository();


    public boolean register(String username, String password) {
        if (username == null || username.isBlank()) {
            System.out.println("Username is empty");
            return false;
        }
        if (password == null || password.isBlank()) {
            System.out.println("Password is empty");
            return false;
        }
        if (userRepository.existsByUsername(username)) {
            System.out.println("User aldready registered");
            return false;
        }

        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
        return userRepository.saveUser(username,hashedPassword);


    }

    public User login(String username, String password) {
        if(username == null || username.isBlank()){
            System.out.println("Username is null or empty");
            return null;
        }

        User user = userRepository.findByUsername(username);

        if(user == null) {
            System.out.println("User not found");
            return null;
        }

        boolean match = BCrypt.checkpw(password, user.getPassword());
        if (match){
            return user;
        }
        System.out.println("Wrong username or password");
        return null;
    }


}
