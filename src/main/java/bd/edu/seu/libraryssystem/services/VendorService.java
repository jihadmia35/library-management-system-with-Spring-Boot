package bd.edu.seu.libraryssystem.services;

import bd.edu.seu.libraryssystem.dto.VendorDto;
import bd.edu.seu.libraryssystem.models.Vendors;
import bd.edu.seu.libraryssystem.repository.VendorsServiceRepository;
import bd.edu.seu.libraryssystem.utilities.DBSingleton;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class VendorService {

    private final VendorsServiceRepository vendorsRepository;

    public VendorService(VendorsServiceRepository vendorsRepository) {
        this.vendorsRepository = vendorsRepository;
    }

    public void addVendor(VendorDto vendorDto) {

        Vendors vendor = new Vendors();
        vendor.setName(vendorDto.name());
        vendor.setContactPerson(vendorDto.contactPerson());
        vendor.setEmail(vendorDto.email());
        vendor.setPhone(vendorDto.phone());

        vendorsRepository.save(vendor);
    }

    public List<Vendors> loadVendors() {
        return vendorsRepository.findAll();
    }

    public void updateVendor(Vendors vendor) {

        Vendors existingVendor = vendorsRepository.findById(vendor.getId())
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        existingVendor.setName(vendor.getName());
        existingVendor.setContactPerson(vendor.getContactPerson());
        existingVendor.setEmail(vendor.getEmail());
        existingVendor.setPhone(vendor.getPhone());

        vendorsRepository.save(existingVendor);
    }

    public void deleteVendor(int id) {
        vendorsRepository.deleteById(id);
    }
}
