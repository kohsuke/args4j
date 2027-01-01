package org.kohsuke.args4j;

import java.util.LinkedHashMap;
import java.util.SortedMap;
import java.util.TreeMap;

import org.kohsuke.args4j.spi.MapOptionHandler;

import junit.framework.TestCase;

public class MapOptionHandlerTest extends TestCase {

    public static class Options {
        @Option(name = "-P", handler = MapOptionHandler.class)
        public TreeMap<String, String> tree;

        @Option(name = "-Q", handler = MapOptionHandler.class)
        public LinkedHashMap<String, String> linked;

        @Option(name = "-R", handler = MapOptionHandler.class)
        public SortedMap<String, String> sorted;
    }

    public void testDeclaredMapTypes() throws CmdLineException {
        Options o = new Options();
        new CmdLineParser(o).parseArgument("-P", "b=2", "-P", "a=1",
                "-Q", "x=1", "-R", "y=2");
        assertEquals("1", o.tree.get("a"));
        assertEquals("a", o.tree.firstKey());
        assertEquals("1", o.linked.get("x"));
        assertEquals("2", o.sorted.get("y"));
    }
}
