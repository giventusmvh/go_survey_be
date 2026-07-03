package com.gvn.go_survey.master;

public record VehicleTypeResponse(Long id, String code, String name) {

    public static VehicleTypeResponse from(MasterVehicleType type) {
        return new VehicleTypeResponse(type.getId(), type.getCode(), type.getName());
    }
}
