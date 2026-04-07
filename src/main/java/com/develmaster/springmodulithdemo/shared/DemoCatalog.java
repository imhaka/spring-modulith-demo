package com.develmaster.springmodulithdemo.shared;

/** Sunum ve demo senaryolarında kullanılan ortak ürün kodları (modüller arası sadece SKU ile bağlanır). */
public final class DemoCatalog {

  /** Bildirim dinleyicisinin kasıtlı hata verdiği SKU — outbox’ta FAILED satırı göstermek için. */
  public static final String OUTBOX_NOTIFICATION_FAIL_SKU = "XOX";

  private DemoCatalog() {}
}
