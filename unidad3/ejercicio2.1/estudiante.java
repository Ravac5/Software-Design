public class estudiante implements perfil {
    @Override
    public String getRol() {
        return "Estudiante";
    }

    @Override
    public String getPermisos() {
        return "Puede ver contenido académico, inscribir materias y acceder al bibliotecario digital.";
    }
}