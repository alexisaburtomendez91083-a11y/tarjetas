package com.crud.card.controller;

import com.crud.card.model.Card;
import com.crud.card.model.ServiceResponse;
import com.crud.card.service.ICardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("api/v1/card")
@CrossOrigin("*")
public class CardController {

    @Autowired
    private ICardService iCardService;

    @GetMapping("/list")
    public ResponseEntity<List<Card>> list() {
        List<Card> result = iCardService.findAll();
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<ServiceResponse> save(@RequestBody Card card) {
        ServiceResponse serviceResponse = new ServiceResponse();
        int result = iCardService.save(card);
        serviceResponse.setMessage(result == 1 ? "Item saved with success" : "Failed to save item");
        return new ResponseEntity<>(serviceResponse, HttpStatus.OK);
    }

    @PostMapping("/update")
    public ResponseEntity<ServiceResponse> update(@RequestBody Card card) {
        ServiceResponse serviceResponse = new ServiceResponse();
        int result = iCardService.update(card);
        serviceResponse.setMessage(result == 1 ? "Item update with success" : "Failed to update item");
        return new ResponseEntity<>(serviceResponse, HttpStatus.OK);
    }

    @GetMapping("/delete/{id}")
    public ResponseEntity<ServiceResponse> delete(@PathVariable int id) {
        ServiceResponse serviceResponse = new ServiceResponse();
        int result = iCardService.delete(id);
        serviceResponse.setMessage(result == 1 ? "Item removed with success" : "Failed to remove item");
        return new ResponseEntity<>(serviceResponse, HttpStatus.OK);
    }
}
