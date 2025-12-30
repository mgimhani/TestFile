package VehicleSale.service.impl;

import VehicleSale.Model.Brand;
import VehicleSale.controller.request.BrandRequest;
import VehicleSale.repository.BrandRepository;
import VehicleSale.service.BrandService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Data
@Service
public class BrandServiceImpl implements BrandService {

    @Autowired
    private BrandRepository brandRepository;

    @Override
    public void createBrand(BrandRequest brandRequest) {

        Brand brand = new Brand();
        brand.setName(brandRequest.getName());
        brandRepository.save(brand);



        // System.out.println("Brand saved");
        //   brandService.createBrand(brandRequest);


    }

}
