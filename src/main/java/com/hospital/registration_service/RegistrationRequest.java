package com.hospital.registration_service;

public class RegistrationRequest {
    private String nama;
    private Integer umur;
    private String keluhan;
    private String riwayatPenyakit;
    private String preferensiDokter;

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public Integer getUmur() { return umur; }
    public void setUmur(Integer umur) { this.umur = umur; }

    public String getKeluhan() { return keluhan; }
    public void setKeluhan(String keluhan) { this.keluhan = keluhan; }

    public String getRiwayatPenyakit() { return riwayatPenyakit; }
    public void setRiwayatPenyakit(String riwayatPenyakit) { this.riwayatPenyakit = riwayatPenyakit; }

    public String getPreferensiDokter() { return preferensiDokter; }
    public void setPreferensiDokter(String preferensiDokter) { this.preferensiDokter = preferensiDokter; }
}
