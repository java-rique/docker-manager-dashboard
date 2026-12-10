package com.fabiohenri.docker_manager.controller;


import com.fabiohenri.docker_manager.service.DockerService;
import com.github.dockerjava.api.model.Image;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/images")
public class DockerImagesController {

    private final DockerService dockerService;

    public DockerImagesController(DockerService dockerService) {
        this.dockerService = dockerService;
    }


    @GetMapping("/all")
    public List<Image> lisImages() {
        return dockerService.listImages();
    }


    @GetMapping("/filter")
    public List<Image> filterName(@RequestParam(required = false , defaultValue = "image-name") String filterName) {
        return dockerService.listFilterNameImages(filterName);
    }


}
