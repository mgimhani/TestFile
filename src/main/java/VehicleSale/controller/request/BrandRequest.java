package VehicleSale.controller.request;

import lombok.Data;

@Data
public class BrandRequest {


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private String name;




}
