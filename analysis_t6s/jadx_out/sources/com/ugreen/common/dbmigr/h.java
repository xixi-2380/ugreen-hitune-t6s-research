package com.ugreen.common.dbmigr;

import androidx.compose.foundation.text.o;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H5MigrationManager$TaskPriority f27573b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SuspendLambda f27575e;

    /* JADX WARN: Multi-variable type inference failed */
    public h(String str, H5MigrationManager$TaskPriority priority, int i3, int i10, Function1 function1) {
        kotlin.jvm.internal.h.g(priority, "priority");
        this.f27572a = str;
        this.f27573b = priority;
        this.c = i3;
        this.f27574d = i10;
        this.f27575e = (SuspendLambda) function1;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        h other = (h) obj;
        kotlin.jvm.internal.h.g(other, "other");
        int i3 = kotlin.jvm.internal.h.i(this.c, other.c);
        if (i3 != 0) {
            return i3;
        }
        int i10 = kotlin.jvm.internal.h.i(this.f27573b.getLevel(), other.f27573b.getLevel());
        return i10 != 0 ? i10 : kotlin.jvm.internal.h.i(this.f27574d, other.f27574d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f27572a.equals(hVar.f27572a) && this.f27573b == hVar.f27573b && this.c == hVar.c && this.f27574d == hVar.f27574d && this.f27575e.equals(hVar.f27575e);
    }

    public final int hashCode() {
        return this.f27575e.hashCode() + o.c(this.f27574d, o.c(this.c, (this.f27573b.hashCode() + (this.f27572a.hashCode() * 31)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PrioritizedMigrationTask(userId=");
        sb2.append(this.f27572a);
        sb2.append(", priority=");
        sb2.append(this.f27573b);
        sb2.append(", userIdSequence=");
        androidx.media3.common.d.B(sb2, this.c, ", taskSequence=", this.f27574d, ", task=");
        sb2.append(this.f27575e);
        sb2.append(")");
        return sb2.toString();
    }
}
