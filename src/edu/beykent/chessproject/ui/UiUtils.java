package edu.beykent.chessproject.ui;

import java.awt.Image;
import java.net.URL;

import javax.swing.ImageIcon;

public class UiUtils {
	public static Image loadImage(String path) {
		URL url = UiUtils.class.getResource(path);
		if (url == null) {
			System.err.println("MISSING IMAGE: " + path);
			return null;
		}
		return new ImageIcon(url).getImage();
	}
}
