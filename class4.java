public class class4 {
  public static void main(String[] args) {
      int a = 2147483647;
      byte b = 127;
      short c = 32767;
      long d = 2147483647L;
      System.out.println(" Byte = " + b );
      // Dekho yha byte= ek string hai means ki set of characters.
      // String ko print karane k liye double quote "" lagana pdta
      // + means sath me aap uske sath ky add karna chahte ho...
      // Apko lgega ki hamne a ke sath "" kyu ni lagaya...
      //Agr, lagate toh int a = 2147...ni khali a print ho jata..
      System.out.println(" Short = " + c);
      System.out.println(" Integer = " + a);
      System.out.println(" Long = " + d);
      System.out.println("These are the minimum value for Datatypes..");
  }
}