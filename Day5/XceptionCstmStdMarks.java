public  class XceptionCstmStdMarks{
    public static void main(String[] args) {
        try {
            int a=101;
            nummAccptor(a);
           
        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }
    }

    static void nummAccptor(int a ) throws InvalidMarksException{
            if(a<0||a>100){
             throw new  InvalidMarksException("Number out of range");
            }
            System.out.println("Number is within the range "+a);
    }
}

 class InvalidMarksException extends  Exception{
        InvalidMarksException(String m){
            super(m);
        }
}