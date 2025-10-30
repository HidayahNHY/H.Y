import java.util.*;

/**
 * TebakKata.java
 * Game sederhana: tebak huruf atau tebak kata.

 * Fitur:
 * - Memilih kata secara acak dari daftar
 * - Pemain boleh menebak satu huruf atau seluruh kata
 * - Menjaga daftar tebakan yang sudah dilakukan
 * - Menampilkan status kata (misal: a _ _ i _ )
 * - Batas percobaan untuk menebak huruf/ kata
 */
public class TebakKata {
    private static final String[] KATA_LIST = {
            "komputer", "program", "java", "belajar", "mahasiswa",
            "universitas", "kalkulus", "aplikasi", "internet", "algorithm"
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String kata = KATA_LIST[rand.nextInt(KATA_LIST.length)].toLowerCase();
        Set<Character> tebakanHuruf = new HashSet<>();
        Set<String> tebakanKata = new HashSet<>();
        int maxKesempatan = 7;
        int sisaKesempatan = maxKesempatan;

        System.out.println("=== Game Tebak Kata ===");
        System.out.println("Aturan singkat: Tebak huruf satu-per-satu atau ketik kata penuh untuk menebak.");
        System.out.println("Kamu punya " + maxKesempatan + " kesempatan untuk salah.");

        while (true) {
            System.out.println();
            System.out.println("Kata: " + buatMasked(kata, tebakanHuruf));
            System.out.println("Tebakan huruf yang sudah dilakukan: " + listHuruf(tebakanHuruf));
            System.out.println("Tebakan kata yang sudah dicoba: " + tebakanKata);
            System.out.println("Sisa kesempatan: " + sisaKesempatan);
            System.out.print("Masukkan huruf atau tebak seluruh kata: ");
            String input = sc.nextLine().trim().toLowerCase();

            if (input.isEmpty()) {
                System.out.println("Masukkan tidak boleh kosong. Coba lagi.");
                continue;
            }

            // Tebak huruf (panjang 1)
            if (input.length() == 1) {
                char ch = input.charAt(0);
                if (!Character.isLetter(ch)) {
                    System.out.println("Masukkan harus huruf. Coba lagi.");
                    continue;
                }
                if (tebakanHuruf.contains(ch)) {
                    System.out.println("Kamu sudah menebak huruf '" + ch + "'.");
                } else {
                    tebakanHuruf.add(ch);
                    if (kata.indexOf(ch) >= 0) {
                        System.out.println("Benar! Huruf '" + ch + "' ada di kata.");
                    } else {
                        sisaKesempatan--;
                        System.out.println("Salah. Huruf '" + ch + "' tidak ada.");
                    }
                }
            } else { // Tebak kata penuh
                if (tebakanKata.contains(input)) {
                    System.out.println("Kamu sudah mencoba menebak kata \"" + input + "\".");
                } else {
                    tebakanKata.add(input);
                    if (input.equals(kata)) {
                        System.out.println();
                        System.out.println("SELAMAT! Tebakanmu benar. Kata: " + kata);
                        break;
                    } else {
                        sisaKesempatan--;
                        System.out.println("Salah. Bukan \"" + input + "\".");
                    }
                }
            }

            // Cek menang (semua huruf tertebak)
            if (isTuntas(kata, tebakanHuruf)) {
                System.out.println();
                System.out.println("SELAMAT! Kamu berhasil menebak semua huruf. Kata: " + kata);
                break;
            }

            // Cek kalah
            if (sisaKesempatan <= 0) {
                System.out.println();
                System.out.println("Kesempatan habis. Kamu kalah!");
                System.out.println("Kata yang benar: " + kata);
                break;
            }
        }

        sc.close();
        System.out.println("Terima kasih sudah bermain!");
    }

    // Membuat tampilan kata dengan underscore untuk huruf yang belum ditebak
    private static String buatMasked(String kata, Set<Character> tebakan) {
        StringBuilder sb = new StringBuilder();
        for (char c : kata.toCharArray()) {
            if (tebakan.contains(c)) {
                sb.append(c).append(' ');
            } else {
                sb.append("_ ");
            }
        }
        return sb.toString().trim();
    }

    // Cek apakah semua huruf sudah ditebak
    private static boolean isTuntas(String kata, Set<Character> tebakan) {
        for (char c : kata.toCharArray()) {
            if (!tebakan.contains(c)) return false;
        }
        return true;
    }

    // Membuat string daftar huruf yang sudah ditebak (urut alfabet)
    private static String listHuruf(Set<Character> tebakan) {
        if (tebakan.isEmpty()) return "-";
        List<Character> list = new ArrayList<>(tebakan);
        Collections.sort(list);
        StringBuilder sb = new StringBuilder();
        for (char c : list) {
            sb.append(c).append(' ');
        }
        return sb.toString().trim();
    }
}
