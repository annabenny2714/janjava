package oops;

interface TvRemote
{
	public void volumeincrease();
	public void volumedecrease();
}

interface SmartTvRemote extends TvRemote
{
	public void channelchange();
}


class TV implements SmartTvRemote
{
	@Override

public void volumeincrease() {
	System.out.println(" Volume increased");
	
}

@Override
	public void volumedecrease() {
	System.out.println(" Volume decreased");
	
	}

@Override
     public void channelchange() {
	System.out.println(" channel change=");
	
}
}
public class Interfaceprogram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		TV ob= new TV();
		ob.channelchange();
		ob.volumedecrease();
		ob.volumeincrease();

	}

}

	

	



	


