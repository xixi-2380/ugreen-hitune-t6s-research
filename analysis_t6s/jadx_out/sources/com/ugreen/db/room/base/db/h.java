package com.ugreen.db.room.base.db;

import android.util.Log;
import androidx.room.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28158a;

    public h(String databaseType) {
        kotlin.jvm.internal.h.g(databaseType, "databaseType");
        this.f28158a = databaseType;
    }

    @Override // androidx.room.t
    public final void b(T0.a db2) {
        kotlin.jvm.internal.h.g(db2, "db");
        Log.w("AppDatabaseCompat", "database_compatibility_reset,debug=true,databaseType=" + this.f28158a + ",allDataCleared=true");
    }
}
