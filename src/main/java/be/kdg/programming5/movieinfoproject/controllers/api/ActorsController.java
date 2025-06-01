package be.kdg.programming5.movieinfoproject.controllers.api;


import be.kdg.programming5.movieinfoproject.controllers.api.dtos.ActorInfoDto;
import be.kdg.programming5.movieinfoproject.controllers.api.dtos.ActorInfoMapper;
import be.kdg.programming5.movieinfoproject.services.ActorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/actors-info")
public class ActorsController {
    private final ActorService actorService;
    private final ActorInfoMapper actorInfoMapper;


    public ActorsController(ActorInfoMapper actorInfoMapper, ActorService actorService) {
        this.actorInfoMapper = actorInfoMapper;
        this.actorService = actorService;
    }

    @GetMapping("{actorId}")
    public ResponseEntity<ActorInfoDto> getActorInfo(@PathVariable int actorId) {
        var actorInfo = actorService.getActorById(actorId);
        System.out.println(actorInfo);
        if (actorInfo == null){
            return ResponseEntity.notFound().build();
        }else {
            return ResponseEntity.ok(
                    actorInfoMapper.toActorInfoMapper(actorInfo)
            );
        }
    }
    @GetMapping
    public ResponseEntity<List<ActorInfoDto>> getActorsInfo() {
        var actorsInfo = actorService.getAllActors();
        if (actorsInfo == null){
            return ResponseEntity.noContent().build();
        }else {
            return ResponseEntity.ok(
                    actorInfoMapper.toActorInfoMapperList(actorsInfo)
            );
        }
    }
    @DeleteMapping("{actorId}")
    public ResponseEntity<Void> deleteActor(@PathVariable int actorId) {
        var actorInfo = actorService.getActorById(actorId);
        if (actorInfo == null){
            return ResponseEntity.notFound().build();
        }else {
            actorService.deleteActor(actorId);
            return ResponseEntity.noContent().build();
        }
    }


    @GetMapping("/search")
    public ResponseEntity<List<ActorInfoDto>> SearchActors(@RequestParam String search) {
        var searchResults = actorService.getSearchActor(search);

        if (searchResults.isEmpty()) {
            return ResponseEntity.noContent().build();
        }else {
            return ResponseEntity.ok(searchResults
                            .stream()
                            .map(actor -> new ActorInfoDto(
                                    actor.getActorId(),
                                    actor.getName(),
                                    actor.getBirthdate(),
                                    actor.getNationality()
                            )).toList());
        }

    }
}
