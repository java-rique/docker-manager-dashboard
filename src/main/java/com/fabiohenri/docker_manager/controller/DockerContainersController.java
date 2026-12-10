package com.fabiohenri.docker_manager.controller;


import com.fabiohenri.docker_manager.service.DockerService;
import com.github.dockerjava.api.model.Container;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/container")
public class DockerContainersController {

    private final DockerService dockerService;

    public DockerContainersController(DockerService dockerService) {
        this.dockerService = dockerService;
    }

    @GetMapping("")
    public List<Container> listContainer(@RequestParam(required = false , defaultValue = "true") boolean showAll) {
        return dockerService.listContainers(showAll);
    }

    @PostMapping("/{id} /start")
    public void startContainer(@PathVariable String id) {
        dockerService.startContainer(id);
    }

    @PostMapping("/{id}/stop")
    public void stopContainer(@PathVariable String id) {
        dockerService.stopContainer(id);
    }
     @DeleteMapping("/{id}")
    public void deleteContainer(@PathVariable String id) {
        dockerService.removeConatainer(id);
    }

    @PostMapping()
    public void createContainer(@RequestParam String imageName , String containerName) {
        dockerService.createContainer(imageName, containerName);
    }
}
