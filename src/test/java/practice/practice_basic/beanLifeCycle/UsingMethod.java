package practice.practice_basic.beanLifeCycle;

public class UsingMethod {

    private String url;

    public UsingMethod() {
        System.out.println("생성자 호출, url = " + url);
    }
    public void setUrl(String url) {
        this.url = url;
    }
    //서비스 시작시 호출
    public void connect() {
        System.out.println("connect: " + url);
    }
    public void call(String message) {
        System.out.println("call: " + url + " message = " + message);
    }
    //서비스 종료시 호출
    public void disConnect() {
        System.out.println("close + " + url);
    }

    public void init(){
        connect();
        call("초기화 연결 메세지");
    }

    public void close(){
        disConnect();
    }
}
