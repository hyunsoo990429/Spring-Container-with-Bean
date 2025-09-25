package practice.practice_basic.web;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LogDemoServiceV3 {

    private final MyLoggerV2 myLogger;


    public void logic(String id) {
        myLogger.log("service id = " + id);
    }
}
