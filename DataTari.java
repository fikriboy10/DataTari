import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.List;
import java.text.NumberFormat;
import java.util.Locale;


class RiwayatHarian implements Serializable {
    private static final long serialVersionUID = 1L;
    private LocalDate tanggal;
    private int totalPeserta;
    private int pesertaAktif;
    private int totalMentor;
    private int totalKonsumsi;
    private int totalProperti;
    private double biayaKonsumsi;
    private double biayaProperti;
    private double totalBiaya;
    
    public RiwayatHarian(LocalDate tanggal, int totalPeserta, int pesertaAktif, 
                        int totalMentor, int totalKonsumsi, int totalProperti,
                        double biayaKonsumsi, double biayaProperti) {
        this.tanggal = tanggal;
        this.totalPeserta = totalPeserta;
        this.pesertaAktif = pesertaAktif;
        this.totalMentor = totalMentor;
        this.totalKonsumsi = totalKonsumsi;
        this.totalProperti = totalProperti;
        this.biayaKonsumsi = biayaKonsumsi;
        this.biayaProperti = biayaProperti;
        this.totalBiaya = biayaKonsumsi + biayaProperti;
    }
    
    public LocalDate getTanggal() { return tanggal; }
    public int getTotalPeserta() { return totalPeserta; }
    public int getPesertaAktif() { return pesertaAktif; }
    public int getTotalMentor() { return totalMentor; }
    public int getTotalKonsumsi() { return totalKonsumsi; }
    public int getTotalProperti() { return totalProperti; }
    public double getBiayaKonsumsi() { return biayaKonsumsi; }
    public double getBiayaProperti() { return biayaProperti; }
    public double getTotalBiaya() { return totalBiaya; }
    
    public Object[] toTableRow() {
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return new Object[]{
            tanggal.format(formatter),
            totalPeserta,
            pesertaAktif,
            totalMentor,
            totalKonsumsi,
            totalProperti,
            currencyFormat.format(biayaKonsumsi),
            currencyFormat.format(biayaProperti),
            currencyFormat.format(totalBiaya)
        };
    }
}


class Peserta implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String nama;
    private String nim;
    private String fakultas;
    private String prodi;
    private String tingkat;
    private String formatPeserta;
    private LocalDate tanggalDaftar;
    private boolean aktif;
    
    public Peserta(String id, String nama, String nim, String fakultas, String prodi, 
                   String tingkat, String formatPeserta, LocalDate tanggalDaftar) {
        this.id = id;
        this.nama = nama;
        this.nim = nim;
        this.fakultas = fakultas;
        this.prodi = prodi;
        this.tingkat = tingkat;
        this.formatPeserta = formatPeserta;
        this.tanggalDaftar = tanggalDaftar;
        this.aktif = true;
    }
    
    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getNim() { return nim; }
    public String getFakultas() { return fakultas; }
    public String getProdi() { return prodi; }
    public String getTingkat() { return tingkat; }
    public String getFormatPeserta() { return formatPeserta; }
    public LocalDate getTanggalDaftar() { return tanggalDaftar; }
    public boolean isAktif() { return aktif; }
    public void setAktif(boolean aktif) { this.aktif = aktif; }
    public void setNama(String nama) { this.nama = nama; }
    public void setNim(String nim) { this.nim = nim; }
    public void setFakultas(String fakultas) { this.fakultas = fakultas; }
    public void setProdi(String prodi) { this.prodi = prodi; }
    public void setTingkat(String tingkat) { this.tingkat = tingkat; }
    public void setFormatPeserta(String formatPeserta) { this.formatPeserta = formatPeserta; }
    public void setTanggalDaftar(LocalDate tanggalDaftar) { this.tanggalDaftar = tanggalDaftar; }
    
    public Object[] toTableRow() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return new Object[]{id, nama, nim, fakultas, prodi, tingkat, formatPeserta, 
                          tanggalDaftar.format(formatter), aktif ? "AKTIF" : "TIDAK AKTIF"};
    }
}


class Mentor implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String nama;
    private String nim;
    private String fakultas;
    private String prodi;
    private String tingkat;
    
    public Mentor(String id, String nama, String nim, String fakultas, String prodi, String tingkat) {
        this.id = id;
        this.nama = nama;
        this.nim = nim;
        this.fakultas = fakultas;
        this.prodi = prodi;
        this.tingkat = tingkat;
    }
    
    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getNim() { return nim; }
    public String getFakultas() { return fakultas; }
    public String getProdi() { return prodi; }
    public String getTingkat() { return tingkat; }
    public void setNama(String nama) { this.nama = nama; }
    public void setNim(String nim) { this.nim = nim; }
    public void setFakultas(String fakultas) { this.fakultas = fakultas; }
    public void setProdi(String prodi) { this.prodi = prodi; }
    public void setTingkat(String tingkat) { this.tingkat = tingkat; }
    
    public Object[] toTableRow() {
        return new Object[]{id, nama, nim, fakultas, prodi, tingkat};
    }
}


class Konsumsi implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String kategori;
    private String jenisKonsumsi;
    private int jumlah;
    private double hargaSatuan;
    private LocalDate tanggal;
    
    public Konsumsi(String id, String kategori, String jenisKonsumsi, int jumlah, 
                   double hargaSatuan, LocalDate tanggal) {
        this.id = id;
        this.kategori = kategori;
        this.jenisKonsumsi = jenisKonsumsi;
        this.jumlah = jumlah;
        this.hargaSatuan = hargaSatuan;
        this.tanggal = tanggal;
    }
    
    public double getBiaya() { return jumlah * hargaSatuan; }
    public double getHargaSatuan() { return hargaSatuan; }
    public void setHargaSatuan(double hargaSatuan) { this.hargaSatuan = hargaSatuan; }
    public String getId() { return id; }
    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }
    public String getJenisKonsumsi() { return jenisKonsumsi; }
    public void setJenisKonsumsi(String jenisKonsumsi) { this.jenisKonsumsi = jenisKonsumsi; }
    public int getJumlah() { return jumlah; }
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }
    public LocalDate getTanggal() { return tanggal; }
    public void setTanggal(LocalDate tanggal) { this.tanggal = tanggal; }
    
    public Object[] toTableRow() {
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return new Object[]{
            id, kategori, jenisKonsumsi, jumlah, 
            currencyFormat.format(hargaSatuan),
            currencyFormat.format(getBiaya()),
            tanggal.format(formatter)
        };
    }
}


class Properti implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String namaBarang;
    private int jumlah;
    private String kondisi;
    private double hargaSatuan;
    
    public Properti(String id, String namaBarang, int jumlah, String kondisi, double hargaSatuan) {
        this.id = id;
        this.namaBarang = namaBarang;
        this.jumlah = jumlah;
        this.kondisi = kondisi;
        this.hargaSatuan = hargaSatuan;
    }
    
    public double getBiaya() { return jumlah * hargaSatuan; }
    public double getHargaSatuan() { return hargaSatuan; }
    public void setHargaSatuan(double hargaSatuan) { this.hargaSatuan = hargaSatuan; }
    public String getId() { return id; }
    public String getNamaBarang() { return namaBarang; }
    public void setNamaBarang(String namaBarang) { this.namaBarang = namaBarang; }
    public int getJumlah() { return jumlah; }
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }
    public String getKondisi() { return kondisi; }
    public void setKondisi(String kondisi) { this.kondisi = kondisi; }
    
    public Object[] toTableRow() {
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        return new Object[]{
            id, namaBarang, jumlah, kondisi, 
            currencyFormat.format(hargaSatuan),
            currencyFormat.format(getBiaya())
        };
    }
}


public class DataTari extends JFrame {
    private List<Peserta> dataPeserta = new ArrayList<>();
    private List<Mentor> dataMentor = new ArrayList<>();
    private List<Konsumsi> dataKonsumsi = new ArrayList<>();
    private List<Properti> dataProperti = new ArrayList<>();
    private List<RiwayatHarian> dataRiwayat = new ArrayList<>();
    
    private JTabbedPane tabbedPane;
    private static final String DATA_FILE = "data_pelatihan.dat";
    private static final String RIWAYAT_FILE = "riwayat_harian.dat";
    private static LocalDate lastSaveDate = null;
    
    private Map<String, String[]> fakultasProdiMap = new LinkedHashMap<>();
    
   
    private DefaultTableModel pesertaTableModel, mentorTableModel, konsumsiTableModel, propertiTableModel;
    private JTable pesertaTable, mentorTable, konsumsiTable, propertiTable;
    
    private void initFakultasProdi() {
        fakultasProdiMap.put("FKIP", new String[]{
            "Pendidikan Bahasa Indonesia", "Pendidikan Bahasa Inggris", 
            "Pendidikan Biologi", "Pendidikan Akuntansi", "Pendidikan Sejarah", 
            "Pendidikan Jasmani", "Pendidikan Matematika"
        });
        fakultasProdiMap.put("FISIP", new String[]{"Administrasi Publik", "Ilmu Pemerintahan"});
        fakultasProdiMap.put("FE", new String[]{"Manajemen", "Akuntansi"});
        fakultasProdiMap.put("FT", new String[]{"Teknik Sipil", "Teknik Industri", "Teknik Mesin", "Sistem Informasi"});
        fakultasProdiMap.put("FIKES", new String[]{"Keperawatan", "Kebidanan"});
        fakultasProdiMap.put("FH", new String[]{"Hukum (Ilmu Hukum)"});
        fakultasProdiMap.put("FAPERTA", new String[]{"Agribisnis"});
    }
    
    public DataTari() {
        initFakultasProdi();
        loadData();
        checkDayReset();
        
        setTitle("Aplikasi Manajemen Pelatihan");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                confirmExit();
            }
        });
        
        
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem saveItem = new JMenuItem("Simpan Data");
        JMenuItem exitItem = new JMenuItem("Keluar");
        
        saveItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveData();
                JOptionPane.showMessageDialog(DataTari.this, "Data berhasil disimpan!");
            }
        });
        
        exitItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                confirmExit();
            }
        });
        
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("Tentang");
        aboutItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(DataTari.this,
                    "Aplikasi Manajemen Pelatihan\nVersi 2.0\n© 2024",
                    "Tentang Aplikasi", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        helpMenu.add(aboutItem);
        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);
        
        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("👥 Peserta", createPesertaPanel());
        tabbedPane.addTab("🎓 Mentor", createMentorPanel());
        tabbedPane.addTab("🍽️ Konsumsi", createKonsumsiPanel());
        tabbedPane.addTab("📦 Properti", createPropertiPanel());
        tabbedPane.addTab("📊 Laporan Hari Ini", createLaporanPanel());
        
        add(tabbedPane);
        setVisible(true);
    }
    
    private void checkDayReset() {
        LocalDate today = LocalDate.now();
        
        
        if (lastSaveDate == null) {
            lastSaveDate = today;
            return;
        }
        
        
        if (!today.equals(lastSaveDate)) {
            
            saveDailyHistory();
            
           
            resetDayDataAuto();
            
            
            lastSaveDate = today;
            saveData();
            
            JOptionPane.showMessageDialog(this, 
                "Hari telah berganti! Data konsumsi dan properti telah direset.",
                "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void saveDailyHistory() {
        int pesertaAktif = 0;
        for (Peserta p : dataPeserta) {
            if (p.isAktif()) pesertaAktif++;
        }
        
        double biayaKonsumsi = 0;
        for (Konsumsi k : dataKonsumsi) {
            biayaKonsumsi += k.getBiaya();
        }
        
        double biayaProperti = 0;
        for (Properti p : dataProperti) {
            biayaProperti += p.getBiaya();
        }
        
        RiwayatHarian riwayat = new RiwayatHarian(
            LocalDate.now().minusDays(1), 
            dataPeserta.size(),
            pesertaAktif,
            dataMentor.size(),
            dataKonsumsi.size(),
            dataProperti.size(),
            biayaKonsumsi,
            biayaProperti
        );
        
        dataRiwayat.add(riwayat);
    }
    
    private void resetDayDataAuto() {
        saveDailyHistory();
        dataKonsumsi.clear();
        dataProperti.clear();
        
        if (konsumsiTableModel != null) konsumsiTableModel.setRowCount(0);
        if (propertiTableModel != null) propertiTableModel.setRowCount(0);
        
        saveData();
    }
    
    private void confirmExit() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Apakah Anda yakin ingin keluar? Semua data akan disimpan.",
            "Konfirmasi Keluar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            saveData();
            System.exit(0);
        }
    }
    
   
    @SuppressWarnings("unchecked")
    private void loadData() {
        
        File file = new File(DATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
                dataPeserta = (List<Peserta>) ois.readObject();
                dataMentor = (List<Mentor>) ois.readObject();
                dataKonsumsi = (List<Konsumsi>) ois.readObject();
                dataProperti = (List<Properti>) ois.readObject();
                
                try {
                    lastSaveDate = (LocalDate) ois.readObject();
                } catch (Exception e) {
                    lastSaveDate = LocalDate.now();
                }
                
                System.out.println("Data berhasil dimuat!");
            } catch (Exception e) {
                System.out.println("Error saat memuat data: " + e.getMessage());
            }
        }
        
        
        File riwayatFile = new File(RIWAYAT_FILE);
        if (riwayatFile.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(RIWAYAT_FILE))) {
                dataRiwayat = (List<RiwayatHarian>) ois.readObject();
                System.out.println("Riwayat berhasil dimuat! Total: " + dataRiwayat.size() + " hari");
            } catch (Exception e) {
                System.out.println("Error saat memuat riwayat: " + e.getMessage());
            }
        }
    }
    
    private void saveData() {
       
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(dataPeserta);
            oos.writeObject(dataMentor);
            oos.writeObject(dataKonsumsi);
            oos.writeObject(dataProperti);
            oos.writeObject(LocalDate.now()); 
            System.out.println("Data berhasil disimpan!");
        } catch (Exception e) {
            System.out.println("Error saat menyimpan data: " + e.getMessage());
        }
        
       
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(RIWAYAT_FILE))) {
            oos.writeObject(dataRiwayat);
            System.out.println("Riwayat berhasil disimpan!");
        } catch (Exception e) {
            System.out.println("Error saat menyimpan riwayat: " + e.getMessage());
        }
    }
    
    
    private JPanel createPesertaPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        
        JPanel formPanel = new JPanel(new GridLayout(9, 2, 5, 5));
        
        JTextField txtNama = new JTextField();
        JTextField txtNim = new JTextField();
        JComboBox<String> cmbFakultas = new JComboBox<>(fakultasProdiMap.keySet().toArray(new String[0]));
        JComboBox<String> cmbProdi = new JComboBox<>();
        JComboBox<String> cmbTingkat = new JComboBox<>(new String[]{"1", "2", "3", "4"});
        JComboBox<String> cmbFormat = new JComboBox<>(new String[]{"Mahasiswa"});
        JTextField txtTanggal = new JTextField(LocalDate.now().toString());
        
        cmbFakultas.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedFakultas = (String) cmbFakultas.getSelectedItem();
                cmbProdi.removeAllItems();
                if (selectedFakultas != null) {
                    String[] prodis = fakultasProdiMap.get(selectedFakultas);
                    for (String prodi : prodis) {
                        cmbProdi.addItem(prodi);
                    }
                }
            }
        });
        
        
        if (cmbFakultas.getItemCount() > 0) {
            String firstFakultas = cmbFakultas.getItemAt(0);
            for (String prodi : fakultasProdiMap.get(firstFakultas)) {
                cmbProdi.addItem(prodi);
            }
        }
        
        formPanel.add(new JLabel("Nama:"));
        formPanel.add(txtNama);
        formPanel.add(new JLabel("NIM:"));
        formPanel.add(txtNim);
        formPanel.add(new JLabel("Fakultas:"));
        formPanel.add(cmbFakultas);
        formPanel.add(new JLabel("Program Studi:"));
        formPanel.add(cmbProdi);
        formPanel.add(new JLabel("Tingkat:"));
        formPanel.add(cmbTingkat);
        formPanel.add(new JLabel("Format Peserta:"));
        formPanel.add(cmbFormat);
        formPanel.add(new JLabel("Tanggal Hadir (yyyy-mm-dd):"));
        formPanel.add(txtTanggal);
        
        JButton btnTambah = new JButton("➕ Tambah");
        JButton btnEdit = new JButton("✏️ Edit");
        JButton btnHapus = new JButton("🗑️ Hapus");
        
        
        JPanel buttonFormPanel = new JPanel(new GridLayout(1, 3, 5, 5)); 
        buttonFormPanel.add(btnEdit);
        buttonFormPanel.add(btnHapus);
        
        
        formPanel.add(new JLabel());
        formPanel.add(buttonFormPanel);
        
        
        String[] columns = {"ID", "Nama", "NIM", "Fakultas", "Prodi", "Tingkat", "Format", "Tanggal", "Status"};
        pesertaTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        pesertaTable = new JTable(pesertaTableModel);
        JScrollPane scrollPane = new JScrollPane(pesertaTable);
        
        
        refreshPesertaTable();
        
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        
        btnTambah.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtNama.getText().trim().isEmpty() || txtNim.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(DataTari.this, "Mohon lengkapi Nama dan NIM!");
                    return;
                }
                
                try {
                    String id = "P" + String.format("%03d", dataPeserta.size() + 1);
                    LocalDate tanggal = LocalDate.parse(txtTanggal.getText());
                    Peserta peserta = new Peserta(id, txtNama.getText().trim(), txtNim.getText().trim(),
                                                 (String) cmbFakultas.getSelectedItem(),
                                                 (String) cmbProdi.getSelectedItem(),
                                                 (String) cmbTingkat.getSelectedItem(),
                                                 (String) cmbFormat.getSelectedItem(),
                                                 tanggal);
                    dataPeserta.add(peserta);
                    refreshPesertaTable();
                    
                    txtNama.setText("");
                    txtNim.setText("");
                    txtTanggal.setText(LocalDate.now().toString());
                    
                    saveData();
                    JOptionPane.showMessageDialog(DataTari.this, "✓ Peserta berhasil ditambahkan!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(DataTari.this, 
                        "Error: " + ex.getMessage() + "\nPastikan tanggal format yyyy-mm-dd");
                }
            }
        });
        
        btnEdit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selectedRow = pesertaTable.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(DataTari.this, "Pilih peserta terlebih dahulu!");
                    return;
                }
                
                String id = (String) pesertaTableModel.getValueAt(selectedRow, 0);
                final Peserta[] pesertaToEdit = new Peserta[1];
                
                for (Peserta p : dataPeserta) {
                    if (p.getId().equals(id)) {
                        pesertaToEdit[0] = p;
                        break;
                    }
                }
                
                if (pesertaToEdit[0] != null) {
                    showEditPesertaDialog(pesertaToEdit[0], selectedRow);
                }
            }
        });
        
        btnHapus.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selectedRow = pesertaTable.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(DataTari.this, "Pilih peserta terlebih dahulu!");
                    return;
                }
                
                int confirm = JOptionPane.showConfirmDialog(DataTari.this,
                    "Apakah Anda yakin ingin menghapus peserta ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    String id = (String) pesertaTableModel.getValueAt(selectedRow, 0);
                    dataPeserta.removeIf(p -> p.getId().equals(id));
                    refreshPesertaTable();
                    saveData();
                    JOptionPane.showMessageDialog(DataTari.this, "✓ Peserta berhasil dihapus!");
                }
            }
        });
        
        return panel;
    }
    
    private void showEditPesertaDialog(Peserta peserta, int tableRow) {
        JDialog editDialog = new JDialog(this, "Edit Peserta", true);
        editDialog.setSize(400, 500);
        editDialog.setLayout(new BorderLayout());
        
        JPanel editPanel = new JPanel(new GridLayout(9, 2, 5, 5));
        
        JTextField editNama = new JTextField(peserta.getNama());
        JTextField editNim = new JTextField(peserta.getNim());
        JComboBox<String> editFakultas = new JComboBox<>(fakultasProdiMap.keySet().toArray(new String[0]));
        editFakultas.setSelectedItem(peserta.getFakultas());
        JComboBox<String> editProdi = new JComboBox<>();
        
        ActionListener fakultasListener = new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                String selectedFakultas = (String) editFakultas.getSelectedItem();
                editProdi.removeAllItems();
                if (selectedFakultas != null) {
                    String[] prodis = fakultasProdiMap.get(selectedFakultas);
                    for (String prodi : prodis) {
                        editProdi.addItem(prodi);
                    }
                }
            }
        };
        editFakultas.addActionListener(fakultasListener);
        
        
        String[] prodis = fakultasProdiMap.get(peserta.getFakultas());
        for (String prodi : prodis) {
            editProdi.addItem(prodi);
        }
        editProdi.setSelectedItem(peserta.getProdi());
        
        JComboBox<String> editTingkat = new JComboBox<>(new String[]{"1", "2", "3", "4"});
        editTingkat.setSelectedItem(peserta.getTingkat());
        JComboBox<String> editFormat = new JComboBox<>(new String[]{"Mahasiswa"});
        editFormat.setSelectedItem(peserta.getFormatPeserta());
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        JTextField editTanggal = new JTextField(peserta.getTanggalDaftar().format(formatter));
        
        JComboBox<String> editStatus = new JComboBox<>(new String[]{"AKTIF", "TIDAK AKTIF"});
        editStatus.setSelectedItem(peserta.isAktif() ? "AKTIF" : "TIDAK AKTIF");
        
        editPanel.add(new JLabel("Nama:"));
        editPanel.add(editNama);
        editPanel.add(new JLabel("NIM:"));
        editPanel.add(editNim);
        editPanel.add(new JLabel("Fakultas:"));
        editPanel.add(editFakultas);
        editPanel.add(new JLabel("Prodi:"));
        editPanel.add(editProdi);
        editPanel.add(new JLabel("Tingkat:"));
        editPanel.add(editTingkat);
        editPanel.add(new JLabel("Format:"));
        editPanel.add(editFormat);
        editPanel.add(new JLabel("Tanggal (yyyy-mm-dd):"));
        editPanel.add(editTanggal);
        editPanel.add(new JLabel("Status:"));
        editPanel.add(editStatus);
        
        JButton btnSimpanEdit = new JButton("Simpan Perubahan");
        JButton btnBatal = new JButton("Batal");
        
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 5, 5));
        buttonPanel.add(btnSimpanEdit);
        buttonPanel.add(btnBatal);
        
        editDialog.add(editPanel, BorderLayout.CENTER);
        editDialog.add(buttonPanel, BorderLayout.SOUTH);
        editDialog.setLocationRelativeTo(this);
        
        
        final Peserta finalPeserta = peserta;
        final int finalTableRow = tableRow;
        
        btnSimpanEdit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                try {
                    finalPeserta.setNama(editNama.getText().trim());
                    finalPeserta.setNim(editNim.getText().trim());
                    finalPeserta.setFakultas((String) editFakultas.getSelectedItem());
                    finalPeserta.setProdi((String) editProdi.getSelectedItem());
                    finalPeserta.setTingkat((String) editTingkat.getSelectedItem());
                    finalPeserta.setFormatPeserta((String) editFormat.getSelectedItem());
                    finalPeserta.setTanggalDaftar(LocalDate.parse(editTanggal.getText()));
                    finalPeserta.setAktif(editStatus.getSelectedItem().equals("AKTIF"));
                    
                    refreshPesertaTable();
                    
                    saveData();
                    editDialog.dispose();
                    JOptionPane.showMessageDialog(AplikasiManajemenPelatihaDataTari.this, "✓ Data peserta berhasil diupdate!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(editDialog, "Error: " + ex.getMessage());
                }
            }
        });
        
        btnBatal.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                editDialog.dispose();
            }
        });
        
        editDialog.setVisible(true);
    }
    
    private void refreshPesertaTable() {
        if (pesertaTableModel != null) {
            pesertaTableModel.setRowCount(0);
            for (Peserta p : dataPeserta) {
                pesertaTableModel.addRow(p.toTableRow());
            }
        }
    }
    
    private JPanel createMentorPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 5, 5));
        
        JTextField txtNama = new JTextField();
        JTextField txtNim = new JTextField();
        JComboBox<String> cmbFakultas = new JComboBox<>(fakultasProdiMap.keySet().toArray(new String[0]));
        JComboBox<String> cmbProdi = new JComboBox<>();
        JComboBox<String> cmbTingkat = new JComboBox<>(new String[]{"1", "2", "3", "4"});
        
        cmbFakultas.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedFakultas = (String) cmbFakultas.getSelectedItem();
                cmbProdi.removeAllItems();
                if (selectedFakultas != null) {
                    String[] prodis = fakultasProdiMap.get(selectedFakultas);
                    for (String prodi : prodis) {
                        cmbProdi.addItem(prodi);
                    }
                }
            }
        });
        
        if (cmbFakultas.getItemCount() > 0) {
            String firstFakultas = cmbFakultas.getItemAt(0);
            for (String prodi : fakultasProdiMap.get(firstFakultas)) {
                cmbProdi.addItem(prodi);
            }
        }
        
        formPanel.add(new JLabel("Nama:"));
        formPanel.add(txtNama);
        formPanel.add(new JLabel("NIM:"));
        formPanel.add(txtNim);
        formPanel.add(new JLabel("Fakultas:"));
        formPanel.add(cmbFakultas);
        formPanel.add(new JLabel("Program Studi:"));
        formPanel.add(cmbProdi);
        formPanel.add(new JLabel("Tingkat:"));
        formPanel.add(cmbTingkat);
        
        JButton btnTambah = new JButton("➕ Tambah");
        JButton btnEdit = new JButton("✏️ Edit");
        JButton btnHapus = new JButton("🗑️ Hapus");
        
        JPanel buttonFormPanel = new JPanel(new GridLayout(1, 3, 5, 5)); 
        buttonFormPanel.add(btnTambah);
        buttonFormPanel.add(btnEdit);
        buttonFormPanel.add(btnHapus);
        
        formPanel.add(new JLabel());
        formPanel.add(buttonFormPanel);
        
        String[] columns = {"ID", "Nama", "NIM", "Fakultas", "Prodi", "Tingkat"};
        mentorTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        mentorTable = new JTable(mentorTableModel);
        JScrollPane scrollPane = new JScrollPane(mentorTable);
        
        refreshMentorTable();
        
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        btnTambah.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtNama.getText().trim().isEmpty() || txtNim.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(DataTari.this, "Mohon lengkapi Nama dan NIM!");
                    return;
                }
                
                String id = "M" + String.format("%03d", dataMentor.size() + 1);
                Mentor mentor = new Mentor(id, txtNama.getText().trim(), txtNim.getText().trim(),
                                          (String) cmbFakultas.getSelectedItem(),
                                          (String) cmbProdi.getSelectedItem(),
                                          (String) cmbTingkat.getSelectedItem());
                dataMentor.add(mentor);
                refreshMentorTable();
                
                txtNama.setText("");
                txtNim.setText("");
                
                saveData();
                JOptionPane.showMessageDialog(DataTari.this, "✓ Mentor berhasil ditambahkan!");
            }
        });
        
        btnEdit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selectedRow = mentorTable.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(DataTari.this, "Pilih mentor terlebih dahulu!");
                    return;
                }
                
                String id = (String) mentorTableModel.getValueAt(selectedRow, 0);
                final Mentor[] mentorToEdit = new Mentor[1];
                
                for (Mentor m : dataMentor) {
                    if (m.getId().equals(id)) {
                        mentorToEdit[0] = m;
                        break;
                    }
                }
                
                if (mentorToEdit[0] != null) {
                    showEditMentorDialog(mentorToEdit[0], selectedRow);
                }
            }
        });
        
        btnHapus.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selectedRow = mentorTable.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(DataTari.this, "Pilih mentor terlebih dahulu!");
                    return;
                }
                
                int confirm = JOptionPane.showConfirmDialog(DataTari.this,
                    "Apakah Anda yakin ingin menghapus mentor ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    String id = (String) mentorTableModel.getValueAt(selectedRow, 0);
                    dataMentor.removeIf(m -> m.getId().equals(id));
                    refreshMentorTable();
                    saveData();
                    JOptionPane.showMessageDialog(DataTari.this, "✓ Mentor berhasil dihapus!");
                }
            }
        });
        
        
        return panel;
    }
    
    private void showEditMentorDialog(Mentor mentor, int tableRow) {
        JDialog editDialog = new JDialog(this, "Edit Mentor", true);
        editDialog.setSize(400, 400);
        editDialog.setLayout(new BorderLayout());
        
        JPanel editPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        
        JTextField editNama = new JTextField(mentor.getNama());
        JTextField editNim = new JTextField(mentor.getNim());
        JComboBox<String> editFakultas = new JComboBox<>(fakultasProdiMap.keySet().toArray(new String[0]));
        editFakultas.setSelectedItem(mentor.getFakultas());
        JComboBox<String> editProdi = new JComboBox<>();
        
        ActionListener fakultasListener = new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                String selectedFakultas = (String) editFakultas.getSelectedItem();
                editProdi.removeAllItems();
                if (selectedFakultas != null) {
                    String[] prodis = fakultasProdiMap.get(selectedFakultas);
                    for (String prodi : prodis) {
                        editProdi.addItem(prodi);
                    }
                }
            }
        };
        editFakultas.addActionListener(fakultasListener);
        
       
        String[] prodis = fakultasProdiMap.get(mentor.getFakultas());
        for (String prodi : prodis) {
            editProdi.addItem(prodi);
        }
        editProdi.setSelectedItem(mentor.getProdi());
        
        JComboBox<String> editTingkat = new JComboBox<>(new String[]{"1", "2", "3", "4"});
        editTingkat.setSelectedItem(mentor.getTingkat());
        
        editPanel.add(new JLabel("Nama:"));
        editPanel.add(editNama);
        editPanel.add(new JLabel("NIM:"));
        editPanel.add(editNim);
        editPanel.add(new JLabel("Fakultas:"));
        editPanel.add(editFakultas);
        editPanel.add(new JLabel("Prodi:"));
        editPanel.add(editProdi);
        editPanel.add(new JLabel("Tingkat:"));
        editPanel.add(editTingkat);
        
        JButton btnSimpanEdit = new JButton("Simpan Perubahan");
        JButton btnBatal = new JButton("Batal");
        
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 5, 5));
        buttonPanel.add(btnSimpanEdit);
        buttonPanel.add(btnBatal);
        
        editDialog.add(editPanel, BorderLayout.CENTER);
        editDialog.add(buttonPanel, BorderLayout.SOUTH);
        editDialog.setLocationRelativeTo(this);
        
        final Mentor finalMentor = mentor;
        
        btnSimpanEdit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                finalMentor.setNama(editNama.getText().trim());
                finalMentor.setNim(editNim.getText().trim());
                finalMentor.setFakultas((String) editFakultas.getSelectedItem());
                finalMentor.setProdi((String) editProdi.getSelectedItem());
                finalMentor.setTingkat((String) editTingkat.getSelectedItem());
                
                
                refreshMentorTable();
                
                saveData();
                editDialog.dispose();
                JOptionPane.showMessageDialog(DataTari.this, "✓ Data mentor berhasil diupdate!");
            }
        });
        
        btnBatal.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                editDialog.dispose();
            }
        });
        
        editDialog.setVisible(true);
    }
    
    private void refreshMentorTable() {
        if (mentorTableModel != null) {
            mentorTableModel.setRowCount(0);
            for (Mentor m : dataMentor) {
                mentorTableModel.addRow(m.toTableRow());
            }
        }
    }
    
    
    private JPanel createKonsumsiPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel formPanel = new JPanel(new GridLayout(8, 2, 5, 5));
        
        JComboBox<String> cmbKategori = new JComboBox<>(new String[]{"Makanan", "Minuman"});
        JTextField txtJenis = new JTextField();
        JTextField txtJumlah = new JTextField();
        JTextField txtHargaSatuan = new JTextField();
        JTextField txtTanggal = new JTextField(LocalDate.now().toString());
        
        formPanel.add(new JLabel("Kategori:"));
        formPanel.add(cmbKategori);
        formPanel.add(new JLabel("Jenis Konsumsi:"));
        formPanel.add(txtJenis);
        formPanel.add(new JLabel("Jumlah:"));
        formPanel.add(txtJumlah);
        formPanel.add(new JLabel("Harga Satuan (Rp):"));
        formPanel.add(txtHargaSatuan);
        formPanel.add(new JLabel("Tanggal (yyyy-mm-dd):"));
        formPanel.add(txtTanggal);
        formPanel.add(new JLabel("Total Biaya:"));
        JLabel lblTotalBiaya = new JLabel("Rp 0");
        formPanel.add(lblTotalBiaya);
        
        
        KeyAdapter calculator = new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                try {
                    int jumlah = Integer.parseInt(txtJumlah.getText());
                    double hargaSatuan = Double.parseDouble(txtHargaSatuan.getText());
                    double total = jumlah * hargaSatuan;
                    NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
                    lblTotalBiaya.setText(currencyFormat.format(total));
                } catch (NumberFormatException ex) {
                    lblTotalBiaya.setText("Rp 0");
                }
            }
        };
        
        txtJumlah.addKeyListener(calculator);
        txtHargaSatuan.addKeyListener(calculator);
        
        JButton btnTambah = new JButton("➕ Tambah");
        JButton btnEdit = new JButton("✏️ Edit");
        JButton btnHapus = new JButton("🗑️ Hapus");
        
        
        JPanel buttonFormPanel = new JPanel(new GridLayout(1, 3, 5, 5)); 
        buttonFormPanel.add(btnTambah);
        buttonFormPanel.add(btnEdit);
        buttonFormPanel.add(btnHapus);
        
        
        formPanel.add(new JLabel());
        formPanel.add(buttonFormPanel);
        
        String[] columns = {"ID", "Kategori", "Jenis", "Jumlah", "Harga Satuan", "Total Biaya", "Tanggal"};
        konsumsiTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        konsumsiTable = new JTable(konsumsiTableModel);
        JScrollPane scrollPane = new JScrollPane(konsumsiTable);
        
        
        refreshKonsumsiTable();
        
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        btnTambah.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (txtJenis.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(DataTari.this, "Mohon isi jenis konsumsi!");
                        return;
                    }
                    
                    String id = "K" + String.format("%03d", dataKonsumsi.size() + 1);
                    int jumlah = Integer.parseInt(txtJumlah.getText());
                    double hargaSatuan = Double.parseDouble(txtHargaSatuan.getText());
                    
                    Konsumsi konsumsi = new Konsumsi(id, 
                        (String) cmbKategori.getSelectedItem(),
                        txtJenis.getText().trim(), 
                        jumlah,
                        hargaSatuan,
                        LocalDate.parse(txtTanggal.getText()));
                    dataKonsumsi.add(konsumsi);
                    refreshKonsumsiTable();
                    
                    txtJenis.setText("");
                    txtJumlah.setText("");
                    txtHargaSatuan.setText("");
                    txtTanggal.setText(LocalDate.now().toString());
                    lblTotalBiaya.setText("Rp 0");
                    
                    saveData();
                    JOptionPane.showMessageDialog(DataTari.this, "✓ Konsumsi berhasil ditambahkan!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(DataTari.this, "Jumlah dan Harga Satuan harus angka!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(DataTari.this, "Error: " + ex.getMessage());
                }
            }
        });
        
        btnEdit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selectedRow = konsumsiTable.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(DataTari.this, "Pilih data konsumsi terlebih dahulu!");
                    return;
                }
                
                String id = (String) konsumsiTableModel.getValueAt(selectedRow, 0);
                final Konsumsi[] konsumsiToEdit = new Konsumsi[1];
                
                for (Konsumsi k : dataKonsumsi) {
                    if (k.getId().equals(id)) {
                        konsumsiToEdit[0] = k;
                        break;
                    }
                }
                
                if (konsumsiToEdit[0] != null) {
                    showEditKonsumsiDialog(konsumsiToEdit[0], selectedRow);
                }
            }
        });
        
        btnHapus.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selectedRow = konsumsiTable.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(DataTari.this, "Pilih data terlebih dahulu!");
                    return;
                }
                
                int confirm = JOptionPane.showConfirmDialog(DataTari.this,
                    "Apakah Anda yakin ingin menghapus data ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    String id = (String) konsumsiTableModel.getValueAt(selectedRow, 0);
                    dataKonsumsi.removeIf(k -> k.getId().equals(id));
                    refreshKonsumsiTable();
                    saveData();
                    JOptionPane.showMessageDialog(DataTari.this, "✓ Data berhasil dihapus!");
                }
            }
        });
        
       
        
        return panel;
    }
    
    private void showEditKonsumsiDialog(Konsumsi konsumsi, int tableRow) {
        JDialog editDialog = new JDialog(this, "Edit Konsumsi", true);
        editDialog.setSize(400, 350);
        editDialog.setLayout(new BorderLayout());
        
        JPanel editPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        
        JComboBox<String> editKategori = new JComboBox<>(new String[]{"Makanan", "Minuman"});
        editKategori.setSelectedItem(konsumsi.getKategori());
        JTextField editJenis = new JTextField(konsumsi.getJenisKonsumsi());
        JTextField editJumlah = new JTextField(String.valueOf(konsumsi.getJumlah()));
        JTextField editHargaSatuan = new JTextField(String.valueOf(konsumsi.getHargaSatuan()));
        JTextField editTanggal = new JTextField(konsumsi.getTanggal().toString());
        
        editPanel.add(new JLabel("Kategori:"));
        editPanel.add(editKategori);
        editPanel.add(new JLabel("Jenis:"));
        editPanel.add(editJenis);
        editPanel.add(new JLabel("Jumlah:"));
        editPanel.add(editJumlah);
        editPanel.add(new JLabel("Harga Satuan:"));
        editPanel.add(editHargaSatuan);
        editPanel.add(new JLabel("Tanggal:"));
        editPanel.add(editTanggal);
        
        JButton btnSimpanEdit = new JButton("Simpan");
        JButton btnBatal = new JButton("Batal");
        
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 5, 5));
        buttonPanel.add(btnSimpanEdit);
        buttonPanel.add(btnBatal);
        
        editDialog.add(editPanel, BorderLayout.CENTER);
        editDialog.add(buttonPanel, BorderLayout.SOUTH);
        editDialog.setLocationRelativeTo(this);
        
      
        final Konsumsi finalKonsumsi = konsumsi;
        
        btnSimpanEdit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                try {
                    finalKonsumsi.setKategori((String) editKategori.getSelectedItem());
                    finalKonsumsi.setJenisKonsumsi(editJenis.getText().trim());
                    finalKonsumsi.setJumlah(Integer.parseInt(editJumlah.getText()));
                    finalKonsumsi.setHargaSatuan(Double.parseDouble(editHargaSatuan.getText()));
                    finalKonsumsi.setTanggal(LocalDate.parse(editTanggal.getText()));
                    
                    
                    refreshKonsumsiTable();
                    
                    saveData();
                    editDialog.dispose();
                    JOptionPane.showMessageDialog(DataTari.this, "✓ Data konsumsi berhasil diupdate!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(editDialog, "Error: " + ex.getMessage());
                }
            }
        });
        
        btnBatal.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                editDialog.dispose();
            }
        });
        
        editDialog.setVisible(true);
    }
    
    private void refreshKonsumsiTable() {
        if (konsumsiTableModel != null) {
            konsumsiTableModel.setRowCount(0);
            for (Konsumsi k : dataKonsumsi) {
                konsumsiTableModel.addRow(k.toTableRow());
            }
        }
    }
    
    
    private JPanel createPropertiPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 5, 5));
        
        JTextField txtNama = new JTextField();
        JTextField txtJumlah = new JTextField();
        JComboBox<String> cmbKondisi = new JComboBox<>(new String[]{"Baik", "Rusak Ringan", "Rusak Berat"});
        JTextField txtHargaSatuan = new JTextField();
        
        formPanel.add(new JLabel("Nama Barang:"));
        formPanel.add(txtNama);
        formPanel.add(new JLabel("Jumlah:"));
        formPanel.add(txtJumlah);
        formPanel.add(new JLabel("Kondisi:"));
        formPanel.add(cmbKondisi);
        formPanel.add(new JLabel("Harga Satuan (Rp):"));
        formPanel.add(txtHargaSatuan);
        formPanel.add(new JLabel("Total Biaya:"));
        JLabel lblTotalBiaya = new JLabel("Rp 0");
        formPanel.add(lblTotalBiaya);
        
        
        KeyAdapter calculator = new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                try {
                    int jumlah = Integer.parseInt(txtJumlah.getText());
                    double hargaSatuan = Double.parseDouble(txtHargaSatuan.getText());
                    double total = jumlah * hargaSatuan;
                    NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
                    lblTotalBiaya.setText(currencyFormat.format(total));
                } catch (NumberFormatException ex) {
                    lblTotalBiaya.setText("Rp 0");
                }
            }
        };
        
        txtJumlah.addKeyListener(calculator);
        txtHargaSatuan.addKeyListener(calculator);
        
        JButton btnTambah = new JButton("➕ Tambah");
        JButton btnEdit = new JButton("✏️ Edit");
        JButton btnHapus = new JButton("🗑️ Hapus");
        
        
        JPanel buttonFormPanel = new JPanel(new GridLayout(1, 3, 5, 5)); 
        buttonFormPanel.add(btnTambah);
        buttonFormPanel.add(btnEdit);
        buttonFormPanel.add(btnHapus);
       
        
        formPanel.add(new JLabel());
        formPanel.add(buttonFormPanel);
        
        String[] columns = {"ID", "Nama Barang", "Jumlah", "Kondisi", "Harga Satuan", "Total Biaya"};
        propertiTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        propertiTable = new JTable(propertiTableModel);
        JScrollPane scrollPane = new JScrollPane(propertiTable);
        
        
        refreshPropertiTable();
        
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        btnTambah.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (txtNama.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(DataTari.this, "Mohon isi nama barang!");
                        return;
                    }
                    
                    String id = "PR" + String.format("%03d", dataProperti.size() + 1);
                    int jumlah = Integer.parseInt(txtJumlah.getText());
                    double hargaSatuan = Double.parseDouble(txtHargaSatuan.getText());
                    
                    Properti properti = new Properti(id, txtNama.getText().trim(), 
                        jumlah,
                        (String) cmbKondisi.getSelectedItem(),
                        hargaSatuan);
                    dataProperti.add(properti);
                    refreshPropertiTable();
                    
                    txtNama.setText("");
                    txtJumlah.setText("");
                    txtHargaSatuan.setText("");
                    lblTotalBiaya.setText("Rp 0");
                    
                    saveData();
                    JOptionPane.showMessageDialog(DataTari.this, "✓ Properti berhasil ditambahkan!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(DataTari.this, "Jumlah dan Harga Satuan harus angka!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(DataTari.this, "Error: " + ex.getMessage());
                }
            }
        });
        
        btnEdit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selectedRow = propertiTable.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(DataTari.this, "Pilih data terlebih dahulu!");
                    return;
                }
                
                String id = (String) propertiTableModel.getValueAt(selectedRow, 0);
                final Properti[] propertiToEdit = new Properti[1];
                
                for (Properti p : dataProperti) {
                    if (p.getId().equals(id)) {
                        propertiToEdit[0] = p;
                        break;
                    }
                }
                
                if (propertiToEdit[0] != null) {
                    showEditPropertiDialog(propertiToEdit[0], selectedRow);
                }
            }
        });
        
        btnHapus.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selectedRow = propertiTable.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(DataTari.this, "Pilih data terlebih dahulu!");
                    return;
                }
                
                int confirm = JOptionPane.showConfirmDialog(DataTari.this,
                    "Apakah Anda yakin ingin menghapus data ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    String id = (String) propertiTableModel.getValueAt(selectedRow, 0);
                    dataProperti.removeIf(p -> p.getId().equals(id));
                    refreshPropertiTable();
                    saveData();
                    JOptionPane.showMessageDialog(DataTari.this, "✓ Data berhasil dihapus!");
                }
            }
        });
        
        
        
        return panel;
    }
    
    private void showEditPropertiDialog(Properti properti, int tableRow) {
        JDialog editDialog = new JDialog(this, "Edit Properti", true);
        editDialog.setSize(400, 350);
        editDialog.setLayout(new BorderLayout());
        
        JPanel editPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        
        JTextField editNama = new JTextField(properti.getNamaBarang());
        JTextField editJumlah = new JTextField(String.valueOf(properti.getJumlah()));
        JComboBox<String> editKondisi = new JComboBox<>(new String[]{"Baik", "Rusak Ringan", "Rusak Berat"});
        editKondisi.setSelectedItem(properti.getKondisi());
        JTextField editHargaSatuan = new JTextField(String.valueOf(properti.getHargaSatuan()));
        
        editPanel.add(new JLabel("Nama Barang:"));
        editPanel.add(editNama);
        editPanel.add(new JLabel("Jumlah:"));
        editPanel.add(editJumlah);
        editPanel.add(new JLabel("Kondisi:"));
        editPanel.add(editKondisi);
        editPanel.add(new JLabel("Harga Satuan:"));
        editPanel.add(editHargaSatuan);
        
        JButton btnSimpanEdit = new JButton("Simpan");
        JButton btnBatal = new JButton("Batal");
        
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 5, 5));
        buttonPanel.add(btnSimpanEdit);
        buttonPanel.add(btnBatal);
        
        editDialog.add(editPanel, BorderLayout.CENTER);
        editDialog.add(buttonPanel, BorderLayout.SOUTH);
        editDialog.setLocationRelativeTo(this);
        
        
        final Properti finalProperti = properti;
        
        btnSimpanEdit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                try {
                    finalProperti.setNamaBarang(editNama.getText().trim());
                    finalProperti.setJumlah(Integer.parseInt(editJumlah.getText()));
                    finalProperti.setKondisi((String) editKondisi.getSelectedItem());
                    finalProperti.setHargaSatuan(Double.parseDouble(editHargaSatuan.getText()));
                    
                    
                    refreshPropertiTable();
                    
                    saveData();
                    editDialog.dispose();
                    JOptionPane.showMessageDialog(DataTari.this, "✓ Data properti berhasil diupdate!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(editDialog, "Error: " + ex.getMessage());
                }
            }
        });
        
        btnBatal.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                editDialog.dispose();
            }
        });
        
        editDialog.setVisible(true);
    }
    
    private void refreshPropertiTable() {
        if (propertiTableModel != null) {
            propertiTableModel.setRowCount(0);
            for (Properti p : dataProperti) {
                propertiTableModel.addRow(p.toTableRow());
            }
        }
    }
    
    
    private JPanel createLaporanPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        
        JPanel statsPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        
        String[] titles = {"Total Peserta", "Peserta Aktif", "Total Mentor", 
                          "Konsumsi Hari Ini", "Properti Hari Ini", 
                          "Biaya Konsumsi", "Biaya Properti", "Total Biaya Hari Ini"};
        
        JLabel[] statLabels = new JLabel[8];
        JPanel[] statPanels = new JPanel[8];
        
        Color[] colors = {
            new Color(70, 130, 180), new Color(60, 179, 113), 
            new Color(255, 140, 0), new Color(138, 43, 226),
            new Color(34, 139, 34), new Color(178, 34, 34),
            new Color(0, 139, 139), new Color(220, 20, 60)
        };
        
        for (int i = 0; i < 8; i++) {
            statPanels[i] = new JPanel(new BorderLayout());
            statPanels[i].setBackground(colors[i]);
            statPanels[i].setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
            
            statLabels[i] = new JLabel("0", SwingConstants.CENTER);
            statLabels[i].setFont(new Font("Arial", Font.BOLD, 22));
            statLabels[i].setForeground(Color.WHITE);
            
            JLabel titleLabel = new JLabel(titles[i], SwingConstants.CENTER);
            titleLabel.setFont(new Font("Arial", Font.PLAIN, 11));
            titleLabel.setForeground(Color.WHITE);
            
            statPanels[i].add(statLabels[i], BorderLayout.CENTER);
            statPanels[i].add(titleLabel, BorderLayout.SOUTH);
            
            statsPanel.add(statPanels[i]);
        }
        
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnRefresh = new JButton("🔄 Refresh Laporan");
        JButton btnExport = new JButton("📄 Export Laporan");
        
        buttonPanel.add(btnRefresh);
        buttonPanel.add(btnExport);
        
        panel.add(statsPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        updateLaporanHariIni(statLabels);
        
        
        btnRefresh.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateLaporanHariIni(statLabels);
                JOptionPane.showMessageDialog(DataTari.this, "Laporan hari ini telah direfresh!");
            }
        });
        
        btnExport.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                exportLaporanHariIni();
            }
        });
        
        return panel;
    }
    
    private void updateLaporanHariIni(JLabel[] labels) {
        int pesertaAktif = 0;
        for (Peserta p : dataPeserta) {
            if (p.isAktif()) pesertaAktif++;
        }
        
        double biayaKonsumsi = 0;
        for (Konsumsi k : dataKonsumsi) {
            biayaKonsumsi += k.getBiaya();
        }
        
        double biayaProperti = 0;
        for (Properti p : dataProperti) {
            biayaProperti += p.getBiaya();
        }
        
        double totalBiaya = biayaKonsumsi + biayaProperti;
        
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        
        labels[0].setText(String.valueOf(dataPeserta.size()));
        labels[1].setText(String.valueOf(pesertaAktif));
        labels[2].setText(String.valueOf(dataMentor.size()));
        labels[3].setText(String.valueOf(dataKonsumsi.size()));
        labels[4].setText(String.valueOf(dataProperti.size()));
        labels[5].setText(currencyFormat.format(biayaKonsumsi));
        labels[6].setText(currencyFormat.format(biayaProperti));
        labels[7].setText(currencyFormat.format(totalBiaya));
    }
    
    private void exportLaporanHariIni() {
        try {
            String filename = "laporan_hari_ini_" + LocalDate.now() + ".txt";
            File file = new File(filename);
            FileWriter writer = new FileWriter(file);
            
            writer.write("LAPORAN HARIAN PELATIHAN\n");
            writer.write("Tanggal: " + LocalDate.now() + "\n");
            writer.write("=".repeat(50) + "\n\n");
            
            writer.write("STATISTIK HARIAN:\n");
            writer.write("-".repeat(30) + "\n");
            
            int pesertaAktif = 0;
            for (Peserta p : dataPeserta) {
                if (p.isAktif()) pesertaAktif++;
            }
            
            double biayaKonsumsi = 0;
            for (Konsumsi k : dataKonsumsi) {
                biayaKonsumsi += k.getBiaya();
            }
            
            double biayaProperti = 0;
            for (Properti p : dataProperti) {
                biayaProperti += p.getBiaya();
            }
            
            writer.write("Total Peserta: " + dataPeserta.size() + "\n");
            writer.write("Peserta Aktif: " + pesertaAktif + "\n");
            writer.write("Total Mentor: " + dataMentor.size() + "\n");
            writer.write("Konsumsi Hari Ini: " + dataKonsumsi.size() + " item\n");
            writer.write("Properti Hari Ini: " + dataProperti.size() + " item\n");
            writer.write("Biaya Konsumsi: Rp " + String.format("%,.0f", biayaKonsumsi) + "\n");
            writer.write("Biaya Properti: Rp " + String.format("%,.0f", biayaProperti) + "\n");
            writer.write("Total Biaya Hari Ini: Rp " + String.format("%,.0f", (biayaKonsumsi + biayaProperti)) + "\n\n");
            
            writer.write("DETAIL KONSUMSI:\n");
            writer.write("-".repeat(30) + "\n");
            for (Konsumsi k : dataKonsumsi) {
                writer.write("- " + k.getJenisKonsumsi() + " (" + k.getKategori() + "): " + 
                           k.getJumlah() + " x Rp " + String.format("%,.0f", k.getHargaSatuan()) + 
                           " = Rp " + String.format("%,.0f", k.getBiaya()) + "\n");
            }
            
            writer.write("\nDETAIL PROPERTI:\n");
            writer.write("-".repeat(30) + "\n");
            for (Properti p : dataProperti) {
                writer.write("- " + p.getNamaBarang() + ": " + p.getJumlah() + " unit (" + 
                           p.getKondisi() + ") @ Rp " + String.format("%,.0f", p.getHargaSatuan()) + 
                           " = Rp " + String.format("%,.0f", p.getBiaya()) + "\n");
            }
            
            writer.close();
            
            JOptionPane.showMessageDialog(this, 
                "Laporan berhasil diekspor ke:\n" + file.getAbsolutePath(), 
                "Sukses", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, 
                "Error: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                new DataTari();
            }
        });
    }
}