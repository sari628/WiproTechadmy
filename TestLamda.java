package wiproTechademy;
interface message
{
	void show (String msg);
}

public class TestLamda {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		message m= (msg)->{
			System.out.println("Message is:");
			System.out.println(msg);
		};
m.show("Welcome to java");
	}

}
