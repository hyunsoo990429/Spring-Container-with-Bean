package practice.practice_basic.singleton;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class SingletonPatternTest {

    @Test
    @DisplayName("싱글톤 패턴은 1개의 인스턴스만을 보장한다")
    void singleton(){
        SingleTon singleTon1 = SingleTon.getInstance();
        SingleTon singleTon2 = SingleTon.getInstance();

        singleTon1.call();
        Assertions.assertThat(singleTon1).isSameAs(singleTon2);
    }


    static class SingleTon{
        public static SingleTon instance = new SingleTon();

        public static SingleTon getInstance() {
            return instance;
        }

        private SingleTon(){

        }

        public void call(){
            System.out.println("싱글톤 객체 호출");
        }
    }
}
