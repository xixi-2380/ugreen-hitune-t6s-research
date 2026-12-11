package com.ugreen.rnmodule.ear.controller;

import com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsLocalAccessor;
import com.tencent.mars.xlog.Log;
import java.util.Arrays;
import java.util.UUID;
import kotlin.Result;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29528a;

    public /* synthetic */ e(int i3) {
        this.f29528a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i3 = this.f29528a;
        kotlin.m mVar = kotlin.m.f33901a;
        switch (i3) {
            case 0:
                Byte b10 = (Byte) obj;
                b10.byteValue();
                return String.format("%02X", Arrays.copyOf(new Object[]{b10}, 1));
            case 1:
                Byte b11 = (Byte) obj;
                b11.byteValue();
                return String.format("%02X", Arrays.copyOf(new Object[]{b11}, 1));
            case 2:
                Exception it = (Exception) obj;
                kotlin.jvm.internal.h.g(it, "it");
                throw it;
            case 3:
                Byte b12 = (Byte) obj;
                b12.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b12}, 1));
            case 4:
                String colorValue = (String) obj;
                kotlin.jvm.internal.h.g(colorValue, "colorValue");
                String log = "获取歌词颜色：".concat(colorValue);
                kotlin.jvm.internal.h.g(log, "log");
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.e("FatFileHelper", log);
                return mVar;
            case 5:
                String mac = (String) obj;
                kotlin.jvm.internal.h.g(mac, "mac");
                boolean z11 = com.ugreen.common.l.f27667a;
                Log.d("UgreenBle", "notifyBleRelease count: releaseJoy");
                try {
                    Result.m708constructorimpl(null);
                    break;
                } catch (Throwable th) {
                    Result.m708constructorimpl(kotlin.f.a(th));
                }
                return mVar;
            case 6:
                ((Boolean) obj).getClass();
                UUID uuid = p102ha.a.f30822a;
                return mVar;
            case 7:
                Byte b13 = (Byte) obj;
                b13.byteValue();
                return String.format("%02X", Arrays.copyOf(new Object[]{b13}, 1));
            case 8:
                ((Boolean) obj).getClass();
                String str = p128ja.k.f33531a;
                return mVar;
            case 9:
                kotlin.sequences.j it2 = (kotlin.sequences.j) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                return it2.iterator();
            case 10:
                return obj;
            case 11:
                return Boolean.valueOf(obj == null);
            case 12:
                return ReactNativeFeatureFlagsLocalAccessor.override$lambda$0((String) obj);
            case 13:
                return ReactNativeFeatureFlagsLocalAccessor.getAccessedFeatureFlags$lambda$1((String) obj);
            case 14:
                return String.format("%02X", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 15:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((kotlin.h) obj).f33868a & 255)}, 1));
            default:
                return String.format("%02X", Arrays.copyOf(new Object[]{Integer.valueOf(((kotlin.h) obj).f33868a & 255)}, 1));
        }
    }
}
