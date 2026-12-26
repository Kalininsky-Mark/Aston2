//package org.example.userservice;
//
//import org.example.userservice.service.UserService;
//import org.example.userservice.customException.UserNotFoundException;
//import org.example.userservice.dto.CreateUserRequest;
//import org.example.userservice.dto.UserResponse;
//import org.example.userservice.Main;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.context.annotation.ComponentScan;
//import org.springframework.context.annotation.FilterType;
//import org.springframework.test.context.bean.override.mockito.MockitoBean;
//import org.springframework.test.context.ActiveProfiles;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.http.MediaType;
//import org.example.userservice.web.UserController;
//import org.example.userservice.assembler.UserModelAssembler;
//import org.springframework.context.annotation.Import;
//import java.time.LocalDateTime;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.BDDMockito.given;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@WebMvcTest(UserController.class)
//@ActiveProfiles("test")
//@Import(UserModelAssembler.class)
////@ComponentScan(excludeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, value = Main.class))
//class UserControllerTest {
//
//    @Autowired
//    MockMvc mockMvc;
//    @MockitoBean
//    UserService userService;
//
//    @Test
//    void getById_returnsUserResponse() throws Exception {
//        given(userService.getById(1))
//                .willReturn(new UserResponse(1,"Anna", "anna@mail.ru", 10, LocalDateTime.now()));
//
//        mockMvc.perform(get("/api/users/1"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.name").value("Anna"))
//                .andExpect(jsonPath("$.email").value("anna@mail.ru"))
//                .andExpect(jsonPath("$.age").isNumber())
//                .andExpect(jsonPath("$.id").isNumber())
//                .andExpect(jsonPath("$._links.self.href").value("/api/users/1"))
//                .andExpect(jsonPath("$._links.collection.href").value("/api/users"));
//    }
//
//    @Test
//    void getById_notFound_returns404() throws Exception {
//        given(userService.getById(99)).willThrow(new UserNotFoundException(99));
//
//        mockMvc.perform(get("/api/users/99"))
//                .andExpect(status().isNotFound());
//    }
//
//    @Test
//    void create_valid_returns201() throws Exception {
//        given(userService.create(any(CreateUserRequest.class)))
//                .willReturn(new UserResponse(2, "boris", "boris@mail.ru",10, LocalDateTime.now()));
//
//        mockMvc.perform(post("/api/users")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {"name":"boris","email":"boris@mail.ru"}"""))
//                .andExpect(status().isCreated())
//                .andExpect(jsonPath("$.id").value(2))
//                .andExpect(jsonPath("$.age").value(10))
//                .andExpect(jsonPath("$._links.self.href").value("/api/users/2"))
//                .andExpect(jsonPath("$._links.collection.href").value("/api/users"));
//    }
//
//    @Test
//    void create_blankName_returns400() throws Exception {
//        mockMvc.perform(post("/api/users")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {"name":"","email":"x@mail.ru"}"""))
//                .andExpect(status().isBadRequest());
//    }
//}