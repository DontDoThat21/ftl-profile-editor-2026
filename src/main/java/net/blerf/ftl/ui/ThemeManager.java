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
		"controlLtHighlight",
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
		"Panel.foreground",
		"Viewport.background",
		"ScrollPane.background",
		"ToolBar.background",
		"TabbedPane.background",
		"TabbedPane.contentAreaColor",
		"TabbedPane.foreground",
		"TabbedPane.selected",
		"TabbedPane.darkShadow",
		"TabbedPane.shadow",
		"TabbedPane.highlight",
		"TabbedPane.light",
		"Button.background",
		"Button.foreground",
		"Button.disabledText",
		"Button.select",
		"ToggleButton.background",
		"ToggleButton.foreground",
		"ToggleButton.disabledText",
		"ToggleButton.select",
		"RadioButton.background",
		"RadioButton.foreground",
		"RadioButton.disabledText",
		"RadioButton.select",
		"CheckBox.background",
		"CheckBox.foreground",
		"CheckBox.disabledText",
		"CheckBox.select",
		"Label.background",
		"Label.foreground",
		"TextField.background",
		"TextField.foreground",
		"FormattedTextField.background",
		"FormattedTextField.foreground",
		"TextArea.background",
		"TextArea.foreground",
		"TextArea.caretForeground",
		"PasswordField.background",
		"PasswordField.foreground",
		"TextPane.background",
		"TextPane.foreground",
		"EditorPane.background",
		"EditorPane.foreground",
		"ComboBox.background",
		"ComboBox.foreground",
		"List.background",
		"List.foreground",
		"List.selectionBackground",
		"List.selectionForeground",
		"Table.background",
		"Table.foreground",
		"Table.selectionBackground",
		"Table.selectionForeground",
		"TableHeader.background",
		"TableHeader.foreground",
		"Slider.background",
		"Slider.foreground",
		"ProgressBar.background",
		"ProgressBar.foreground",
		"ScrollBar.background",
		"ScrollBar.thumb",
		"ScrollBar.track",
		"ToolTip.background",
		"ToolTip.foreground",
		"Spinner.background",
		"Spinner.foreground",
		"Menu.background",
		"Menu.foreground",
		"MenuBar.background",
		"MenuBar.foreground",
		"MenuItem.background",
		"MenuItem.foreground",
		"MenuItem.selectionBackground",
		"MenuItem.selectionForeground",
		"PopupMenu.background",
		"PopupMenu.foreground",
		"OptionPane.background",
		"OptionPane.foreground",
		"OptionPane.messageForeground",
		"Separator.background",
		"Separator.foreground",
		"TitledBorder.titleColor"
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
		UIManager.put( "controlLtHighlight", new Color( 120, 124, 127 ) );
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
		UIManager.put( "TabbedPane.foreground", foreground );
		UIManager.put( "TabbedPane.selected", controlBackground );
		UIManager.put( "TabbedPane.darkShadow", new Color( 25, 25, 25 ) );
		UIManager.put( "TabbedPane.shadow", new Color( 45, 45, 45 ) );
		UIManager.put( "TabbedPane.highlight", new Color( 100, 100, 100 ) );
		UIManager.put( "TabbedPane.light", controlBackground );
		UIManager.put( "Button.background", controlBackground );
		UIManager.put( "Button.select", new Color( 82, 86, 90 ) );
		UIManager.put( "Button.disabledText", new Color( 150, 150, 150 ) );
		UIManager.put( "ToggleButton.background", controlBackground );
		UIManager.put( "ToggleButton.select", new Color( 82, 86, 90 ) );
		UIManager.put( "ToggleButton.disabledText", new Color( 150, 150, 150 ) );
		UIManager.put( "RadioButton.background", background );
		UIManager.put( "RadioButton.select", foreground );
		UIManager.put( "RadioButton.disabledText", new Color( 150, 150, 150 ) );
		UIManager.put( "CheckBox.background", background );
		UIManager.put( "CheckBox.select", foreground );
		UIManager.put( "CheckBox.disabledText", new Color( 150, 150, 150 ) );
		UIManager.put( "Slider.background", background );
		UIManager.put( "Slider.foreground", foreground );
		UIManager.put( "ProgressBar.background", secondaryBackground );
		UIManager.put( "ProgressBar.foreground", new Color( 84, 145, 190 ) );
		UIManager.put( "ScrollBar.background", background );
		UIManager.put( "ScrollBar.thumb", controlBackground );
		UIManager.put( "ScrollBar.track", secondaryBackground );
		UIManager.put( "ToolTip.background", controlBackground );
		UIManager.put( "ComboBox.background", controlBackground );
		UIManager.put( "List.background", secondaryBackground );
		UIManager.put( "List.selectionBackground", new Color( 75, 110, 175 ) );
		UIManager.put( "List.selectionForeground", Color.WHITE );
		UIManager.put( "Table.background", secondaryBackground );
		UIManager.put( "Table.selectionBackground", new Color( 75, 110, 175 ) );
		UIManager.put( "Table.selectionForeground", Color.WHITE );
		UIManager.put( "TableHeader.background", controlBackground );
		UIManager.put( "TextField.background", secondaryBackground );
		UIManager.put( "FormattedTextField.background", secondaryBackground );
		UIManager.put( "TextArea.background", secondaryBackground );
		UIManager.put( "TextArea.caretForeground", foreground );
		UIManager.put( "PasswordField.background", secondaryBackground );
		UIManager.put( "TextPane.background", secondaryBackground );
		UIManager.put( "EditorPane.background", background );
		UIManager.put( "Spinner.background", controlBackground );
		UIManager.put( "Menu.background", background );
		UIManager.put( "MenuBar.background", background );
		UIManager.put( "MenuItem.background", background );
		UIManager.put( "MenuItem.selectionBackground", new Color( 75, 110, 175 ) );
		UIManager.put( "MenuItem.selectionForeground", Color.WHITE );
		UIManager.put( "PopupMenu.background", background );
		UIManager.put( "OptionPane.background", background );
		UIManager.put( "Separator.background", new Color( 76, 76, 76 ) );

		for ( String key : themeKeys ) {
			if ( key.endsWith( ".foreground" ) ) {
				UIManager.put( key, foreground );
			}
		}
		UIManager.put( "Separator.foreground", new Color( 102, 102, 102 ) );
		UIManager.put( "TitledBorder.titleColor", foreground );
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
