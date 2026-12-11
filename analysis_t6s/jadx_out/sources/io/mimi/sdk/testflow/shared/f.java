package io.mimi.sdk.testflow.shared;

import android.os.Looper;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ y[] f32154e = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(f.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Enum f32155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Enum f32156b;
    public final LinkedHashSet c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f32157d;

    public f(Enum initialState) {
        kotlin.jvm.internal.h.g(initialState, "initialState");
        this.f32155a = initialState;
        p031c5.e eVar = Qa.b.f4319b;
        this.f32156b = initialState;
        this.c = new LinkedHashSet();
    }

    public final void a(o spec) {
        kotlin.jvm.internal.h.g(spec, "spec");
        Object obj = spec.f32222a;
        Object obj2 = spec.f32223b;
        p pVar = new p(obj, obj2);
        LinkedHashSet linkedHashSet = this.c;
        linkedHashSet.add(pVar);
        if (spec.c) {
            linkedHashSet.add(new p(obj2, obj));
        }
    }

    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object, kotlin.jvm.functions.Function1] */
    public final void b(Enum toState) throws IllegalAccessException {
        kotlin.jvm.internal.h.g(toState, "toState");
        String action = "Transition to " + toState;
        Lazy lazy = io.mimi.sdk.testflow.util.d.f32536a;
        kotlin.jvm.internal.h.g(action, "action");
        if (!kotlin.jvm.internal.h.b(Looper.myLooper(), Looper.getMainLooper())) {
            throw new IllegalAccessException(action.concat(" not called on main thread."));
        }
        boolean zEquals = toState.equals(this.f32156b);
        y[] yVarArr = f32154e;
        if (zEquals) {
            p031c5.e eVar = Qa.b.f4319b;
            p031c5.e.t(p031c5.e.y(this, yVarArr[0]).f4320a, 3, "Skipping " + toState + " while the same as current state", null);
            return;
        }
        p pVar = new p(this.f32156b, toState);
        p031c5.e eVar2 = Qa.b.f4319b;
        p031c5.e.t(p031c5.e.y(this, yVarArr[0]).f4320a, 3, "Request transition from " + this.f32156b + " to " + toState, null);
        LinkedHashSet linkedHashSet = this.c;
        boolean zContains = linkedHashSet.contains(pVar);
        if (!zContains) {
            p031c5.e.t(p031c5.e.y(this, yVarArr[0]).f4320a, 5, "Can't perform " + pVar + ", available: " + linkedHashSet + '.', null);
        }
        if (zContains) {
            this.f32156b = toState;
            p031c5.e.t(p031c5.e.y(this, yVarArr[0]).f4320a, 3, "Changed to state: " + this.f32156b, null);
            ?? r10 = this.f32157d;
            if (r10 != 0) {
                r10.invoke(pVar);
            }
        }
    }
}
