// This Java source code was written by 'IosebiGames' and all visible comments have to do nothing with AI or LLMs.
// Comments are used to describe which fields are responsible for what.
// this makes code easier to understand.
// comments under this code should not be confused with AI copy-paste.

// App class: Loads Swing components such as buttons, labels, their fonts and essential for them classes.
// Also includes main method

package com.java.meetaw.main;

import javax.swing.*;
import java.awt.*;
import com.formdev.flatlaf.FlatLightLaf;
import com.java.meetaw.backend.Actions;
import com.java.meetaw.backend.Location;
import com.java.meetaw.backend.Status;

public class App {
	public JButton[] buttonList;
	public JLabel[] labelList, contactLabels, storyLabels;
	public JPanel linkPanel;
	public JPanel statusPanel;
	public JPanel inspirationPanel, inspirationPanel2;
	private Actions a;
	public Window window;
	private Status status;
	private Location loc;
	
	public App() {
		window = new Window();
		a = new Actions(this);
		status = new Status(this);
		loc = new Location(this);
		
        buttonList = new JButton[] {
          new JButton("📄"),
          new JButton("Our Story 💭"),
          new JButton("Community rules ⚖️"),
          new JButton("⛓️"),
          new JButton("Contact 📨"),
          new JButton("Go Back  🔑")};
        labelList = new JLabel[] {
          new JLabel("Welcome to us"),
          new JLabel("Want to meet people? check out the community link below:"),
          new JLabel("is community down?  See the status below:"),
          new JLabel("Meet People Around The World"),
          new JLabel(""),
          new JLabel(""),
          new JLabel("Link: https://chat.whatsapp.com/GC"),
          new JLabel("Below you can see what rules and values of our community are 👇:"),
          new JLabel("📌 Respect everyone and all cultures: Accept everyone regardless of their culture, religion or beliefs. ✔"),
          new JLabel("📌 Be kind, honest and friendly: our community will build better trust when people care about each other. ✔"),
          new JLabel("📌 Protect Member's privacy: ask member for permission before calling them or making personal requests. ✔"),
          new JLabel("📌 Accept member's decision: Respect anyone who declines requests. ✔"),
          new JLabel("📌 If you want to advertise your product, community or bussiness, please ask community admin for permission. ✔"),
          new JLabel("📌 No hate speech, scams, unsolicited advertising, bullying or harassment. ❌"),
          new JLabel("📌 No inappropriate content or unwanted sexual messages, No begging or requesting money. ❌"),
          new JLabel("📌 No pressuring anyone to share photos, personal information, or join other groups. ❌"),
          new JLabel("different countries, different cultures, one Community: We highly demand Respect, Honesty, Friendliness, and Kindness."),
          new JLabel("Please note that violating those rules may result in being removed from community."),
          new JLabel("If you notice anybody who is violating those rules, Feel free to inform community admin.")};
         contactLabels = new JLabel[] {
          new JLabel("in case if you have any questions, offers or issues that persist to contact for, feel free to use details below:"),
          new JLabel("📌 Official website: https://meetpeopleworldwide.netlify.app"),
          new JLabel("📌 Our Telegram: @MeetPeopleAroundTheWorld"),
          new JLabel("📌 Developer of this App: https://github.com/IosebiGames"),
          new JLabel("⛳ If you have very general questions, you can ask them to our Bot (JARVIS) who is willing to answer."),
          new JLabel("💎 keep valid reason for contacting. Genuine reason over spam or unimportant questions will be appreciated.")};
         storyLabels = new JLabel[] {
          new JLabel("Story behind this community started when owner, Estuardo wanted for people to communicate across the countries."),
          new JLabel("instead of creating typical community, he created a place where people can speak freely and be themselves."),
          new JLabel("it doesn't matter what is your nationality, culture of belief, sometimes you want to talk to people from other countries."),
          new JLabel("He still believes that world becomes better place when people understand each other beyond geographical borders."),
          new JLabel("This lets member to discuss travel, practice each other's language and share their experiences."),
          new JLabel("What matters is quality: When you join, you don't rush to make friends, first you have to get known by other members."),
          new JLabel("Very well before 2027, community already has more than 100 active members and it only appears to grow daily."),
          new JLabel("What are you waiting for? don't choose community of thousand emptiness, choose to meet people around the world."),
          new JLabel("How Community inspired different members:"),
          new JLabel("<html><body>Community inspired me by reminding that genuine human connection goes beyond countries, cultures, languages <br>and backgrounds. it strengthened my belief that we can create a community where diversity brings us together <br>rather than separates us.</body></html>"),
          new JLabel("<html><body>Meet People Around The World was nice experience to me. I've had opportunity to interact with people around the world and make connections I probably wouldn’t have made otherwise.</body></html>"),};
         
		linkPanel = new JPanel();
		linkPanel.setBorder(BorderFactory.createLineBorder(new Color(212, 175, 55), 2));
		linkPanel.setLayout(null);
		linkPanel.setVisible(false);
		
		statusPanel = new JPanel();
		statusPanel.setBorder(BorderFactory.createLineBorder(new Color(212, 175, 55), 2));
		statusPanel.setVisible(false);
		statusPanel.setLayout(null);
	
		inspirationPanel = new JPanel();
        inspirationPanel.setBackground(new Color(4, 34, 56));
		inspirationPanel.setVisible(false);
		inspirationPanel.setLayout(null);
		
		inspirationPanel2 = new JPanel();
		inspirationPanel2.setBackground(new Color(4, 34, 56));
		inspirationPanel2.setVisible(false);
		inspirationPanel2.setLayout(null);
		
		for(int i = 0; i <= 3; i++) {
			labelList[i].setFocusable(false);
			labelList[i].setVisible(false);
		}
		loc.loadHints();
		for(JButton buttons : buttonList) {
			buttons.setVisible(false);
			buttons.setFocusable(false);
			buttons.setBackground(Color.white);
			buttons.setForeground(Color.black);
			buttons.setBorder(BorderFactory.createLineBorder(new Color(212, 175, 55), 2));
			Window.add(buttons);
		}
		labelList[4].setOpaque(true);
		labelList[4].setIcon(new ImageIcon(getClass().getResource("/res/in-app_community_logo.png")));
		labelList[4].setBorder(BorderFactory.createLineBorder(new Color(232, 175, 55), 3));
		labelList[4].setVisible(false);
		
		labelList[5].setForeground(Color.black);
		labelList[5].setVisible(false);
		
		labelList[6].setForeground(Color.black);
		labelList[6].setVisible(false);

		for(int i = 7; i <= 15; i++) {
			labelList[i].setForeground(Color.white);
			labelList[i].setVisible(false);
		}
		for(int i = 0; i < contactLabels.length; i++) {
			contactLabels[i].setForeground(Color.white);
			contactLabels[i].setVisible(false);
		}
		for(int i = 0; i < storyLabels.length; i++) {
			storyLabels[i].setForeground(Color.white);
			storyLabels[i].setVisible(false);
		}
		for(int i = 0; i < labelList.length; i++) {
			Window.add(labelList[i]);
		}
		for(int i = 0; i < contactLabels.length; i++) {
	    	Window.add(contactLabels[i]);
	    }
		for(int i = 0; i <= 8; i++) {
			Window.add(storyLabels[i]);	
		}
        loc.loadLocations();
        loc.setSpecific();
		Window.add(linkPanel);
		Window.add(statusPanel);
		Window.add(inspirationPanel);
		Window.add(inspirationPanel2);
		Window.remove(labelList[5]);
		Window.remove(labelList[6]);
		linkPanel.add(labelList[6]);
		statusPanel.add(labelList[5]);
		inspirationPanel.add(storyLabels[9]);
		inspirationPanel2.add(storyLabels[10]);
		a.setActions();
		a.copyMenu.add(a.rightCopy);
		linkPanel.setComponentPopupMenu(a.copyMenu);
		setFonts();
		status.setCommunityStatus("operational");
		a.startupTimer.start();
		Window.show();
	}
	private void setFonts() {
		for(int i = 0; i < buttonList.length; i++) {
			buttonList[i].setFont(new Font("SansSerif", Font.PLAIN, 16));
		}
		for(int i = 5; i <= 18; i++) {
			labelList[i].setFont(new Font("SansSerif", Font.BOLD, 16));
		}
		for(int i = 0; i < contactLabels.length; i++) {
			contactLabels[i].setFont(new Font("SansSerif", Font.BOLD, 14));
		}
		for(int i = 0; i < storyLabels.length; i++) {
			storyLabels[i].setFont(new Font("SansSerif", Font.BOLD, 14));
		}
		for(int i = 16; i <= 18; i++) {
			labelList[i].setFont(new Font("Tahoma", Font.BOLD, 14));	
		}
	}
	public static void main(String[] args) {
		FlatLightLaf.setup();
		SwingUtilities.invokeLater(App :: new);   
    }
}