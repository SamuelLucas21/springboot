package com.j_test_springboot.springboot;

import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Component;
import com.j_test_springboot.springboot.model.UserEntity;
import lombok.Getter;

@Component
public class List_Users {
    
    @Getter
    private Map<Integer,UserEntity> list_user = new HashMap<>();
    public static int values=-1;

}
