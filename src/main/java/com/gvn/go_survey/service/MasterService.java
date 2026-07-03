package com.gvn.go_survey.service;

import com.gvn.go_survey.dto.response.QuestionAnswerView;
import com.gvn.go_survey.dto.response.VehicleBrandResponse;
import com.gvn.go_survey.dto.response.VehicleTypeResponse;
import java.util.List;

public interface MasterService {

    List<QuestionAnswerView> getQuestionAnswers();

    List<VehicleBrandResponse> getVehicleBrands();

    List<VehicleTypeResponse> getVehicleTypesByBrand(Long brandId);
}
