package com.exam.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.exam.Enum.ServiceType;
import com.exam.entities.Vendor;

public interface VendorRepository extends JpaRepository<Vendor, Long> {

    List<Vendor> findByServiceType(ServiceType serviceType);
    
    List<Vendor> findByServiceTypeAndIsAvailableTrueAndUser_IsActiveTrue(ServiceType serviceType);
    
    @Modifying
    @Query("UPDATE Vendor v SET v.isAvailable = false WHERE v.id = :vendorId")
    void markVendorBusy(@Param("vendorId") Long vendorId);

	void deleteByUser_Id(Long userId);

}
