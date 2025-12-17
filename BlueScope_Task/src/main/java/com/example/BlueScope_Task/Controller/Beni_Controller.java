package com.example.BlueScope_Task.Controller;

import com.example.BlueScope_Task.Model.Beni;
import com.example.BlueScope_Task.Service.Beni_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Beni_Controller {
    @Autowired
     Beni_Service beniService;

    @PostMapping("/add")
    public String add(@RequestBody Beni beni)
        {
            return beniService.save(beni);
        }


}
