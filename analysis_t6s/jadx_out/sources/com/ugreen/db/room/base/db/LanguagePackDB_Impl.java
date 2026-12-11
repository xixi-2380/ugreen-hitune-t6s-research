package com.ugreen.db.room.base.db;

import android.content.Context;
import com.google.common.reflect.x;
import com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao;
import com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao;
import com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao;
import com.ugreen.db.room.base.dao.languagepack.p;
import com.ugreen.db.room.base.dao.languagepack.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class LanguagePackDB_Impl extends LanguagePackDB {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile z f28149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile p f28150b;
    public volatile com.ugreen.db.room.base.dao.languagepack.f c;

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        T0.a aVarQ = super.getOpenHelper().Q();
        try {
            super.beginTransaction();
            aVarQ.h("PRAGMA defer_foreign_keys = TRUE");
            aVarQ.h("DELETE FROM `ug_language_software_packs`");
            aVarQ.h("DELETE FROM `ug_language_software`");
            aVarQ.h("DELETE FROM `ug_language_resource_ref`");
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
    public final androidx.room.p createInvalidationTracker() {
        return new androidx.room.p(this, new HashMap(0), new HashMap(0), "ug_language_software_packs", "ug_language_software", "ug_language_resource_ref");
    }

    @Override // androidx.room.RoomDatabase
    public final T0.b createOpenHelper(androidx.room.h hVar) {
        Y6.a aVar = new Y6.a(hVar, new g(this), "ebc500e0c211df99b628fdb652467c90", "23e24ecbbeb32549b5645e8d9f7e1954");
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
        List list = Collections.EMPTY_LIST;
        map.put(LanguageSoftwarePackDao.class, list);
        map.put(LanguageSoftwareDao.class, list);
        map.put(LanguageResourceRefDao.class, list);
        return map;
    }

    @Override // com.ugreen.db.room.base.db.LanguagePackDB
    public final LanguageResourceRefDao languageResourceRefDao() {
        com.ugreen.db.room.base.dao.languagepack.f fVar;
        if (this.c != null) {
            return this.c;
        }
        synchronized (this) {
            try {
                if (this.c == null) {
                    this.c = new com.ugreen.db.room.base.dao.languagepack.f(this);
                }
                fVar = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    @Override // com.ugreen.db.room.base.db.LanguagePackDB
    public final LanguageSoftwareDao languageSoftwareDao() {
        p pVar;
        if (this.f28150b != null) {
            return this.f28150b;
        }
        synchronized (this) {
            try {
                if (this.f28150b == null) {
                    this.f28150b = new p(this);
                }
                pVar = this.f28150b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pVar;
    }

    @Override // com.ugreen.db.room.base.db.LanguagePackDB
    public final LanguageSoftwarePackDao languageSoftwarePackDao() {
        z zVar;
        if (this.f28149a != null) {
            return this.f28149a;
        }
        synchronized (this) {
            try {
                if (this.f28149a == null) {
                    this.f28149a = new z(this);
                }
                zVar = this.f28149a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zVar;
    }
}
