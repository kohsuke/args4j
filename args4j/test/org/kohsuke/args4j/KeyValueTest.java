package org.kohsuke.args4j;

public class KeyValueTest extends Args4JTestBase<KeyValue> {

  @Override
  public KeyValue getTestObject() {
    return new KeyValue();
  }

  public void testDouble() throws CmdLineException {
    args = new String[]{"--double=42.54"};
    parser.parseArgument(args);
    assertEquals(42.54, testObject._double, 0);
  }

  public void testDoubleShort() throws CmdLineException {
    args = new String[]{"-d=42.54"};
    parser.parseArgument(args);
    assertEquals(42.54, testObject._double, 0);
  }

  public void testInvalidFirstValue() {
    assertInvalidDouble("-d", "-d=abc");
  }

  public void testInvalidValueAfterAnotherOption() {
    assertInvalidDouble("--double", "--string=bar", "--double=abc");
  }

  public void testSeparateValueAfterKeyValue() {
    assertInvalidDouble("-d", "--string=bar", "-d", "abc");
  }

  public void testInvalidValueWithCustomDelimiter() {
    parser.getProperties().withOptionValueDelimiter(":=");
    assertInvalidDouble("--double", "--double:=abc");
  }

  private void assertInvalidDouble(String name, String... arguments) {
    try {
      parser.parseArgument(arguments);
      fail("Expected an invalid double");
    } catch (CmdLineException e) {
      assertEquals("\"abc\" is not a valid value for \"" + name + "\"", e.getMessage());
    }
  }

  public void testChar() throws CmdLineException {
    args = new String[]{"--string=stringValue"};
    parser.parseArgument(args);
    assertEquals("stringValue", testObject._string);
  }

  public void testCharShort() throws CmdLineException {
    args = new String[]{"-s=stringValue"};
    parser.parseArgument(args);
    assertEquals("stringValue", testObject._string);
  }

}
