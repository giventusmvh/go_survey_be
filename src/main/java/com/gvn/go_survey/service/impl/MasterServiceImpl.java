package com.gvn.go_survey.service.impl;

import com.gvn.go_survey.dto.response.QuestionAnswerView;
import com.gvn.go_survey.dto.response.VehicleBrandResponse;
import com.gvn.go_survey.dto.response.VehicleTypeResponse;
import com.gvn.go_survey.exception.NotFoundException;
import com.gvn.go_survey.mapper.VehicleBrandMapper;
import com.gvn.go_survey.mapper.VehicleTypeMapper;
import com.gvn.go_survey.repository.MasterAnswerRepository;
import com.gvn.go_survey.repository.MasterVehicleBrandRepository;
import com.gvn.go_survey.repository.MasterVehicleTypeRepository;
import com.gvn.go_survey.service.MasterService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MasterServiceImpl implements MasterService {

    private final MasterAnswerRepository masterAnswerRepository;
    private final MasterVehicleBrandRepository vehicleBrandRepository;
    private final MasterVehicleTypeRepository vehicleTypeRepository;
    private final VehicleBrandMapper vehicleBrandMapper;
    private final VehicleTypeMapper vehicleTypeMapper;

    @Override
    public List<QuestionAnswerView> getQuestionAnswers() {
        return masterAnswerRepository.findQuestionAnswerView();
    }

    @Override
    public List<VehicleBrandResponse> getVehicleBrands() {
        return vehicleBrandMapper.toDtoList(vehicleBrandRepository.findAll());
    }

    @Override
    public List<VehicleTypeResponse> getVehicleTypesByBrand(Long brandId) {
        if (!vehicleBrandRepository.existsById(brandId)) {
            throw new NotFoundException("Merk kendaraan tidak ditemukan.");
        }
        return vehicleTypeMapper.toDtoList(vehicleTypeRepository.findByBrand_Id(brandId));
    }
}
