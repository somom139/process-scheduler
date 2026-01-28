package dao;

import model.Process;

public interface ProcessDAO {
    void add(Process p);
    void getAll();
    void runFCFS();
}
