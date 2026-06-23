package org.example.wajbik.model;

import java.nio.file.Path;

public class ViewerState {

    private Path currentDirectory;
    private Path currentImage;

    public Path getCurrentDirectory() {
        return currentDirectory;
    }

    public void setCurrentDirectory(Path currentDirectory) {
        this.currentDirectory = currentDirectory;
    }

    public Path getCurrentImage() {
        return currentImage;
    }

    public void setCurrentImage(Path currentImage) {
        this.currentImage = currentImage;
    }
}