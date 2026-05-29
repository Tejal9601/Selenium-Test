package mostAskedQuestions;

import java.util.Arrays;
import java.util.HashMap;

public class MAQ {

	public static void main(String[] args) {
	MAQ p= new MAQ();
	p.a5();

	}

	public void a1() {
		String a="Selenium and java ";
		for (int i=a.length()-1;i>=0;i--) {
			System.out.print(a.charAt(i));
		}
	}
	public void a2 () {
		//word reverse 
		String a="Automation testing ";
		String parts []=a.split(" ");
		for (int i=parts.length-1;i>=0;i--) {
			System.out.println(parts[i]);
		}
		
	}
	public void a3() {
		//White space remove
		String a="          Hello   Worls";
		String result =a.replaceAll("\\s+", "");
		System.out.println(result);
	}
	public void a4() {
		String a="automation";
		HashMap<Character, Integer> map = new HashMap<>();
		for (char c:a.toCharArray()) {
			map.put(c, map.getOrDefault(c, 0)+1);
		}
		map.forEach((key,value)->System.out.println(key+" "+value));
		
	}
	public void a5() {
		//Greater number 
	int a[]= {1,3,4,7};
	int max=a[0];
	for (int i=1;i<a.length;i++) {
		if (a[i]>max) {
			max=a[i];
		}
	}
	System.out.println(max);
}}
