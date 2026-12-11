package com.ugreen.db.room.base.dao.datamanager;

import android.os.CancellationSignal;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.model.datamanager.TranscriptionEntity;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class V implements TranscriptionDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataManagerDB_Impl f27887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1510h f27888b;
    public final C1511i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1511i f27889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1513k f27890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1513k f27891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final U f27892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final U f27893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final U f27894i;
    public final U j;
    public final C1513k k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C1513k f27895l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C1513k f27896m;

    public V(DataManagerDB_Impl dataManagerDB_Impl) {
        this.f27887a = dataManagerDB_Impl;
        this.f27888b = new C1510h(dataManagerDB_Impl, 4);
        this.c = new C1511i(dataManagerDB_Impl, 9);
        this.f27889d = new C1511i(dataManagerDB_Impl, 10);
        this.f27890e = new C1513k(dataManagerDB_Impl, 28);
        this.f27891f = new C1513k(dataManagerDB_Impl, 29);
        this.f27892g = new U(dataManagerDB_Impl, 0);
        this.f27893h = new U(dataManagerDB_Impl, 1);
        this.f27894i = new U(dataManagerDB_Impl, 2);
        this.j = new U(dataManagerDB_Impl, 3);
        this.k = new C1513k(dataManagerDB_Impl, 25);
        this.f27895l = new C1513k(dataManagerDB_Impl, 26);
        this.f27896m = new C1513k(dataManagerDB_Impl, 27);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao
    public final Object delete(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f27887a, new Q(this, (TranscriptionEntity) obj, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao
    public final Object deleteAll(Continuation continuation) {
        return androidx.room.g.c(this.f27887a, new L1.a(this, 3), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao
    public final Object deleteByFileId(String str, Continuation continuation) {
        return androidx.room.g.c(this.f27887a, new Z5.r(13, this, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao
    public final Object deleteById(long j, Continuation continuation) {
        return androidx.room.g.c(this.f27887a, new CallableC1508f(j, 2, this), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao, com.ugreen.db.room.base.b
    public final Object exists(Object obj, Continuation continuation) {
        return AbstractC1503a.e(this, (TranscriptionEntity) obj, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao
    public final Object getAll(Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(0, "SELECT * FROM transcription");
        return androidx.room.g.d(this.f27887a, false, new CancellationSignal(), new T(this, a2, 4), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao
    public final InterfaceC2082i getAllFlow() {
        T t3 = new T(this, androidx.room.A.a(0, "SELECT * FROM transcription"), 3);
        return androidx.room.g.a(this.f27887a, false, new String[]{"transcription"}, t3);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao
    public final Object getByFileId(String str, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM transcription WHERE file_id = ? ORDER BY id DESC LIMIT 1");
        return androidx.room.g.d(this.f27887a, false, AbstractC1141j.e(a2, 1, str), new T(this, a2, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao
    public final Object getById(long j, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM transcription WHERE id = ?");
        return androidx.room.g.d(this.f27887a, false, AbstractC1141j.d(a2, 1, j), new T(this, a2, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao
    public final Object getByUuid(String str, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM transcription WHERE uuid = ?");
        return androidx.room.g.d(this.f27887a, false, AbstractC1141j.e(a2, 1, str), new T(this, a2, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao, com.ugreen.db.room.base.b
    public final Object insert(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f27887a, new Q(this, (TranscriptionEntity) obj, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao
    public final Object insertAndRemoveByFileId(TranscriptionEntity transcriptionEntity, Continuation continuation) {
        return androidx.room.g.h(this.f27887a, new P(this, transcriptionEntity, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao
    public final Object insertOrUpdate(Object obj, Continuation continuation) {
        return androidx.room.g.h(this.f27887a, new P(this, (TranscriptionEntity) obj, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao
    public final Object removeAllOfDataType(p281x9.b bVar, Continuation continuation) {
        return androidx.room.g.c(this.f27887a, new Z5.r(14, this, bVar), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao, com.ugreen.db.room.base.b
    public final Object update(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f27887a, new Q(this, (TranscriptionEntity) obj, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao
    public final Object updateOutLanguage(String str, String str2, Continuation continuation) {
        return androidx.room.g.c(this.f27887a, new S(this, str2, str, 3), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao
    public final Object updateSummary(String str, String str2, Continuation continuation) {
        return androidx.room.g.c(this.f27887a, new S(this, str2, str, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao
    public final Object updateSummaryTime(String str, long j, Continuation continuation) {
        return androidx.room.g.c(this.f27887a, new CallableC1518p(this, j, str, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao
    public final Object updateText(String str, String str2, Continuation continuation) {
        return androidx.room.g.c(this.f27887a, new S(this, str2, str, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao
    public final Object updateTextList(String str, String str2, Continuation continuation) {
        return androidx.room.g.c(this.f27887a, new S(this, str2, str, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao, com.ugreen.db.room.base.b
    public final Object getItemId(TranscriptionEntity transcriptionEntity, Continuation continuation) {
        Long l3 = new Long(transcriptionEntity.getId());
        if (l3.longValue() > 0) {
            return l3;
        }
        return null;
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao
    public final Object exists(TranscriptionEntity transcriptionEntity, Continuation continuation) {
        return AbstractC1503a.e(this, transcriptionEntity, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranscriptionDao
    public final Object insert(List list, Continuation continuation) {
        return androidx.room.g.c(this.f27887a, new Z5.r(12, this, list), continuation);
    }
}
