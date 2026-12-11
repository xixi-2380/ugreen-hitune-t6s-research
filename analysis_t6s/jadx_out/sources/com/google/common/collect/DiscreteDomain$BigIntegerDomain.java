package com.google.common.collect;

import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class DiscreteDomain$BigIntegerDomain extends AbstractC1304y0 implements Serializable {
    private static final long serialVersionUID = 0;
    private static final DiscreteDomain$BigIntegerDomain INSTANCE = new DiscreteDomain$BigIntegerDomain();
    private static final BigInteger MIN_LONG = BigInteger.valueOf(Long.MIN_VALUE);
    private static final BigInteger MAX_LONG = BigInteger.valueOf(Long.MAX_VALUE);

    public DiscreteDomain$BigIntegerDomain() {
        super(true);
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "DiscreteDomain.bigIntegers()";
    }

    @Override // com.google.common.collect.AbstractC1304y0
    public long distance(BigInteger bigInteger, BigInteger bigInteger2) {
        return bigInteger2.subtract(bigInteger).max(MIN_LONG).min(MAX_LONG).longValue();
    }

    @Override // com.google.common.collect.AbstractC1304y0
    public BigInteger next(BigInteger bigInteger) {
        return bigInteger.add(BigInteger.ONE);
    }

    @Override // com.google.common.collect.AbstractC1304y0
    public BigInteger offset(BigInteger bigInteger, long j) {
        AbstractC1187a2.p(j);
        return bigInteger.add(BigInteger.valueOf(j));
    }

    @Override // com.google.common.collect.AbstractC1304y0
    public BigInteger previous(BigInteger bigInteger) {
        return bigInteger.subtract(BigInteger.ONE);
    }
}
