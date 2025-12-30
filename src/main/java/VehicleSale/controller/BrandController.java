package VehicleSale.controller;

import VehicleSale.controller.request.BrandRequest;
import VehicleSale.service.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BrandController {

    @Autowired
    private BrandService brandService;

   @PostMapping("brands/create")
    public void create(@RequestBody BrandRequest brandRequest){

       brandService.createBrand(brandRequest); // calling to service to print

   }
}
