package com.gvn.go_survey.mapper;

import com.gvn.go_survey.dto.response.VehicleBrandResponse;
import com.gvn.go_survey.entity.MasterVehicleBrand;
import org.springframework.stereotype.Component;

@Component
public class VehicleBrandMapper implements EntityMapper<MasterVehicleBrand, VehicleBrandResponse> {

    @Override
    public VehicleBrandResponse toDto(MasterVehicleBrand entity) {
        return new VehicleBrandResponse(entity.getId(), entity.getCode(), entity.getName());
    }
}
