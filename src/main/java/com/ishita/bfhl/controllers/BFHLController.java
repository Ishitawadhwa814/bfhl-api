package com.ishita.bfhl.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ishita.bfhl.dto.RequestDTO;
import com.ishita.bfhl.dto.ResponseDTO;
import com.ishita.bfhl.service.BFHLService;

@RestController
public class BFHLController {

    @Autowired
    private BFHLService bfhlService;

    @PostMapping("/bfhl")
    public ResponseDTO process(@RequestBody RequestDTO request) {

        return bfhlService.processData(request);
    }
}