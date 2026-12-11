package com.ugreen.db.room.base.db;

import android.content.Context;
import androidx.room.p;
import com.google.common.reflect.x;
import com.ugreen.db.room.base.dao.datamanager.C1514l;
import com.ugreen.db.room.base.dao.datamanager.DMDao;
import com.ugreen.db.room.base.dao.datamanager.E;
import com.ugreen.db.room.base.dao.datamanager.FilesDao;
import com.ugreen.db.room.base.dao.datamanager.O;
import com.ugreen.db.room.base.dao.datamanager.RecordingsDao;
import com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao;
import com.ugreen.db.room.base.dao.datamanager.TranscriptionDao;
import com.ugreen.db.room.base.dao.datamanager.TranslationDao;
import com.ugreen.db.room.base.dao.datamanager.V;
import com.ugreen.db.room.base.dao.datamanager.a0;
import com.ugreen.db.room.base.dao.datamanager.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class DataManagerDB_Impl extends DataManagerDB {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile r f28143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile V f28144b;
    public volatile E c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile a0 f28145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile O f28146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile C1514l f28147f;

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        T0.a aVarQ = super.getOpenHelper().Q();
        try {
            super.beginTransaction();
            aVarQ.h("PRAGMA defer_foreign_keys = TRUE");
            aVarQ.h("DELETE FROM `files`");
            aVarQ.h("DELETE FROM `transcription`");
            aVarQ.h("DELETE FROM `recordings`");
            aVarQ.h("DELETE FROM `translation`");
            aVarQ.h("DELETE FROM `summary_detail`");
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
        return new p(this, new HashMap(0), new HashMap(0), "files", "transcription", "recordings", "translation", "summary_detail");
    }

    @Override // androidx.room.RoomDatabase
    public final T0.b createOpenHelper(androidx.room.h hVar) {
        Y6.a aVar = new Y6.a(hVar, new g(this), "916098fdaa379309d4b794d6e20e638e", "659012a5bd8a280c88a0de28cba74484");
        Context context = hVar.f13603a;
        kotlin.jvm.internal.h.g(context, "context");
        return hVar.c.u(new x(context, hVar.f13604b, aVar));
    }

    @Override // com.ugreen.db.room.base.db.DataManagerDB
    public final DMDao dmDao() {
        C1514l c1514l;
        if (this.f28147f != null) {
            return this.f28147f;
        }
        synchronized (this) {
            try {
                if (this.f28147f == null) {
                    this.f28147f = new C1514l(this);
                }
                c1514l = this.f28147f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1514l;
    }

    @Override // com.ugreen.db.room.base.db.DataManagerDB
    public final FilesDao filesDao() {
        r rVar;
        if (this.f28143a != null) {
            return this.f28143a;
        }
        synchronized (this) {
            try {
                if (this.f28143a == null) {
                    this.f28143a = new r(this);
                }
                rVar = this.f28143a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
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
        map.put(FilesDao.class, list);
        map.put(TranscriptionDao.class, list);
        map.put(RecordingsDao.class, list);
        map.put(TranslationDao.class, list);
        map.put(SummaryDetailDao.class, list);
        map.put(DMDao.class, list);
        return map;
    }

    @Override // com.ugreen.db.room.base.db.DataManagerDB
    public final RecordingsDao recordingsDao() {
        E e10;
        if (this.c != null) {
            return this.c;
        }
        synchronized (this) {
            try {
                if (this.c == null) {
                    this.c = new E(this);
                }
                e10 = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return e10;
    }

    @Override // com.ugreen.db.room.base.db.DataManagerDB
    public final SummaryDetailDao summaryDetailDao() {
        O o3;
        if (this.f28146e != null) {
            return this.f28146e;
        }
        synchronized (this) {
            try {
                if (this.f28146e == null) {
                    this.f28146e = new O(this);
                }
                o3 = this.f28146e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return o3;
    }

    @Override // com.ugreen.db.room.base.db.DataManagerDB
    public final TranscriptionDao transcriptionDao() {
        V v3;
        if (this.f28144b != null) {
            return this.f28144b;
        }
        synchronized (this) {
            try {
                if (this.f28144b == null) {
                    this.f28144b = new V(this);
                }
                v3 = this.f28144b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return v3;
    }

    @Override // com.ugreen.db.room.base.db.DataManagerDB
    public final TranslationDao translationDao() {
        a0 a0Var;
        if (this.f28145d != null) {
            return this.f28145d;
        }
        synchronized (this) {
            try {
                if (this.f28145d == null) {
                    this.f28145d = new a0(this);
                }
                a0Var = this.f28145d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return a0Var;
    }
}
