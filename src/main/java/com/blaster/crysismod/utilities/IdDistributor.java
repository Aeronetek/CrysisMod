package com.blaster.crysismod.utilities;

public class IdDistributor {
    private long id;

    public IdDistributor() {}
    public IdDistributor(long startFrom) { id = startFrom; }

    public long generate() {
        return id++;
    }
}
