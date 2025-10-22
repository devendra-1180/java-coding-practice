package com.code;

import org.junit.Assert;
import org.junit.Test;

import java.util.*;

public class BasicCollectionExampleTest {

    @Test
    public void testSaveFile(){
        BasicCollectionExample basicCollectionExample = new BasicCollectionExample();
        Assert.assertTrue(basicCollectionExample.saveFile("Zyx", 10));
    }

    @Test
    public void testSaveFile_FileExist(){
        BasicCollectionExample basicCollectionExample = new BasicCollectionExample();
        basicCollectionExample.saveFile("Zyx", 10);

        Assert.assertFalse(basicCollectionExample.saveFile("Zyx", 10));
    }

    @Test
    public void testGetFileSize(){
        BasicCollectionExample basicCollectionExample = new BasicCollectionExample();

        basicCollectionExample.saveFile("Zyx", 10);

        Assert.assertTrue(basicCollectionExample.getFileSize("Zyx").isPresent());
        Assert.assertEquals(Optional.of(10), basicCollectionExample.getFileSize("Zyx"));
    }

    @Test
    public void testGetFileSize_FileNotExist(){
        BasicCollectionExample basicCollectionExample = new BasicCollectionExample();
        basicCollectionExample.saveFile("Zyx", 10);

        Assert.assertFalse(basicCollectionExample.getFileSize("Xyz").isPresent());
        Assert.assertTrue(basicCollectionExample.getFileSize("Xyz").isEmpty());
    }


    @Test
    public void testDeleteFile(){
        BasicCollectionExample basicCollectionExample = new BasicCollectionExample();
        basicCollectionExample.saveFile("Zyx", 10);

        Assert.assertEquals(Optional.of(10), basicCollectionExample.deleteFile("Zyx"));
    }

    @Test
    public void testDeleteFile_FileNotExist(){
        BasicCollectionExample basicCollectionExample = new BasicCollectionExample();
        basicCollectionExample.saveFile("Zyx", 10);

        Assert.assertTrue(basicCollectionExample.deleteFile("Xyz").isEmpty());
    }

    @Test
    public void testGetFilesList(){
        //arrange
        BasicCollectionExample basicCollectionExample = new BasicCollectionExample();
        basicCollectionExample.saveFile("File 1", 10);
        basicCollectionExample.saveFile("File 2", 5);
        basicCollectionExample.saveFile("External File 3", 150);
        basicCollectionExample.saveFile("File 3", 20);
        basicCollectionExample.saveFile("Internal File 4", 20);
        basicCollectionExample.saveFile("File External Internal", 20);

        List<String> expectedResult = Arrays.asList("External File 3(150)", "File 3(20)", "Internal File 4(20)", "File External Internal(20)");
        Collections.sort(expectedResult);

        //act
        List<String> actualResult = basicCollectionExample.getFileList("File", 20);

        //assert
        Assert.assertNotNull(actualResult);
        Assert.assertEquals(expectedResult, actualResult);
    }
}
