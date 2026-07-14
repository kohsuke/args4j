package org.kohsuke.args4j;

/**
 * Helper for {@link ClassForNameInitTest}. Its static initializer records that
 * it ran through a system property, so a test can observe whether this class was
 * initialized without referencing it directly (which would itself trigger it).
 */
public class StaticInitProbe {

    public static final String FLAG = "args4j.test.static.init.ran";

    static {
        System.setProperty(FLAG, "yes");
    }
}
