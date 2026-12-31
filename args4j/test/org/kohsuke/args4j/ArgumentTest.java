package org.kohsuke.args4j;

import junit.framework.TestCase;

import java.util.List;

import org.kohsuke.args4j.spi.OptionHandler;
import org.kohsuke.args4j.spi.Parameters;

public class ArgumentTest extends TestCase {
    protected static class MultiValueHolder {
		@Argument
		public List<String> things;
	}

	protected static class SingleValueHolder {
		@Argument(metaVar = "thing", required = true)
		public String thing;
	}

	protected static class BooleanValueHolder {
		@Argument(metaVar = "thing", required = true)
		public boolean b;
	}

	public void testMultiValue() throws Exception {
		MultiValueHolder holder = new MultiValueHolder();
		CmdLineParser parser = new CmdLineParser(holder);
		parser.parseArgument(new String[] { "one", "two" });

		assertEquals(2, holder.things.size());
		assertEquals("one", holder.things.get(0));
		assertEquals("two", holder.things.get(1));
	}

	public void testTooFew() throws Exception {
		SingleValueHolder holder = new SingleValueHolder();
		CmdLineParser parser = new CmdLineParser(holder);

		try {
			parser.parseArgument(new String[] {});
		} catch (CmdLineException e) {
			assertEquals("Argument \"thing\" is required", e.getMessage());
			return;
		}
		fail("expected " + CmdLineException.class);
	}

	public void testBoolean() throws Exception {
		BooleanValueHolder holder = new BooleanValueHolder();
		CmdLineParser parser = new CmdLineParser(holder);

		parser.parseArgument(new String[] { "true" });

		assertTrue(holder.b);
	}

	public void testIllegalBoolean() throws Exception {
		BooleanValueHolder holder = new BooleanValueHolder();
		CmdLineParser parser = new CmdLineParser(holder);

		try {
			parser.parseArgument(new String[] { "xyz" });
		} catch (CmdLineException e) {
			assertEquals("\"xyz\" is not a legal boolean value", e.getMessage());
			return;
		}
		fail("expected " + CmdLineException.class);
	}

	public static class ZeroProgressHandler extends OptionHandler<String> {
		public ZeroProgressHandler(CmdLineParser parser, OptionDef option,
				org.kohsuke.args4j.spi.Setter<? super String> setter) {
			super(parser, option, setter);
		}

		@Override
		public int parseArguments(Parameters params) throws CmdLineException {
			setter.addValue(params.getParameter(0));
			return 0;
		}

		@Override
		public String getDefaultMetaVariable() {
			return "VAL";
		}
	}

	protected static class ZeroProgressMultiValueHolder {
		@Argument(handler = ZeroProgressHandler.class)
		public List<String> things;
	}

	public void testZeroProgressMultiValuedArgumentFailsFast() throws Exception {
		ZeroProgressMultiValueHolder holder = new ZeroProgressMultiValueHolder();
		CmdLineParser parser = new CmdLineParser(holder);

		try {
			parser.parseArgument(new String[] { "one" });
			fail("expected " + IllegalStateException.class);
		} catch (IllegalStateException e) {
			// the handler ran once, not in a loop
			assertEquals(1, holder.things.size());
		}
	}

	protected static class BooleanOptionHolder {
		@Option(name = "-b")
		public boolean b;

		@Argument
		public List<String> things;
	}

	public void testBooleanOptionStillConsumesNothing() throws Exception {
		BooleanOptionHolder holder = new BooleanOptionHolder();
		CmdLineParser parser = new CmdLineParser(holder);
		parser.parseArgument(new String[] { "-b", "one" });

		assertTrue(holder.b);
		assertEquals(1, holder.things.size());
		assertEquals("one", holder.things.get(0));
	}
}
