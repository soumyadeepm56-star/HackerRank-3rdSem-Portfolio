public class Solution {
    public static String timeConversion(String s) {
        String ap = s.substring(8, 10);
        int h = Integer.parseInt(s.substring(0, 2));
        String rest = s.substring(2, 8);
        if (ap.equals("AM") && h == 12) h = 0;
        else if (ap.equals("PM") && h != 12) h += 12;
        return String.format("%02d%s", h, rest);
    }
}
