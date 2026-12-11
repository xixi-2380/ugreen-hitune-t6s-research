package com.ugreen.db.room.base.db;

import android.content.Context;
import androidx.room.p;
import com.google.common.reflect.x;
import com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class WhiteNoiseDB_Impl extends WhiteNoiseDB {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile com.ugreen.db.room.base.dao.whitenoise.h f28151a;

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        T0.a aVarQ = super.getOpenHelper().Q();
        try {
            super.beginTransaction();
            aVarQ.h("DELETE FROM `ug_white_noise`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            aVarQ.S("PRAGMA wal_checkpoint(FULL)").close();
            if (!aVarQ.X()) {
                aVarQ.h("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    public final p createInvalidationTracker() {
        return new p(this, new HashMap(0), new HashMap(0), "ug_white_noise");
    }

    @Override // androidx.room.RoomDatabase
    public final T0.b createOpenHelper(androidx.room.h hVar) {
        Y6.a aVar = new Y6.a(hVar, new g(this, 3), "37ea7448ed9169e8916c85176a2da0f7", "2380d3fe4d9e0b4ba6d404ed2efa37a2");
        Context context = hVar.f13603a;
        kotlin.jvm.internal.h.g(context, "context");
        return hVar.c.u(new x(context, hVar.f13604b, aVar));
    }

    @Override // androidx.room.RoomDatabase
    public final List getAutoMigrations(Map map) {
        return new ArrayList();
    }

    @Override // androidx.room.RoomDatabase
    public final Set getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final Map getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(WhiteNoiseDao.class, Collections.EMPTY_LIST);
        return map;
    }

    @Override // com.ugreen.db.room.base.db.WhiteNoiseDB
    public final WhiteNoiseDao whiteNoiseDao() {
        com.ugreen.db.room.base.dao.whitenoise.h hVar;
        if (this.f28151a != null) {
            return this.f28151a;
        }
        synchronized (this) {
            try {
                if (this.f28151a == null) {
                    this.f28151a = new com.ugreen.db.room.base.dao.whitenoise.h(this);
                }
                hVar = this.f28151a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }
}
