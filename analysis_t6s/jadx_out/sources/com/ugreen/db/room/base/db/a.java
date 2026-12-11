package com.ugreen.db.room.base.db;

import androidx.room.RoomDatabase;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RoomDatabase f28153b;

    public a(String key, RoomDatabase roomDatabase) {
        kotlin.jvm.internal.h.g(key, "key");
        this.f28152a = key;
        this.f28153b = roomDatabase;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.h.b(this.f28152a, aVar.f28152a) && kotlin.jvm.internal.h.b(this.f28153b, aVar.f28153b);
    }

    public final int hashCode() {
        return this.f28153b.hashCode() + (this.f28152a.hashCode() * 31);
    }

    public final String toString() {
        return "DatabaseCache(key=" + this.f28152a + ", instance=" + this.f28153b + ")";
    }
}
