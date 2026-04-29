package cin.demo.controller;


import cin.demo.repo.UserRepo;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/api/users")
public class UserController {


    @Autowired
    UserRepo userRepo;

    @GetMapping
    public Page getUsers(@RequestParam(defaultValue = "0")int page,
                         @RequestParam(defaultValue = "10")int size
                         )
    {
        Pageable pageable = PageRequest.of(page,size);
        return userRepo.findAll(pageable);
    }
}
