package com.ugreen.iot.ui.dialog.demo;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SuspendLambda f28598b;

    /* JADX WARN: Multi-variable type inference failed */
    public e(String str, Function2 function2) {
        this.f28597a = str;
        this.f28598b = (SuspendLambda) function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f28597a.equals(eVar.f28597a) && this.f28598b.equals(eVar.f28598b);
    }

    public final int hashCode() {
        return this.f28598b.hashCode() + (this.f28597a.hashCode() * 31);
    }

    public final String toString() {
        return "DemoScenario(title=" + this.f28597a + ", action=" + this.f28598b + ")";
    }
}
