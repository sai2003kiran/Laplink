package com.business.project.restcontroller;

import com.business.project.dto.ProductListDto;
import com.business.project.service.ProductListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/")

public class ProductListController {

    @Autowired
    private ProductListService productListService;

    @PostMapping("createProduct")
    public ResponseEntity<?> createProduct(@Valid ProductListDto dto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            Map<String, String> errors = new LinkedHashMap<>();
            for (FieldError fe : bindingResult.getFieldErrors()) {
                String field = fe.getField();
                String message;
                switch (field) {
                    case "productName":
                        message = "Please provide a valid product name";
                        break;
                    case "id":
                        message = "Invalid id value";
                        break;
                    default:
                        message = "Invalid value for field: " + field;
                }
                errors.put(field, message);
            }
            return ResponseEntity.badRequest().body(errors);
        }

        productListService.saveProduct(dto);
        return ResponseEntity.ok().build();
    }
}
