package com.code;

import java.util.*;

public class BasicCollectionExample implements CloudUpload{

    private final Map<String, Integer> map;

    public BasicCollectionExample(){
        map = new HashMap<>();
    }

    @Override
    public boolean saveFile(String path, int size) {
        if(map.containsKey(path)){
            return false;
        }
        map.put(path, size);
        return true;
    }

    @Override
    public Optional<Integer> getFileSize(String path) {
        return map.containsKey(path)? Optional.of(map.get(path)): Optional.empty();
    }

    @Override
    public Optional<Integer> deleteFile(String path) {
        if(map.containsKey(path)){
            Optional<Integer> deleteFileSize = Optional.of(map.get(path));
            map.remove(path);
            return deleteFileSize;
        }
        return Optional.empty();
    }

    @Override
    public List<String> getFileList(String prefix, int  limit) {
         List<Map.Entry<String, Integer>> data = map.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .sorted(Map.Entry.comparingByKey(Comparator.naturalOrder()))
                .filter(entry -> entry.getKey().contains(prefix) && entry.getValue() >= limit)
                .toList();

         List<String> result = new ArrayList<>();
         for (Map.Entry<String, Integer> entry : data) {
             result.add(String.format("%s(%d)", entry.getKey(),entry.getValue()));
         }

         return result;
    }
}
