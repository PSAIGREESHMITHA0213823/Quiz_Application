
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Collect_Details_Of_Player cdof=new Collect_Details_Of_Player ();
		cdof.CollectData();
		cdof.Ask_User_To_Take_Quiz();
		Rules r=new Rules();
		r.Print_Rules();
		Questions q=new Questions();
		cdof.Question1();
		cdof.display();
		cdof.certificate();
	
	}

}
