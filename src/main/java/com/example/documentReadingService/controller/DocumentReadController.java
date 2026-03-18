package com.example.documentReadingService.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.documentReadingService.service.DocumentRead;

import java.io.IOException;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class DocumentReadController {
    private DocumentRead documentReadService;
    DocumentReadController(DocumentRead documentReadService){
        this.documentReadService = documentReadService;
    }
    @GetMapping("/readBucketName")
    public List<String> getBucketName() {
        return  this.documentReadService.listBuckets();
    }
    @GetMapping("/readFileData")
    public List<String> getFileData()  {
        return this.documentReadService.getData();
        // Read file Meta data and goes to particular file location and  publish data to kafka in base64 encoder
        // if kafka publish success return success. 
        // and fail return proper fail reason 
        // and return and how many file preasent at particular 
        // and how many file data publish to kafka
    }
    
}
