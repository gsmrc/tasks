package com.example.demo

import groovy.transform.Canonical
import groovy.transform.builder.Builder
import org.springframework.stereotype.Service


@Canonical
@Builder
class User implements Serializable{
    String username;
    String email;
    String password;
}
