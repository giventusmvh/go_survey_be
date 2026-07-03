package com.gvn.go_survey.master;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MasterVehicleTypeRepository extends JpaRepository<MasterVehicleType, Long> {

    List<MasterVehicleType> findByBrand_Id(Long brandId);
}
