package practice.practice_basic.withSpring_ComponentTest.filter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import practice.practice_basic.withSpring_Component.componentFilter.ExcludeComponent;
import practice.practice_basic.withSpring_Component.componentFilter.IncludeComponent;


import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class FilterTest {



    @Test
    @DisplayName("ComponentScan의 filter 테스트")
    void fillterScan(){
        ApplicationContext ac = new
                AnnotationConfigApplicationContext(ComponentFilterAppConfig.class);
        BeanA beanA = ac.getBean("filterTest.BeanA", BeanA.class);
        assertThat(beanA).isNotNull();
        Assertions.assertThrows(
                NoSuchBeanDefinitionException.class,
                () -> ac.getBean("filterTest.BeanB", BeanB.class));
    }

    @ComponentScan(
            includeFilters = @ComponentScan.Filter(type = FilterType.ANNOTATION, classes =
                    IncludeComponent.class),
            excludeFilters = @ComponentScan.Filter(type = FilterType.ANNOTATION, classes =
                    ExcludeComponent.class)
    )
    static class ComponentFilterAppConfig {

    }

    @IncludeComponent
    static class BeanA{

    }

    @ExcludeComponent
    static class BeanB{

    }
}
