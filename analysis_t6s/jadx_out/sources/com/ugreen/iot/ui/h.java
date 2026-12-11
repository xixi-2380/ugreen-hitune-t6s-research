package com.ugreen.iot.ui;

import androidx.p011lifecycle.O;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements O, kotlin.jvm.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f28786a;

    public h(Function1 function1) {
        this.f28786a = function1;
    }

    @Override // androidx.p011lifecycle.O
    public final /* synthetic */ void a(Object obj) {
        this.f28786a.invoke(obj);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof O) || !(obj instanceof kotlin.jvm.internal.e)) {
            return false;
        }
        return this.f28786a.equals(((kotlin.jvm.internal.e) obj).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.e
    public final kotlin.a getFunctionDelegate() {
        return this.f28786a;
    }

    public final int hashCode() {
        return this.f28786a.hashCode();
    }
}
