package com.neusoft.planewar.client;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Point;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import com.neusoft.planewar.constant.Constant;
import com.neusoft.planewar.core.Background;
import com.neusoft.planewar.core.EnemyPlane;
import com.neusoft.planewar.core.Explode;
import com.neusoft.planewar.core.Item;
import com.neusoft.planewar.core.Missile;
import com.neusoft.planewar.core.MyFrame;
import com.neusoft.planewar.core.Plane;
import com.neusoft.planewar.util.GameUtil;
import com.neusoft.planewar.util.ImageUtil;
import com.neusoft.planewar.util.MusicUtil;

public class PlaneWarClient extends MyFrame {

	private static final int PAUSE_BTN_W = 72;
	private static final int PAUSE_BTN_H = 26;
	private static final int PAUSE_BTN_MARGIN = 8;
	private static final int PAUSE_BTN_X = Constant.GAME_WIDTH - PAUSE_BTN_W - PAUSE_BTN_MARGIN;
	private static final int PAUSE_BTN_Y = Constant.GAME_HEIGHT - PAUSE_BTN_H - PAUSE_BTN_MARGIN;

	Point center = new Point((Constant.GAME_WIDTH) / 2, (Constant.GAME_HEIGHT) / 2);
	public Plane myPlane = null;
	public List<EnemyPlane> enemyPlanes = new CopyOnWriteArrayList<>();
	public Background background = new Background(0, 4, "background_02");
	public List<Explode> explodes = new CopyOnWriteArrayList<>();
	public List<Missile> missiles = new CopyOnWriteArrayList<>();
	public List<Item> items = new CopyOnWriteArrayList<>();
	public List<MusicUtil> musics = new CopyOnWriteArrayList<>();

	public void generateEnemy() {

		// wave 12*1
		for (int i = 0; i < 6; i++) {
			EnemyPlane enemyPlane = new EnemyPlane(this, -400 + 100 * i, 300, 1, false);
			enemyPlanes.add(enemyPlane);
		}
		for (int i = 0; i < 6; i++) {
			EnemyPlane enemyPlane = new EnemyPlane(this, 50 + 80 * i, -100, 2, false);
			enemyPlanes.add(enemyPlane);
		}
		// 6*7
		enemyPlanes.add(new EnemyPlane(this, 0, 0, 5, false));
		for (int i = 0; i < 5; i++) {
			EnemyPlane enemyPlane = new EnemyPlane(this, 0, 0, 3, false);
			enemyPlanes.add(enemyPlane);
		}
		enemyPlanes.add(new EnemyPlane(this, 0, 0, 6, false));
		for (int i = 0; i < 5; i++) {
			EnemyPlane enemyPlane = new EnemyPlane(this, 0, 0, 4, false);
			enemyPlanes.add(enemyPlane);
		}
		enemyPlanes.add(new EnemyPlane(this, 0, 0, 5, false));
		for (int i = 0; i < 5; i++) {
			EnemyPlane enemyPlane = new EnemyPlane(this, -400 + 100 * i, 300, 1, false);
			enemyPlanes.add(enemyPlane);
		}
		enemyPlanes.add(new EnemyPlane(this, 0, 0, 6, false));
		for (int i = 0; i < 5; i++) {
			EnemyPlane enemyPlane = new EnemyPlane(this, 50 + 80 * i, -100, 2, false);
			enemyPlanes.add(enemyPlane);
		}
		enemyPlanes.add(new EnemyPlane(this, 0, 0, 5, false));
		for (int i = 0; i < 5; i++) {
			EnemyPlane enemyPlane = new EnemyPlane(this, 0, 0, 3, false);
			enemyPlanes.add(enemyPlane);
		}
		enemyPlanes.add(new EnemyPlane(this, 0, 0, 6, false));
		for (int i = 0; i < 5; i++) {
			EnemyPlane enemyPlane = new EnemyPlane(this, 0, 0, 4, false);
			enemyPlanes.add(enemyPlane);
		}
		enemyPlanes.add(new EnemyPlane(this, 0, 0, 5, false));
		for (int i = 0; i < 5; i++) {
			EnemyPlane enemyPlane = new EnemyPlane(this, 0, 0, 3, false);
			enemyPlanes.add(enemyPlane);
		}
		// 8*2
		enemyPlanes.add(new EnemyPlane(this, 0, 0, 5, false));
		enemyPlanes.add(new EnemyPlane(this, 0, 0, 6, false));
		for (int i = 0; i < 6; i++) {
			EnemyPlane enemyPlane = new EnemyPlane(this, -400 + 100 * i, 300, 1, false);
			enemyPlanes.add(enemyPlane);
		}
		enemyPlanes.add(new EnemyPlane(this, 0, 0, 5, false));
		enemyPlanes.add(new EnemyPlane(this, 0, 0, 6, false));
		for (int i = 0; i < 6; i++) {
			EnemyPlane enemyPlane = new EnemyPlane(this, 50 + 80 * i, -100, 2, false);
			enemyPlanes.add(enemyPlane);
		}

		enemyPlanes.add(new EnemyPlane(this, 1, 100, 100, false));

	}

	@Override
	public void launchFrame() {
		super.launchFrame();
		addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int mx = e.getX();
				int my = e.getY();
				if (mx >= PAUSE_BTN_X && mx < PAUSE_BTN_X + PAUSE_BTN_W
						&& my >= PAUSE_BTN_Y && my < PAUSE_BTN_Y + PAUSE_BTN_H) {
					GameUtil.setPaused(!GameUtil.paused);
					requestFocus();
				}
			}
		});
		addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if (myPlane != null) {
					myPlane.keyPressed(e);
				}
			}

			@Override
			public void keyReleased(KeyEvent e) {
				if (myPlane != null) {
					myPlane.keyReleased(e);
				}
			}
		});
		requestFocus();

		generateEnemy();

		new MusicUtil("bgm").start();
	}

	final long start = System.currentTimeMillis();

	@Override
	public void paint(Graphics g) {
		background.draw(g);
		if (enemyPlanes.size() > 0)
			first(g);
		else if (!myPlane.live) {
			Image img1 = ImageUtil.images.get("fail");
			g.drawImage(img1, (Constant.GAME_WIDTH - img1.getWidth(null)) / 2,
					(Constant.GAME_HEIGHT - img1.getHeight(null)) / 2, null);
		} else {
			Image img = ImageUtil.images.get("success");
			g.drawImage(img, (Constant.GAME_WIDTH - img.getWidth(null)) / 2,
					(Constant.GAME_HEIGHT - img.getHeight(null)) / 2, null);
		}
		if (myPlane != null) {
			for (Missile missile : missiles) {
				if (!GameUtil.paused) {
					missile.hitPlanes(enemyPlanes);
					missile.hitPlane(myPlane);
				}
				missile.draw(g);
			}
			myPlane.draw(g);
			for (Explode explode : explodes) {
				explode.draw(g);
			}
			for (Item item : items) {
				item.draw(g);
				if (!GameUtil.paused) {
					item.hitMyPlane(myPlane);
				}
			}

		}
		drawPauseButton(g);
	}

	private void drawPauseButton(Graphics g) {
		g.setColor(new Color(20, 22, 30, 210));
		g.fillRoundRect(PAUSE_BTN_X, PAUSE_BTN_Y, PAUSE_BTN_W, PAUSE_BTN_H, 8, 8);
		g.setColor(new Color(70, 75, 88));
		g.drawRoundRect(PAUSE_BTN_X, PAUSE_BTN_Y, PAUSE_BTN_W, PAUSE_BTN_H, 8, 8);
		g.setColor(Color.WHITE);
		g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
		String label = GameUtil.paused ? "\u7ee7\u7eed" : "\u6682\u505c";
		FontMetrics fm = g.getFontMetrics();
		int tw = fm.stringWidth(label);
		int tx = PAUSE_BTN_X + (PAUSE_BTN_W - tw) / 2;
		int ty = PAUSE_BTN_Y + (PAUSE_BTN_H + fm.getAscent() - fm.getDescent()) / 2;
		g.drawString(label, tx, ty);
	}

	public int index = 0;

	public void first(Graphics g) {
		long time = GameUtil.effectiveElapsed(start);
		if (myPlane == null && time >= 1950) {
			myPlane = new Plane(this, true);
			requestFocus();
		}
		if (time >= 3950) {
			for (index = 0; index < 12; index++) {
				enemyPlanes.get(index).draw(g);
			}
		}
		if (time >= 5950) {
			for (index = 12; index < 18; index++) {
				enemyPlanes.get(index).draw(g);
			}
		}
		if (time >= 9950) {
			for (index = 18; index < 24; index++) {
				enemyPlanes.get(index).draw(g);
			}
		}
		if (time >= 13950) {
			for (index = 24; index < 30; index++) {
				enemyPlanes.get(index).draw(g);
			}
		}
		if (time >= 15950) {
			for (index = 30; index < 36; index++) {
				enemyPlanes.get(index).draw(g);
			}
		}
		if (time >= 17950) {
			for (index = 36; index < 42; index++) {
				enemyPlanes.get(index).draw(g);
			}
		}
		if (time >= 21950) {
			for (index = 42; index < 48; index++) {
				enemyPlanes.get(index).draw(g);
			}
		}
		if (time >= 25950) {
			for (index = 48; index < 54; index++) {
				enemyPlanes.get(index).draw(g);
			}
		}
		if (time >= 31950) {
			for (index = 54; index < 62; index++) {
				enemyPlanes.get(index).draw(g);
			}
		}
		if (time >= 39950) {
			for (index = 62; index < 70; index++) {
				enemyPlanes.get(index).draw(g);
			}
		}
		if (time >= 45950 && time <= 47950) {
			Image warningImg = ImageUtil.images.get("warning");
			g.drawImage(warningImg, (Constant.GAME_WIDTH - warningImg.getWidth(null)) / 2, center.y, null);
		}
		if (time >= 55000) {
			for (index = 70; index < 71; index++) {
				enemyPlanes.get(index).draw(g);
			}
		}
	}

	public static void main(String[] args) {
		PlaneWarClient c = new PlaneWarClient();
		c.launchFrame();
	}
}
