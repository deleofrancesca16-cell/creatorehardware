/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package creatorehardware;
package creatorehardware;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

// ============================================================================
// 1. SUPERCLASSE (Classe Base Astratta)
// ============================================================================
abstract class Dispositivo {
    // INCAPSULAMENTO: attributi privati e protetti
    private String modello;
    private double budgetMassimo;
    // PROTECTED: accessibile direttamente dalle sottoclassi (Computer, Tablet, Smartphone)
    protected int potenzaCalcolo; 
    protected double costoTotale;

    // Costruttore della superclasse
    public Dispositivo(String modello, double budgetMassimo) {
        this.modello = modello;
        this.budgetMassimo = budgetMassimo;
        this.potenzaCalcolo = 10; // Valore base iniziale
        this.costoTotale = 50.0;  // Costo base telaio
    }

    // METODI GETTER E SETTER (Incapsulamento controllato)
    public String getModello() { return modello; }
    public double getBudgetMassimo() { return budgetMassimo; }
    public int getPotenzaCalcolo() { return potenzaCalcolo; }
    public double getCostoTotale() { return costoTotale; }

    // Metodo comune ereditato da tutte le sottoclassi
    public boolean installaComponente(String nomeComponente, int bonusPotenza, double costo) {
        if (this.costoTotale + costo <= this.budgetMassimo) {
            this.potenzaCalcolo += bonusPotenza;
            this.costoTotale += costo;
            return true;
        }
        return false; // Budget superato
    }

    // POLIMORFISMO (Metodo Astratto): ogni sottoclasse dovrà implementarlo a modo suo
    public abstract String eseguiBenchmark();

    // Metodo standard che verrà sovrascritto (Override) dalle sottoclassi
    public String getSchedaTecnica() {
        return "Dispositivo: " + modello + " | Costo: €" + costoTotale + "/" + budgetMassimo;
    }
}

// ============================================================================
// 2. SOTTOCLASSE 1: COMPUTER (Ereditarietà con 'extends')
// ============================================================================
class Computer extends Dispositivo {
    private boolean haSchedaVideoDedicata;

    public Computer(String modello, double budgetMassimo, boolean haSchedaVideoDedicata) {
        // SUPER: richiama il costruttore della superclasse Dispositivo
        super(modello, budgetMassimo);
        this.haSchedaVideoDedicata = haSchedaVideoDedicata;
        if (haSchedaVideoDedicata) {
            this.potenzaCalcolo += 40; // Uso di 'protected' della superclasse
            this.costoTotale += 250.0;
        }
    }

    // POLIMORFISMO (Override): comportamento specifico per il Computer
    @Override
    public String eseguiBenchmark() {
        int punteggio = potenzaCalcolo * (haSchedaVideoDedicata ? 3 : 2);
        return "[BENCHMARK PC] Rendering 3D e Calcolo Multi-Core: " + punteggio + " punti!";
    }

    @Override
    public String getSchedaTecnica() {
        // SUPER: richiama il metodo della superclasse e aggiunge dettagli specifici
        return super.getSchedaTecnica() + " | GPU Dedicata: " + (haSchedaVideoDedicata ? "Sì" : "No");
    }
}

// ============================================================================
// 3. SOTTOCLASSE 2: TABLET (Ereditarietà con 'extends')
// ============================================================================
class Tablet extends Dispositivo {
    private boolean supportoPenna;

    public Tablet(String modello, double budgetMassimo, boolean supportoPenna) {
        super(modello, budgetMassimo); // Chiama costruttore Dispositivo
        this.supportoPenna = supportoPenna;
        this.potenzaCalcolo += 15;
        this.costoTotale += (supportoPenna ? 80.0 : 30.0);
    }

    // POLIMORFISMO (Override): comportamento specifico per il Tablet
    @Override
    public String eseguiBenchmark() {
        int punteggio = potenzaCalcolo + (supportoPenna ? 25 : 10);
        return "[BENCHMARK TABLET] Fluidità Touch e Grafica Vettoriale: " + punteggio + " punti!";
    }

    @Override
    public String getSchedaTecnica() {
        return super.getSchedaTecnica() + " | Stylus Pen: " + (supportoPenna ? "Inclusa" : "No");
    }
}

// ============================================================================
// 4. SOTTOCLASSE 3: SMARTPHONE (Ereditarietà con 'extends')
// ============================================================================
class Smartphone extends Dispositivo {
    private boolean modulo5G;

    public Smartphone(String modello, double budgetMassimo, boolean modulo5G) {
        super(modello, budgetMassimo);
        this.modulo5G = modulo5G;
        this.potenzaCalcolo += 20;
        this.costoTotale += (modulo5G ? 100.0 : 40.0);
    }

    // POLIMORFISMO (Override): comportamento specifico per lo Smartphone
    @Override
    public String eseguiBenchmark() {
        int punteggio = potenzaCalcolo + (modulo5G ? 35 : 15);
        return "[BENCHMARK SMARTPHONE] Efficienza Energetica e Rete: " + punteggio + " punti!";
    }

    @Override
    public String getSchedaTecnica() {
        return super.getSchedaTecnica() + " | Connettività: " + (modulo5G ? "5G Ultra" : "4G LTE");
    }
}

// ============================================================================
// 5. INTERFACCIA GRAFICA (GUI) E GESTIONE EVENTI
// ============================================================================
public class Creatorehardware extends JFrame {
    // Riferimento polimorfico alla superclasse (può contenere PC, Tablet o Smartphone)
    private Dispositivo dispositivoCorrente;
    private ArrayList<Dispositivo> inventarioCreazioni;

    // Componenti grafici (JTextField, JComboBox, JTextArea, JLabel)
    private JTextField txtNomeModello;
    private JComboBox<String> cmbTipoDispositivo;
    private JCheckBox chkExtra;
    private JTextArea areaLog;
    private JLabel lblStatoDispositivo;
    private JLabel lblPunteggioGioco;
    private int puntiEsperienza = 0;

    public Creatorehardware() {
        inventarioCreazioni = new ArrayList<>();

        // Impostazioni base della finestra grafica
        setTitle("Creatore di Dispositivi Hardware - Java Edition");
        setSize(740, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centra la finestra sullo schermo
        setLayout(new BorderLayout(10, 10)); // Layout diviso in Nord, Centro, Sud

        // --- PANNELLO SUPERIORE: Creazione Nuovo Dispositivo ---
        JPanel panelCreazione = new JPanel(new GridLayout(4, 2, 5, 5));
        panelCreazione.setBorder(BorderFactory.createTitledBorder("1. Configura Nuova Scheda Madre"));

        panelCreazione.add(new JLabel("Nome Modello:"));
        txtNomeModello = new JTextField("Proto-X1");
        panelCreazione.add(txtNomeModello);

        panelCreazione.add(new JLabel("Categoria Dispositivo:"));
        String[] tipi = {"Computer (Budget €1000)", "Tablet (Budget €600)", "Smartphone (Budget €500)"};
        cmbTipoDispositivo = new JComboBox<>(tipi);
        panelCreazione.add(cmbTipoDispositivo);

        panelCreazione.add(new JLabel("Modulo Extra (GPU / Penna / 5G):"));
        chkExtra = new JCheckBox("Includi modulo avanzato");
        panelCreazione.add(chkExtra);

        JButton btnCrea = new JButton("Assembla Telaio Base");
        panelCreazione.add(btnCrea);

        lblPunteggioGioco = new JLabel("XP Ingegnere: 0 pt", SwingConstants.CENTER);
        lblPunteggioGioco.setFont(new Font("Arial", Font.BOLD, 14));
        lblPunteggioGioco.setForeground(new Color(0, 102, 204));
        panelCreazione.add(lblPunteggioGioco);

        add(panelCreazione, BorderLayout.NORTH);

        // --- PANNELLO CENTRALE: Aggiunta Componenti & Console ---
        JPanel panelCentro = new JPanel(new BorderLayout(5, 5));
        
        JPanel panelComponenti = new JPanel(new FlowLayout());
        panelComponenti.setBorder(BorderFactory.createTitledBorder("2. Installa Componenti Hardware"));
        
        JButton btnCpu = new JButton("+ CPU Potenziata (+30 Potenza | €150)");
        JButton btnRam = new JButton("+ RAM 16GB (+15 Potenza | €80)");
        JButton btnSsd = new JButton("+ SSD NVMe (+10 Potenza | €60)");
        
        panelComponenti.add(btnCpu);
        panelComponenti.add(btnRam);
        panelComponenti.add(btnSsd);

        areaLog = new JTextArea();
        areaLog.setEditable(false);
        areaLog.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(areaLog);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Console di Sistema & Output Polimorfico"));

        panelCentro.add(panelComponenti, BorderLayout.NORTH);
        panelCentro.add(scrollPane, BorderLayout.CENTER);
        add(panelCentro, BorderLayout.CENTER);

        // --- PANNELLO INFERIORE: Stato, Benchmark e Reset ---
        JPanel panelSud = new JPanel(new BorderLayout(5, 5));
        panelSud.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));

        lblStatoDispositivo = new JLabel("Nessun dispositivo sul banco da lavoro.");
        lblStatoDispositivo.setFont(new Font("Arial", Font.BOLD, 12));
        
        // Pannello per raggruppare i pulsanti Benchmark e Reset a destra
        JPanel panelAzioniSud = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));

        JButton btnReset = new JButton("Pulisci / Ricomincia");
        btnReset.setBackground(new Color(204, 51, 51));
        btnReset.setForeground(Color.WHITE);

        JButton btnBenchmark = new JButton("3. Esegui Benchmark (Polimorfismo)");
        btnBenchmark.setBackground(new Color(46, 139, 87));
        btnBenchmark.setForeground(Color.WHITE);

        panelAzioniSud.add(btnReset);
        panelAzioniSud.add(btnBenchmark);

        panelSud.add(lblStatoDispositivo, BorderLayout.CENTER);
        panelSud.add(panelAzioniSud, BorderLayout.EAST);
        add(panelSud, BorderLayout.SOUTH);

        // ====================================================================
        // GESTIONE EVENTI (ActionListener per i click sui pulsanti)
        // ====================================================================

        // EVENTO 1: Click su "Assembla Telaio Base"
        btnCrea.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nome = txtNomeModello.getText().trim();
                if (nome.isEmpty()) nome = "Dispositivo-Anonimo";
                int scelta = cmbTipoDispositivo.getSelectedIndex();
                boolean extra = chkExtra.isSelected();

                // POLIMORFISMO DI ASSEGNAZIONE: la variabile 'dispositivoCorrente' (tipo Dispositivo)
                // assume la forma concreta di Computer, Tablet o Smartphone.
                if (scelta == 0) {
                    dispositivoCorrente = new Computer(nome, 1000.0, extra);
                } else if (scelta == 1) {
                    dispositivoCorrente = new Tablet(nome, 600.0, extra);
                } else {
                    dispositivoCorrente = new Smartphone(nome, 500.0, extra);
                }

                inventarioCreazioni.add(dispositivoCorrente);
                aggiornaInterfaccia();
                scriviLog("Creato nuovo telaio: " + dispositivoCorrente.getSchedaTecnica());
            }
        });

        // EVENTO 2: Click sui pulsanti dei componenti (uso di Lambda Expression)
        btnCpu.addActionListener(e -> aggiungiPezzo("CPU Octa-Core", 30, 150.0));
        btnRam.addActionListener(e -> aggiungiPezzo("Modulo RAM DDR5", 15, 80.0));
        btnSsd.addActionListener(e -> aggiungiPezzo("Disco SSD NVMe", 10, 60.0));

        // EVENTO 3: Click su "Esegui Benchmark"
        btnBenchmark.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (dispositivoCorrente == null) {
                    JOptionPane.showMessageDialog(null, "Crea prima un dispositivo!", "Attenzione", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                // CHIAMATA POLIMORFICA: Java esegue automaticamente il metodo eseguiBenchmark()
                // della sottoclasse corretta (Computer, Tablet o Smartphone) a runtime.
                String risultato = dispositivoCorrente.eseguiBenchmark();
                puntiEsperienza += dispositivoCorrente.getPotenzaCalcolo();
                lblPunteggioGioco.setText("XP Ingegnere: " + puntiEsperienza + " pt");
                scriviLog(risultato + " (+XP guadagnati!)");
            }
        });

        // EVENTO 4: Click su "Pulisci / Ricomincia"
        btnReset.addActionListener(e -> ricominciaDaCapo());
    }

    // Metodo per pulire la console e resettare tutto lo stato del gioco
    private void ricominciaDaCapo() {
        dispositivoCorrente = null;
        inventarioCreazioni.clear();
        puntiEsperienza = 0;

        txtNomeModello.setText("Proto-X1");
        cmbTipoDispositivo.setSelectedIndex(0);
        chkExtra.setSelected(false);

        areaLog.setText(""); // Pulisce tutto l'output della console
        lblStatoDispositivo.setText("Nessun dispositivo sul banco da lavoro.");
        lblPunteggioGioco.setText("XP Ingegnere: 0 pt");
    }

    // Metodo di supporto per gestire l'aggiunta di hardware
    private void aggiungiPezzo(String nomePezzo, int potenza, double costo) {
        if (dispositivoCorrente == null) {
            JOptionPane.showMessageDialog(this, "Assembla prima un telaio base!", "Errore", JOptionPane.ERROR_MESSAGE);
            return;
        }
        boolean successo = dispositivoCorrente.installaComponente(nomePezzo, potenza, costo);
        if (successo) {
            scriviLog("Installato: " + nomePezzo + " | Potenza attuale: " + dispositivoCorrente.getPotenzaCalcolo());
            aggiornaInterfaccia();
        } else {
            scriviLog("ERRORE BUDGET: Impossibile installare " + nomePezzo + " (Superato €" + dispositivoCorrente.getBudgetMassimo() + ")");
        }
    }

    private void aggiornaInterfaccia() {
        if (dispositivoCorrente != null) {
            lblStatoDispositivo.setText(dispositivoCorrente.getSchedaTecnica() + " | Potenza: " + dispositivoCorrente.getPotenzaCalcolo());
        }
    }

    private void scriviLog(String messaggio) {
        areaLog.append("> " + messaggio + "\n");
    }

    // Metodo Main per avviare l'applicazione grafica
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Creatorehardware().setVisible(true);
        });
    }
}