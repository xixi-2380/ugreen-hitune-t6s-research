package com.facebook.react.runtime;

import com.facebook.react.module.model.ReactModuleInfoProvider;
import com.facebook.react.shell.MainReactPackage;
import com.swmansion.reanimated.ReanimatedPackage;
import com.swmansion.worklets.WorkletsPackage;
import com.th3rdwave.safeareacontext.SafeAreaContextPackage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements ReactModuleInfoProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f20321b;

    public /* synthetic */ a(HashMap map, int i3) {
        this.f20320a = i3;
        this.f20321b = map;
    }

    @Override // com.facebook.react.module.model.ReactModuleInfoProvider
    public final Map getReactModuleInfos() {
        switch (this.f20320a) {
            case 0:
                return CoreReactPackage.fallbackForMissingClass$lambda$0(this.f20321b);
            case 1:
                return ReanimatedPackage.lambda$getReactModuleInfoProvider$0(this.f20321b);
            case 2:
                return WorkletsPackage.lambda$getReactModuleInfoProvider$0(this.f20321b);
            case 3:
                return SafeAreaContextPackage.getReactModuleInfoProvider$lambda$0(this.f20321b);
            default:
                return MainReactPackage.fallbackForMissingClass$lambda$19((LinkedHashMap) this.f20321b);
        }
    }
}
