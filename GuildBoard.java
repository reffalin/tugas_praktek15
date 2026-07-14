import java.util.ArrayList;
import java.util.List;

public class GuildBoard {

    private List<GuildMember> members = new ArrayList<>();

    public void addMember(GuildMember m) {
        members.add(m);
    }

    public void terbitkanMisi(String namaMisi) {

        for (GuildMember member : members) {
            member.terimaMisi(namaMisi);
        }

        // Menggunakan LoggerSingleton agar seluruh riwayat misi dicatat
        // pada satu objek logger yang sama sehingga log tetap konsisten.
        LoggerSingleton.getInstance().catat("Misi baru diterbitkan: " + namaMisi);
    }
}
