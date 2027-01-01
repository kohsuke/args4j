package org.kohsuke.args4j;

public class PrintUsageTest extends Args4JTestBase {

	private class Bean {
		@Option(name = "s", usage = "1234567890123456789012345678901234567890")
		public String s;
	}

	@Override
	public Object getTestObject() {
		return new Bean();
	}

	public void testEnoughLength() {
		String[] args = { "-wrong" };
		try {
			parser.parseArgument(args);
		} catch (CmdLineException e) {
			String[] usageMessage = getUsageMessage();
			assertEquals("Shouldn't split the lines.", 1, usageMessage.length);
		}
	}

	public void testTinyUsageWidthTerminates() {
		// Widths below 6 used to give a zero or negative column width:
		// printUsage either looped forever or threw
		// StringIndexOutOfBoundsException.
		for (int width = 0; width < 6; width++) {
			parser.setUsageWidth(width);
			assertTrue(getUsageMessage().length > 0);
		}
	}

	public void testTooSmallLength() {
		String[] args = { "-wrong" };
		try {
			parser.setUsageWidth(30);
			parser.parseArgument(args);
		} catch (CmdLineException e) {
			String[] usageMessage = getUsageMessage();
			assertEquals("Should split the lines.", 2, usageMessage.length);
		}
	}

}
