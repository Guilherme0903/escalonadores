package ifsc.edu.br;

import java.util.*;

public class Main {

    static class Processo {
        int id;
        int tempoChegada;
        int tempoTotal;
        int tempoRestante;
        int tempoTermino;

        public Processo(int id, int tempoChegada, int tempoTotal) {
            this.id = id;
            this.tempoChegada = tempoChegada;
            this.tempoTotal = tempoTotal;
            this.tempoRestante = tempoTotal;
            this.tempoTermino = -1;
        }

        boolean terminou() {
            return tempoRestante == 0;
        }

        void consumirTempo() {
            if (tempoRestante > 0) tempoRestante--;
        }
    }

    public static void fcfs(List<Processo> processos) {
        System.out.println("-------------- Escalonador FCFS -------------------- ");
        int tempo = 0;
        for (int i = 0; i < processos.size(); i++) {
            Processo p = processos.get(i);
            while (!p.terminou()) {
                p.consumirTempo();
                tempo++;
            }
            p.tempoTermino = tempo;
            System.out.println("Finalizou P" + p.id + " no tempo " + tempo);
        }
    }

    public static void sjf(List<Processo> processos) {
        System.out.println("----------- Escalonador SJF ----------------");
        List<Processo> fila = new ArrayList<>(processos);
        fila.sort(Comparator.comparingInt(p -> p.tempoTotal));

        int tempo = 0;
        for (int i = 0; i < fila.size(); i++) {
            Processo p = fila.get(i);
            while (!p.terminou()) {
                p.consumirTempo();
                tempo++;
            }
            p.tempoTermino = tempo;
            System.out.println("Finalizou P" + p.id + " no tempo " + tempo);
        }
    }

    public static void roundRobin(List<Processo> processos, int quantum) {
        System.out.println("---------- Escalonador Round Robin (Quantum =" + quantum + ") ----------");
        Queue<Processo> fila = new LinkedList<>(processos);
        int tempo = 0;

        while (!fila.isEmpty()) {
            Processo p = fila.poll();
            int executado = 0;

            while (executado < quantum && !p.terminou()) {
                p.consumirTempo();
                tempo++;
                executado++;
            }

            if (p.terminou()) {
                p.tempoTermino = tempo;
                System.out.println("Finalizou P" + p.id + " no tempo " + tempo);
            } else {
                fila.add(p);
            }
        }
    }

    private static List<Processo> clonarLista(List<Processo> processos) {
        List<Processo> copia = new ArrayList<>();
        for (Processo p : processos) {
            copia.add(new Processo(p.id, p.tempoChegada, p.tempoTotal));
        }
        return copia;
    }

    public static void main(String[] args) {
        List<Processo> processos = new ArrayList<>();
        processos.add(new Processo(1, 0, 5));
        processos.add(new Processo(2, 0, 3));
        processos.add(new Processo(3, 0, 8));

        fcfs(clonarLista(processos));
        sjf(clonarLista(processos));
        roundRobin(clonarLista(processos), 2);
    }
}
