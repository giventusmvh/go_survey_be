package com.gvn.go_survey.master;

import com.gvn.go_survey.common.exception.NotFoundException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MasterService {

    private final MasterAnswerRepository masterAnswerRepository;
    private final MasterVehicleBrandRepository vehicleBrandRepository;
    private final MasterVehicleTypeRepository vehicleTypeRepository;

    public List<QuestionAnswerView> getQuestionAnswers() {
        return masterAnswerRepository.findQuestionAnswerView();
    }

    public List<VehicleBrandResponse> getVehicleBrands() {
        return vehicleBrandRepository.findAll().stream()
                .map(VehicleBrandResponse::from)
                .toList();
    }

    public List<VehicleTypeResponse> getVehicleTypesByBrand(Long brandId) {
        if (!vehicleBrandRepository.existsById(brandId)) {
            throw new NotFoundException("Merk kendaraan tidak ditemukan.");
        }
        return vehicleTypeRepository.findByBrand_Id(brandId).stream()
                .map(VehicleTypeResponse::from)
                .toList();
    }
}
