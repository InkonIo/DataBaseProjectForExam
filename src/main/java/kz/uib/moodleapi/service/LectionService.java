package kz.uib.moodleapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kz.uib.moodleapi.entity.Lection;
import kz.uib.moodleapi.repository.LectionRepository;

import java.util.List;
import java.util.Optional;

@Service
public class LectionService {

    @Autowired
    private LectionRepository lectionRepository;

    public List<Lection> getAllLections() {
        return lectionRepository.findAll();
    }

    public Optional<Lection> getLectionById(Long id) {
        return lectionRepository.findById(id);
    }

    public int addLection(Lection lection) {
        return lectionRepository.save(lection);
    }

    public int updateLection(Lection lection) {
        return lectionRepository.save(lection);
    }

    public int deleteLection(Long id) {
        return lectionRepository.deleteById(id);
    }
}
