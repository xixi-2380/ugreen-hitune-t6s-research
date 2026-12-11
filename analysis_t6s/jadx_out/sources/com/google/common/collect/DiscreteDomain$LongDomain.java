package com.google.common.collect;

import com.facebook.react.uimanager.ViewProps;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class DiscreteDomain$LongDomain extends AbstractC1304y0 implements Serializable {
    private static final DiscreteDomain$LongDomain INSTANCE = new DiscreteDomain$LongDomain();
    private static final long serialVersionUID = 0;

    public DiscreteDomain$LongDomain() {
        super(true);
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "DiscreteDomain.longs()";
    }

    @Override // com.google.common.collect.AbstractC1304y0
    public long distance(Long l3, Long l10) {
        long jLongValue = l10.longValue() - l3.longValue();
        if (l10.longValue() > l3.longValue() && jLongValue < 0) {
            return Long.MAX_VALUE;
        }
        if (l10.longValue() >= l3.longValue() || jLongValue <= 0) {
            return jLongValue;
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.common.collect.AbstractC1304y0
    public Long maxValue() {
        return Long.MAX_VALUE;
    }

    @Override // com.google.common.collect.AbstractC1304y0
    public Long minValue() {
        return Long.MIN_VALUE;
    }

    @Override // com.google.common.collect.AbstractC1304y0
    public Long next(Long l3) {
        long jLongValue = l3.longValue();
        if (jLongValue == Long.MAX_VALUE) {
            return null;
        }
        return Long.valueOf(jLongValue + 1);
    }

    @Override // com.google.common.collect.AbstractC1304y0
    public Long offset(Long l3, long j) {
        AbstractC1187a2.p(j);
        long jLongValue = l3.longValue() + j;
        if (jLongValue < 0) {
            com.google.common.base.y.g(l3.longValue() < 0, ViewProps.OVERFLOW);
        }
        return Long.valueOf(jLongValue);
    }

    @Override // com.google.common.collect.AbstractC1304y0
    public Long previous(Long l3) {
        long jLongValue = l3.longValue();
        if (jLongValue == Long.MIN_VALUE) {
            return null;
        }
        return Long.valueOf(jLongValue - 1);
    }
}
