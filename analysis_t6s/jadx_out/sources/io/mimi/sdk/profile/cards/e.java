package io.mimi.sdk.profile.cards;

import io.mimi.sdk.core.model.tests.MimiTestResults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MimiTestResults.MimiPTTTestResult f31750a;

    public e(MimiTestResults.MimiPTTTestResult pttTestResult) {
        kotlin.jvm.internal.h.g(pttTestResult, "pttTestResult");
        this.f31750a = pttTestResult;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && kotlin.jvm.internal.h.b(this.f31750a, ((e) obj).f31750a);
    }

    public final int hashCode() {
        return this.f31750a.hashCode();
    }

    public final String toString() {
        return "Shown(pttTestResult=" + this.f31750a + ')';
    }
}
