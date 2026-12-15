public class ChinaTrip {
    public static void main(String[] args) {
        String name = "Future Legend";
        int moneyInCFA = 85000;
        double cfaToRmbRate = 0.012;    // 1 FCFA is about 0.012 Chinese Yuan

        double moneyInYuan = moneyInCFA * cfaToRmbRate;

        System.out.println("Name: " + name);
        System.out.println("Cash in China (RMB): " + moneyInYuan);
    }
}