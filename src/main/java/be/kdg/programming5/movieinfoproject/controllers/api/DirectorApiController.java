package be.kdg.programming5.movieinfoproject.controllers.api;

import be.kdg.programming5.movieinfoproject.controllers.api.dtos.DirectorDto;
import be.kdg.programming5.movieinfoproject.controllers.api.dtos.DirectorInfoMapper;
import be.kdg.programming5.movieinfoproject.services.DirectorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/directors-info")
public class DirectorApiController {
    private final DirectorService directorService;
    private final DirectorInfoMapper directorInfoMapper;

    public DirectorApiController(DirectorInfoMapper directorInfoMapper, DirectorService directorService) {
        this.directorInfoMapper = directorInfoMapper;
        this.directorService = directorService;
    }

    @GetMapping("{directorId}")
    public ResponseEntity<DirectorDto> getDirectorInfo(@PathVariable int directorId) {
        var director = directorService.getDirectorById(directorId);
        if (director == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(directorInfoMapper.toDirectorInfoMapper(director));
    }

    @PutMapping("{directorId}")
    public ResponseEntity<Void> updateDirector(@PathVariable int directorId, @RequestBody DirectorDto dto) {
        var existing = directorService.getDirectorById(directorId);
        if (existing == null) return ResponseEntity.notFound().build();

        directorService.updateDirector(directorId, dto);
        return ResponseEntity.noContent().build();
    }





}
