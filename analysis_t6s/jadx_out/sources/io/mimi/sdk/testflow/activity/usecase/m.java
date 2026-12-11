package io.mimi.sdk.testflow.activity.usecase;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f32063a;

    public m(ArrayList arrayList) {
        this.f32063a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && this.f32063a.equals(((m) obj).f32063a);
    }

    public final int hashCode() {
        return this.f32063a.hashCode();
    }

    public final String toString() {
        return "UserSelectionRequired(sortedTestsConfigurations=" + this.f32063a + ')';
    }
}
