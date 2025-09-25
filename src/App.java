public class App {
    public static void main(String[] args) throws Exception {
        motor motor1 = new motor();
        motor motor2 = new motor();

        motor1.Color ="Gold";
        motor1.tipe ="maticcls";
        motor2.Color ="Red";
        motor2.tipe ="ninja";

        motor1.berdering();
        motor1.mati();
        motor1.nyala();

        motor2.berdering();
        motor2.mati();
        motor2.nyala();


    }
}
