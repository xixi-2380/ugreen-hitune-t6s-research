package com.ugreen.db.room.base.db;

import android.content.Context;
import androidx.room.p;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.common.reflect.x;
import com.ugreen.db.room.base.dao.devicemanager.DevicesDao;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class DeviceManagerDB_Impl extends DeviceManagerDB {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile com.ugreen.db.room.base.dao.devicemanager.e f28148a;

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        T0.a aVarQ = super.getOpenHelper().Q();
        try {
            super.beginTransaction();
            aVarQ.h("DELETE FROM `devices`");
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
        return new p(this, new HashMap(0), new HashMap(0), TmpConstant.DEVICES);
    }

    @Override // androidx.room.RoomDatabase
    public final T0.b createOpenHelper(androidx.room.h hVar) {
        Y6.a aVar = new Y6.a(hVar, new g(this, 1), "cb5222193162b14b07eb6a945d906efd", "e10217dfb5df7b8e5b19c2993d4179fe");
        Context context = hVar.f13603a;
        kotlin.jvm.internal.h.g(context, "context");
        return hVar.c.u(new x(context, hVar.f13604b, aVar));
    }

    @Override // com.ugreen.db.room.base.db.DeviceManagerDB
    public final DevicesDao devicesDao() {
        com.ugreen.db.room.base.dao.devicemanager.e eVar;
        if (this.f28148a != null) {
            return this.f28148a;
        }
        synchronized (this) {
            try {
                if (this.f28148a == null) {
                    this.f28148a = new com.ugreen.db.room.base.dao.devicemanager.e(this);
                }
                eVar = this.f28148a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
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
        map.put(DevicesDao.class, Collections.EMPTY_LIST);
        return map;
    }
}
