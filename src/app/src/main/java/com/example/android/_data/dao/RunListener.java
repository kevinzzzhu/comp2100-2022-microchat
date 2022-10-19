package com.example.android._data.dao;

import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;

public interface RunListener{
    void run(Task<DataSnapshot> task);
}

