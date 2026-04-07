package com.develmaster.springmodulithdemo;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

/**
 * Hangi modülün kime bağlanabildiğini burada doğruluyoruz; pipeline’da da {@code mvn test} ile aynı
 * kontrol çalışır.
 */
class ModulithStructureTests {

  private static final ApplicationModules modules =
      ApplicationModules.of(SpringModulithDemoApplication.class);

  @Test
  void verifyModularStructure() {
    modules.verify();
  }

  @Test
  void printModuleLayer() {
    System.out.println(modules.toString());
  }
}
