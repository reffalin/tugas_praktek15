public class MainGuild {
    public static void main(String[] args) {
        GuildBoard board = new GuildBoard();

        Hero hero1 = new Hero("Refalin");
        Hero hero2 = new Hero("Echa");
        Hero hero3 = new Hero("Tiarma");

        board.addMember(hero1);
        board.addMember(hero2);
        board.addMember(hero3);

        board.terbitkanMisi("Kalahkan Naga di Gunung Berapi");
    }
}
