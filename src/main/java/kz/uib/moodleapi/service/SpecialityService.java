package kz.uib.moodleapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kz.uib.moodleapi.entity.Speciality;
import kz.uib.moodleapi.repository.SpecialityRepository;

import java.util.List;
import java.util.Optional;

@Service
public class SpecialityService {

    @Autowired
    private SpecialityRepository specialityRepository;

    public List<Speciality> getAllSpecialities() {
        return specialityRepository.findAll();
    }

    public Optional<Speciality> getSpecialityById(Long id) {
        return specialityRepository.findById(id);
    }

    public int addSpeciality(Speciality speciality) {
        return specialityRepository.save(speciality);
    }

    public int updateSpeciality(Speciality speciality) {
        return specialityRepository.save(speciality);
    }

    public int deleteSpeciality(Long id) {
        return specialityRepository.deleteById(id);
    }
}
