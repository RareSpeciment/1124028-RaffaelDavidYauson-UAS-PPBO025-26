package uas.model;

public abstract class Ubuntu extends OperatingSystem{
    private String desktopEnvironmentName;

    public Ubuntu(String nama, int version, String desktopEnvironmentName) {
        super(nama, version);
        this.desktopEnvironmentName = desktopEnvironmentName;
    }

    public String getDesktopEnvironmentName() {
        return this.desktopEnvironmentName;
    }

    @Override
    public String getBootInfo() {
        return "Welvome : " + this.nama + ", Version : " + this.version + "  About this OS : " + this.desktopEnvironmentName;
    }

    public String getBootInfo(String Info) {
        return Info;
    }
}