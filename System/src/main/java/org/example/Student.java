package org.example;

public class Student extends Position {
    public Student(IAccessControl accessLevel) {
        super(accessLevel);
    }

    public String checkAccess() {
        this.EnterOperatingRoom = accessLevel.hasSurgicalPermission();
        if (this.EnterOperatingRoom) {
            return "Student authorized (Observer) with code: " + accessLevel.getAuthorizationCode();
        }
        return "Student unauthorized in this area. code: " + accessLevel.getAuthorizationCode();
    }
}
