package com.tzjakejad.notes;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

/**
 * Dev launcher: starts the RuneLite client with this plugin loaded. Run via {@code ./gradlew run}.
 */
public class NotesPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(NotesPlugin.class);
		RuneLite.main(args);
	}
}
