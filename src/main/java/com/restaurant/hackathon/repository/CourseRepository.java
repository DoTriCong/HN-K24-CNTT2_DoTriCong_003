package com.restaurant.hackathon.repository;

import com.restaurant.hackathon.model.entity.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class CourseRepository {
    private static final Map<Long, Course> courseStore = new HashMap<>();
    private static final AtomicLong idCounter = new AtomicLong(1);

    static {
        courseStore.put(1L, new Course(1L, "Lap trinh java", "Nguyen Van A", 40, "java.png"));
        courseStore.put(2L, new Course(2L, "Python ", "Tran Van B", 60, "python.png"));
        courseStore.put(3L, new Course(3L, "Thiet ke web", "Le Van C", 50, "react.png"));
        idCounter.set(4);
    }

    public List<Course> findAll() {
        return new ArrayList<>(courseStore.values());
    }

    public Optional<Course> findById(Long id) {
        return Optional.ofNullable(courseStore.get(id));
    }

    public Course save(Course course) {
        if (course.getId() == null) {
            course.setId(idCounter.getAndIncrement());
        }
        courseStore.put(course.getId(), course);
        return course;
    }

    public boolean deleteById(Long id) {
        return courseStore.remove(id) != null;
    }

    public long count() {
        return courseStore.size();
    }

    public List<Course> searchByKeyword(String keyword) {
        String searchKeyword = keyword.toLowerCase().trim();
        return courseStore.values().stream()
                .filter(course -> course.getCourseName().toLowerCase().contains(searchKeyword)
                        || course.getInstructor().toLowerCase().contains(searchKeyword))
                .collect(Collectors.toList());
    }
}
