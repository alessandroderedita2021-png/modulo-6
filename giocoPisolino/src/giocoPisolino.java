import javax.swing.*; // Importa i componenti per la finestra (JFrame, JPanel, JTextField)
import java.awt.*;    // Importa gli strumenti per il disegno e il layout
import java.awt.event.KeyAdapter; // Serve per "ascoltare" i tasti premuti
import java.awt.event.KeyEvent;   // Serve per identificare i tasti specifici (Invio, Spazio)

public class GiocoPisolino extends JPanel { // Definisce la classe principale come un pannello
    private String messaggio = "Benvenuto! Scrivi 'dormi' o 'sveglia' e premi Invio."; // Testo mostrato a schermo
    private JTextField campoInput; // La casella dove l'utente scrive i comandi

    public GiocoPisolino() { // Costruttore: prepara il gioco quando viene avviato
        setPreferredSize(new Dimension(500, 300)); // Imposta la larghezza (500) e l'altezza (300) della finestra
        setLayout(new FlowLayout()); // Organizza gli elementi (testo e casella) in fila

        campoInput = new JTextField(15); // Crea la casella di testo lunga circa 15 caratteri
        add(new JLabel("Comando:")); // Aggiunge l'etichetta "Comando:" davanti alla casella
        add(campoInput); // Inserisce la casella di testo nel pannello

        // Aggiunge un ascoltatore per capire quando l'utente preme i tasti dentro la casella
        campoInput.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) { // Metodo che si attiva a ogni tasto premuto
                
                // 1. GESTIONE TASTO SPAZIO (Reset)
                if (e.getKeyCode() == KeyEvent.VK_SPACE) { 
                    messaggio = "Sistema Resettato. Scrivi un comando."; // Messaggio di reset
                    campoInput.setText(""); // Pulisce la casella di testo
                } 
                
                // 2. GESTIONE TASTO INVIO (Esecuzione comandi)
                else if (e.getKeyCode() == KeyEvent.VK_ENTER) { 
                    String testoScritto = campoInput.getText().toLowerCase().trim(); // Legge il testo, 
                    // lo mette in minuscolo e toglie spazi extra

                    if (testoScritto.equals("dormi")) { // Se l'utente ha scritto "dormi"
                        messaggio = "Devito sta dormendo (0)"; // Aggiorna il messaggio allo stato 0
                    } 
                    else if (testoScritto.equals("sveglia")) { // Se l'utente ha scritto "sveglia"
                        messaggio = "Devito è sveglio (1)"; // Aggiorna il messaggio allo stato 1
                    }
                    
                    campoInput.setText(""); // Pulisce la casella dopo aver premuto Invio
                }
                
                repaint(); // Chiede a Java di rinfrescare la finestra per mostrare i cambiamenti grafici
            }
        });
    }

    @Override // Indica che stiamo personalizzando un metodo già esistente della libreria Java
    protected void paintComponent(Graphics g) { // Metodo che si occupa di disegnare graficamente il testo
        super.paintComponent(g); // Pulisce i disegni precedenti
        g.setFont(new Font("Arial", Font.BOLD, 20)); // Sceglie il tipo di carattere, lo stile grassetto e la dimensione 20
        g.drawString(messaggio, 50, 150); // Disegna fisicamente la variabile 'messaggio' alle coordinate X=50 e Y=150
    }

    public static void main(String[] args) { // Punto di inizio ufficiale del programma Java
        JFrame finestra = new JFrame("Il Gioco del Pisolino"); // Crea la cornice esterna della finestra
        GiocoPisolino contenuto = new GiocoPisolino(); // Crea un'istanza del nostro pannello di gioco
        
        finestra.add(contenuto); // Inserisce il pannello dentro la cornice della finestra
        finestra.pack(); // Stringe la finestra attorno al contenuto (basandosi sulla Dimension impostata prima)
        finestra.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Chiude definitivamente il programma quando premi la X
        finestra.setLocationRelativeTo(null); // Fa apparire la finestra al centro dello schermo
        finestra.setVisible(true); // Rende la finestra visibile all'utente
    }