package kz.uib.moodleapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import kz.uib.moodleapi.entity.Speciality;
import kz.uib.moodleapi.service.SpecialityService;

import java.util.List;

@RestController
@RequestMapping("/specialities")
public class SpecialityController {

    @Autowired
    private SpecialityService specialityService;

    @GetMapping
    public List<Speciality> getAllSpecialities() {
        return specialityService.getAllSpecialities();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Speciality> getSpecialityById(@PathVariable Long id) {
        return specialityService.getSpecialityById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public int addSpeciality(@RequestBody Speciality speciality) {
        return specialityService.addSpeciality(speciality);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateSpeciality(@PathVariable Long id, @RequestBody Speciality speciality) {
        speciality.setId(id);
        int result = specialityService.updateSpeciality(speciality);
        if (result == 1) {
            return ResponseEntity.ok("Speciality updated successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSpeciality(@PathVariable Long id) {
        int result = specialityService.deleteSpeciality(id);
        if (result == 1) {
            return ResponseEntity.ok("Speciality deleted successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
