package net.blerf.ftl.ui.hud;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.font.LineMetrics;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.JComponent;


/**
 * A glasspane-like layer to select squares.
 *
 * Usage: setVisible(), setCriteria(), setCallback()
 * To cancel selection, call reset();
 */
public class SquareSelector<T> extends JComponent {

	private SquareCriteria defaultCriteria = new SquareCriteria();

	private Map<Rectangle, T> squareRegionCoordMap = new LinkedHashMap<Rectangle, T>();
	private SquareCriteria squareCriteria = defaultCriteria;
	private SquareSelectionCallback callback = null;
	private Point mousePoint = new Point( -1, -1 );
	private Rectangle currentRect = null;
	private boolean paintDescription = false;
	private double scale = 1.0;


	public SquareSelector() {
	}

	public void clearSquarsCoordMap() {
		currentRect = null;
		squareRegionCoordMap.clear();
	}

	public void putSquareRegionCoordMap( Map<Rectangle, T> squareRegionCoordMap ) {
		this.squareRegionCoordMap.putAll( squareRegionCoordMap );
	}

	public void setScale( double scale ) {
		this.scale = Math.max( 0.01, scale );
		this.repaint();
	}

	public void setMousePoint( int x, int y ) {
		if ( x >= 0 ) x = (int)(x / scale);
		if ( y >= 0 ) y = (int)(y / scale);
		if ( mousePoint.x != x || mousePoint.y != y ) {
			mousePoint.x = x;
			mousePoint.y = y;

			Rectangle newRect = null;
			if ( mousePoint.x > 0 && mousePoint.y > 0 ) {
				for ( Rectangle k : squareRegionCoordMap.keySet() ) {
					if ( k.contains( mousePoint ) ) {
						newRect = k;
						break;
					}
				}
			}
			if ( newRect != currentRect ) {
				repaintRectangle( currentRect );
				currentRect = newRect;
				repaintRectangle( currentRect );
			}
		}
	}

	private Rectangle getScaledRectangle( Rectangle rectangle ) {
		if ( rectangle == null ) return null;
		return new Rectangle(
			(int)(rectangle.x*scale),
			(int)(rectangle.y*scale),
			(int)Math.ceil( rectangle.width*scale ),
			(int)Math.ceil( rectangle.height*scale )
		);
	}

	private void repaintRectangle( Rectangle rectangle ) {
		Rectangle scaled = getScaledRectangle( rectangle );
		if ( scaled != null ) repaint( scaled );
	}

	public T getSquareCoord() {
		T squareCoord = null;
		if ( squareRegionCoordMap.containsKey( currentRect ) ) {
			squareCoord = squareRegionCoordMap.get( currentRect );
		}
		return squareCoord;
	}

	public Rectangle getSquareRectangle() {
		return currentRect;
	}

	public Point getSquareCenter() {
		Point result = null;
		if ( currentRect != null ) {
			int centerX = currentRect.x + currentRect.width/2;
			int centerY = currentRect.y + currentRect.height/2;
			result = new Point( centerX, centerY );
		}
		return result;
	}

	public Point getScaledSquareCenter() {
		Point result = getSquareCenter();
		if ( result != null ) {
			result.x = (int)(result.x * scale);
			result.y = (int)(result.y * scale);
		}
		return result;
	}

	/** Sets the logic which decides square color and selectability. */
	public void setCriteria( SquareCriteria sc ) {
		if ( sc != null ) {
			squareCriteria = sc;
		} else {
			squareCriteria = defaultCriteria;
		}
	}

	public SquareCriteria getCriteria() { return squareCriteria; }

	public boolean isCurrentSquareValid() {
		return squareCriteria.isSquareValid( this, getSquareCoord() );
	}

	public void setCallback( SquareSelectionCallback cb ) {
		callback = cb;
	}
	public SquareSelectionCallback getCallback() {
		return callback;
	}

	public void setDescriptionVisible( boolean b ) {
		if ( paintDescription != b ) {
			paintDescription = b;
			this.repaint();
		}
	}

	public void reset() {
		this.setVisible( false );
		setDescriptionVisible( false );
		setCriteria( null );
		setCallback( null );
		setMousePoint( -1, -1 );
	}

	@Override
	public void paintComponent( Graphics g ) {
		super.paintComponent( g );

		Graphics2D g2d = (Graphics2D)g;
		Color prevColor = g2d.getColor();

		if ( paintDescription && squareCriteria != null ) {
			String desc = squareCriteria.getDescription();
			if ( desc != null ) {
				LineMetrics lineMetrics = g2d.getFontMetrics().getLineMetrics( desc, g2d );
				int descHeight = (int)lineMetrics.getAscent() + (int)lineMetrics.getDescent();
				int descX = 8;
				int descY = descHeight + 6;
				g2d.setColor( Color.BLACK );
				g2d.drawString( desc, descX, descY );
			}
		}

		if ( currentRect != null ) {
			Color squareColor = squareCriteria.getSquareColor( this, getSquareCoord() );
			if ( squareColor != null ) {
				Rectangle screenRect = getScaledRectangle( currentRect );
				g2d.setColor( squareColor );
				g2d.drawRect( screenRect.x, screenRect.y, (screenRect.width-1), (screenRect.height-1) );
				g2d.drawRect( screenRect.x+1, screenRect.y+1, (screenRect.width-1)-2, (screenRect.height-1)-2 );
				g2d.drawRect( screenRect.x+2, screenRect.y+2, (screenRect.width-1)-4, (screenRect.height-1)-4 );
			}
		}

		g2d.setColor( prevColor );
	}



	public static class SquareCriteria<T> {
		private Color validColor = Color.GREEN.darker();
		private Color invalidColor = Color.RED.darker();

		/** Returns a message describing what will be selected. */
		public String getDescription() {
			return null;
		}

		/** Returns a highlight color when hovering over a square, or null for none. */
		public Color getSquareColor( SquareSelector squareSelector, T squareCoord ) {
			if ( squareCoord == null ) return null;
			if ( isSquareValid( squareSelector, squareCoord ) ) {
				return validColor;
			} else {
				return invalidColor;
			}
		}

		/** Returns true if a square can be selected, false otherwise. */
		public boolean isSquareValid( SquareSelector squareSelector, T squareCoord ) {
			if ( squareCoord == null ) return false;
			return true;
		}
	}



	public interface SquareSelectionCallback<T> {
		/** Responds to a clicked square, returning true to continue selecting. */
		boolean squareSelected( SquareSelector squareSelector, T squareCoord );
	}
}
