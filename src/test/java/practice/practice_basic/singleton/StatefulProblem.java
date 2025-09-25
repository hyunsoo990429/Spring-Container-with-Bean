package practice.practice_basic.singleton;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

public class StatefulProblem {

    ApplicationContext ac = new AnnotationConfigApplicationContext(TestConfig.class);

    @Test
    @DisplayName("싱글톤 공유 자원 문제 테스트")
    void criticalSector(){
        StatefulService statefulService1 = ac.getBean("statefulService", StatefulService.class);
        statefulService1.order("user1", 10000);

        StatefulService statefulService2 = ac.getBean("statefulService", StatefulService.class);
        statefulService2.order("user2", 20000);

        Assertions.assertThat(statefulService1.getPrice()).isNotEqualTo(10000);

    }

    @Configuration
    static class TestConfig{
        @Bean
        public StatefulService statefulService(){
            return new StatefulService();
        }
    }

    static class StatefulService{
        private int price;

        public void order(String user, int price){
            System.out.println("user : " + user + "price : " + price);
            this.price = price;
        }

        public int getPrice() {
            return price;
        }
    }
}
