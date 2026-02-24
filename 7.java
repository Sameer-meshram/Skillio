class ByteOverflow {
    public static void main(String[] args) {
        

        byte x = 127; 
        System.out.println("byte value: " + x);

        
        x++;
        System.out.println("(overflow): " + x);

        
        x++;
        System.out.println("again " + x);

        
        byte y = (byte) (127 + 3);
        
        System.out.println("Output " + y );
    }
}


