package org.example;

public class FullAccess implements IAccessControl {
    @Override
    public boolean hasSurgicalPermission() { return true; }
    @Override
    public String getAuthorizationCode() { return "AUTH-MAX-99"; }
}
