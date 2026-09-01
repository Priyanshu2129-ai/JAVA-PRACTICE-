class Admission {
    public static void main(String[]args){
        int marks = 72;
        boolean entrancePass = true;
        if (marks >= 75 && entrancePass) {
            System.out.println("Direct Admission");
        } else if (marks >= 60 || entrancePass) {
            System.out.println("Eligible");
        } else {
            System.out.println("Not eligible");
        }
    }
}    