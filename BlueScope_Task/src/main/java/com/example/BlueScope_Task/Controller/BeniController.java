package com.example.BlueScope_Task.Controller;

import com.example.BlueScope_Task.Model.Bene;
import com.example.BlueScope_Task.Service.BeniService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BeniController {

    @Autowired
    BeniService beniService;

    @PostMapping("/add")
    public String add(@RequestBody Bene bene) throws Exception
        {
            return beniService.addBene(bene);
        }


}
