package com.margelo.nitro.core;

import androidx.compose.foundation.text.o;
import com.facebook.jni.HybridData;
import kotlin.Metadata;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@p080g.a
@p133k3.a
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/margelo/nitro/core/HybridObject;", "", "<init>", "()V", "Lkotlin/m;", "dispose", "", "toString", "()Ljava/lang/String;", "Lcom/facebook/jni/HybridData;", "hybridData", "updateNative", "(Lcom/facebook/jni/HybridData;)V", "mHybridData", "Lcom/facebook/jni/HybridData;", "", "getMemorySize", "()J", "memorySize", "react-native-nitro-modules_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class HybridObject {
    private HybridData mHybridData;

    @p080g.a
    @p133k3.a
    public long getMemorySize() {
        return 0L;
    }

    @p080g.a
    @p133k3.a
    public String toString() {
        return o.C("[HybridObject ", k.f33897a.b(getClass()).w(), "]");
    }

    public void updateNative(HybridData hybridData) {
        kotlin.jvm.internal.h.g(hybridData, "hybridData");
        this.mHybridData = hybridData;
    }

    @p080g.a
    @p133k3.a
    public void dispose() {
    }
}
