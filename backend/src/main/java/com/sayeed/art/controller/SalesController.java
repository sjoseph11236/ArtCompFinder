package com.sayeed.art.controller;

import com.sayeed.art.repo.ArtworkSaleRepository;
import org.springframework.web.bind.annotation.*;


import java.util.Map;

@RestController
@RequestMapping("api/sales")
public class SalesController {
    private final ArtworkSaleRepository repo; 
    public SalesController (ArtworkSaleRepository repo){ this.repo = repo;}

    @GetMapping("/count")
    public Map<String, Long> count() { return Map.of("count", repo.count());}
}