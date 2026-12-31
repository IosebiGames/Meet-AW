// Location class: provides all bounds for different components for window.
// X, Y, Width and Height coordinates for them are handled here.
// If any Adjustment needed, coordinates go in 'loadLocations()' method.
package com.java.meetaw.backend;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.TitledBorder;
import com.java.meetaw.main.App;

public class Location {
	private App app;
	
	public Location(App app) {
		this.app = app;
	}
	//Covers Button and label component's locations
    public void loadLocations() {	
	    //locations behind buttons
    	app.buttonList[0].setBounds(665, 375, 50, 43);
	    app.buttonList[1].setBounds(100, 170, 210, 40);
	    app.buttonList[2].setBounds(100, 225, 210, 40);
	    app.buttonList[3].setBounds(720, 375, 55, 43);
	    app.buttonList[4].setBounds(100, 280, 210, 40);
	    app.buttonList[5].setBounds(10, 390, 210, 40);
	    
	    //Locations behind default labels
	    app.labelList[0].setBounds(235, 170, 349, 60);
	    app.labelList[1].setBounds(371, 335, 444, 36);
	    app.labelList[2].setBounds(40, 335, 468, 36);
	    app.labelList[3].setBounds(199, 22, 450, 36);
	    app.labelList[4].setBounds(611, 69, 256, 256);
	    app.labelList[5].setBounds(10, 4, 282, 36);
	    app.labelList[6].setBounds(10, 5, 282, 36);
	    app.labelList[7].setBounds(175, 10, 660, 36);
	    app.labelList[8].setBounds(20, 40, 900, 36);
	    app.labelList[9].setBounds(20, 70, 900, 36);
	    app.labelList[10].setBounds(20, 100, 920, 36);
	    app.labelList[11].setBounds(20, 130, 920, 36);
	    app.labelList[12].setBounds(20, 160, 920, 36);
	    app.labelList[13].setBounds(20, 188, 920, 36);
	    app.labelList[14].setBounds(20, 214, 920, 36);
	    app.labelList[15].setBounds(20, 240, 920, 36);
	    app.labelList[16].setBounds(7, 280, 920, 36);
	    app.labelList[17].setBounds(130, 310, 920, 36);
	    app.labelList[18].setBounds(130, 340, 920, 36);
	    
	    //Contact text locations
		app.contactLabels[0].setBounds(40, 10, 760, 36);
		app.contactLabels[1].setBounds(70, 40, 730, 36);
		app.contactLabels[2].setBounds(70, 70, 730, 36);
		app.contactLabels[4].setBounds(70, 100, 735, 36);
		app.contactLabels[5].setBounds(25, 155, 850, 36);
		
		//Story text parts's locations.
		app.storyLabels[0].setBounds(10, 10, 815, 36);
		app.storyLabels[1].setBounds(10, 30, 810, 36);
		app.storyLabels[2].setBounds(10, 50, 819, 36);
		app.storyLabels[3].setBounds(10, 70, 822, 36);
		app.storyLabels[4].setBounds(10, 90, 822, 36);
		app.storyLabels[5].setBounds(10, 110, 822, 36);
		app.storyLabels[6].setBounds(10, 130, 822, 36);
		app.storyLabels[7].setBounds(10, 150, 822, 36);
		app.storyLabels[8].setBounds(254, 183, 822, 36);
		app.storyLabels[9].setBounds(14, 16, 822, 59);
		app.storyLabels[10].setBounds(15, 16, 822, 59);
		
		//Panel locations
		app.linkPanel.setBounds(371, 375, 290, 43);
		app.statusPanel.setBounds(50, 375, 290, 43);
		app.inspirationPanel.setBounds(10, 220, 830, 80);
		app.inspirationPanel2.setBounds(10, 300, 830, 80);
	}
    public void loadHints() {
    	//Texts which appears after user hovers mouse on button
    	app.buttonList[0].setToolTipText("Left click to copy.");
    	app.buttonList[1].setToolTipText("Find out story behind Community.");
    	app.buttonList[2].setToolTipText("Check what the community rules are");
    	app.buttonList[3].setToolTipText("Left click to Join the group.");
    	app.buttonList[4].setToolTipText("Want to contact about anything? click to see contact details.");
    	app.buttonList[5].setToolTipText("Click to go back to title screen.");
    	app.labelList[5].setToolTipText("How the status works: If there is any major limitation that community is facing (Chats unavailable, Community can't be reached due to maintenance) this Status will be updated by the developer manually.");
    }
    public void setSpecific() {
    	//specific labels that have different Foreground colors and Fonts, so automated loop doesn't set in a needed way
    	app.labelList[1].setForeground(new Color(0, 255, 255));
    	app.labelList[2].setForeground(new Color(0, 255, 255));
    	app.labelList[3].setForeground(new Color(255, 255, 255));
    	app.labelList[0].setFont(new Font("Tahoma", Font.BOLD, 45));
    	app.labelList[1].setFont(new Font("Tahoma", Font.ITALIC, 16));
    	app.labelList[2].setFont(new Font("Tahoma", Font.ITALIC, 16));
    	app.labelList[3].setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 26));
		app.labelList[16].setForeground(Color.green);
		app.labelList[17].setForeground(new Color(255, 153, 153));
		app.labelList[18].setForeground(Color.yellow);
		app.labelList[16].setVisible(false);
		app.labelList[17].setVisible(false);
		app.labelList[18].setVisible(false);
		
		// Last line colors in "our story" such as "How community inspired people", community before 2027 and so on.
		app.storyLabels[6].setForeground(Color.green);
		app.storyLabels[7].setForeground(Color.magenta);
		app.storyLabels[8].setForeground(Color.cyan);
		
		// Title border with golden/white shades for members's stories.
		app.inspirationPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createTitledBorder(BorderFactory.createSoftBevelBorder(1, Color.white, new Color(212, 175, 55))), "CLINTTECH/Nigeria", 2, TitledBorder.CENTER, new Font("Tahoma", Font.BOLD, 15), Color.white));
		app.inspirationPanel2.setBorder(BorderFactory.createTitledBorder(BorderFactory.createTitledBorder(BorderFactory.createSoftBevelBorder(1, Color.white, new Color(212, 175, 55))), "Yung Stalion/Nigeria", 2, TitledBorder.CENTER, new Font("Tahoma", Font.BOLD, 15), Color.white));
		app.contactLabels[4].setForeground(Color.white);
		app.contactLabels[5].setForeground(Color.red);
    }
}