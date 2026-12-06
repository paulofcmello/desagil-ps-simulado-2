package br.edu.insper.desagil.ps.ipark;

public class Ticket {
    private String placa;
    private boolean moto;
    private int horaEntrada;
    private int minutoEntrada;
    private int horaSaida;
    private int minutoSaida;
    private boolean pago;

    public Ticket(String placa, boolean moto, int horaEntrada, int minutoEntrada) {
        this.placa = placa;
        this.moto = moto;
        this.horaEntrada = horaEntrada;
        this.minutoEntrada = minutoEntrada;
        this.horaSaida = -1;
        this.minutoSaida = -1;
        this.pago = false;
    }

    public String getPlaca() {
        return placa;
    }

    public boolean isMoto() {
        return moto;
    }

    public int getHoraEntrada() {
        return horaEntrada;
    }

    public int getMinutoEntrada() {
        return minutoEntrada;
    }

    public int getHoraSaida() {
        return horaSaida;
    }

    public int getMinutoSaida() {
        return minutoSaida;
    }

    public boolean isPago() {
        return pago;
    }

    public void sai(int hora, int minuto) {
        horaSaida = hora;
        minutoSaida = minuto;
    }

    public void paga() {
        pago = true;
    }

    public boolean cortesia() {
        int entrada = horaEntrada * 60 + minutoEntrada;
        int saida = horaSaida * 60 + minutoSaida;
        return saida - entrada <= 15;
    }

    public double valor() {
        if (cortesia()) {
            return 0;
        }
        int entrada = horaEntrada * 60 + minutoEntrada;
        int saida = horaSaida * 60 + minutoSaida;
        int horas = (saida - entrada) / 60;
        if ((saida - entrada) % 60 != 0) {
            horas++;
        }
        if (moto) {
            double v = horas * 4.0;
            if (v > 30.0) {
                v = 30.0;
            }
            return v;
        } else {
            double v = horas * 7.5;
            if (v > 55.0) {
                v = 55.0;
            }
            return v;
        }
    }

    public String comprovante() {
        String s = "Placa: " + placa + "\n";
        if (horaEntrada < 10) {
            s += "Entrada: 0" + horaEntrada;
        } else {
            s += "Entrada: " + horaEntrada;
        }
        if (minutoEntrada < 10) {
            s += ":0" + minutoEntrada + "\n";
        } else {
            s += ":" + minutoEntrada + "\n";
        }
        if (horaSaida < 10) {
            s += "Saida: 0" + horaSaida;
        } else {
            s += "Saida: " + horaSaida;
        }
        if (minutoSaida < 10) {
            s += ":0" + minutoSaida + "\n";
        } else {
            s += ":" + minutoSaida + "\n";
        }
        s += "Valor: R$ " + valor();
        return s;
    }
}
