class Method_Overloading {

	public static void main(String[] args) {

		System.out.println(add(24,24));
		System.out.println(add(24,24,24));

		
	}

	private static int add(int a, int b, int c) {
		return a+b+c ;
	}

	private static int add(int i, int j) {
		
		return i+j ;
	}
}
