package practice.practice_basic.findBean;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.NoUniqueBeanDefinitionException;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import practice.practice_basic.withJava.member.MemberRepository;
import practice.practice_basic.withJava.member.MemberRepositoryV1;

import java.util.Map;

import static org.assertj.core.api.Assertions.*;

public class FindSameTypeBean {

    //Configuration 사용
    AnnotationConfigApplicationContext ac = new AnnotationConfigApplicationContext(SameBeanConfig.class);

    @Test
    @DisplayName("타입 조회 시 같은 타입 있으면 중복 오류")
    void findBeanByTypeDuplicate(){
        Assertions.assertThrows(NoUniqueBeanDefinitionException.class,
                () -> ac.getBean(MemberRepository.class));

        System.out.println("NoUniqueBeanDefinitionException!");

    }

    @Test
    @DisplayName("타입 조회 시 같은 타입 있으면 중복 오류는 이름 조회로 해결")
    void findBeanByName(){
        MemberRepository memberRepository = ac.getBean("memberRepository1", MemberRepository.class);
        assertThat(memberRepository).isInstanceOf(MemberRepository.class);
    }

    @Test
    @DisplayName("동일 타입 모두 조회")
    void findAllBeanByType(){
        Map<String, MemberRepository> beansOfType = ac.getBeansOfType(MemberRepository.class);
        for (String key : beansOfType.keySet()) {
            System.out.println("key : " + key + "value : " + beansOfType.get(key));
        }
        assertThat(beansOfType.size()).isEqualTo(2);
    }

    @Configuration
    static class SameBeanConfig{
        @Bean
        public MemberRepository memberRepository1() {
            return new MemberRepositoryV1();
        }
        @Bean
        public MemberRepository memberRepository2() {
            return new MemberRepositoryV1();
        }
    }
}
