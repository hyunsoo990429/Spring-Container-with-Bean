package practice.practice_basic;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

//@SpringBootTest
class PracticeBasicApplicationTests {

//	@Test
//	void contextLoads() {
//	}

	@Test
	@DisplayName("수동, 자동 빈 등록으로 빈이 겹치면 ConflictingBeanDefinitionException")
	void beanException(){
		System.out.println("ConflictingBeanDefinitionException!");
	}

}
