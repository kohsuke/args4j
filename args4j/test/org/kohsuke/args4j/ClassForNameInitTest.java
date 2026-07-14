package org.kohsuke.args4j;

import java.io.StringReader;

import junit.framework.TestCase;

import org.xml.sax.InputSource;

/**
 * Verifies that class names taken from an XML args configuration are resolved
 * without running the named class' static initializer. A config only mentions a
 * method parameter type by name; the type is used for a reflective method lookup
 * and is never instantiated, so initializing it lets a config trigger code just
 * by naming a class.
 */
public class ClassForNameInitTest extends TestCase {

    public static class Bean {
        public void setProbe(StaticInitProbe value) {
        }
    }

    @Override
    protected void setUp() throws Exception {
        super.setUp();
        System.clearProperty(StaticInitProbe.FLAG);
    }

    public void testParameterTypeIsNotInitialized() {
        // StaticInitProbe is only named as a parameter type, never referenced here.
        String xml = "<args><option method=\"setProbe(org.kohsuke.args4j.StaticInitProbe)\" name=\"-p\"/></args>";
        CmdLineParser parser = new CmdLineParser(new Object());
        try {
            new XmlParser().parse(new InputSource(new StringReader(xml)), parser, new Bean());
        } catch (Throwable t) {
            // config resolution may still reject the element; that must happen
            // without initializing the named class.
        }
        assertNull("naming a class in a config must not run its static initializer",
                System.getProperty(StaticInitProbe.FLAG));
    }
}
