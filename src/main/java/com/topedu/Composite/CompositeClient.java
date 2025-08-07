package com.topedu.Composite;

import java.util.HashMap;

public class CompositeClient {
    public static void main(String[] args) {
        TopEducation topEducation = new TopEducation("Top Education", "We provide professional learning experience");
        ScienceDepartment scienceDepartment = new ScienceDepartment("Science Department", "This department offer the tutoring courses for science");

        topEducation.add(scienceDepartment);

        ChemistryGroup chemistryClass = new ChemistryGroup("Chemistry Class", "We have 15 tutors to teach Chemistry");
        PhysicsGroup physicsClass = new PhysicsGroup("Physics Class", "We have 20 tutors to teach Physics");
        BiologyGroup biologyClass = new BiologyGroup("Biology Class", "We have 6 tutors to teach Biology");

        scienceDepartment.add(physicsClass);
        scienceDepartment.add(biologyClass);
        scienceDepartment.add(chemistryClass);

        topEducation.printNameAndDescription();
    }

    public void mapFunction() {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(0, "Java");

        HashMap<Integer, String> map2 = new HashMap<>();
        map2.put(1, "Python");
        map2.put(2, "Swift");

        map.putAll(map2);
    }
}
