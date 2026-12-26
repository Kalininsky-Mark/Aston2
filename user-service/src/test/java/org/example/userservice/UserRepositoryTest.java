//package org.example.userservice;
//
//import org.example.userservice.entities.User;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
//import org.springframework.context.annotation.ComponentScan;
//import org.springframework.context.annotation.FilterType;
//import org.springframework.test.context.ActiveProfiles;
//import org.example.userservice.repository.UserRepository;
//
//import java.util.Optional;
//
//import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
//
//@DataJpaTest()
//@ActiveProfiles("test")
////@ComponentScan(excludeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, value = Main.class))
//class UserRepositoryTest {
//
//    @Autowired
//    UserRepository userRepository;
//
//    @Test
//    void saveAndRead_roundTrip() {
//        User saved = userRepository.save(new User("anna", "anna@mail.ru", 10));
//        assertThat(saved.getId()).isNotNull();
//
//        Optional<User> found = userRepository.findById(saved.getId());
//        assertThat(found).isPresent();
//        assertThat(found.get().getEmail()).isEqualTo("anna@mail.ru");
//    }
//
//    @Test
//    void delete_removes() {
//        User saved = userRepository.save(new User("boris", "boris@mail.ru", 10));
//        userRepository.deleteById(saved.getId());
//        assertThat(userRepository.findById(saved.getId())).isEmpty();
//    }
//}