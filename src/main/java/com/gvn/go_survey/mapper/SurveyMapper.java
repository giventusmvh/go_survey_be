package com.gvn.go_survey.mapper;

import com.gvn.go_survey.dto.response.CodedAnswer;
import com.gvn.go_survey.dto.response.CodedAnswerWithFoto;
import com.gvn.go_survey.dto.response.SurveyDetailResponse;
import com.gvn.go_survey.dto.response.SurveyDetailResponse.KendaraanDetail;
import com.gvn.go_survey.dto.response.SurveyDetailResponse.KonsumenDetail;
import com.gvn.go_survey.dto.response.SurveyDetailResponse.RumahDetail;
import com.gvn.go_survey.dto.response.SurveyDetailResponse.SurveyInfo;
import com.gvn.go_survey.dto.response.SurveyDetailResponse.UsahaDetail;
import com.gvn.go_survey.dto.response.SurveyHistoryItem;
import com.gvn.go_survey.entity.DataKendaraan;
import com.gvn.go_survey.entity.DataRumah;
import com.gvn.go_survey.entity.DataUsaha;
import com.gvn.go_survey.entity.Konsumen;
import com.gvn.go_survey.entity.MasterAnswer;
import com.gvn.go_survey.entity.MasterQuestion;
import com.gvn.go_survey.entity.Survey;
import java.util.Map;
import org.springframework.stereotype.Component;

/**
 * Menyusun response survey (history & detail) dari kombinasi beberapa entity + master
 * question/answer. Dipisah dari SurveyService supaya service fokus pada orkestrasi
 * business logic, bukan detail penyusunan response (Single Responsibility Principle).
 */
@Component
public class SurveyMapper {

    public SurveyHistoryItem toHistoryItem(Survey survey, String namaKonsumen) {
        return new SurveyHistoryItem(
                survey.getId(), namaKonsumen, survey.getMarketing().getNama(), survey.getCreatedAt());
    }

    public SurveyDetailResponse toDetailResponse(Survey survey, Konsumen konsumen, DataRumah rumah,
                                                  DataKendaraan kendaraan, DataUsaha usaha,
                                                  Map<String, MasterQuestion> questionsByFieldKey) {
        SurveyInfo surveyInfo = new SurveyInfo(survey.getId(), survey.isStatus(), survey.getCreatedAt());

        KonsumenDetail konsumenDetail = new KonsumenDetail(
                konsumen.getNama(),
                konsumen.getUmur(),
                toCodedAnswer(questionsByFieldKey.get("pekerjaan"), konsumen.getPekerjaanAnswer()),
                konsumen.getJabatan(),
                konsumen.getPenghasilan(),
                toCodedAnswer(questionsByFieldKey.get("lama_kerja"), konsumen.getLamaKerjaAnswer()),
                toCodedAnswerWithFoto(questionsByFieldKey.get("bukti_pekerjaan"), konsumen.getBuktiPekerjaanAnswer(),
                        toFileUrl(konsumen.getBuktiPekerjaanFotoPath())),
                konsumen.getAlamat(),
                konsumen.getKondisiRumah(),
                konsumen.isHasUsaha());

        RumahDetail rumahDetail = new RumahDetail(
                toCodedAnswerWithFoto(questionsByFieldKey.get("bukti_rumah"), rumah.getBuktiRumahAnswer(),
                        toFileUrl(rumah.getBuktiRumahFotoPath())),
                toCodedAnswer(questionsByFieldKey.get("kepemilikan_rumah"), rumah.getKepemilikanRumahAnswer()),
                rumah.getLamaTinggalTahun());

        KendaraanDetail kendaraanDetail = new KendaraanDetail(
                kendaraan.getBrand().getName(),
                kendaraan.getType().getName(),
                kendaraan.getTahun(),
                kendaraan.getWarna(),
                toCodedAnswer(questionsByFieldKey.get("tujuan_kredit"), kendaraan.getTujuanKreditAnswer()));

        UsahaDetail usahaDetail = usaha == null ? null : new UsahaDetail(
                usaha.getNamaUsaha(),
                toCodedAnswer(questionsByFieldKey.get("kepemilikan_tempat_usaha"), usaha.getKepemilikanTempatUsahaAnswer()),
                toCodedAnswer(questionsByFieldKey.get("lama_usaha"), usaha.getLamaUsahaAnswer()),
                usaha.getOmzet(),
                toFileUrl(usaha.getFotoUsahaPath()));

        return new SurveyDetailResponse(surveyInfo, konsumenDetail, rumahDetail, kendaraanDetail, usahaDetail);
    }

    private CodedAnswer toCodedAnswer(MasterQuestion question, MasterAnswer answer) {
        return new CodedAnswer(question.getCode(), answer.getCode(), answer.getValue());
    }

    private CodedAnswerWithFoto toCodedAnswerWithFoto(MasterQuestion question, MasterAnswer answer, String fotoUrl) {
        return new CodedAnswerWithFoto(question.getCode(), answer.getCode(), answer.getValue(), fotoUrl);
    }

    private String toFileUrl(String path) {
        return path == null ? null : "/api/files/" + path;
    }
}
