package com.gvn.go_survey.master;

public record VehicleBrandResponse(Long id, String code, String name) {

    public static VehicleBrandResponse from(MasterVehicleBrand brand) {
        return new VehicleBrandResponse(brand.getId(), brand.getCode(), brand.getName());
    }
}
