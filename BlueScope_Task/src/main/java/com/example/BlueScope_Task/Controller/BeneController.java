package com.example.BlueScope_Task.Controller;
import com.example.BlueScope_Task.Model.Bene;
import com.example.BlueScope_Task.Service.BeneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BeneController {

    @Autowired
    BeneService beneService;

    @PostMapping("/add")
    public String add(@RequestBody Bene bene) throws Exception
        {
            return beneService.addBene(bene);
        }

    @GetMapping("/get")
    public List<Object> get() throws Exception
    {
        return  beneService.getBene();

    }


}
