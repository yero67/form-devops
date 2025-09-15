package com.crud.controller;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.spring.CucumberContextConfiguration;
import org.junit.runner.RunWith;

@CucumberContextConfiguration
//@SpringBootTest(classes = TestConfig.class)
@RunWith(Cucumber.class)
@CucumberOptions(features = "classpath:features", glue = "com.crud.controller")
public class DepartementRunner {

}
