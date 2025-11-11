package com.example.recyclerview.data;

import com.example.recyclerview.model.Word;

import java.util.LinkedList;

public class DataSource {
    public DataSource(){
        
    }
    // Mettre les données initiales dans la liste de mots.
    public LinkedList<Word> loadWords(){
        LinkedList<Word> wordList = new LinkedList<>();
        for (int i = 0; i < 20; i++) {
            wordList.addLast(new Word("Word " + i));
        }
        return wordList;
        
    }
    
}
