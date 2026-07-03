package com.gvn.go_survey.master;

import com.gvn.go_survey.common.ApiResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/master")
@RequiredArgsConstructor
public class MasterController {

    private final MasterService masterService;

    @GetMapping("/questions")
    public ApiResponse<List<QuestionAnswerView>> getQuestions() {
        return ApiResponse.success(masterService.getQuestionAnswers());
    }

    @GetMapping("/vehicle-brands")
    public ApiResponse<List<VehicleBrandResponse>> getVehicleBrands() {
        return ApiResponse.success(masterService.getVehicleBrands());
    }

    @GetMapping("/vehicle-brands/{id}/types")
    public ApiResponse<List<VehicleTypeResponse>> getVehicleTypes(@PathVariable Long id) {
        return ApiResponse.success(masterService.getVehicleTypesByBrand(id));
    }
}
