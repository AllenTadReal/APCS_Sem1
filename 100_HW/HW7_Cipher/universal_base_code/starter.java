
import pkg.*;
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		String x = new String("6v lvp u5vuy5 y1z5 qpsqy5r");	
		String y = Cipher.encode(x);
		System.out.println(y);
		
		String z = new String("sv8vq17r 1r q25 85rq");	
		String w = Cipher.encode(z);
		System.out.println(w);
		
		String g = new String("q25 z5l qv wpx85s f 1r gg");	
		String h = Cipher.encode(g);
		System.out.println(h);
		
		String a = new String("z8r8v 6yzzc 64r8 oys sx z8r8v 6y4z6 ty 18t oys 9yqz");	
		String b = Cipher.keyedEncode(a, 33);
		System.out.println(b);
		
		String c = new String("29y4 v4 v2q9w1r 05sr5l wpx85s 1r z5l qv d");	
		String d = Cipher.encode(c);
		System.out.println(d);
		
		String e = new String("a8 1oy 92 1kx rxdj in 4");	
		String f = Cipher.keyedEncode(e, 8);
		System.out.println(f);
		
		String i = new String("549q94u8 q3t sxys0u3 q7u 2e vqb47y9u bq7yqr1u 3q2u8");	
		String j = Cipher.keyedEncode(i, 13);
		System.out.println(j);
		
		String we = new String("12xgx2cy g3d e98e6c3 gzc 4s bgv2z8xc vgz8gf5c 3g4cy");	
		String wewe = Cipher.keyedEncode(we, 29);
		System.out.println(wewe);
		
		String za = new String("lvpo5 rp775rr4pyyl 7vxuy5q56 q25 41srq r57q1vw");	
		String zaza = Cipher.encode(za);
		System.out.println(zaza);

		int count = 0;
		while(count <= 36){
			String zaw = new String("u4y i1e i5 i6ita5c 314c1i66e1 i5f by6i5 hea5c zbi58 u4y");	
			String zawzaw = Cipher.keyedEncode(zaw, count);
			System.out.println(zawzaw + " " + count);
			count = count + 1;
		}
		
		int count2 = 0;
		while(count2 <= 36){
			String zar = new String("amlb mfhp7fcj jlgq fo tap s9a bjlslql aflipa lb hlg9b 210z t9ct");	
			String zarzar = Cipher.keyedEncode(zar, count2);
			System.out.println(zarzar + " " + count2);
			count2 = count2 + 1;
		}
		System.out.print("Please type out the message you want encrypted: ");
		String newString = sc.nextLine();
		System.out.print("Here is your message now encrypted: ");
		System.out.println(Cipher.keyedEncode(newString, (int)(Math.random() * (37-1) +1)));
		
	}
}
