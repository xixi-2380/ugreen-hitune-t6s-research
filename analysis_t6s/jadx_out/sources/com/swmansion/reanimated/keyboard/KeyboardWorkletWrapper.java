package com.swmansion.reanimated.keyboard;

import com.facebook.jni.HybridData;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@p133k3.a
public class KeyboardWorkletWrapper {

    @p133k3.a
    private final HybridData mHybridData;

    @p133k3.a
    private KeyboardWorkletWrapper(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public native void invoke(int i3, int i10);
}
