package net.blerf.ftl.ui;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import javax.swing.UIManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class ThemeManager {

	private static final Logger log = LoggerFactory.getLogger( ThemeManager.class );

	public static final String FLOORPLAN_BACKGROUND = "FTL.floorplan.background";
	public static final String STATUS_BACKGROUND = "FTL.status.background";

	private static final String[] themeKeys = {
		"control",
		"controlDkShadow",
		"controlHighlight",
		"controlShadow",
		"controlText",
		"info",
		"infoText",
		"text",
		"textText",
		"textHighlight",
		"textHighlightText",
		"window",
		"windowText",
		"Panel.background",
		"Viewport.background",
		"ScrollPane.background",
		"ToolBar.background",
		"TabbedPane.background",
		"TabbedPane.contentAreaColor",
		"Button.background",
		"Button.foreground",
		"ToggleButton.background",
		"ToggleButton.foreground",
		"CheckBox.background",
		"CheckBox.foreground",
		"Label.foreground",
		"TextField.background",
		"TextField.foreground",
		"FormattedTextField.background",
		"FormattedTextField.foreground",
		"TextArea.background",
		"TextArea.foreground",
		"TextPane.background",
		"TextPane.foreground",
		"EditorPane.background",
		"EditorPane.foreground",
		"ComboBox.background",
		"ComboBox.foreground",
		"List.background",
		"List.foreground",
		"Table.background",
		"Table.foreground",
		"TableHeader.background",
		"TableHeader.foreground",
		"Slider.background",
		"Spinner.background",
		"Spinner.foreground",
		"MenuItem.background",
		"MenuItem.foreground",
		"PopupMenu.background",
		"PopupMenu.foreground",
		"OptionPane.background",
		"OptionPane.messageForeground",
		"Separator.background",
		"Separator.foreground"
	};

	private static final Map<String, Object> originalValues = new HashMap<String, Object>();
	private static boolean valuesCaptured = false;
	private static boolean darkMode = false;
	private static String originalLookAndFeel = null;

	public static void setDarkMode( boolean enabled ) {
		if ( !valuesCaptured ) {
			originalLookAndFeel = UIManager.getLookAndFeel().getClass().getName();
			for ( String key : themeKeys ) {
				originalValues.put( key, UIManager.get( key ) );
			}
			originalValues.put( FLOORPLAN_BACKGROUND, UIManager.get( FLOORPLAN_BACKGROUND ) );
			originalValues.put( STATUS_BACKGROUND, UIManager.get( STATUS_BACKGROUND ) );
			valuesCaptured = true;
		}

		darkMode = enabled;
		if ( darkMode ) {
			setLookAndFeel( UIManager.getCrossPlatformLookAndFeelClassName() );
			applyDarkColors();
		} else {
			setLookAndFeel( originalLookAndFeel );
			for ( Map.Entry<String, Object> entry : originalValues.entrySet() ) {
				UIManager.put( entry.getKey(), entry.getValue() );
			}
		}
	}

	public static boolean isDarkMode() {
		return darkMode;
	}

	private static void applyDarkColors() {
		Color background = new Color( 43, 43, 43 );
		Color controlBackground = new Color( 60, 63, 65 );
		Color foreground = new Color( 235, 235, 235 );
		Color secondaryBackground = new Color( 34, 34, 34 );

		UIManager.put( "control", controlBackground );
		UIManager.put( "controlDkShadow", new Color( 25, 25, 25 ) );
		UIManager.put( "controlHighlight", new Color( 95, 99, 102 ) );
		UIManager.put( "controlShadow", new Color( 30, 30, 30 ) );
		UIManager.put( "controlText", foreground );
		UIManager.put( "info", secondaryBackground );
		UIManager.put( "infoText", foreground );
		UIManager.put( "text", secondaryBackground );
		UIManager.put( "textText", foreground );
		UIManager.put( "textHighlight", new Color( 75, 110, 175 ) );
		UIManager.put( "textHighlightText", Color.WHITE );
		UIManager.put( "window", background );
		UIManager.put( "windowText", foreground );
		UIManager.put( "Panel.background", background );
		UIManager.put( "Viewport.background", background );
		UIManager.put( "ScrollPane.background", background );
		UIManager.put( "ToolBar.background", background );
		UIManager.put( "TabbedPane.background", background );
		UIManager.put( "TabbedPane.contentAreaColor", background );
		UIManager.put( "Button.background", controlBackground );
		UIManager.put( "ToggleButton.background", controlBackground );
		UIManager.put( "CheckBox.background", background );
		UIManager.put( "Slider.background", background );
		UIManager.put( "ComboBox.background", controlBackground );
		UIManager.put( "List.background", secondaryBackground );
		UIManager.put( "Table.background", secondaryBackground );
		UIManager.put( "TableHeader.background", controlBackground );
		UIManager.put( "TextField.background", secondaryBackground );
		UIManager.put( "FormattedTextField.background", secondaryBackground );
		UIManager.put( "TextArea.background", secondaryBackground );
		UIManager.put( "TextPane.background", secondaryBackground );
		UIManager.put( "EditorPane.background", background );
		UIManager.put( "Spinner.background", controlBackground );
		UIManager.put( "MenuItem.background", background );
		UIManager.put( "PopupMenu.background", background );
		UIManager.put( "OptionPane.background", background );
		UIManager.put( "Separator.background", new Color( 76, 76, 76 ) );

		for ( String key : themeKeys ) {
			if ( key.endsWith( ".foreground" ) ) {
				UIManager.put( key, foreground );
			}
		}
		UIManager.put( "Separator.foreground", new Color( 102, 102, 102 ) );
		UIManager.put( FLOORPLAN_BACKGROUND, secondaryBackground );
		UIManager.put( STATUS_BACKGROUND, controlBackground );
	}

	private static void setLookAndFeel( String className ) {
		try {
			UIManager.setLookAndFeel( className );
		}
		catch ( Exception e ) {
			log.error( "Failed to set look and feel for dark mode: "+ className, e );
		}
	}
}
