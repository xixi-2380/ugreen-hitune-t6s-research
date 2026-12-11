package com.ugreen.db.room.base.dao.datamanager;

import android.os.CancellationSignal;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements FilesDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataManagerDB_Impl f27961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1510h f27962b;
    public final C1511i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1511i f27963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1513k f27964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1513k f27965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1513k f27966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1513k f27967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C1513k f27968i;
    public final C1513k j;

    public r(DataManagerDB_Impl dataManagerDB_Impl) {
        this.f27961a = dataManagerDB_Impl;
        this.f27962b = new C1510h(dataManagerDB_Impl, 1);
        this.c = new C1511i(dataManagerDB_Impl, 3);
        this.f27963d = new C1511i(dataManagerDB_Impl, 4);
        this.f27964e = new C1513k(dataManagerDB_Impl, 3);
        this.f27965f = new C1513k(dataManagerDB_Impl, 4);
        this.f27966g = new C1513k(dataManagerDB_Impl, 5);
        this.f27967h = new C1513k(dataManagerDB_Impl, 6);
        this.f27968i = new C1513k(dataManagerDB_Impl, 7);
        this.j = new C1513k(dataManagerDB_Impl, 8);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object countZeroDeviceIdFiles(Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(0, "SELECT COUNT(*) FROM files WHERE device_id = 0");
        return androidx.room.g.d(this.f27961a, false, new CancellationSignal(), new CallableC1519q(this, a2, 5), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object delete(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f27961a, new CallableC1516n(this, (FilesEntity) obj, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object deleteAll(Continuation continuation) {
        return androidx.room.g.c(this.f27961a, new L1.a(this, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object deleteById(String str, Continuation continuation) {
        return androidx.room.g.c(this.f27961a, new Z5.r(6, this, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object deleteByIdList(List list, Continuation continuation) {
        return androidx.room.g.c(this.f27961a, new CallableC1517o(this, list, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao, com.ugreen.db.room.base.b
    public final Object exists(Object obj, Continuation continuation) {
        return AbstractC1503a.b(this, (FilesEntity) obj, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object getAll(Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(0, "SELECT * FROM files");
        return androidx.room.g.d(this.f27961a, false, new CancellationSignal(), new CallableC1519q(this, a2, 3), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final InterfaceC2082i getAllFlow() {
        CallableC1519q callableC1519q = new CallableC1519q(this, androidx.room.A.a(0, "SELECT * FROM files"), 2);
        return androidx.room.g.a(this.f27961a, false, new String[]{"files"}, callableC1519q);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object getByName(String str, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM files WHERE name = ?");
        return androidx.room.g.d(this.f27961a, false, AbstractC1141j.e(a2, 1, str), new CallableC1519q(this, a2, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object getByOriginalId(long j, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT id FROM files WHERE origin_id = ?");
        return androidx.room.g.d(this.f27961a, false, AbstractC1141j.d(a2, 1, j), new CallableC1519q(this, a2, 7), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object getByStrId(String str, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM files WHERE id = ?");
        return androidx.room.g.d(this.f27961a, false, AbstractC1141j.e(a2, 1, str), new CallableC1519q(this, a2, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object getByType(p281x9.q qVar, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM files WHERE type = ?");
        Integer num = qVar != null ? 1 : null;
        if (num == null) {
            a2.W(1);
        } else {
            a2.L(1, num.intValue());
        }
        return androidx.room.g.d(this.f27961a, false, new CancellationSignal(), new CallableC1519q(this, a2, 6), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object getItemId(FilesEntity filesEntity, Continuation continuation) {
        return null;
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object getZeroDeviceIdFiles(Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(0, "SELECT * FROM files WHERE device_id = 0");
        return androidx.room.g.d(this.f27961a, false, new CancellationSignal(), new CallableC1519q(this, a2, 4), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao, com.ugreen.db.room.base.b
    public final Object insert(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f27961a, new CallableC1516n(this, (FilesEntity) obj, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object insertOrUpdate(Object obj, Continuation continuation) {
        return androidx.room.g.h(this.f27961a, new com.facebook.react.runtime.o(4, this, (FilesEntity) obj), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object removeAllOfDataType(p281x9.b bVar, Continuation continuation) {
        return androidx.room.g.c(this.f27961a, new Z5.r(7, this, bVar), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao, com.ugreen.db.room.base.b
    public final Object update(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f27961a, new CallableC1516n(this, (FilesEntity) obj, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object updateDeviceId(String str, long j, Continuation continuation) {
        return androidx.room.g.c(this.f27961a, new CallableC1518p(this, j, str, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object updateFileListStatus(List list, p281x9.o oVar, Continuation continuation) {
        return androidx.room.g.c(this.f27961a, new T5.r(4, this, list, oVar), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object updateFileName(String str, String str2, Continuation continuation) {
        return androidx.room.g.h(this.f27961a, new com.facebook.react.runtime.q(this, str, str2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object updateFileNameInternal(String str, String str2, Continuation continuation) {
        return androidx.room.g.c(this.f27961a, new T5.r(this, str2, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object updateFileStatus(String str, p281x9.o oVar, Continuation continuation) {
        return androidx.room.g.c(this.f27961a, new T5.r(2, this, oVar, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao, com.ugreen.db.room.base.b
    public final /* bridge */ /* synthetic */ Object getItemId(Object obj, Continuation continuation) {
        return null;
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object exists(FilesEntity filesEntity, Continuation continuation) {
        return AbstractC1503a.b(this, filesEntity, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.FilesDao
    public final Object insert(List list, Continuation continuation) {
        return androidx.room.g.c(this.f27961a, new CallableC1517o(this, list, 0), continuation);
    }
}
