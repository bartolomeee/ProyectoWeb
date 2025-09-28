/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author JORGE ANTHONY
 */
public class Uso {
    private int idUso;
    private String uso;

    public int getIdUso() {
        return idUso;
    }

    public void setIdUso(int idUso) {
        this.idUso = idUso;
    }

    public String getUso() {
        return uso;
    }

    public void setUso(String uso) {
        this.uso = uso;
    }

    public Uso() {
    }

    public Uso(int idUso, String uso) {
        this.idUso = idUso;
        this.uso = uso;
    }

    public Uso(int idUso) {
        this.idUso = idUso;
    }

    public Uso(String uso) {
        this.uso = uso;
    }
    
    
}
