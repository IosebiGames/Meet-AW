// Actions class: responsible for showing different pages, letting user to copy/join community link, Startup welcome message and more.

package com.java.meetaw.backend;

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.awt.datatransfer.*;
import java.io.IOException;
import java.net.*;

import com.java.meetaw.main.App;
import com.java.meetaw.main.Window;

public class Actions implements ActionListener {
	private App app;
	private ClickSound cs;
	private StringSelection link;
	private Clipboard clipboard;
	public Timer startupTimer;
	private int counter = 255;
	public JMenuItem rightCopy;
	public JPopupMenu copyMenu;
	
	public Actions(App app) {
		this.app = app;
		this.cs = new ClickSound();
		this.copyMenu = new JPopupMenu();
		this.copyMenu.setFocusable(false);
		this.rightCopy = new JMenuItem("Copy Link");
		this.startupTimer = new Timer(7, this);
	}
	public void setActions() {
		if(!app.labelList[6].getText().contains("Not provided yet")) {
			app.buttonList[0].addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					if(e.getSource() == app.buttonList[0]) {			
						copyLink();
						cs.play();
					}
				}
			});
		}else {
			app.buttonList[0].setToolTipText("Can't copy the community link.");
			app.buttonList[0].setEnabled(false);
		}
		if(!app.labelList[6].getText().contains("Not provided yet")) {
			app.buttonList[3].addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					if(e.getSource() == app.buttonList[3]) {				
						try {
							Desktop.getDesktop().browse(new URI("https://chat.whatsapp.com/GCuxTnZmKvdEb9MLT0bP6X?s=cl&p=a&iam=2"));
							cs.play();
						}catch(IOException | URISyntaxException ex) {
							System.out.println("Can't open the community invite link: " + ex.getMessage());		
						}
					}
				}
			});
		}else {	
			app.buttonList[3].setToolTipText("Can't join community without link.");
			app.buttonList[3].setEnabled(false);
		}
	    app.buttonList[1].addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				hideTitleScreen();
                app.buttonList[5].setVisible(true);
                showStoryLabels();
                cs.play();
	        }
	    });
	    app.buttonList[2].addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
                 hideTitleScreen();
                 showRuleLabels();
                 app.buttonList[5].setVisible(true);
                 cs.play();
	        }
	    });
	    app.buttonList[4].addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
                hideTitleScreen();
                app.buttonList[5].setVisible(true);
                showContactLabels();
                cs.play();
			}
	    });
	    app.buttonList[5].addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				unhideTitleScreen();
                hideRuleLabels();
                app.buttonList[5].setVisible(false);  		
                hideContactLabels();
                hideStoryLabels();
                cs.play();
			}
	    });
	    rightCopy.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				 if(e.getSource() == rightCopy) {
				      copyLink();
				      cs.play();
			   }
			}
	    });
	}
	@Override
	public void actionPerformed(ActionEvent e) {
	   counter--;
	   Window.setColor(new Color(counter, counter, counter));
	   if(counter >= 100) {
	       app.labelList[0].setVisible(true);
		   app.labelList[0].setForeground(new Color(255, 255, 255));
	   }
 	   if(counter <= 0) {
           counter = 0;
           app.labelList[0].setVisible(false);
           app.labelList[1].setVisible(true);
           app.labelList[2].setVisible(true);
           app.labelList[3].setVisible(true);
           app.labelList[4].setVisible(true);
           app.labelList[5].setVisible(true);
           app.labelList[6].setVisible(true);
           app.buttonList[0].setVisible(true);
           app.buttonList[1].setVisible(true);
           app.buttonList[2].setVisible(true);
           app.buttonList[3].setVisible(true);
           app.buttonList[4].setVisible(true);
           app.linkPanel.setVisible(true);
           app.statusPanel.setVisible(true);
           Window.setColor(new Color(4, 34, 56));
           startupTimer.stop();
	   }
 	}
	private void copyLink() {
		clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
		link = new StringSelection("https://chat.whatsapp.com/GCuxTnZmKvdEb9MLT0bP6X?s=cl&p=a&iam=2");
		clipboard.setContents(link, null);
	}
	//Rest of the methods handle what components will be hidden and what shown after those methods are being called.
	private void hideTitleScreen() {
        app.buttonList[0].setVisible(false);
        app.buttonList[1].setVisible(false);
        app.buttonList[2].setVisible(false);
        app.buttonList[3].setVisible(false);
        app.buttonList[4].setVisible(false);
        app.linkPanel.setVisible(false);
        app.statusPanel.setVisible(false);
        app.labelList[1].setVisible(false);
        app.labelList[2].setVisible(false);
        app.labelList[3].setVisible(false);
        app.labelList[4].setVisible(false);
        app.labelList[5].setVisible(false);
        app.labelList[6].setVisible(false);
	}
	private void unhideTitleScreen() {
        app.buttonList[0].setVisible(true);
        app.buttonList[1].setVisible(true);
        app.buttonList[2].setVisible(true);
        app.buttonList[3].setVisible(true);
        app.buttonList[4].setVisible(true);
        app.linkPanel.setVisible(true);
        app.statusPanel.setVisible(true);
        app.labelList[1].setVisible(true);
        app.labelList[2].setVisible(true);
        app.labelList[3].setVisible(true);
        app.labelList[4].setVisible(true);
        app.labelList[5].setVisible(true);
        app.labelList[6].setVisible(true);
	}
	private void hideStoryLabels() {
	    app.storyLabels[0].setVisible(false);
        app.storyLabels[1].setVisible(false);
        app.storyLabels[2].setVisible(false);
        app.storyLabels[3].setVisible(false);
        app.storyLabels[4].setVisible(false);
        app.storyLabels[5].setVisible(false);
        app.storyLabels[6].setVisible(false);
        app.storyLabels[7].setVisible(false);
        app.storyLabels[8].setVisible(false);
        app.storyLabels[9].setVisible(false);
        app.storyLabels[10].setVisible(false);
        app.inspirationPanel.setVisible(false);
        app.inspirationPanel2.setVisible(false);
   }
	private void showStoryLabels() {
        app.storyLabels[0].setVisible(true);
        app.storyLabels[1].setVisible(true);
        app.storyLabels[2].setVisible(true);
        app.storyLabels[3].setVisible(true);
        app.storyLabels[4].setVisible(true);
        app.storyLabels[5].setVisible(true);
        app.storyLabels[6].setVisible(true);
        app.storyLabels[7].setVisible(true);
        app.storyLabels[8].setVisible(true);
        app.storyLabels[9].setVisible(true);
        app.storyLabels[10].setVisible(true);
        app.inspirationPanel.setVisible(true);
        app.inspirationPanel2.setVisible(true);
    }
	private void hideContactLabels() {
	    app.contactLabels[0].setVisible(false);
        app.contactLabels[1].setVisible(false);
        app.contactLabels[2].setVisible(false);
        app.contactLabels[4].setVisible(false);
        app.contactLabels[5].setVisible(false);
	}
	private void showContactLabels() {
        app.contactLabels[0].setVisible(true);
        app.contactLabels[1].setVisible(true);
        app.contactLabels[2].setVisible(true);
        app.contactLabels[4].setVisible(true);
        app.contactLabels[5].setVisible(true);
	}
	private void showRuleLabels() {
		app.labelList[7].setVisible(true);
        app.labelList[8].setVisible(true);
        app.labelList[9].setVisible(true);
        app.labelList[10].setVisible(true);
        app.labelList[11].setVisible(true);
        app.labelList[12].setVisible(true);
        app.labelList[13].setVisible(true);
        app.labelList[14].setVisible(true);
        app.labelList[15].setVisible(true);
        app.labelList[16].setVisible(true);
        app.labelList[17].setVisible(true);
        app.labelList[18].setVisible(true);
   }
   private void hideRuleLabels() {
	    app.labelList[7].setVisible(false);
        app.labelList[8].setVisible(false);
        app.labelList[9].setVisible(false);
        app.labelList[10].setVisible(false);
        app.labelList[11].setVisible(false);
        app.labelList[12].setVisible(false);
        app.labelList[13].setVisible(false);
        app.labelList[14].setVisible(false);
        app.labelList[15].setVisible(false);
        app.labelList[16].setVisible(false);
        app.labelList[17].setVisible(false);
        app.labelList[18].setVisible(false);
   }
}