package com.google.common.math;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum LongMath$MillerRabinTester {
    SMALL { // from class: com.google.common.math.LongMath$MillerRabinTester.1
        @Override // com.google.common.math.LongMath$MillerRabinTester
        public long mulMod(long j, long j2, long j3) {
            return (j * j2) % j3;
        }

        @Override // com.google.common.math.LongMath$MillerRabinTester
        public long squareMod(long j, long j2) {
            return (j * j) % j2;
        }
    },
    LARGE { // from class: com.google.common.math.LongMath$MillerRabinTester.2
        private long plusMod(long j, long j2, long j3) {
            long j9 = j + j2;
            return j >= j3 - j2 ? j9 - j3 : j9;
        }

        private long times2ToThe32Mod(long j, long j2) {
            int i3 = 32;
            do {
                int iMin = Math.min(i3, Long.numberOfLeadingZeros(j));
                j = com.google.common.primitives.h.g(j << iMin, j2);
                i3 -= iMin;
            } while (i3 > 0);
            return j;
        }

        @Override // com.google.common.math.LongMath$MillerRabinTester
        public long mulMod(long j, long j2, long j3) {
            long j9 = j >>> 32;
            long j10 = j2 >>> 32;
            long j11 = j & 4294967295L;
            long j12 = j2 & 4294967295L;
            long jTimes2ToThe32Mod = (j9 * j12) + times2ToThe32Mod(j9 * j10, j3);
            if (jTimes2ToThe32Mod < 0) {
                jTimes2ToThe32Mod = com.google.common.primitives.h.g(jTimes2ToThe32Mod, j3);
            }
            return plusMod(times2ToThe32Mod((j10 * j11) + jTimes2ToThe32Mod, j3), com.google.common.primitives.h.g(j11 * j12, j3), j3);
        }

        @Override // com.google.common.math.LongMath$MillerRabinTester
        public long squareMod(long j, long j2) {
            long j3 = j >>> 32;
            long j9 = j & 4294967295L;
            long jTimes2ToThe32Mod = times2ToThe32Mod(j3 * j3, j2);
            long jG = j3 * j9 * 2;
            if (jG < 0) {
                jG = com.google.common.primitives.h.g(jG, j2);
            }
            return plusMod(times2ToThe32Mod(jTimes2ToThe32Mod + jG, j2), com.google.common.primitives.h.g(j9 * j9, j2), j2);
        }
    };

    private long powMod(long j, long j2, long j3) {
        long jSquareMod = j;
        long jMulMod = 1;
        while (j2 != 0) {
            long j9 = j3;
            if ((j2 & 1) != 0) {
                jMulMod = mulMod(jMulMod, jSquareMod, j9);
            }
            jSquareMod = squareMod(jSquareMod, j9);
            j2 >>= 1;
            j3 = j9;
        }
        return jMulMod;
    }

    public static boolean test(long j, long j2) {
        return (j2 <= 3037000499L ? SMALL : LARGE).testWitness(j, j2);
    }

    private boolean testWitness(long j, long j2) {
        long j3 = j2 - 1;
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j3);
        long j9 = j3 >> iNumberOfTrailingZeros;
        long j10 = j % j2;
        if (j10 == 0) {
            return true;
        }
        long jPowMod = powMod(j10, j9, j2);
        if (jPowMod == 1) {
            return true;
        }
        int i3 = 0;
        while (jPowMod != j3) {
            i3++;
            if (i3 == iNumberOfTrailingZeros) {
                return false;
            }
            jPowMod = squareMod(jPowMod, j2);
        }
        return true;
    }

    public abstract long mulMod(long j, long j2, long j3);

    public abstract long squareMod(long j, long j2);

    /* synthetic */ LongMath$MillerRabinTester(h hVar) {
        this();
    }
}
