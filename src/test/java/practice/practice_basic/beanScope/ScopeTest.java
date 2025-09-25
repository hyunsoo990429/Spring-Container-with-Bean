package practice.practice_basic.beanScope;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;

public class ScopeTest {

    ConfigurableApplicationContext ac = new AnnotationConfigApplicationContext(ScopeTestConfig.class);

    @Test
    @DisplayName("싱글톤 스코프 테스트")
    void singletonScope(){

        Singleton singleton = ac.getBean(Singleton.class);
        ac.close();
    }

    @Test
    @DisplayName("프로토 타입 스코프 테스트")
    void protoTypeScope(){
        //싱글톤의 초기화/소멸 콜백까지 실행되는 이유는 싱글톤 빈은 컨테이너 생성 시 항상 자동 생성
        //해당 테스트 패키지에는 싱글톤, 프로토 타입, 웹 스코프 로직에 대한 빈들이 모두 존재하기 때문
        ProtoType protoType1 = ac.getBean(ProtoType.class);
        ProtoType protoType2 = ac.getBean(ProtoType.class);

        System.out.println("protoType1 = " + protoType1);
        System.out.println("protoType2 = " + protoType2);

        Assertions.assertThat(protoType1).isNotSameAs(protoType2);

        ac.close();
    }

    @ComponentScan
    static class ScopeTestConfig{

    }
}
