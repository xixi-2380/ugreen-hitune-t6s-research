package io.mimi.sdk.ux.flow;

import android.app.Activity;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.core.view.C0878i0;
import io.mimi.sdk.ux.flow.view.StepFragment;
import java.lang.ref.WeakReference;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.y;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.L;
import kotlinx.coroutines.i0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p implements B {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y[] f32590g = {kotlin.jvm.internal.k.f33897a.e(new MutablePropertyReference1Impl(p.class, "activity", "getActivity()Landroid/app/Activity;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f32591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0 f32592b;
    public final kotlin.coroutines.h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f32593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.ugreen.unisdk.h6magic.custom.ota.e f32594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f32595f;

    public p(q qVar) {
        this.f32591a = qVar;
        i0 i0VarD = D.d();
        this.f32592b = i0VarD;
        Zc.e eVar = L.f35054a;
        kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f35302a;
        dVar.getClass();
        this.c = G2.a.H(i0VarD, dVar);
        this.f32593d = new Bundle();
        this.f32594e = new com.ugreen.unisdk.h6magic.custom.ota.e(14);
    }

    @Override // kotlinx.coroutines.B
    public final kotlin.coroutines.h J() {
        return this.c;
    }

    public boolean a() {
        return true;
    }

    public abstract InterfaceC1944d b();

    public final Activity c() {
        y property = f32590g[0];
        com.ugreen.unisdk.h6magic.custom.ota.e eVar = this.f32594e;
        eVar.getClass();
        kotlin.jvm.internal.h.g(property, "property");
        WeakReference weakReference = (WeakReference) eVar.f29885b;
        Activity activity = (Activity) (weakReference != null ? weakReference.get() : null);
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException();
    }

    public final e d() {
        e eVar = this.f32595f;
        if (eVar != null) {
            return eVar;
        }
        kotlin.jvm.internal.h.n("flowCoordinator");
        throw null;
    }

    public InterfaceC1944d e() {
        return null;
    }

    public InterfaceC1944d f() {
        return null;
    }

    public int g() {
        return 0;
    }

    public void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        kotlin.jvm.internal.h.g(activity, "activity");
        y property = f32590g[0];
        com.ugreen.unisdk.h6magic.custom.ota.e eVar = this.f32594e;
        eVar.getClass();
        kotlin.jvm.internal.h.g(property, "property");
        eVar.f29885b = new WeakReference(activity);
        e eVarA = f.a(activity);
        if (eVarA == null) {
            throw new IllegalStateException();
        }
        this.f32595f = eVarA;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [kotlin.coroutines.jvm.internal.RestrictedSuspendLambda, kotlin.jvm.functions.Function2] */
    public void i() {
        kotlin.sequences.k kVarI = p289y3.a.I((RestrictedSuspendLambda) ((C0878i0) this.f32592b.getChildren()).f12761b);
        while (kVarI.hasNext()) {
            ((InterfaceC2117g0) kVarI.next()).a(null);
        }
    }

    public boolean l(MenuItem menuItem) {
        return false;
    }

    public String toString() {
        String string;
        q qVar = this.f32591a;
        return (qVar == null || (string = qVar.toString()) == null) ? super.toString() : string;
    }

    public void j() {
    }

    public void m() {
    }

    public void o() {
    }

    public void k(StepFragment stepFragment) {
    }

    public void n(int i3, String[] strArr, int[] iArr) {
    }
}
