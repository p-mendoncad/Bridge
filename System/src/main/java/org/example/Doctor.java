package org.example;

public class Doctor extends Position {
    public Doctor(IAccessControl accessLevel) {
        super(accessLevel);
    }

    public String checkAccess() {
        this.EnterOperatingRoom = accessLevel.hasSurgicalPermission();
        if (this.EnterOperatingRoom) {
            return "Doctor authorized with code: " + accessLevel.getAuthorizationCode();
        }
        return "Doctor unauthorized for surgery. code: " + accessLevel.getAuthorizationCode();
    }
}
