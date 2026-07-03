package com.gvn.go_survey.mapper;

import com.gvn.go_survey.dto.response.VehicleTypeResponse;
import com.gvn.go_survey.entity.MasterVehicleType;
import org.springframework.stereotype.Component;

@Component
public class VehicleTypeMapper implements EntityMapper<MasterVehicleType, VehicleTypeResponse> {

    @Override
    public VehicleTypeResponse toDto(MasterVehicleType entity) {
        return new VehicleTypeResponse(entity.getId(), entity.getCode(), entity.getName());
    }
}
