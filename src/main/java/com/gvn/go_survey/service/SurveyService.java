package com.gvn.go_survey.service;

import com.gvn.go_survey.dto.request.SurveyRequest;
import com.gvn.go_survey.dto.response.PageResponse;
import com.gvn.go_survey.dto.response.SurveyCreateResponse;
import com.gvn.go_survey.dto.response.SurveyDetailResponse;
import com.gvn.go_survey.dto.response.SurveyHistoryItem;
import java.time.LocalDate;
import org.springframework.web.multipart.MultipartFile;

public interface SurveyService {

    SurveyCreateResponse create(SurveyRequest request, MultipartFile fotoBuktiPekerjaan,
                                 MultipartFile fotoBuktiRumah, MultipartFile fotoUsaha, String username);

    PageResponse<SurveyHistoryItem> list(Long marketingId, LocalDate startDate, LocalDate endDate,
                                          int page, int size);

    SurveyDetailResponse getDetail(Long id);
}
