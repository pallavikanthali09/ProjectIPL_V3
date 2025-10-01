package Service;

import Interfaces.TeamHistory;
import interfacesImpl.RcbTeamHistory;

public class TeamHistoryGenerator 
{
	public void generatehistory(int id) {
		TeamHistory history;
		switch (id) {
		case 1: {
			//RCB history
			 history = new RcbTeamHistory();
			System.out.println(history.numberOfTrophies());
			System.out.println(history.isEliminated());
			System.out.println(history.isCurropt());
			break;
		}
		case 2 :{
							
			
			break;
		}
		}
	}

}
