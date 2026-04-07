package org.example;

import org.junit.jupiter.api.Test;
import  org.junit.jupiter.api.Assertions;



class DoctorTest {

    @Test
    void DoctorWithFullAccessShouldEnter() {
        IAccessControl total = new FullAccess();
        Doctor doc = new Doctor(total);
        Assertions.assertTrue(doc.checkAccess().contains("authorized"));
        Assertions.assertTrue(doc.checkAccess().contains("99"));
    }

    @Test
    void DoctorWithRestrictedAccessShouldNotEnter() {
        IAccessControl restricted = new RestrictedAccess();
        Doctor doc = new Doctor(restricted);
        Assertions.assertTrue(doc.checkAccess().contains("unauthorized"));
        Assertions.assertTrue(doc.checkAccess().contains("00"));
    }

    @Test
    void ChangingOnExecutionTime() {
        IAccessControl restricted = new RestrictedAccess();
        Doctor doc = new Doctor(restricted);
        IAccessControl total = new FullAccess();
        doc.setAccessLevel(total);
        Assertions.assertTrue(doc.checkAccess().contains("authorized"));
        Assertions.assertTrue(doc.checkAccess().contains("99"));
    }
}