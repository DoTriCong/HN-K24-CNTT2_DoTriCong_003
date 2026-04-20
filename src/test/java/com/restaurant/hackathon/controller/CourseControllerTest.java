package com.restaurant.hackathon.controller;

import com.restaurant.hackathon.repository.CourseRepository;
import com.restaurant.hackathon.service.CourseService;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class CourseControllerTest {

    @Test
    void updateCourseShouldRedirectWithoutServerError() throws Exception {
        MockMvc mockMvc = MockMvcBuilders
                .standaloneSetup(new CourseController(new CourseService(new CourseRepository())))
                .setSingleView(new org.springframework.web.servlet.view.InternalResourceView())
                .build();

        mockMvc.perform(post("/courses/save")
                        .param("id", "1")
                        .param("courseName", "Lap Trinh Java Advanced")
                        .param("instructor", "Nguyen Van A")
                        .param("duration", "40")
                        .param("thumbnail", "java.png"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/courses"));
    }

    @Test
    void deleteCourseShouldRedirectWithoutServerError() throws Exception {
        MockMvc mockMvc = MockMvcBuilders
                .standaloneSetup(new CourseController(new CourseService(new CourseRepository())))
                .setSingleView(new org.springframework.web.servlet.view.InternalResourceView())
                .build();

        mockMvc.perform(post("/courses/delete/1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/courses"));
    }
}
