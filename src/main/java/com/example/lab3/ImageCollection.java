package com.example.lab3;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;

public class ImageCollection implements Aggregate {
    private File[] files;

    public ImageCollection(File directory, String... extensions) {
        if (directory == null || !directory.isDirectory()) {
            this.files = new File[0];
            return;
        }

        // Фильтрация файлов по расширениям
        this.files = directory.listFiles((dir, name) -> {
            String lower = name.toLowerCase();
            return Arrays.stream(extensions).anyMatch(lower::endsWith);
        });

        if (this.files == null) this.files = new File[0];
    }

    @Override
    public Iterator getIterator() {
        return new ImageFileIterator();
    }

    public int size() {
        return files.length;
    }

    private class ImageFileIterator implements Iterator {
        private int currentIndex = -1;

        @Override
        public boolean hasNext() {
            return files.length > 0;
        }

        @Override
        public Object next() {
            if (files.length == 0) return null;
            currentIndex = (currentIndex + 1) % files.length;
            return files[currentIndex];
        }

        @Override
        public Object preview() {
            if (files.length == 0) return null;
            currentIndex = (currentIndex - 1 + files.length) % files.length;
            return files[currentIndex];
        }

        @Override
        public boolean hasPreview() {
            return files.length > 0;
        }

        @Override
        public int getCurrentIndex() {
            return currentIndex;
        }

        // Внутри класса ImageFileIterator
        @Override
        public void reset() {
            currentIndex = -1;
        }

        @Override
        public void last() {
            currentIndex = files.length - 2;
        }


    }
}