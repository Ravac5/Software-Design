public class fabricaEstudiante extends fabricaPerfiles {
    @Override
    public perfil crearPerfil() {
        System.out.println("Fabricando perfil de Estudiante...");
        return new estudiante();
    }
}