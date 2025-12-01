package uas.model;

public abstract class Device {
    private String namaPemilik;

    public Device(Sting namaPemilik){
        this.namaPemilik = namaPemilik;
    }

    public String getNama(){
        return this.nama;
    }
}