package br.edu.insper.desagil.ps.ipark;

import java.util.ArrayList;
import java.util.List;

public class Patio {
    private int vagasCarro;
    private int vagasMoto;
    private List<Ticket> tickets;

    public Patio(int vagasCarro, int vagasMoto) {
        this.vagasCarro = vagasCarro;
        this.vagasMoto = vagasMoto;
        this.tickets = new ArrayList<>();
    }

    public int getVagasCarro() {
        return vagasCarro;
    }

    public int getVagasMoto() {
        return vagasMoto;
    }

    public Ticket entra(String placa, boolean moto, int hora, int minuto) {
        int ocupadas = 0;
        for (Ticket ticket : tickets) {
            if (ticket.isMoto() == moto && ticket.getHoraSaida() == -1) {
                ocupadas++;
            }
        }
        if (moto && ocupadas >= vagasMoto) {
            return null;
        }
        if (!moto && ocupadas >= vagasCarro) {
            return null;
        }
        Ticket ticket = new Ticket(placa, moto, hora, minuto);
        tickets.add(ticket);
        return ticket;
    }

    public double arrecadado() {
        double soma = 0;
        for (Ticket ticket : tickets) {
            if (ticket.isPago()) {
                soma += ticket.valor();
            }
        }
        return soma;
    }

    public int permanenciaMedia() {
        int soma = 0;
        int total = 0;
        for (Ticket ticket : tickets) {
            if (ticket.getHoraSaida() != -1) {
                int entrada = ticket.getHoraEntrada() * 60 + ticket.getMinutoEntrada();
                int saida = ticket.getHoraSaida() * 60 + ticket.getMinutoSaida();
                soma += saida - entrada;
                total++;
            }
        }
        if (total == 0) {
            return 0;
        }
        return soma / total;
    }
}
