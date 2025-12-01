package uas.view;

import uas.controller.DeviceController;
import uas.model.Device;
import uas.utils.CLIUtils;
import uas.model.enums;

public class DeviceView {
    private deviceController DeviceController;

    public void render() {
        this.printMenu();
        int menu = CLIUtils.getInt();
        while (menu != 0) {
            switch (menu) {
                case 1:
                    this.handleTambahDevice();
                    break;
                case 2:
                    this.handlePrintAllDevice();
                    break;
                case 3:
                    this.handleSortDevice();
                    break;
                case 0:
                    return;
            }
            this.printMenu();
            menu = CLIUtils.getInt();
        }
    }

    private void printMenu() {
        System.out.println("Menu:");
        System.out.println("1. Tambah Device");
        System.out.println("2. Tampilkan Device");
        System.out.println("3. Urutkan Device berdasarkan OS");
        System.out.println("0. Keluar");
    }

    public KendaraanView() {
        this.IDeviceController = new KendaraanController();
        this.IDeviceController.tambah("hallo",1);
        this.IDeviceController.tambah("hello",2);
        this.IDeviceController.tambah("AWSdwd",3);
        this.IDeviceController.tambah("Test",1);
    }

    private void handleTambahDevice() {
        int version = CLIUtils.askForInt("Masukkan tipe OS: 1 = Windows, 2 = Linux");
        if (version > 3 || version < 1) {
            System.out.println("Tipe OS tidak valid");
            return;
        }

        CLIUtils.getString();
        String nama = CLIutils.askForString("PLease insert your name");
        switch (version) {
        case 1:
            this.deviceController.tambah(nama);
            LVersion lversion = LVersion.WINDOWS;
        break;

        case 2:
            int versionIndex = CLIUtils.askForInt("Masukkan tipe Linux: 2 = Fedora, 3 = Ubuntu");
            if (versionIndex > 2 || versionIndex < 1) {
                System.out.println("Version Linux tidak valid");
                return;
            }
            lversion = versionIndex == 1 ? LVersion.BENSIN : LVersion.DIESEL;
        break;
        }
    }

    private void handlePrinDevice() {
        var objects = this.kendaraanController.getDaftar();
        for (Device Device : objects) { //(Gak tahu kenapa ini)
            System.out.println(Device.getBootInfo());
        }
    }

    private void handleSortDevice() {
        this.IDeviceController.sortByOS();
        System.out.println("Device telah diurutkan");
    }
}