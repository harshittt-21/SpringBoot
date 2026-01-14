package com.dev.Basics.app;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    private Map<Integer, User> userdb= new HashMap<>();
    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody User user){
        userdb.putIfAbsent(user.getId(),user);
        return ResponseEntity.status(HttpStatus.CREATED).body("user creaTED");
    }

    @PutMapping
    public ResponseEntity<User> updateUser(@RequestBody User user){
        if (!userdb.containsKey(user.getId()))
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        userdb.put(user.getId(),user);
        return  ResponseEntity.ok(user);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable int id){
        if(!userdb.containsKey(id))
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        userdb.remove(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List getUsers(){
        return new ArrayList<>(userdb.values());
    }

    @GetMapping("/{userid}")
    public ResponseEntity<User> getUser(@PathVariable(value = "userid",required = false) int id){
        if(!userdb.containsKey(id))
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(userdb.get(id));
    }


    @GetMapping("/{userid/orders/{orderID}")
    public ResponseEntity<User> getUser(
            @PathVariable("userid") int id,@PathVariable int orderID){
        System.out.println("order id: "+orderID);
        if(!userdb.containsKey(id))
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(userdb.get(id));
    }
}
