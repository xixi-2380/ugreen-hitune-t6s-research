package com.google.common.cache;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum LocalCache$Strength {
    STRONG { // from class: com.google.common.cache.LocalCache$Strength.1
        @Override // com.google.common.cache.LocalCache$Strength
        public com.google.common.base.o defaultEquivalence() {
            return com.google.common.base.o.equals();
        }

        @Override // com.google.common.cache.LocalCache$Strength
        public <K, V> C referenceValue(LocalCache$Segment<K, V> localCache$Segment, S s10, V v3, int i3) {
            return i3 == 1 ? new B(v3) : new J(v3, i3);
        }
    },
    SOFT { // from class: com.google.common.cache.LocalCache$Strength.2
        @Override // com.google.common.cache.LocalCache$Strength
        public com.google.common.base.o defaultEquivalence() {
            return com.google.common.base.o.identity();
        }

        @Override // com.google.common.cache.LocalCache$Strength
        public <K, V> C referenceValue(LocalCache$Segment<K, V> localCache$Segment, S s10, V v3, int i3) {
            return i3 == 1 ? new x(localCache$Segment.valueReferenceQueue, v3, s10) : new I(i3, s10, v3, localCache$Segment.valueReferenceQueue);
        }
    },
    WEAK { // from class: com.google.common.cache.LocalCache$Strength.3
        @Override // com.google.common.cache.LocalCache$Strength
        public com.google.common.base.o defaultEquivalence() {
            return com.google.common.base.o.identity();
        }

        @Override // com.google.common.cache.LocalCache$Strength
        public <K, V> C referenceValue(LocalCache$Segment<K, V> localCache$Segment, S s10, V v3, int i3) {
            return i3 == 1 ? new H(localCache$Segment.valueReferenceQueue, v3, s10) : new K(i3, s10, v3, localCache$Segment.valueReferenceQueue);
        }
    };

    public abstract com.google.common.base.o defaultEquivalence();

    public abstract <K, V> C referenceValue(LocalCache$Segment<K, V> localCache$Segment, S s10, V v3, int i3);

    /* synthetic */ LocalCache$Strength(C1174m c1174m) {
        this();
    }
}
