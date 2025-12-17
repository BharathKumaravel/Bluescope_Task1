package com.example.BlueScope_Task.Service;

import com.example.BlueScope_Task.Model.Beni;
import com.example.BlueScope_Task.Repository.Beni_Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Beni_Service {
    @Autowired
    Beni_Repository beniRepository;
    public String save(Beni beni) {
        return beniRepository.add(beni);
    }
}
