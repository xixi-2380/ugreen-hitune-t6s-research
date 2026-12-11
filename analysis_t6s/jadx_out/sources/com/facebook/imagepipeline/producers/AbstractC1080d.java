package com.facebook.imagepipeline.producers;

import java.util.Map;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1080d {
    public abstract AbstractC1100y createFetchState(InterfaceC1088l interfaceC1088l, V v3);

    public abstract void fetch(AbstractC1100y abstractC1100y, S s10);

    public abstract Map getExtraMap(AbstractC1100y abstractC1100y, int i3);

    public abstract void onFetchCompletion(AbstractC1100y abstractC1100y, int i3);

    public boolean shouldPropagate(AbstractC1100y abstractC1100y) {
        return true;
    }
}
