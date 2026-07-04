package org.kohsuke.args4j;

import java.io.StringReader;

import junit.framework.TestCase;

import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/**
 * Ensures {@link Config#parse} does not process a document type declaration,
 * so external entities cannot be resolved from an untrusted configuration file.
 */
public class ConfigXxeTest extends TestCase {

    private Config parse(String xml) throws Exception {
        return Config.parse(new InputSource(new StringReader(xml)));
    }

    public void testDoctypeIsRejected() throws Exception {
        String xml = "<?xml version=\"1.0\"?>"
                + "<!DOCTYPE args [ <!ENTITY foo \"expanded\"> ]>"
                + "<args><option field=\"f\" name=\"&foo;\"/></args>";
        try {
            parse(xml);
            fail("expected DOCTYPE to be rejected");
        } catch (SAXException expected) {
            // external/internal entity processing is off
        }
    }

    public void testPlainConfigStillParses() throws Exception {
        String xml = "<?xml version=\"1.0\"?>"
                + "<args><option field=\"recursive\" name=\"-r\" usage=\"recur\"/></args>";
        Config config = parse(xml);
        assertEquals(1, config.options.size());
        assertEquals("-r", config.options.get(0).name);
    }
}
