package practice.practice_basic.beanScope;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;


@Component
public class Singleton {

    @PostConstruct
    public void init(){
        System.out.println("SingletonBean.init");
    }

    @PreDestroy
    public void close(){
        System.out.println("SingletonBean.destroy");
    }
}
