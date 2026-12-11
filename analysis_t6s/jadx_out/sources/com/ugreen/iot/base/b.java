package com.ugreen.iot.base;

import android.app.Activity;
import android.content.ContextWrapper;
import com.tencent.mars.xlog.Log;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ContextWrapper f28344b;

    public /* synthetic */ b(ContextWrapper contextWrapper, int i3) {
        this.f28343a = i3;
        this.f28344b = contextWrapper;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i3 = this.f28343a;
        boolean z10 = true;
        ContextWrapper contextWrapper = this.f28344b;
        switch (i3) {
            case 0:
                Activity activity = (Activity) contextWrapper;
                WeakReference it = (WeakReference) obj;
                kotlin.jvm.internal.h.g(it, "it");
                if (it.get() != null && !kotlin.jvm.internal.h.b(it.get(), activity)) {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 1:
                Activity activity2 = (Activity) contextWrapper;
                WeakReference it2 = (WeakReference) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                if (it2.get() != null && !kotlin.jvm.internal.h.b(it2.get(), activity2)) {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            default:
                MyApplication myApplication = (MyApplication) contextWrapper;
                String repositoryName = (String) obj;
                int i10 = MyApplication.f28339d;
                kotlin.jvm.internal.h.g(repositoryName, "repositoryName");
                boolean z11 = com.ugreen.common.l.f27667a;
                Log.e("MyApplication", "Session repository unavailable: ".concat(repositoryName));
                D.A(myApplication.f28341b, null, null, new MyApplication$registerSessionRepositoryUnavailableHandler$1$1(myApplication, null), 3);
                return kotlin.m.f33901a;
        }
    }
}
