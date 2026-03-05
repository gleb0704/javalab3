package com.example.lab3;

import com.drew.imaging.ImageMetadataReader;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.Tag;
import javafx.scene.image.Image;
import java.io.File;

public class ImageLoader {
    public static Image loadFromFile(File file) {
        return new Image(file.toURI().toString());
    }

    public static String getExifData(File file) {
        StringBuilder sb = new StringBuilder("Metadata:\n");
        try {
            Metadata metadata = ImageMetadataReader.readMetadata(file);
            for (Directory directory : metadata.getDirectories()) {
                for (Tag tag : directory.getTags()) {
                    if (tag.getTagName().contains("Date") || tag.getTagName().contains("Make") || tag.getTagName().contains("Model")) {
                        sb.append(tag.getTagName()).append(": ").append(tag.getDescription()).append("\n");
                    }
                }
            }
        } catch (Exception e) {
            return "Нет EXIF данных";
        }
        return sb.toString();
    }
}