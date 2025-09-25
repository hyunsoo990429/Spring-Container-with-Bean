package practice.practice_basic.beanLifeCycle;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

public class LifeCycleTest {

    @Test
    @DisplayName("Interface 활용")
    public void lifeCycleTest1() {
        ConfigurableApplicationContext ac = new
                AnnotationConfigApplicationContext(LifeCycleConfig1.class);
        UsingInterface client = ac.getBean(UsingInterface.class);
        ac.close(); //스프링 컨테이너를 종료, ConfigurableApplicationContext 필요
    }
    @Configuration
    static class LifeCycleConfig1 {
        @Bean
        public UsingInterface networkClient() {
            UsingInterface networkClient = new UsingInterface();
            networkClient.setUrl("http://hello-spring.dev");
            return networkClient;
        }
    }

    @Test
    @DisplayName("@Bean() 메서드 활용")
    public void lifeCycleTest2() {
        ConfigurableApplicationContext ac = new
                AnnotationConfigApplicationContext(LifeCycleConfig2.class);
        UsingMethod client = ac.getBean(UsingMethod.class);
        ac.close(); //스프링 컨테이너를 종료, ConfigurableApplicationContext 필요
    }
    @Configuration
    static class LifeCycleConfig2 {
        @Bean(initMethod = "init", destroyMethod = "close")
        public UsingMethod networkClient() {
            UsingMethod networkClient = new UsingMethod();
            networkClient.setUrl("http://hello-spring.dev");
            return networkClient;
        }
    }

    @Test
    @DisplayName("Annotation 활용")
    public void lifeCycleTest3() {
        ConfigurableApplicationContext ac = new
                AnnotationConfigApplicationContext(LifeCycleConfig3.class);
        UsingAnnotation client = ac.getBean(UsingAnnotation.class);
        ac.close(); //스프링 컨테이너를 종료, ConfigurableApplicationContext 필요
    }
    @Configuration
    static class LifeCycleConfig3 {
        @Bean
        public UsingAnnotation networkClient() {
            UsingAnnotation networkClient = new UsingAnnotation();
            networkClient.setUrl("http://hello-spring.dev");
            return networkClient;
        }
    }
}

