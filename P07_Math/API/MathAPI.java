package P07_Math.API;

public class  MathAPI {
    public static void main(String[] args) {
        System.out.println(Math.abs(-10)); //Use to make -ve to +ve value
        System.out.println(Math.min(12,15)); // pick smallest value
        System.out.println(Math.max(20,22)); //pick greater value
        System.out.println((int)Math.floor(17.8)); // point wali value ko kam karke 0 karta hai
        System.out.println((int)Math.ceil (7.2));
        System.out.println((int)Math.round(10.4)); // .5 ya usse jada hai toh use 11 kar dega ni toh 10
        System.out.println((int)Math.sqrt(400));
        System.out.println((int)Math.cbrt(27));
        System.out.println((int)Math.pow(7,2)); // means 7 ke upar 2 power chadhani hai
// int hta denge toh .0 lg jyega integer value k aage

    }
}
