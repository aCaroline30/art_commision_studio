package Seguranca;

import Seguranca.SessaoUsuario.Perfil;

public class Autorizacao {

    private Autorizacao() {
    }

    public static boolean exigirLogin() {
        if (!SessaoUsuario.isLogado()) {
            System.out.println("Acesso negado: nenhum usuário está logado.");
            return false;
        }
        return true;
    }

    public static boolean temPerfil(Perfil... perfisPermitidos) {
        if (!exigirLogin()) {
            return false;
        }

        Perfil atual = SessaoUsuario.getPerfilAtual();
        for (Perfil p : perfisPermitidos) {
            if (atual == p) {
                return true;
            }
        }

        System.out.println("Acesso negado: perfil " + atual + " não tem permissão para esta ação.");
        return false;
    }
}