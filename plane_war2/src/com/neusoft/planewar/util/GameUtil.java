package com.neusoft.planewar.util;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;

import javax.imageio.ImageIO;

import javazoom.jl.player.Player;

/**
 * 获取当前项目中各种资源
 * @author zzk
 *
 */
public class GameUtil {

	public static volatile boolean paused = false;
	private static long pausedTimeTotal = 0;
	private static long pauseStartedAt = 0;

	public static void setPaused(boolean p) {
		if (p == paused) {
			return;
		}
		long now = System.currentTimeMillis();
		if (p) {
			pauseStartedAt = now;
		} else {
			pausedTimeTotal += now - pauseStartedAt;
		}
		paused = p;
	}

	public static long effectiveElapsed(long gameStartMs) {
		long now = System.currentTimeMillis();
		long freeze = paused ? (now - pauseStartedAt) : 0;
		return now - gameStartMs - pausedTimeTotal - freeze;
	}

	/**
	 * 根据图片的相对路径获取图片
	 * @param imagePath
	 * @return 图片
	 */
	public static Image getImage(String imagePath){
		URL url = GameUtil.class.getClassLoader().getResource(imagePath);
		BufferedImage img = null;
		try {
			img=ImageIO.read(url);
		} catch (IOException e) {
			e.printStackTrace();
			System.out.println(url);
		}
		return img;
	}
}
