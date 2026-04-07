package org.example;

import org.junit.jupiter.api.Test;
import  org.junit.jupiter.api.Assertions;



class StudentTest {

    @Test
    void StudentWithFullAccessShouldEnter() {
        IAccessControl total = new FullAccess();
        Student stu = new Student(total);
        Assertions.assertTrue(stu.checkAccess().contains("authorized"));
        Assertions.assertTrue(stu.checkAccess().contains("99"));
    }

    @Test
    void StudentWithRestrictedAccessShouldNotEnter() {
        IAccessControl restricted = new RestrictedAccess();
        Student stu = new Student(restricted);
        Assertions.assertTrue(stu.checkAccess().contains("unauthorized"));
        Assertions.assertTrue(stu.checkAccess().contains("00"));

    }

    @Test
    void ChangingOnExecutionTime() {
        IAccessControl restricted = new RestrictedAccess();
        Student stu = new Student(restricted);
        IAccessControl total = new FullAccess();
        stu.setAccessLevel(total);
        Assertions.assertTrue(stu.checkAccess().contains("authorized"));
        Assertions.assertTrue(stu.checkAccess().contains("99"));

    }
}