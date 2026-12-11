package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Tables$ImmutableCell<R, C, V> extends Z3 implements Serializable {
    private static final long serialVersionUID = 0;
    private final C columnKey;
    private final R rowKey;
    private final V value;

    public Tables$ImmutableCell(R r3, C c, V v3) {
        this.rowKey = r3;
        this.columnKey = c;
        this.value = v3;
    }

    @Override // com.google.common.collect.S3
    public C getColumnKey() {
        return this.columnKey;
    }

    @Override // com.google.common.collect.S3
    public R getRowKey() {
        return this.rowKey;
    }

    @Override // com.google.common.collect.S3
    public V getValue() {
        return this.value;
    }
}
