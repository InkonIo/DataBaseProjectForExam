package kz.uib.moodleapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import kz.uib.moodleapi.entity.Lection;
import kz.uib.moodleapi.service.LectionService;

import java.util.List;

@RestController
@RequestMapping("/lections")
public class LectionController {

    @Autowired
    private LectionService lectionService;

    @GetMapping
    public List<Lection> getAllLections() {
        return lectionService.getAllLections();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Lection> getLectionById(@PathVariable Long id) {
        return lectionService.getLectionById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public int addLection(@RequestBody Lection lection) {
        return lectionService.addLection(lection);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateLection(@PathVariable Long id, @RequestBody Lection lection) {
        lection.setId(id);
        int result = lectionService.updateLection(lection);
        if (result == 1) {
            return ResponseEntity.ok("Lection updated successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteLection(@PathVariable Long id) {
        int result = lectionService.deleteLection(id);
        if (result == 1) {
            return ResponseEntity.ok("Lection deleted successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
