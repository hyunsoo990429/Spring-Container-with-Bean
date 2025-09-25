package practice.practice_basic.withSpring_ConfigurationTest;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import practice.practice_basic.withSpring_Configuration.ManualAppConfig;

public class ManualAppConfigTest {

    ApplicationContext ac = new AnnotationConfigApplicationContext(ManualAppConfig.class);

    @Test
    @DisplayName("빈 등록 확인 테스트")
    void findAllBean(){
        String[] beanDefinitionNames = ac.getBeanDefinitionNames();
        for (String beanDefinitionName : beanDefinitionNames) {
            Object bean = ac.getBean(beanDefinitionName);
            System.out.println("name=" + beanDefinitionName + " object=" +
                    bean);
        }
    }


}
