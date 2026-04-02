package org.example.uservehiclemanagamentsystem.repository;

import org.example.uservehiclemanagamentsystem.model.Recall;
import java.util.*;

public class RecallRepository {

    private static HashMap<String, Recall> recallDB = new HashMap<>();

    public void addRecall(Recall recall) {
        recallDB.put(recall.getRecallId(), recall);
    }

    public boolean existsRecall(String id) {
        return recallDB.containsKey(id);
    }

    public Collection<Recall> getAllRecalls() {
        return recallDB.values();
    }
}