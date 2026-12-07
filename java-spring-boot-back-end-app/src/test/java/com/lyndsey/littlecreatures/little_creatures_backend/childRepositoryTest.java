package com.lyndsey.littlecreatures.little_creatures_backend;

import com.lyndsey.littlecreatures.little_creatures_backend.model.Child;
import com.lyndsey.littlecreatures.little_creatures_backend.repository.ChildRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
class ChildRepositoryTest {

    @Autowired
    private ChildRepository childRepository;

    @Test
    void savedChildCanBeRetrievedWithCorrectFields() {
        Child child = new Child();
        child.setName("Test Kid");
        child.setAge(6);
        child.setStarCount(0);

        Child savedChild = childRepository.save(child);
        Child foundChild = childRepository.findById(savedChild.getChildId()).orElse(null);

        assertEquals("Test Kid", foundChild.getName());
        assertEquals(6, foundChild.getAge());
    }
}
