package com.example.boot4_restclient_issue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.ListableBeanFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.web.client.RestClient;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
class MainTests {

    @Autowired
    private ApplicationContext context;
    @Autowired
    ListableBeanFactory beanFactory;

    @Test
    void contextLoads() {
        var names = beanFactory.getBeanNamesForType(RestClient.Builder.class);
        System.out.println("=== RestClient.Builder beans ===");
        for (String name : names) {
            Object bean = beanFactory.getBean(name);
            System.out.println(name + " -> " + bean.getClass());
        }

        assertThat(context).isNotNull();
    }

}
