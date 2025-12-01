package uas.model;

import uas.enums.LVersion;

public abstract class Linux extends OperatingSystem {
        private string nama;
        private LVersion lversion;

        public OperatingSystem(String nama, LVersion lversion) {
        this.nama = nama;
        this.lversion = lversion;
    }

    public String getNama() {
        return this.nama;
    }

    public Lversion lversion() {
        return this.lversion;
    }

    public String getBootInfo() {
        return "Welvome : " + this.nama + ", Version : " + this.lversion + ", Merupakan salah satu OS terkenal";
    }

    public String getBootInfo(String Info) {
        return Info;
    }
}