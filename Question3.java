package AcasaJavaLab;

public class Question3 {
	public static String append(String ... args){
		String result="";
		for (String a:args)
		result=result+a;
		return result ;
		}
		public static void main(String [] args){
			
		System.out.println(append("hello"," ","world"));
		System.out.println(append("Guten "," Morgen"," liebe"," Sorgen "," !!!"," GUTEN ABEND!!!!!!"));
		}
		
}
