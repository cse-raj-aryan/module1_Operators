class ConditionalOperator{
	public static void main(String args[])
	{
		int i=10;
		System.out.println("The value of i is: "+i);

		int j=50;
		System.out.println("The value of j is: "+j);


		boolean c=i>j;
		System.out.println("The value of c is: "+c);
		// Indirect Utilization
		int r=c?(i+j):(i*j);
		System.out.println("The value of r is: "+r);

		//direct utilization
		System.out.println(c?'j':"Java");




	}
}