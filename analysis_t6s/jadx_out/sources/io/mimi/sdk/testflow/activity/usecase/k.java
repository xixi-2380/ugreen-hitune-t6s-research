package io.mimi.sdk.testflow.activity.usecase;

import io.mimi.sdk.core.model.tests.MimiTestConfiguration;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MimiTestConfiguration f32061a;

    public k(MimiTestConfiguration testConfiguration) {
        kotlin.jvm.internal.h.g(testConfiguration, "testConfiguration");
        this.f32061a = testConfiguration;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && kotlin.jvm.internal.h.b(this.f32061a, ((k) obj).f32061a);
    }

    public final int hashCode() {
        return this.f32061a.hashCode();
    }

    public final String toString() {
        return "Launch(testConfiguration=" + this.f32061a + ')';
    }
}
