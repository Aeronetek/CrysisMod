package com.blaster.crysismod.nanosuit_functions;


import java.util.ArrayList;

public class NanosuitRegistry {
    public static ArrayList<Nanosuit> LiveSuits = new ArrayList<>();

    public static void ReportForDuty(Nanosuit nanosuit) {
        LiveSuits.add(nanosuit);
    }
    public static void Resign(Nanosuit nanosuit) {
        LiveSuits.remove(nanosuit);
    }
}
