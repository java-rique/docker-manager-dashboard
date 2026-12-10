package com.fabiohenri.docker_manager.service;


import com.github.dockerjava.api.DockerClient;
import com.github.dockerjava.api.model.Container;
import com.github.dockerjava.api.model.Image;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DockerService {

    private final DockerClient dockerClient;

    public DockerService(DockerClient dockerClient) {
        this.dockerClient = dockerClient;
    }

    public List<Container> listContainers(boolean showAll) {
        return dockerClient.listContainersCmd().withShowAll(showAll).exec();
    }

    public List<Image> listImages() {
        return dockerClient.listImagesCmd().exec();
    }

    public List<Image> listFilterNameImages(String filterName) {
        return dockerClient.listImagesCmd().withImageNameFilter(filterName).exec();
    }

    public void startContainer(String containerId) {
        dockerClient.startContainerCmd(containerId).exec();
    }


    public void stopContainer(String containerId) {
        dockerClient.stopContainerCmd(containerId).exec();
    }

    public void removeConatainer(String containerId) {
        dockerClient.removeContainerCmd(containerId).exec();
    }

    public void removeImage(String imageId) {
        dockerClient.removeImageCmd(imageId).exec();
    }

    public void createContainer(String imageName, String containerName) {
        dockerClient.createContainerCmd(imageName)
                .withName(containerName)
                .exec();
    }

    public void createdImage(String imageName) throws InterruptedException {
        dockerClient.pullImageCmd(imageName).start().awaitCompletion();
    }

    public  void removeImageByName(String imageName) {
        List<Image> images = dockerClient.listImagesCmd().exec();
        for (Image image : images) {
            String[] repoTags = image.getRepoTags();
            if (repoTags != null) {
                for (String repoTag : repoTags) {
                    if (repoTag.equals(imageName)) {
                        dockerClient.removeImageCmd(image.getId()).exec();
                        return;
                    }
                }
            }
        }
    }

}
