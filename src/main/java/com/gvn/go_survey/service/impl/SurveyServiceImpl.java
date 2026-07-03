package com.gvn.go_survey.service.impl;

import com.gvn.go_survey.dto.request.SurveyRequest;
import com.gvn.go_survey.dto.response.PageResponse;
import com.gvn.go_survey.dto.response.SurveyCreateResponse;
import com.gvn.go_survey.dto.response.SurveyDetailResponse;
import com.gvn.go_survey.dto.response.SurveyHistoryItem;
import com.gvn.go_survey.entity.DataKendaraan;
import com.gvn.go_survey.entity.DataRumah;
import com.gvn.go_survey.entity.DataUsaha;
import com.gvn.go_survey.entity.Konsumen;
import com.gvn.go_survey.entity.MasterAnswer;
import com.gvn.go_survey.entity.MasterQuestion;
import com.gvn.go_survey.entity.MasterVehicleBrand;
import com.gvn.go_survey.entity.MasterVehicleType;
import com.gvn.go_survey.entity.Survey;
import com.gvn.go_survey.entity.User;
import com.gvn.go_survey.exception.BadRequestException;
import com.gvn.go_survey.exception.NotFoundException;
import com.gvn.go_survey.exception.UnauthorizedException;
import com.gvn.go_survey.entity.FileCategory;
import com.gvn.go_survey.mapper.SurveyMapper;
import com.gvn.go_survey.repository.DataKendaraanRepository;
import com.gvn.go_survey.repository.DataRumahRepository;
import com.gvn.go_survey.repository.DataUsahaRepository;
import com.gvn.go_survey.repository.KonsumenRepository;
import com.gvn.go_survey.repository.MasterAnswerRepository;
import com.gvn.go_survey.repository.MasterQuestionRepository;
import com.gvn.go_survey.repository.MasterVehicleBrandRepository;
import com.gvn.go_survey.repository.MasterVehicleTypeRepository;
import com.gvn.go_survey.repository.SurveyRepository;
import com.gvn.go_survey.repository.SurveySpecifications;
import com.gvn.go_survey.repository.UserRepository;
import com.gvn.go_survey.service.FileStorageService;
import com.gvn.go_survey.service.SurveyService;
import java.time.LocalDate;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class SurveyServiceImpl implements SurveyService {

    private final SurveyRepository surveyRepository;
    private final KonsumenRepository konsumenRepository;
    private final DataRumahRepository dataRumahRepository;
    private final DataKendaraanRepository dataKendaraanRepository;
    private final DataUsahaRepository dataUsahaRepository;
    private final UserRepository userRepository;
    private final MasterQuestionRepository masterQuestionRepository;
    private final MasterAnswerRepository masterAnswerRepository;
    private final MasterVehicleBrandRepository vehicleBrandRepository;
    private final MasterVehicleTypeRepository vehicleTypeRepository;
    private final FileStorageService fileStorageService;
    private final SurveyMapper surveyMapper;

    @Override
    @Transactional
    public SurveyCreateResponse create(SurveyRequest request, MultipartFile fotoBuktiPekerjaan,
                                        MultipartFile fotoBuktiRumah, MultipartFile fotoUsaha, String username) {
        boolean hasUsaha = request.konsumen().hasUsaha();
        if (hasUsaha && request.usaha() == null) {
            throw new BadRequestException("Format data tidak valid.",
                    Map.of("usaha", "Wajib diisi jika konsumen memiliki bisnis"));
        }

        User marketing = userRepository.findByUsername(username)
                .orElseThrow(() -> new UnauthorizedException("Anda tidak memiliki izin akses."));

        MasterAnswer pekerjaanAnswer = resolveAnswer("pekerjaan", request.konsumen().pekerjaanAnswerCode());
        MasterAnswer lamaKerjaAnswer = resolveAnswer("lama_kerja", request.konsumen().lamaKerjaAnswerCode());
        MasterAnswer buktiPekerjaanAnswer = resolveAnswer("bukti_pekerjaan", request.konsumen().buktiPekerjaanAnswerCode());
        MasterAnswer buktiRumahAnswer = resolveAnswer("bukti_rumah", request.rumah().buktiRumahAnswerCode());
        MasterAnswer kepemilikanRumahAnswer = resolveAnswer("kepemilikan_rumah", request.rumah().kepemilikanRumahAnswerCode());
        MasterAnswer tujuanKreditAnswer = resolveAnswer("tujuan_kredit", request.kendaraan().tujuanKreditAnswerCode());

        MasterVehicleBrand brand = vehicleBrandRepository.findById(request.kendaraan().brandId())
                .orElseThrow(() -> new BadRequestException("Format data tidak valid.",
                        Map.of("kendaraan.brandId", "Merk kendaraan tidak ditemukan")));
        MasterVehicleType type = vehicleTypeRepository.findById(request.kendaraan().typeId())
                .orElseThrow(() -> new BadRequestException("Format data tidak valid.",
                        Map.of("kendaraan.typeId", "Tipe kendaraan tidak ditemukan")));
        if (!type.getBrand().getId().equals(brand.getId())) {
            throw new BadRequestException("Format data tidak valid.",
                    Map.of("kendaraan.typeId", "Tipe kendaraan tidak sesuai dengan merk yang dipilih"));
        }

        MasterAnswer kepemilikanTempatUsahaAnswer = null;
        MasterAnswer lamaUsahaAnswer = null;
        if (hasUsaha) {
            kepemilikanTempatUsahaAnswer = resolveAnswer("kepemilikan_tempat_usaha", request.usaha().kepemilikanTempatUsahaAnswerCode());
            lamaUsahaAnswer = resolveAnswer("lama_usaha", request.usaha().lamaUsahaAnswerCode());
        }

        if (fotoBuktiPekerjaan == null || fotoBuktiPekerjaan.isEmpty()) {
            throw new BadRequestException("Format data tidak valid.", Map.of("fotoBuktiPekerjaan", "Wajib diunggah"));
        }
        if (fotoBuktiRumah == null || fotoBuktiRumah.isEmpty()) {
            throw new BadRequestException("Format data tidak valid.", Map.of("fotoBuktiRumah", "Wajib diunggah"));
        }
        if (hasUsaha && (fotoUsaha == null || fotoUsaha.isEmpty())) {
            throw new BadRequestException("Format data tidak valid.", Map.of("fotoUsaha", "Wajib diunggah"));
        }

        Survey survey = surveyRepository.save(Survey.builder().marketing(marketing).status(true).build());

        String pekerjaanFotoPath = fileStorageService.store(fotoBuktiPekerjaan, FileCategory.PEKERJAAN);
        String rumahFotoPath = fileStorageService.store(fotoBuktiRumah, FileCategory.RUMAH);

        konsumenRepository.save(Konsumen.builder()
                .survey(survey)
                .nama(request.konsumen().nama())
                .umur(request.konsumen().umur())
                .pekerjaanAnswer(pekerjaanAnswer)
                .jabatan(request.konsumen().jabatan())
                .penghasilan(request.konsumen().penghasilan())
                .lamaKerjaAnswer(lamaKerjaAnswer)
                .buktiPekerjaanAnswer(buktiPekerjaanAnswer)
                .buktiPekerjaanFotoPath(pekerjaanFotoPath)
                .alamat(request.konsumen().alamat())
                .kondisiRumah(request.konsumen().kondisiRumah())
                .hasUsaha(hasUsaha)
                .build());

        dataRumahRepository.save(DataRumah.builder()
                .survey(survey)
                .buktiRumahAnswer(buktiRumahAnswer)
                .buktiRumahFotoPath(rumahFotoPath)
                .kepemilikanRumahAnswer(kepemilikanRumahAnswer)
                .lamaTinggalTahun(request.rumah().lamaTinggalTahun())
                .build());

        dataKendaraanRepository.save(DataKendaraan.builder()
                .survey(survey)
                .brand(brand)
                .type(type)
                .tahun(request.kendaraan().tahun())
                .warna(request.kendaraan().warna())
                .tujuanKreditAnswer(tujuanKreditAnswer)
                .build());

        if (hasUsaha) {
            String usahaFotoPath = fileStorageService.store(fotoUsaha, FileCategory.USAHA);
            dataUsahaRepository.save(DataUsaha.builder()
                    .survey(survey)
                    .namaUsaha(request.usaha().namaUsaha())
                    .kepemilikanTempatUsahaAnswer(kepemilikanTempatUsahaAnswer)
                    .lamaUsahaAnswer(lamaUsahaAnswer)
                    .omzet(request.usaha().omzet())
                    .fotoUsahaPath(usahaFotoPath)
                    .build());
        }

        return new SurveyCreateResponse(survey.getId());
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<SurveyHistoryItem> list(Long marketingId, LocalDate startDate, LocalDate endDate,
                                                 int page, int size) {
        Specification<Survey> spec = SurveySpecifications.hasMarketingId(marketingId)
                .and(SurveySpecifications.createdFrom(startDate))
                .and(SurveySpecifications.createdUntil(endDate));

        Page<Survey> surveys = surveyRepository.findAll(
                spec, PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt")));

        Page<SurveyHistoryItem> mapped = surveys.map(survey -> surveyMapper.toHistoryItem(
                survey, konsumenRepository.findBySurvey_Id(survey.getId()).map(Konsumen::getNama).orElse("")));

        return PageResponse.from(mapped);
    }

    @Override
    @Transactional(readOnly = true)
    public SurveyDetailResponse getDetail(Long id) {
        Survey survey = surveyRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Survey tidak ditemukan."));
        Konsumen konsumen = konsumenRepository.findBySurvey_Id(id)
                .orElseThrow(() -> new NotFoundException("Survey tidak ditemukan."));
        DataRumah rumah = dataRumahRepository.findBySurvey_Id(id)
                .orElseThrow(() -> new NotFoundException("Survey tidak ditemukan."));
        DataKendaraan kendaraan = dataKendaraanRepository.findBySurvey_Id(id)
                .orElseThrow(() -> new NotFoundException("Survey tidak ditemukan."));
        DataUsaha usaha = dataUsahaRepository.findBySurvey_Id(id).orElse(null);

        Map<String, MasterQuestion> questionsByFieldKey = masterQuestionRepository.findAll().stream()
                .collect(Collectors.toMap(MasterQuestion::getFieldKey, q -> q));

        return surveyMapper.toDetailResponse(survey, konsumen, rumah, kendaraan, usaha, questionsByFieldKey);
    }

    private MasterAnswer resolveAnswer(String fieldKey, String code) {
        MasterQuestion question = masterQuestionRepository.findByFieldKeyAndActiveTrue(fieldKey)
                .orElseThrow(() -> new IllegalStateException("Master question tidak ditemukan untuk field: " + fieldKey));
        return masterAnswerRepository.findByGroup_GroupCodeAndCodeAndActiveTrue(question.getGroup().getGroupCode(), code)
                .orElseThrow(() -> new BadRequestException("Format data tidak valid.",
                        Map.of(fieldKey, "Kode jawaban tidak valid: " + code)));
    }
}
