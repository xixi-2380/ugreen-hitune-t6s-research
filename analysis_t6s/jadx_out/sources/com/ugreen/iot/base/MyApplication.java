package com.ugreen.iot.base;

import android.app.Application;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.ReactApplication;
import com.facebook.react.ReactHost;
import com.facebook.react.ReactNativeHost;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.y0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/ugreen/iot/base/MyApplication;", "Landroid/app/Application;", "Lcom/facebook/react/ReactApplication;", "Lcom/ugreen/rnmodule/rn/m;", "<init>", "()V", "com/ugreen/iot/base/s", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MyApplication extends Application implements ReactApplication, com.ugreen.rnmodule.rn.m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f28339d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public A9.b f28340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.internal.e f28341b;
    public final s c;

    public MyApplication() {
        y0 y0VarE = D.e();
        Zc.e eVar = L.f35054a;
        this.f28341b = D.c(G2.a.H(kotlinx.coroutines.internal.m.f35302a.f35075f, y0VarE));
        this.c = new s(this);
    }

    public static final String a(String str) {
        if (str == null) {
            return TmpConstant.GROUP_ROLE_UNKNOWN;
        }
        return kotlin.text.q.N0(str) ? "blank" : "present";
    }

    @Override // com.facebook.react.ReactApplication
    public final ReactHost getReactHost() {
        Object obj = com.ugreen.rnmodule.rn.k.f29639a;
        s sVar = ((MyApplication) J.c.T(this)).c;
        List packages = sVar.getPackages();
        sVar.getClass();
        return com.ugreen.rnmodule.rn.k.b(this, (ArrayList) packages, "index.android.bundle", p289y3.a.f39307d, p289y3.a.c);
    }

    @Override // com.facebook.react.ReactApplication
    public final ReactNativeHost getReactNativeHost() {
        return this.c;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x055c */
    /* JADX WARN: Code duplicated, block: B:151:0x04f8  */
    /* JADX WARN: Type inference failed for: r6v8, types: [com.ugreen.manager.a] */
    /* JADX WARN: Type inference failed for: r6v9, types: [com.ugreen.manager.a] */
    @Override // android.app.Application
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.base.MyApplication.onCreate():void");
    }

    @Override // android.app.Application
    public final void onTerminate() {
        if (t.f28382a) {
            Lazy lazy = com.ugreen.common.session.c.f27675e;
            com.ugreen.common.session.c cVarM = p000a.a.M();
            cVarM.getClass();
            cVarM.f27678d.remove(t.f28383b);
            t.f28382a = false;
        }
        super.onTerminate();
    }
}
