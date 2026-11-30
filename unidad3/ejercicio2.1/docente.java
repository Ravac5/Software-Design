public class docente implements perfil {
    @Override
    public String getRol() {
        return "Docente";
    }

    @Override
    public String getPermisos() {
        return "Puede publicar anuncios, gestionar calificaciones y acceder a recursos de investigación.";
    }
}