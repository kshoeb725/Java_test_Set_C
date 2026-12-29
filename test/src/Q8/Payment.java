package Q8;


interface sucess{
	void success();
	

}

interface failed{
	void Failed_transcation();
}

class Transcation implements sucess , failed{

	@Override
	public void Failed_transcation() {
		// TODO Auto-generated method stub
		System.out.println("transcation failed");
		
	}

	@Override
	public void success() {
		// TODO Auto-generated method stub
		System.out.println("transcation sucess");
		
	}
	
}
public class Payment  {
	public static void main(String[] args) {
		
	
	Transcation transcation = new Transcation();
	transcation.Failed_transcation();
	transcation.success();
	}
	
}
