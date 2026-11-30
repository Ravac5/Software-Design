public class fabricaDocente extends fabricaPerfiles {
    @Override
    public perfil crearPerfil() {
        System.out.println("Fabricando perfil de Docente...");
        return new docente();
    }
}