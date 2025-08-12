class string {
    public static void main(String[] args) {
        String name = "Hritick";
        // System.out.println(name);

        // first method name.length
        // int value = name.length();
        // System.out.println(value);

        // second method name.toLowercase
        // String lstring = name.toLowerCase();
        // System.out.println(lstring);

        // third method name.toUppercase
        // String ustring = name.toUpperCase();
        // System.out.println(ustring);

        // fouth method name.trim
        // String nontrimmedString = " HRITICK " ;
        // System.out.println(nontrimmedString);
        // String trimmedString = nontrimmedString.trim();
        // System.out.println(trimmedString);

        // 5 method name.substring(int start)
        // System.out.println(name.substring(5));

        // 6 method name.substring(start and end)
        // System.out.println(name.substring(2,6));

        // 7 method of string name.replace()
        // System.out.println(name.replace('i','p'));
        // System.out.println(name.replace("ck","pj"));

        // 8 method of the string name.startswith
        // System.out.println( name.startsWith("pli"));// agag jisse start ho rahe hain
        // agr woh hua toh true aye ga nh toh false yayega ok!!

        // 9 method of string are the name.endswith
        // System.out.println( name.endsWith("ck"));

        // method 10
        // System.out.println(name.charAt(2));

        // method 11
        // String modifiedName = "Hritickkk";
        // System.out.println( modifiedName.indexOf("rit") );
        // System.out.println(modifiedName.indexOf("ckk",4));
        // System.out.println(modifiedName.lastIndexOf("kkk", 9));

        // method 15
        // System.out.println(name.equals("Hritick"));
        System.out.println(name.equalsIgnoreCase("HritiCK"));

    }
}