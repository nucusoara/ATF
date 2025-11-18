package Util;

import java.io.File;

//creaza un director (folder) pe sistemul de fișiere dacă acel director nu există deja
public class CreationFolderIfNotExist {

    public static void createDiretoryIfNotExists(String filePath){
        File f = new File(filePath);
//        Această metodă este utilizată în clasa Action , înainte de a salva o captură de ecran, creaza directorul daca nu exista
    f.mkdir();
    }
}
