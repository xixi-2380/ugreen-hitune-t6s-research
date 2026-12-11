package com.margelo.nitro.mmkv;

import com.facebook.jni.HybridData;
import com.margelo.nitro.core.HybridObject;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@p080g.a
@p133k3.a
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b'\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH'¢\u0006\u0004\b\u000e\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000bH'¢\u0006\u0004\b\u000f\u0010\rR\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/margelo/nitro/mmkv/HybridMMKVPlatformContextSpec;", "Lcom/margelo/nitro/core/HybridObject;", "<init>", "()V", "Lcom/facebook/jni/HybridData;", "initHybrid", "()Lcom/facebook/jni/HybridData;", "hybridData", "Lkotlin/m;", "updateNative", "(Lcom/facebook/jni/HybridData;)V", "", "toString", "()Ljava/lang/String;", "getBaseDirectory", "getAppGroupDirectory", "mHybridData", "Lcom/facebook/jni/HybridData;", "Companion", "com/margelo/nitro/mmkv/a", "react-native-mmkv_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class HybridMMKVPlatformContextSpec extends HybridObject {
    public static final a Companion = new a();
    protected static final String TAG = "HybridMMKVPlatformContextSpec";

    @p133k3.a
    private HybridData mHybridData;

    public HybridMMKVPlatformContextSpec() {
        HybridData hybridDataInitHybrid = initHybrid();
        this.mHybridData = hybridDataInitHybrid;
        super.updateNative(hybridDataInitHybrid);
    }

    private final native HybridData initHybrid();

    @p080g.a
    @p133k3.a
    public abstract String getAppGroupDirectory();

    @p080g.a
    @p133k3.a
    public abstract String getBaseDirectory();

    @Override // com.margelo.nitro.core.HybridObject
    public String toString() {
        return "[HybridObject MMKVPlatformContext]";
    }

    @Override // com.margelo.nitro.core.HybridObject
    public void updateNative(HybridData hybridData) {
        h.g(hybridData, "hybridData");
        this.mHybridData = hybridData;
        super.updateNative(hybridData);
    }
}
