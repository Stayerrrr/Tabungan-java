public class tabungan {
    // Atribut (Private artinya tidak bisa diakses langsung dari luar)
    private int saldo;

    // Constructor (Untuk set saldo awal)
    public tabungan(int initsaldo) {
        this.saldo = initsaldo;
    }

    // Method untuk mengambil saldo
    public int getSaldo() {
        return saldo;
    }

    // Method untuk menabung
    public void simpanUang(int jumlah) {
        saldo = saldo + jumlah;
    }

    // Method untuk mengambil uang (Mengembalikan boolean: true jika berhasil, false jika saldo kurang)
    public boolean ambilUang(int jumlah) {
        if (saldo >= jumlah) {
            saldo = saldo - jumlah;
            return true;
        } else {
            return false;
        }
    }
}