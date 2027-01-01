package com.tebra.internalservice.modules.gif;

import com.tebra.internalservice.modules.gif.dto.GifCandidatesToDeleteRequest;
import com.tebra.internalservice.modules.gif.dto.GifCreateRequest;
import com.tebra.internalservice.modules.gif.dto.GifResponse;
import com.tebra.internalservice.modules.gif.service.GifService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gifs")
public class GifController {

    private final GifService gifService;

    public GifController(GifService gifService) {
        this.gifService = gifService;
    }

    @PostMapping
    public GifResponse create(@RequestBody GifCreateRequest request) {
        return gifService.create(request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        gifService.delete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public List<GifResponse> findCandidatesToDelete(GifCandidatesToDeleteRequest request) {
        return gifService.findCandidatesToDelete(request.getTitle(), request.getUserDiscordId());
    }

    @GetMapping("/search")
    public List<GifResponse> findByTitle(@RequestParam String title) {
        return gifService.findByTitle(title.toLowerCase());
    }

    @GetMapping("/{id}")
    public GifResponse find(@PathVariable("id") Long id) {
        return gifService.findById(id);
    }
}
