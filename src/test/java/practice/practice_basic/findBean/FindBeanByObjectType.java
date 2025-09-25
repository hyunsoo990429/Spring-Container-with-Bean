package practice.practice_basic.findBean;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.NoUniqueBeanDefinitionException;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import practice.practice_basic.withJava.discount.DiscountPolicy;
import practice.practice_basic.withJava.discount.FixDiscountPolicy;
import practice.practice_basic.withJava.discount.RateDiscountPolicy;
import practice.practice_basic.withJava.member.MemberRepository;
import practice.practice_basic.withSpring_Component.AutoAppConfig;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class FindBeanByObjectType {

    //Configuration 사용
    AnnotationConfigApplicationContext ac = new AnnotationConfigApplicationContext(TestConfig.class);

    @Test
    @DisplayName("상위 타입 조회 시 같은 타입 있으면 중복 오류")
    void findBeanByParentTypeDuplicate(){
        assertThrows(NoUniqueBeanDefinitionException.class, () ->
                ac.getBean(DiscountPolicy.class));

        System.out.println("NoUniqueBeanDefinitionException!");
    }

    @Test
    @DisplayName("상위 타입 조회 시 같은 타입 있으면 중복 오류는 이름으로 해결")
    void findBeanByName(){
        DiscountPolicy discountPolicy = ac.getBean("rateDiscountPolicy", DiscountPolicy.class);
        Assertions.assertThat(discountPolicy).isInstanceOf(DiscountPolicy.class);
    }

    @Test
    @DisplayName("특정 하위 타입으로 조회")
    void findBeanByImplType(){
        FixDiscountPolicy discountPolicy = ac.getBean(FixDiscountPolicy.class);
        Assertions.assertThat(discountPolicy).isInstanceOf(FixDiscountPolicy.class);
    }

    @Test
    @DisplayName("부모타입으로 모두 조회")
    void findAllBeanByParentType(){
        Map<String, DiscountPolicy> beansOfType = ac.getBeansOfType(DiscountPolicy.class);
        for (String key : beansOfType.keySet()) {
            System.out.println("key : " + key + "value : " + beansOfType.get(key));
        }
        System.out.println("beansOfType = " + beansOfType);
        Assertions.assertThat(beansOfType.size()).isEqualTo(2);
    }

    @Test
    @DisplayName("Object 타입으로 모두 조회")
    void findAllBeanByObjectType(){
        Map<String, Object> beansOfType = ac.getBeansOfType(Object.class);
        for (String key : beansOfType.keySet()) {
            System.out.println("key : " + key + "value : " + beansOfType.get(key));
        }
        System.out.println("beansOfType = " + beansOfType);
    }

    @Configuration
    static class TestConfig{
        @Bean
        public DiscountPolicy fixDiscountPolicy(){
            return new FixDiscountPolicy();
        }

        @Bean
        public DiscountPolicy rateDiscountPolicy(){
            return new RateDiscountPolicy();
        }
    }
}
