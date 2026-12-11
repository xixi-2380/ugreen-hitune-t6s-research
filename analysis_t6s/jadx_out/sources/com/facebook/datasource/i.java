package com.facebook.datasource;

import java.util.ArrayList;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements p242t2.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f19934a;

    public i(ArrayList arrayList) {
        p242t2.g.b(!arrayList.isEmpty(), "List of suppliers is empty!");
        this.f19934a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            return p242t2.g.f(this.f19934a, ((i) obj).f19934a);
        }
        return false;
    }

    @Override // p242t2.f
    public final Object get() {
        return new h(this);
    }

    public final int hashCode() {
        return this.f19934a.hashCode();
    }

    public final String toString() {
        J j = p242t2.g.j(this);
        j.f(this.f19934a, "list");
        return j.toString();
    }
}
