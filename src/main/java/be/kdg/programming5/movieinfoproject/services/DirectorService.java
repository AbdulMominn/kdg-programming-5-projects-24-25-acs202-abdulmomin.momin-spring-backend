package be.kdg.programming5.movieinfoproject.services;

import be.kdg.programming5.movieinfoproject.controllers.api.dtos.DirectorDto;
import be.kdg.programming5.movieinfoproject.domain.Director;
import be.kdg.programming5.movieinfoproject.repositories.DirectorRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DirectorService {

    //ATTRIBUTE
    private final DirectorRepository directorRepository;


    //CONSTRUCTOR
    public DirectorService(DirectorRepository directorRepository) {
        this.directorRepository = directorRepository;
    }


    //METHODS
    public Director addDirector(Director director) {
        return directorRepository.save(director);
    }

    public void deleteDirector(int id) {
        directorRepository.deleteDirectorById(id);
    }

    public List<Director> getAllDirectors() {
        return directorRepository.findAll();
    }

    public Director getDirectorById(int id) {
        return directorRepository.findDirectorById(id);
    }

    public void updateDirector(int id, DirectorDto dto) {
        var director = directorRepository.findById(id).orElseThrow();
        director.setName(dto.name());
        director.setBirthDate(dto.birthDate());
        director.setNumberOfAwards(dto.numberOfAwards());
        directorRepository.save(director);
    }


}
