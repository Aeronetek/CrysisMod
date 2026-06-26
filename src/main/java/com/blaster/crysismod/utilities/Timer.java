package com.blaster.crysismod.utilities;

public class Timer {
    long result, start;

    public void start(){
        start = System.currentTimeMillis();
    }

    public long end(){
        result = System.currentTimeMillis() - start;
        return result;
    }

    public long getResult(){
        return System.currentTimeMillis() - start;
    }
}
