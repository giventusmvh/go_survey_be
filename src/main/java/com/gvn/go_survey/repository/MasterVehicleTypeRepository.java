package com.gvn.go_survey.repository;

import java.util.List;
import com.gvn.go_survey.entity.MasterVehicleType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MasterVehicleTypeRepository extends JpaRepository<MasterVehicleType, Long> {

    List<MasterVehicleType> findByBrand_Id(Long brandId);
}
