package interfacesImpl;

import Interfaces.TeamHistory;

public class RcbTeamHistory implements TeamHistory
{

	@Override
	public int numberOfTrophies() {
		int trophies = 3;
		return trophies;
	}

	@Override
	public boolean isEliminated() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean isCurropt() {
		// TODO Auto-generated method stub
		return false;
	}
}
