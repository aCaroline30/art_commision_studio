package Seguranca;

public class SessaoUsuario {

    public enum Perfil {
        ADMIN,
        ARTISTA,
        CLIENTE
    }

    private static Perfil perfilAtual;
    private static int usuarioId;
    private static String nome;
    private static String email;

    private SessaoUsuario() {
    }

    public static void iniciarSessao(Perfil perfil, int id, String nomeUsuario, String emailUsuario) {
        perfilAtual = perfil;
        usuarioId = id;
        nome = nomeUsuario;
        email = emailUsuario;
    }

    public static void encerrarSessao() {
        perfilAtual = null;
        usuarioId = 0;
        nome = null;
        email = null;
    }

    public static boolean isLogado() {
        return perfilAtual != null;
    }

    public static Perfil getPerfilAtual() {
        return perfilAtual;
    }

    public static int getUsuarioId() {
        return usuarioId;
    }

    public static String getNome() {
        return nome;
    }

    public static String getEmail() {
        return email;
    }
}