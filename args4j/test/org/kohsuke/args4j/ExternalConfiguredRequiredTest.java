package org.kohsuke.args4j;


public class ExternalConfiguredRequiredTest extends Args4JTestBase<ExternalConfiguredRequiredTest> {

    boolean recursive = false;

    @Override
    public ExternalConfiguredRequiredTest getTestObject() {
        return this;
    }

    @Override
    protected CmdLineParser createParser() {
        CmdLineParser p = new CmdLineParser(new Object());
        new XmlParser().parse(getClass().getResource("ExternalConfiguredRequiredTest.xml"), p, this);
        return p;
    }

    public void testRequiredIsEnforced() {
        args = new String[] {};
        try {
            parser.parseArgument(args);
            fail("required=\"true\" from the XML config was not enforced");
        } catch (CmdLineException expected) {
            // the required option is missing, so parsing must fail
        }
    }

    public void testRequiredOptionGivenParsesOk() throws CmdLineException {
        args = new String[] { "-r" };
        parser.parseArgument(args);
        assertTrue("recursive not set", recursive);
    }
}
