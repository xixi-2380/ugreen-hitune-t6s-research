package com.google.common.collect;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Z3 implements S3 {
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof S3) {
            S3 s10 = (S3) obj;
            if (com.google.common.base.y.u(getRowKey(), s10.getRowKey()) && com.google.common.base.y.u(getColumnKey(), s10.getColumnKey()) && com.google.common.base.y.u(getValue(), s10.getValue())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getRowKey(), getColumnKey(), getValue()});
    }

    public String toString() {
        return "(" + getRowKey() + "," + getColumnKey() + ")=" + getValue();
    }
}
