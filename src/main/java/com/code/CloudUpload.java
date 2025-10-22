package com.code;

import java.util.List;
import java.util.Optional;

public interface CloudUpload {

    default boolean saveFile(String path, int size) {
        return false;
    }

    default Optional<Integer> getFileSize(String path) {
        return Optional.empty();
    }

    default Optional<Integer> deleteFile(String path) {
        return Optional.empty();
    }

    default List<String>  getFileList(String prefix, int  limit) {
        return null;
    }
}
