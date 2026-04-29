package com.finmkt.check.Repo

import com.finmkt.check.model.Task
import org.springframework.data.mongodb.repository.MongoRepository

interface TaskRepo extends MongoRepository<Task,String> {
}
