package br.com.project.menusync.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/hello")
public class HelloWorldController {

//    @GetMapping
//    public ResponseEntity<String> helloWorld() {
//        return new ResponseEntity<>("Hello World!", HttpStatus.OK);
//    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<String> helloWorld1(@PathVariable("id") String id) {
        String text = String.format("Hello World %s", id);
        return new ResponseEntity<>(text, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<String> helloWorld2(@RequestParam(value = "name", required = false) String name) {
        String text = String.format("Hello World %s", name); // no input {"name": "val"}
        return new ResponseEntity<>(text, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> helloWorld3() {
        return new ResponseEntity<>("Hello World!", HttpStatus.CREATED);
    }
}
