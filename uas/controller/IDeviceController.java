package uas.controller;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import uas.model.Device;
import uas.model.Windows;
import uas.model.Fedora;
import uas.model.Linux;
import uas.model.Ubuntu;
import uas.model.operatingSystem;

public class IDeviceController {
    private List<Device> records;

    public KendaraanController() {
        this.records = new ArrayList<>();
    }

    public void sortByOS() {
        this.records.sort(new Comparator<Device>() {
            @Override
            public int compare(Device o1, Device o2) {
                return o1.getVersion() - o2.getVersion();
            }
        });
    }

    public List<Device> getDaftar() {
        return this.records;
    }

    public void tambah(String nama, int version) {
        records.add(new Windows(nama, version));
    }

    public void tambah(String nama, int version, String desktopEnvironmentName) {
        records.add(new Fedora(nama, version, desktopEnvironmentName));
        records.add(new Ubuntu(nama, version, desktopEnvironmentName));
    }
}
