public class ejercicio3main {
    public static void main(String[] args) {
        notificationfactory emailFactory = new emailfactory();
        emailFactory.deliver("Su contraseña ha sido actualizada exitosamente.");

        System.out.println();

        notificationfactory smsFactory = new smsfactory();
        smsFactory.deliver("Su código de verificación es: 123456");
    }
}
