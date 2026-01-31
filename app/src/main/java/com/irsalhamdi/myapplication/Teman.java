package com.irsalhamdi.myapplication;

import com.google.gson.annotations.SerializedName;

public class Teman {
    @SerializedName("name")
    private String nama;

    @SerializedName("email") // Kita gunakan email sebagai pengganti status karena 'status' tidak ada di API ini
    private String status;

    public Teman(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    public String getNama() { return nama; }
    public String getStatus() { return status; }
}
