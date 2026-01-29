
class LectureRandom{
    public static void main(String args[]) {
        double x = Math.random() * 5;
        System.out.println(x);
        
        double y = Math.random() * 5 + 15;
        System.out.println(y);
        
        System.out.println(Math.random() * (6767 - 1024) + 1024);
        
        System.out.println((int)(Math.random() * (42 - (-13)) + (-13)));
        int low = (int)(Math.random() * (55-30) + 30);
        int high = (int)(Math.random() * (105-80) + 80);
        int answer = (int)(Math.random() * (high - low) + low);
        
        System.out.println(answer);
        
        
    }
}
