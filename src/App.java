import java.util.Scanner;

public class App {
    private static Menu[] daftarMenu;
    private static String[] namaPesanan = new String[4];
    private static int[] jumlahPesanan = new int[4];
    private static int[] hargaSatuanPesanan = new int[4];
    private static String[] kategoriPesanan = new String[4];
    private static int jumlahItemPesanan = 0;

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        String[] roleInfo = inisiasiRole(scanner);
        int proses = Integer.parseInt(roleInfo[0]);

        if (proses != 1) {
            System.out.println("Akses ditolak. Hanya pelanggan yang dapat melakukan pemesanan.");
            scanner.close();
            return;
        }
        if (roleInfo[1].equals("admin")) {
            System.out.println("Anda masuk sebagai admin");
            FiturAdmin();
            scanner.close();
            return;
        } else {
            System.out.println("Anda masuk sebagai pelanggan");
            inisialisasiMenu();
            prosesPelanggan(scanner);
            scanner.close();
        }

    }

    private static void prosesPelanggan(Scanner scanner) {

        menampilkanMenu();

        prosesPesanan(scanner);

        hitungBiayaTotal();

        int[] rincianBiaya = hitungBiayaTotal();

        cetakStruk(rincianBiaya);
    }

    private static void inisialisasiMenu() {
        daftarMenu = new Menu[100];
        daftarMenu[0] = new Menu("Nasi Goreng", 20000, "Makanan");
        daftarMenu[1] = new Menu("Ayam Bakar", 25000, "Makanan");
        daftarMenu[2] = new Menu("Mie Ayam", 5000, "Makanan");
        daftarMenu[3] = new Menu("Soto Ayam", 10000, "Makanan");

        daftarMenu[4] = new Menu("Es Teh", 5000, "Minuman");
        daftarMenu[5] = new Menu("Kopi", 10000, "Minuman");
        daftarMenu[6] = new Menu("Jus Jeruk", 15000, "Minuman");
        daftarMenu[7] = new Menu("Air Mineral", 3000, "Minuman");
    }

    private static void menampilkanMenu() {
        System.out.println("======== Daftar Menu ========");
        for (int i = 0; i < daftarMenu.length; i++) {
            if (daftarMenu[i] != null) {
                System.out.println((i + 1) + ". " + daftarMenu[i].getNama() + " - Rp" + daftarMenu[i].getHarga()
                        + " (" + daftarMenu[i].getKategori() + ")");
            }
        }
        System.out.println("");

    }

    private static void prosesPesanan(Scanner scanner) {
        int pesananStop = 0;
        System.out.println("======== Pesan Menu ========");
        System.out.println("Silahkan masukan pesanan anda (Maks 4 item): ");
        System.out.println("Format: Nama Menu = jumlah");
        System.out.println("Contoh nya :  Nasi Goreng = 2");
        System.out.println("");

        System.out.println("Pesanan 1 (ketik 'selesai' jika sudah selesai): ");
        String input1 = scanner.nextLine().trim();
        if (!input1.equalsIgnoreCase("selesai")) {
            tambahkanPesanan(input1);
        } else {
            pesananStop = 1;
        }

        if (jumlahItemPesanan < 4 && pesananStop == 0) {
            System.out.println("Pesanan 2 (ketik 'selesai' jika sudah selesai): ");
            String input2 = scanner.nextLine().trim();
            if (!input2.equalsIgnoreCase("selesai")) {
                tambahkanPesanan(input2);
            } else {
                pesananStop = 1;
            }

        }
        if (jumlahItemPesanan < 4 && pesananStop == 0) {
            System.out.println("Pesanan 3 (ketik 'selesai' jika sudah selesai): ");
            String input3 = scanner.nextLine().trim();
            if (!input3.equalsIgnoreCase("selesai")) {
                // masukan pesanan 3
                tambahkanPesanan(input3);
            } else {
                pesananStop = 1;
            }

        }
        if (jumlahItemPesanan < 4 && pesananStop == 0) {
            System.out.println("Pesanan 4 (ketik 'selesai' jika sudah selesai): ");
            String input4 = scanner.nextLine().trim();
            if (!input4.equalsIgnoreCase("selesai")) {
                // masukan pesanan 4
                tambahkanPesanan(input4);
            } else {
                pesananStop = 1;
            }

        }
        System.out.println("Pesanan selesai. Terima kasih!");
    }

    private static void tambahkanPesanan(String input) {
        if (input.contains("=")) {
            String[] parts = input.split("=");
            if (parts.length == 2) {
                String namaMenu = parts[0].trim();
                int jumlah = Integer.parseInt(parts[1].trim());

                Menu menuDitemukan = CariMenu(namaMenu);
                if (menuDitemukan != null) {
                    namaPesanan[jumlahItemPesanan] = menuDitemukan.getNama();
                    jumlahPesanan[jumlahItemPesanan] = jumlah;
                    hargaSatuanPesanan[jumlahItemPesanan] = menuDitemukan.getHarga();
                    kategoriPesanan[jumlahItemPesanan] = menuDitemukan.getKategori();
                    jumlahItemPesanan++;
                    System.out.println(
                            "Pesanan berhasil ditambahkan: " + menuDitemukan.getNama() + " - " + jumlah + " pcs");
                } else {
                    System.out.println("Menu tidak ditemukan: " + namaMenu);
                }
            }
        }
    }

    private static Menu CariMenu(String nama) {
        for (int i = 0; i < daftarMenu.length; i++) {
            if (daftarMenu[i] != null && daftarMenu[i].getNama().equalsIgnoreCase(nama)) {
                return daftarMenu[i];
            }
        }
        return null;
    }

    private static int[] hitungBiayaTotal() {
        int subTotal = 0;
        if (jumlahItemPesanan >= 1 && namaPesanan[0] != null) {
            subTotal += hargaSatuanPesanan[0] * jumlahPesanan[0];
        }
        if (jumlahItemPesanan >= 2 && namaPesanan[1] != null) {
            subTotal += hargaSatuanPesanan[1] * jumlahPesanan[1];
        }
        if (jumlahItemPesanan >= 3 && namaPesanan[2] != null) {
            subTotal += hargaSatuanPesanan[2] * jumlahPesanan[2];
        }
        if (jumlahItemPesanan >= 4 && namaPesanan[3] != null) {
            subTotal += hargaSatuanPesanan[3] * jumlahPesanan[3];
        }

        int totalSebelumDiskon = subTotal;

        int diskon = 0;
        int penawaranBeli1Gratis1 = 0;
        int biayaLayanan = 1000;
        int pajak = (int) (0.01 * subTotal); // 0.01 adalah 1%

        if (totalSebelumDiskon > 100000) {
            diskon = (int) (0.1 * totalSebelumDiskon); // 0.1 adalah diskon 10%
        }

        if (subTotal > 50000) {
            int hargaMinumanTermurah = 0;

            if (jumlahItemPesanan >= 1 && kategoriPesanan[0] != null && kategoriPesanan[0].equals("Minuman")) {
                if (hargaMinumanTermurah == 0 || hargaSatuanPesanan[0] < hargaMinumanTermurah) {
                    hargaMinumanTermurah = hargaSatuanPesanan[0];
                }
            }
            if (jumlahItemPesanan >= 2 && kategoriPesanan[1] != null && kategoriPesanan[1].equals("Minuman")) {
                if (hargaMinumanTermurah == 0 || hargaSatuanPesanan[1] < hargaMinumanTermurah) {
                    hargaMinumanTermurah = hargaSatuanPesanan[1];
                }
            }
            if (jumlahItemPesanan >= 3 && kategoriPesanan[2] != null && kategoriPesanan[2].equals("Minuman")) {
                if (hargaMinumanTermurah == 0 || hargaSatuanPesanan[2] < hargaMinumanTermurah) {
                    hargaMinumanTermurah = hargaSatuanPesanan[2];
                }
            }
            if (jumlahItemPesanan >= 4 && kategoriPesanan[3] != null && kategoriPesanan[3].equals("Minuman")) {
                if (hargaMinumanTermurah == 0 || hargaSatuanPesanan[3] < hargaMinumanTermurah) {
                    hargaMinumanTermurah = hargaSatuanPesanan[3];
                }
            }
            penawaranBeli1Gratis1 = hargaMinumanTermurah;
        }

        int totalAkhir = totalSebelumDiskon - diskon - penawaranBeli1Gratis1 + biayaLayanan + pajak;
        System.out.println("Subtotal: Rp" + subTotal);
        System.out.println("Total sebelum diskon: Rp" + totalSebelumDiskon);
        System.out.println("Diskon: Rp" + diskon);
        System.out.println("Penawaran Beli 1 Gratis 1: Rp" + penawaranBeli1Gratis1);
        System.out.println("Total akhir yang harus dibayar: Rp" + totalAkhir);

        return new int[] { subTotal, totalSebelumDiskon, diskon, penawaranBeli1Gratis1, totalAkhir };

    }

    private static void cetakStruk(int[] rincianBiaya) {

        System.out.println("===== STRUK PEMBAYARAN =====");
        System.out.println("       STRUK PEMBAYARAN      ");
        System.out.println("       STRUK MUSTHAFA      ");
        System.out.println("============================");
        System.out.println();
        System.out.println("Detail Pesanan:");
        System.out.println("----------------------------");

        if (jumlahItemPesanan >= 1 && namaPesanan[0] != null) {
            int totalHarga1 = hargaSatuanPesanan[0] * jumlahPesanan[0];
            System.err.println("nama Pesanan 1: " + namaPesanan[0]);
            System.out.println(
                    "   " + namaPesanan[0] + " x " + jumlahPesanan[0] + " = Rp " + String.format("%,d", totalHarga1));
        }

        if (jumlahItemPesanan >= 2 && namaPesanan[1] != null) {
            int totalHarga2 = hargaSatuanPesanan[1] * jumlahPesanan[1];
            System.err.println("nama Pesanan 2: " + namaPesanan[1]);
            System.out.println(
                    "   " + namaPesanan[1] + " x " + jumlahPesanan[1] + " = Rp " + String.format("%,d", totalHarga2));
        }
        if (jumlahItemPesanan >= 3 && namaPesanan[2] != null) {
            int totalHarga3 = hargaSatuanPesanan[2] * jumlahPesanan[2];
            System.err.println("nama Pesanan 3: " + namaPesanan[2]);
            System.out.println(
                    "   " + namaPesanan[2] + " x " + jumlahPesanan[2] + " = Rp " + String.format("%,d", totalHarga3));
        }
        if (jumlahItemPesanan >= 4 && namaPesanan[3] != null) {
            int totalHarga4 = hargaSatuanPesanan[3] * jumlahPesanan[3];
            System.err.println("nama Pesanan 4: " + namaPesanan[3]);
            System.out.println(
                    "   " + namaPesanan[3] + " x " + jumlahPesanan[3] + " = Rp " + String.format("%,d", totalHarga4));
        }
        System.out.println("----------------------------");

        int subTotal = rincianBiaya[0];
        int pajak = (int) (0.01 * subTotal);
        int biayaLayanan = 1000;
        int diskon = rincianBiaya[2];
        int penawaranBeli1Gratis1 = rincianBiaya[3];
        int totalAkhir = rincianBiaya[4];

        System.out.println("Subtotal:                                        Rp " + String.format("%,d", subTotal));
        System.out.println("Pajak (1%):                                      Rp " + String.format("%,d", pajak));
        System.out
                .println("Biaya Layanan:                                     Rp " + String.format("%,d", biayaLayanan));
        if (diskon > 0) {
            System.out.println("Diskon:                                      Rp " + String.format("%,d", diskon));
        }
        if (penawaranBeli1Gratis1 > 0) {
            System.out.println(
                    "Penawaran Beli 1 Gratis 1:                              Rp "
                            + String.format("%,d", penawaranBeli1Gratis1));
        }
        System.out
                .println("Total Akhir:                                       Rp " + String.format("%,d", totalAkhir));

        System.out.println("============================== STRUK PEMBAYARAN ===============================");
        System.out.println("Total Pembayaran:                                Rp " + String.format("%,d", totalAkhir));
        System.out.println("===============================================================================");
        System.out.println();

        System.out.println("                           Terima kasih atas kunjungan anda!                   ");
        System.out.println("                          Selamat menikmati hidangan anda!                      ");
        System.out.println("===============================================================================");

    }

    private static String[] inisiasiRole(Scanner scanner) {
        System.out.println(" === Selamat datang di Aplikasi Pemesanan Makanan dan Minuman === ");
        System.out.println(" Silahkan pilih role Anda: ");
        System.out.println("1. Pelanggan");
        System.out.println("2. Admin");
        System.out.println("Masukan pilihan Anda (1 atau 2): ");

        String pilihan = scanner.nextLine().trim();

        if (pilihan.equals("1")) {
            System.out.println("Anda memilih role Pelanggan.");
            return new String[] { "1", "pelanggan" };
        } else if (pilihan.equals("2")) {
            System.out.println("Anda memilih role Admin.");
            int loginStatus = prosesAdmin(scanner);
            return new String[] { String.valueOf(loginStatus), "admin" };
        } else {
            System.out.println("Pilihan tidak valid. Silahkan coba lagi.");
            return inisiasiRole(scanner);
        }

    }

    private static int prosesAdmin(Scanner scanner) {
        String[] akun = akunAdmin(scanner);

        System.out.println("Masukan username: ");
        String inputUsername = scanner.nextLine().trim();
        System.out.println("Masukan password: ");
        String inputPassword = scanner.nextLine().trim();

        if (inputUsername.equals(akun[0]) && inputPassword.equals(akun[1])) {
            System.out.println("Login berhasil. Selamat datang, Admin!");
            return 1;
        } else {
            System.out.println("Username atau password salah. Silahkan coba lagi.");
            return 0;
        }

    }

    private static String[] akunAdmin(Scanner scanner) {
        String username = "admin";
        String password = "password";

        return new String[] { username, password };
    }

    private static void FiturAdmin() {
        Scanner scanner = new Scanner(System.in);
        inisialisasiMenu();
        boolean keluar = false;
        while (!keluar) {
            System.out.println("\n==== Fitur Admin ====");
            System.out.println("1. Tambah Menu");
            System.out.println("2. Ubah Harga Menu");
            System.out.println("3. Hapus Menu");
            System.out.println("4. Lihat Daftar Menu");
            System.out.println("5. Fitur Pelanggan");
            System.out.println("6. Logout");
            System.out.println("Masukan pilihan Anda (1-6): ");

            Integer pilihan = Integer.parseInt(scanner.nextLine().trim());

            switch (pilihan) {
                case 1:
                    tambahMenuBaru(scanner);
                    break;

                case 2:
                    ubahHargaMenu(scanner);
                    break;

                case 3:
                    hapusMenu(scanner);
                    break;

                case 4:
                    tampilSemuaMenu();
                    break;

                case 5:
                    prosesPelanggan(scanner);
                    break;
                case 6:
                    keluar = true;
                    System.out.println("Logout berhasil.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid. Silahkan coba lagi.");
                    break;
            }
        }
    }

    private static void tambahMenuBaru(Scanner scanner) {
        System.out.println("\n==== Tambah Menu Baru ====");
        System.out.println("Masukan nama menu baru:");

        String nama = scanner.nextLine().trim();
        System.out.println("Masukan harga menu baru:");
        String harga = scanner.nextLine().trim();

        System.out.println("Masukan kategori menu baru (Makanan/Minuman):");
        String kategori = scanner.nextLine().trim();

        System.out.println("\n===== Konfirmasi Penambahan Menu =====");
        System.out.println("Nama Menu: " + nama);
        System.out.println("Harga Menu: Rp " + harga);
        System.out.println("Kategori Menu: " + kategori);
        System.out.println(daftarMenu.length);

        System.out.println("Apakah Anda yakin ingin menambahkan menu ini? (ya/tidak):");
        String konfirmasi = scanner.nextLine().trim();

        if (konfirmasi.equalsIgnoreCase("ya")) {
            for (int i = 0; i < daftarMenu.length; i++) {
                if (daftarMenu[i] == null) {
                    daftarMenu[i] = new Menu(nama, Integer.parseInt(harga), kategori);
                    System.out.println("Menu baru berhasil ditambahkan.");
                    return;
                } else {
                    if (i == daftarMenu.length - 1) {
                        System.out.println("Gagal menambahkan menu. Kapasitas menu penuh cuman 100 menu saja.");
                    }
                }
            }
        } else {
            System.out.println("Penambahan menu dibatalkan.");
        }
    }

    private static void ubahHargaMenu(Scanner scanner) {
        System.out.println("\n==== Ubah Harga Menu ====");
        tampilSemuaMenu();
        System.out.println("Masukan nomor menu yang ingin diubah harganya:");

        int nomorMenu = Integer.parseInt(scanner.nextLine().trim()) - 1;

        if (nomorMenu >= 0 && nomorMenu < daftarMenu.length && daftarMenu[nomorMenu] != null) {
            System.out.println("Menu yang akan dipilih: " + daftarMenu[nomorMenu].getNama());
            System.out.println("Harga saat ini: Rp " + daftarMenu[nomorMenu].getHarga());

            System.out.println("Masukan harga baru:");

            int hargaBaru = Integer.parseInt(scanner.nextLine().trim());

            System.out.println("\n===== Konfirmasi Perubahan Harga Menu =====");
            System.out.println("Menu : " + daftarMenu[nomorMenu].getNama());
            System.out.println("Harga lama: Rp " + daftarMenu[nomorMenu].getHarga());
            System.out.println("Harga baru: Rp " + hargaBaru);
            System.out.println("Apakah Anda yakin ingin mengubah harga menu ini? (ya/tidak):");

            String konfirmasi = scanner.nextLine().trim();

            if (konfirmasi.equalsIgnoreCase("ya")) {
                daftarMenu[nomorMenu] = new Menu(daftarMenu[nomorMenu].getNama(), hargaBaru,
                        daftarMenu[nomorMenu].getKategori());
                System.out.println("Harga menu berhasil diubah.");
            } else {
                System.out.println("Perubahan harga dibatalkan.");
            }

        } else {
            System.out.println("Nomor menu tidak valid.");
        }

    }

    private static void tampilSemuaMenu() {
        System.out.println("\n==== Daftar Menu ====");
        for (int i = 0; i < daftarMenu.length; i++) {
            if (daftarMenu[i] != null) {
                System.out.println((i + 1) + ". " + daftarMenu[i].getNama() + " - Rp" + daftarMenu[i].getHarga()
                        + " (" + daftarMenu[i].getKategori() + ")");
            }
        }
    }

    private static void hapusMenu(Scanner scanner) {
        System.out.println("\n==== Hapus Menu ====");
        tampilSemuaMenu();
        System.out.println("Masukan nomor menu yang ingin dihapus:");

        int nomorMenu = Integer.parseInt(scanner.nextLine().trim()) - 1;
        if (nomorMenu >= 0 && nomorMenu < daftarMenu.length && daftarMenu[nomorMenu] != null) {
            System.out.println("Menu yang akan dihapus: " + daftarMenu[nomorMenu].getNama());

            System.out.println("\n===== Konfirmasi Penghapusan Menu =====");
            System.out.println("Menu : " + daftarMenu[nomorMenu].getNama());
            System.out.println("Harga: Rp " + daftarMenu[nomorMenu].getHarga());
            System.out.println("Apakah Anda yakin ingin menghapus harga menu ini? (ya/tidak):");

            String konfirmasi = scanner.nextLine().trim();

            if (konfirmasi.equalsIgnoreCase("ya")) {
                daftarMenu[nomorMenu] = null;
                System.out.println("Menu berhasil dihapus.");
            } else {
                System.out.println("Penghapusan menu dibatalkan.");
            }
        } else {
            System.out.println("Nomor menu tidak valid.");
        }

    }
}
