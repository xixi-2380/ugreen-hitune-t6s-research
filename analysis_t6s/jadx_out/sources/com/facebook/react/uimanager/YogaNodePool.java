package com.facebook.react.uimanager;

import C3.g;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.common.ClearableSynchronizedPool;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogger;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007R!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/facebook/react/uimanager/YogaNodePool;", "", "<init>", "()V", "Lcom/facebook/react/common/ClearableSynchronizedPool;", "LC3/g;", TmpConstant.PROPERTY_IDENTIFIER_GET, "()Lcom/facebook/react/common/ClearableSynchronizedPool;", "pool$delegate", "Lkotlin/Lazy;", "getPool", "pool", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class YogaNodePool {
    public static final YogaNodePool INSTANCE = new YogaNodePool();

    /* JADX INFO: renamed from: pool$delegate, reason: from kotlin metadata */
    private static final Lazy pool;

    static {
        LegacyArchitectureLogger.assertLegacyArchitecture("YogaNodePool", LegacyArchitectureLogLevel.ERROR);
        pool = d.c(LazyThreadSafetyMode.SYNCHRONIZED, new E9.a(11));
    }

    private YogaNodePool() {
    }

    public static final ClearableSynchronizedPool<g> get() {
        return INSTANCE.getPool();
    }

    private final ClearableSynchronizedPool<g> getPool() {
        return (ClearableSynchronizedPool) pool.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClearableSynchronizedPool pool_delegate$lambda$0() {
        return new ClearableSynchronizedPool(1024);
    }
}
