package com.zhang.myredis.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Component
@AllArgsConstructor
@NoArgsConstructor
@Data
//在企业中，为了对象进行序列化，必须实现Serializable接口
public class User implements Serializable {
    private String name;
    private Integer age;
}
