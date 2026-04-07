package org.example;

public class RestrictedAccess  implements IAccessControl {
    @Override
    public boolean hasSurgicalPermission() { return false; }
    @Override
    public String getAuthorizationCode() { return "AUTH-MIN-00"; }
}
