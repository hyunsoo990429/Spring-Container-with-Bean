package practice.practice_basic.web;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

//@Controller
//@RequiredArgsConstructor
public class LogDemoControllerV2 {

//    private final LogDemoServiceV2 logDemoService;
//    private final ObjectProvider<MyLoggerV1> myLoggerObjectProvider;
//
//    @RequestMapping("log-demo")
//    @ResponseBody
//    public String logDemo(HttpServletRequest request) {
//        MyLoggerV1 myLogger = myLoggerObjectProvider.getObject();
//
//        String requestURL = request.getRequestURL().toString();
//        myLogger.setRequestURL(requestURL);
//        myLogger.log("controller test");
//        logDemoService.logic("testId");
//        return "OK";
//    }
}
