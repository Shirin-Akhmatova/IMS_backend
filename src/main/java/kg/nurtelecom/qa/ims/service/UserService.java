//package kg.nurtelecom.qa.ims.service;
//
//import kg.nurtelecom.qa.ims.model.User;
//import kg.nurtelecom.qa.ims.repository.UserRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class UserService {
//
//    private final UserRepository userRepository;
//
//    public UserService(UserRepository userRepository) {
//        this.userRepository = userRepository;
//    }
//
//    public List<User> findAll() {
//        return userRepository.findAll();
//    }
//
//    public Optional<User> findById(Long id) {
//        return userRepository.findById(id);
//    }
//
//    public Optional<User> findByUsername(String username) {
//        return userRepository.findByUsername(username);
//    }
//
//    public User create(User user) {
//        return userRepository.insert(user);
//    }
//
//    public User update(Long id, User user) {
//        return userRepository.update(id, user);
//    }
//
//    public void delete(Long id) {
//        userRepository.softDelete(id);
//    }
//}