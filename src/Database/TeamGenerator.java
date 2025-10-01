package Database;

import Entity.Team;

public class TeamGenerator 
{
	public static Team getRcbTeam() {
		Team t = new Team();
		t.setId(1);
		t.setTeamName("RCB");
		t.setTeamCaptian("Rajat Patidar");
		t.setTeamRank(1);
		t.setNRR(15.25f);
		return t;
	}

}
