package org.example;

public abstract class Position {

    protected IAccessControl accessLevel;

    protected Boolean EnterOperatingRoom;

    public Position(IAccessControl accessLevel) {
        this.accessLevel = accessLevel;
    }

    public void setAccessLevel(IAccessControl accessLevel) {
        this.accessLevel = accessLevel;
    }

}