package com.develmaster.springmodulithdemo;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

/**
 * Modül diyagramı ve AsciiDoc özetleri {@code target/spring-modulith-docs} klasörüne düşer; slayt veya
 * teknik dokümana doğrudan koyabileceğiniz çıktıdır.
 */
class DocumentationTests {

  @Test
  void writeDocumentation() {
    ApplicationModules modules = ApplicationModules.of(SpringModulithDemoApplication.class);
    new Documenter(modules).writeDocumentation();
  }
}
