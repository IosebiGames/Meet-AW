//Window class: Responsible for entire window, provides crucial methods for components, removing them, and OS-dependent title systems.

package com.java.meetaw.main;

import javax.swing.*;
import java.awt.*;

public class Window {
	private static JFrame window;
	private String title;
	
	public Window() {
		window = new JFrame(getTitle(System.getProperty("os.name").toLowerCase()));
        window.setResizable(false);  
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setPreferredSize(new Dimension(900, 480));
        window.pack();
        window.setLocationRelativeTo(null);
        window.getContentPane().setBackground(Color.white);
        window.getContentPane().setLayout(null);
        window.setIconImage(new ImageIcon(getClass().getResource("/res/community_logo.png")).getImage());
	}
	public static void show() {
		window.setVisible(true);
	}
	public static void add(Component component) {
		window.getContentPane().add(component);
	}
	public static void setColor(Color c) {
		window.getContentPane().setBackground(c);
	}
	public static void remove(Component c) {
		window.getContentPane().remove(c);
	}
	//Different title systems across Desktop OS platforms
	public String getTitle(String os) {
	     if(os.equals("windows") || os.equals("windows 10") | os.equals("win")) {
			title = "Meet People Around The World | Windows";
		}else if(os.equals("linux") | os.equals("nix") || os.equals("nux") | os.equals("aix")) {
			title = "Meet People Around The World | Unix/Linux";
		}else if(os.equals("mac")) {
			title = "Meet People Around The World | MacOS";
		}else if(os.equals("sunos")) {
			title = "Meet People Around The World | Oracle Solaris";
		}else {
			title = "Meet People Around The World | Non-standard OS";
		}
		return title;
	}
}