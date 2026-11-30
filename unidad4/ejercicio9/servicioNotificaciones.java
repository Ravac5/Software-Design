public class servicioNotificaciones implements observadorEvento {
    @Override
    public void manejar(evento evento) {
        System.out.println("Notificaciones: enviando correo de bienvenida a " + evento.get("nombre")
                + " (usuario " + evento.get("usuarioId") + ")");
    }
}
