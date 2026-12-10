package net.blerf.ftl.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.UIManager;


public class DumpPanel extends JPanel {

	private JTextArea dumpArea = null;


	public DumpPanel() {
		super( new BorderLayout() );

		dumpArea = new JTextArea( "" );
		dumpArea.setEditable( false );
		dumpArea.setFont( new Font( Font.MONOSPACED, Font.PLAIN, dumpArea.getFont().getSize() ) );
		//dumpArea.setOpaque( false );
		applyTheme();
		JScrollPane dumpScrollPane = new JScrollPane( dumpArea );
		this.add( dumpScrollPane, BorderLayout.CENTER );
	}

	public void setText( String s ) {
		dumpArea.setText( s );
		dumpArea.setCaretPosition( 0 );
		dumpArea.repaint();
	}

	public void applyTheme() {
		dumpArea.setBackground( UIManager.getColor( "TextArea.background" ) );
		dumpArea.setForeground( UIManager.getColor( "TextArea.foreground" ) );
	}
}
