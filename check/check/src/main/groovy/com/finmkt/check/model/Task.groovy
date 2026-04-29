package com.finmkt.check.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document


@Document
class Task {

    @Id
    String id;
    String taskname;
    String email;
}
