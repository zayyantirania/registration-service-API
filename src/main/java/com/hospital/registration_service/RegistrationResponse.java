package com.hospital.registration_service;

public class RegistrationResponse {
    private String idPendaftaran;
    private String status;
    private Integer nomorAntrian;
    private String pesan;

    public String getIdPendaftaran() { return idPendaftaran; }
    public void setIdPendaftaran(String idPendaftaran) { this.idPendaftaran = idPendaftaran; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getNomorAntrian() { return nomorAntrian; }
    public void setNomorAntrian(Integer nomorAntrian) { this.nomorAntrian = nomorAntrian; }

    public String getPesan() { return pesan; }
    public void setPesan(String pesan) { this.pesan = pesan; }
}
