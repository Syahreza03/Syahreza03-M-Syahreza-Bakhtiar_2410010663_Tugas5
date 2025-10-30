package aplikasipenghitungkata;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class PenghitungKataFrame extends JFrame {
    private JTextArea textArea;
    private JLabel lblKata, lblKarakter, lblKalimat, lblParagraf, lblPencarian;
    private JTextField tfCari;
    private JButton btnHitung, btnSimpan, btnCari;
    private int jumlahKata, jumlahKarakter, jumlahKalimat, jumlahParagraf;

    public PenghitungKataFrame() {
        setTitle("Tugas 5 - Aplikasi Penghitung Kata");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        addListeners();
    }

    private void initUI() {
        Color bg = new Color(247, 249, 255);
        getContentPane().setBackground(bg);
        setLayout(new BorderLayout(10, 10));

        textArea = new JTextArea(10, 50);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(textArea);
        scroll.setBorder(BorderFactory.createTitledBorder("Masukkan teks di bawah ini"));

        JPanel panelInfo = new JPanel(new GridLayout(5, 1, 5, 5));
        lblKata = new JLabel("Jumlah Kata: 0");
        lblKarakter = new JLabel("Jumlah Karakter: 0");
        lblKalimat = new JLabel("Jumlah Kalimat: 0");
        lblParagraf = new JLabel("Jumlah Paragraf: 0");
        lblPencarian = new JLabel("Kemunculan Kata Dicari: 0");
        panelInfo.add(lblKata);
        panelInfo.add(lblKarakter);
        panelInfo.add(lblKalimat);
        panelInfo.add(lblParagraf);
        panelInfo.add(lblPencarian);
        panelInfo.setBackground(bg);
        panelInfo.setBorder(BorderFactory.createTitledBorder("Hasil Perhitungan"));


        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnHitung = new JButton("Hitung");
        btnSimpan = new JButton("Simpan ke File");
        tfCari = new JTextField(15);
        btnCari = new JButton("Cari Kata");
        panelTombol.add(btnHitung);
        panelTombol.add(new JLabel("Cari Kata:"));
        panelTombol.add(tfCari);
        panelTombol.add(btnCari);
        panelTombol.add(btnSimpan);


        JLabel lblIdentitas = new JLabel("M. Syahreza Bakhtiar - 2410010663", SwingConstants.CENTER);
        lblIdentitas.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblIdentitas.setForeground(Color.BLUE);


        add(scroll, BorderLayout.CENTER);
        add(panelInfo, BorderLayout.EAST);
        add(panelTombol, BorderLayout.SOUTH);
        add(lblIdentitas, BorderLayout.PAGE_END);
    }

    private void addListeners() {

        btnHitung.addActionListener(e -> hitungSemua());


        btnSimpan.addActionListener(e -> simpanKeFile());


        btnCari.addActionListener(e -> cariKata());


        textArea.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { hitungSemua(); }
            public void removeUpdate(DocumentEvent e) { hitungSemua(); }
            public void changedUpdate(DocumentEvent e) { hitungSemua(); }
        });
    }


    private void hitungSemua() {
        String teks = textArea.getText().trim();
        

        jumlahKarakter = teks.length();


        if (teks.isEmpty()) {
            jumlahKata = 0;
            jumlahKalimat = 0;
            jumlahParagraf = 0;
        } else {
            String[] kata = teks.split("\\s+");
            jumlahKata = kata.length;


            String[] kalimat = teks.split("[.!?]+");
            jumlahKalimat = (int) java.util.Arrays.stream(kalimat)
                    .filter(s -> !s.trim().isEmpty()).count();


            String[] paragraf = teks.split("(\\r?\\n){2,}");
            jumlahParagraf = (int) java.util.Arrays.stream(paragraf)
                    .filter(s -> !s.trim().isEmpty()).count();
        }


        lblKata.setText("Jumlah Kata: " + jumlahKata);
        lblKarakter.setText("Jumlah Karakter: " + jumlahKarakter);
        lblKalimat.setText("Jumlah Kalimat: " + jumlahKalimat);
        lblParagraf.setText("Jumlah Paragraf: " + jumlahParagraf);
    }

    private void cariKata() {
        String teks = textArea.getText().toLowerCase();
        String dicari = tfCari.getText().trim().toLowerCase();

        if (dicari.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan kata yang ingin dicari!");
            return;
        }

        int count = 0;
        int index = 0;
        while ((index = teks.indexOf(dicari, index)) != -1) {
            count++;
            index += dicari.length();
        }

        lblPencarian.setText("Kemunculan Kata Dicari: " + count);
    }


    private void simpanKeFile() {
        try {
            FileWriter writer = new FileWriter("hasil_penghitung_kata.txt");
            writer.write("=== Hasil Penghitungan Kata ===\n");
            writer.write("Jumlah Kata: " + jumlahKata + "\n");
            writer.write("Jumlah Karakter: " + jumlahKarakter + "\n");
            writer.write("Jumlah Kalimat: " + jumlahKalimat + "\n");
            writer.write("Jumlah Paragraf: " + jumlahParagraf + "\n");
            writer.write("\n=== Teks Asli ===\n");
            writer.write(textArea.getText());
            writer.close();

            JOptionPane.showMessageDialog(this, "Hasil berhasil disimpan ke hasil_penghitung_kata.txt");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PenghitungKataFrame().setVisible(true));
    }
}
