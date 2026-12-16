package com.main;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public abstract class BaseTest {

    // Abstract method: har child test class ko apna POJO data setup karna compulsory hai
    public abstract void setupData();

    // Concrete method: common setup sabhi test classes ke liye
    @BeforeClass
    public void init() {
        System.out.println("=== Starting Test Suite: " + this.getClass().getSimpleName() + " ===");
        setupData();
    }

    // Concrete helper method: logging ke liye
    protected void logStep(String message) {
        System.out.println(message);
    }

    // Concrete method: common teardown
    @AfterClass
    public void tearDown() {
        System.out.println("=== Finished Test Suite: " + this.getClass().getSimpleName() + " ===\n");
    }
}