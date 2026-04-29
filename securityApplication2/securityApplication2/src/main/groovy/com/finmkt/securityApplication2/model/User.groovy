package com.finmkt.securityApplication2.model

import org.springframework.data.annotation.Id

class User {

    @Id
    String id;
    String username;
    String password;
}
