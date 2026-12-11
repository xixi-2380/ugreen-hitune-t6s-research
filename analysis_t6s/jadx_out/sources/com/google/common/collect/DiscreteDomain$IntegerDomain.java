package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class DiscreteDomain$IntegerDomain extends AbstractC1304y0 implements Serializable {
    private static final DiscreteDomain$IntegerDomain INSTANCE = new DiscreteDomain$IntegerDomain();
    private static final long serialVersionUID = 0;

    public DiscreteDomain$IntegerDomain() {
        super(true);
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "DiscreteDomain.integers()";
    }

    @Override // com.google.common.collect.AbstractC1304y0
    public long distance(Integer num, Integer num2) {
        return ((long) num2.intValue()) - ((long) num.intValue());
    }

    @Override // com.google.common.collect.AbstractC1304y0
    public Integer maxValue() {
        return Integer.MAX_VALUE;
    }

    @Override // com.google.common.collect.AbstractC1304y0
    public Integer minValue() {
        return Integer.MIN_VALUE;
    }

    @Override // com.google.common.collect.AbstractC1304y0
    public Integer next(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == Integer.MAX_VALUE) {
            return null;
        }
        return Integer.valueOf(iIntValue + 1);
    }

    @Override // com.google.common.collect.AbstractC1304y0
    public Integer offset(Integer num, long j) {
        AbstractC1187a2.p(j);
        return Integer.valueOf(com.google.common.primitives.h.a(num.longValue() + j));
    }

    @Override // com.google.common.collect.AbstractC1304y0
    public Integer previous(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == Integer.MIN_VALUE) {
            return null;
        }
        return Integer.valueOf(iIntValue - 1);
    }
}
