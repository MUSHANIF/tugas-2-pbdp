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

        inisialisasiMenu();

        menampilkanMenu();

        prosesPesanan(scanner);

        hitungBiayaTotal();

        int[] rincianBiaya = hitungBiayaTotal();

        cetakStruk(rincianBiaya);

    }

    private static void inisialisasiMenu() {
        daftarMenu = new Menu[8];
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
        System.out.println("===== Daftar Menu =====");
        if (daftarMenu[0] != null && daftarMenu[0].getKategori().equals("Makanan")) {
            System.out.println("1. " + daftarMenu[0].getNama() + " - Rp" + daftarMenu[0].getHarga());
        }
        if (daftarMenu[1] != null && daftarMenu[1].getKategori().equals("Makanan")) {
            System.out.println("2. " + daftarMenu[1].getNama() + " - Rp" + daftarMenu[1].getHarga());
        }
        if (daftarMenu[2] != null && daftarMenu[2].getKategori().equals("Makanan")) {
            System.out.println("3. " + daftarMenu[2].getNama() + " - Rp" + daftarMenu[2].getHarga());
        }
        if (daftarMenu[3] != null && daftarMenu[3].getKategori().equals("Makanan")) {
            System.out.println("4. " + daftarMenu[3].getNama() + " - Rp" + daftarMenu[3].getHarga());
        }
        if (daftarMenu[4] != null && daftarMenu[4].getKategori().equals("Makanan")) {
            System.out.println("4. " + daftarMenu[4].getNama() + " - Rp" + daftarMenu[4].getHarga());
        }

        System.out.println("----- Minuman -----");
        if (daftarMenu[4] != null && daftarMenu[4].getKategori().equals("Minuman")) {
            System.out.println("1. " + daftarMenu[4].getNama() + " - Rp" + daftarMenu[4].getHarga());
        }
        if (daftarMenu[5] != null && daftarMenu[5].getKategori().equals("Minuman")) {
            System.out.println("2. " + daftarMenu[5].getNama() + " - Rp" + daftarMenu[5].getHarga());
        }
        if (daftarMenu[6] != null && daftarMenu[6].getKategori().equals("Minuman")) {
            System.out.println("3. " + daftarMenu[6].getNama() + " - Rp" + daftarMenu[6].getHarga());
        }
        if (daftarMenu[7] != null && daftarMenu[7].getKategori().equals("Minuman")) {
            System.out.println("4. " + daftarMenu[7].getNama() + " - Rp" + daftarMenu[7].getHarga());
        }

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
        if (daftarMenu[0] != null && daftarMenu[0].getNama().equalsIgnoreCase(nama)) {
            return daftarMenu[0];
        }
        if (daftarMenu[1] != null && daftarMenu[1].getNama().equalsIgnoreCase(nama)) {
            return daftarMenu[1];
        }
        if (daftarMenu[2] != null && daftarMenu[2].getNama().equalsIgnoreCase(nama)) {
            return daftarMenu[2];
        }
        if (daftarMenu[3] != null && daftarMenu[3].getNama().equalsIgnoreCase(nama)) {
            return daftarMenu[3];
        }
        if (daftarMenu[4] != null && daftarMenu[4].getNama().equalsIgnoreCase(nama)) {
            return daftarMenu[4];
        }
        if (daftarMenu[5] != null && daftarMenu[5].getNama().equalsIgnoreCase(nama)) {
            return daftarMenu[5];
        }
        if (daftarMenu[6] != null && daftarMenu[6].getNama().equalsIgnoreCase(nama)) {
            return daftarMenu[6];
        }
        if (daftarMenu[7] != null && daftarMenu[7].getNama().equalsIgnoreCase(nama)) {
            return daftarMenu[7];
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
}
