package com.gvn.go_survey.controller;

import com.gvn.go_survey.dto.request.SurveyRequest;
import com.gvn.go_survey.dto.response.ApiResponse;
import com.gvn.go_survey.dto.response.PageResponse;
import com.gvn.go_survey.dto.response.SurveyCreateResponse;
import com.gvn.go_survey.dto.response.SurveyDetailResponse;
import com.gvn.go_survey.dto.response.SurveyHistoryItem;
import com.gvn.go_survey.service.SurveyService;
import jakarta.validation.Valid;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/survey")
@RequiredArgsConstructor
public class SurveyController {

    private final SurveyService surveyService;

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<ApiResponse<SurveyCreateResponse>> create(
            @Valid @RequestPart("data") SurveyRequest data,
            @RequestPart(value = "fotoBuktiPekerjaan", required = false) MultipartFile fotoBuktiPekerjaan,
            @RequestPart(value = "fotoBuktiRumah", required = false) MultipartFile fotoBuktiRumah,
            @RequestPart(value = "fotoUsaha", required = false) MultipartFile fotoUsaha,
            @AuthenticationPrincipal UserDetails principal) {
        SurveyCreateResponse response = surveyService.create(
                data, fotoBuktiPekerjaan, fotoBuktiRumah, fotoUsaha, principal.getUsername());
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response));
    }

    @GetMapping
    public ApiResponse<PageResponse<SurveyHistoryItem>> list(
            @RequestParam(required = false) Long marketingId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.success(surveyService.list(marketingId, startDate, endDate, page, size));
    }

    @GetMapping("/{id}")
    public ApiResponse<SurveyDetailResponse> detail(@PathVariable Long id) {
        return ApiResponse.success(surveyService.getDetail(id));
    }
}
