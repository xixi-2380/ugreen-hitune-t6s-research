package com.ugreen.care.repo.languagepack;

import java.util.List;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f27519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f27520b;

    public a(List softwareEntities, boolean z10) {
        h.g(softwareEntities, "softwareEntities");
        this.f27519a = softwareEntities;
        this.f27520b = z10;
    }

    public final List a() {
        return this.f27519a;
    }

    public final boolean b() {
        return this.f27520b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(this.f27519a, aVar.f27519a) && this.f27520b == aVar.f27520b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f27520b) + (this.f27519a.hashCode() * 31);
    }

    public final String toString() {
        return "SaveToDatabaseResult(softwareEntities=" + this.f27519a + ", isUpdate=" + this.f27520b + ")";
    }
}
