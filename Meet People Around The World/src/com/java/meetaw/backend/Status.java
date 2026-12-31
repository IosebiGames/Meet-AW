// Status class: responsible for automated community status states. shows different states on statusLabel depending on String state.
package com.java.meetaw.backend;

import java.awt.Color;
import com.java.meetaw.main.App;

public class Status {
	private App app;
	
	public Status(App app) {
		this.app = app;
	}
	public void setCommunityStatus(String state) {
		if(state.equals("operational")) {
			app.statusPanel.setBackground(new Color(129, 178, 154));
			app.labelList[5].setText("Status: Operational");
		}else if(state.equals("unavailable")) {
			app.statusPanel.setBackground(Color.red);
			app.labelList[5].setText("Status: Unavailable");
		}else if(state.equals("maintenance")) {
			app.statusPanel.setBackground(Color.yellow);
			app.labelList[5].setText("Status: Under maintenance");
		}
	}
}