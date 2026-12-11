package io.mimi.sdk.testflow.flowfactory;

import io.mimi.hte.EarSideType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EarSideType f32067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32068b;

    public e(int i3, EarSideType earSide) {
        kotlin.jvm.internal.h.g(earSide, "earSide");
        this.f32067a = earSide;
        this.f32068b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f32067a == eVar.f32067a && this.f32068b == eVar.f32068b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f32068b) + (this.f32067a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestEarSideFlowIndex(earSide=");
        sb2.append(this.f32067a);
        sb2.append(", index=");
        return D0.c.m(sb2, this.f32068b, ')');
    }
}
