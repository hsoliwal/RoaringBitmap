package org.roaringbitmap;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

class RequestedJavaVersionTest {
  @Test
  @EnabledIfSystemProperty(named = "org.roaringbitmap.testOnJava", matches = ".+")
  void testWorkerRunsTheRequestedJavaVersion() {
    String actual = System.getProperty("java.specification.version");
    assertEquals(
        System.getProperty("org.roaringbitmap.testOnJava"), "1.8".equals(actual) ? "8" : actual);
  }
}
