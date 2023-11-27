package mancala;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.io.Serializable;


public class Saver {

     /**
     * save any serializable object you want too
     * @paramo toSave the object to save
     * @param filePath the string path to the object
    */
    public static void saveObject(final Serializable toSave, final String filename) throws IOException{
        final Path current = Paths.get(System.getProperty("user.dir"));
        final Path assetsFolder = current.resolve("assets");
        if(!Files.exists(assetsFolder)){
            new File(assetsFolder.toString()).mkdir();
        } 
        final ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(assetsFolder.toString() +  "/" + filename));
        out.writeObject(toSave);
        out.close();
    }

    /**
     * load any serializable object you want too
     * @param filePath the string path to the object
     * @return a serializable object loaded from the file
    */
    public static Serializable loadObject(final String filename) throws IOException{
        if(!Files.exists(Paths.get(filename))){
            throw new IOException();
        }

       try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(filename))) {
            return (Serializable) input.readObject();
       } catch (ClassNotFoundException e){      
            throw new IOException(e);
       }

    }
}
