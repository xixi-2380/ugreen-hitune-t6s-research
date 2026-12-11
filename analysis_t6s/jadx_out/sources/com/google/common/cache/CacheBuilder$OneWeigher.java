package com.google.common.cache;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum CacheBuilder$OneWeigher implements W {
    INSTANCE;

    @Override // com.google.common.cache.W
    public int weigh(Object obj, Object obj2) {
        return 1;
    }
}
