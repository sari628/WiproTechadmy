package wiproTechademy;

public class enumstatus {

	public static void main(String[] args) {
		 
		enum Status
		{
			SUCCESS(200),
			ERROR(500);
			
			private final int code;
			Status(int code)
			{
				this.code=code;
			}
			public int getCode()
			{
				return code;
			}
		}
		 
			Status status= Status.SUCCESS;
			
			System.out.println(status);
			System.out.println(status.getCode());
			
			
			
			}
		 
		
}
