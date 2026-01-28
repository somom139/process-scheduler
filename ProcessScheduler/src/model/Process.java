package model;

public class Process {
    public int pid;
    public int burstTime;

    public Process(int pid, int burstTime) {
        this.pid = pid;
        this.burstTime = burstTime;
    }
}
