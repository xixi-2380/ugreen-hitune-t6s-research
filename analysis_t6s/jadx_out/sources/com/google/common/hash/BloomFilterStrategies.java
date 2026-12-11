package com.google.common.hash;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum BloomFilterStrategies implements BloomFilter.Strategy {
    MURMUR128_MITZ_32 { // from class: com.google.common.hash.BloomFilterStrategies.1
        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean mightContain(T t3, Funnel<? super T> funnel, int i3, e eVar) {
            long jA = eVar.a();
            int i10 = k.f22008a;
            long jAsLong = Murmur3_128HashFunction.MURMUR3_128.hashObject(t3, funnel).asLong();
            int i11 = (int) jAsLong;
            int i12 = (int) (jAsLong >>> 32);
            for (int i13 = 1; i13 <= i3; i13++) {
                int i14 = (i13 * i12) + i11;
                if (i14 < 0) {
                    i14 = ~i14;
                }
                if (!eVar.b(((long) i14) % jA)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean put(T t3, Funnel<? super T> funnel, int i3, e eVar) {
            long jA = eVar.a();
            int i10 = k.f22008a;
            long jAsLong = Murmur3_128HashFunction.MURMUR3_128.hashObject(t3, funnel).asLong();
            int i11 = (int) jAsLong;
            int i12 = (int) (jAsLong >>> 32);
            boolean zD = false;
            for (int i13 = 1; i13 <= i3; i13++) {
                int i14 = (i13 * i12) + i11;
                if (i14 < 0) {
                    i14 = ~i14;
                }
                zD |= eVar.d(((long) i14) % jA);
            }
            return zD;
        }
    },
    MURMUR128_MITZ_64 { // from class: com.google.common.hash.BloomFilterStrategies.2
        private long lowerEight(byte[] bArr) {
            return com.google.common.primitives.h.e(bArr[7], bArr[6], bArr[5], bArr[4], bArr[3], bArr[2], bArr[1], bArr[0]);
        }

        private long upperEight(byte[] bArr) {
            return com.google.common.primitives.h.e(bArr[15], bArr[14], bArr[13], bArr[12], bArr[11], bArr[10], bArr[9], bArr[8]);
        }

        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean mightContain(T t3, Funnel<? super T> funnel, int i3, e eVar) {
            long jA = eVar.a();
            int i10 = k.f22008a;
            byte[] bytesInternal = Murmur3_128HashFunction.MURMUR3_128.hashObject(t3, funnel).getBytesInternal();
            long jLowerEight = lowerEight(bytesInternal);
            long jUpperEight = upperEight(bytesInternal);
            for (int i11 = 0; i11 < i3; i11++) {
                if (!eVar.b((Long.MAX_VALUE & jLowerEight) % jA)) {
                    return false;
                }
                jLowerEight += jUpperEight;
            }
            return true;
        }

        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean put(T t3, Funnel<? super T> funnel, int i3, e eVar) {
            long jA = eVar.a();
            int i10 = k.f22008a;
            byte[] bytesInternal = Murmur3_128HashFunction.MURMUR3_128.hashObject(t3, funnel).getBytesInternal();
            long jLowerEight = lowerEight(bytesInternal);
            long jUpperEight = upperEight(bytesInternal);
            boolean zD = false;
            for (int i11 = 0; i11 < i3; i11++) {
                zD |= eVar.d((Long.MAX_VALUE & jLowerEight) % jA);
                jLowerEight += jUpperEight;
            }
            return zD;
        }
    }
}
