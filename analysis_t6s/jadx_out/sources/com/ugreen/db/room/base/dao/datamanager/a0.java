package com.ugreen.db.room.base.dao.datamanager;

import android.os.CancellationSignal;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.model.datamanager.TranslationEntity;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 implements TranslationDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataManagerDB_Impl f27907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1510h f27908b;
    public final C1511i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1511i f27909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final U f27910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final U f27911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final U f27912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final U f27913h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final U f27914i;
    public final U j;

    public a0(DataManagerDB_Impl dataManagerDB_Impl) {
        this.f27907a = dataManagerDB_Impl;
        this.f27908b = new C1510h(dataManagerDB_Impl, 5);
        this.c = new C1511i(dataManagerDB_Impl, 11);
        this.f27909d = new C1511i(dataManagerDB_Impl, 12);
        this.f27910e = new U(dataManagerDB_Impl, 4);
        this.f27911f = new U(dataManagerDB_Impl, 5);
        this.f27912g = new U(dataManagerDB_Impl, 6);
        this.f27913h = new U(dataManagerDB_Impl, 7);
        this.f27914i = new U(dataManagerDB_Impl, 8);
        this.j = new U(dataManagerDB_Impl, 9);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao
    public final Object delete(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f27907a, new X(this, (TranslationEntity) obj, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao
    public final Object deleteAll(Continuation continuation) {
        return androidx.room.g.c(this.f27907a, new L1.a(this, 4), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao
    public final Object deleteByFileId(String str, Continuation continuation) {
        return androidx.room.g.c(this.f27907a, new Z5.r(16, this, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao
    public final Object deleteById(long j, Continuation continuation) {
        return androidx.room.g.c(this.f27907a, new CallableC1508f(j, 3, this), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao, com.ugreen.db.room.base.b
    public final Object exists(Object obj, Continuation continuation) {
        return AbstractC1503a.f(this, (TranslationEntity) obj, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao
    public final Object getAll(Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(0, "SELECT * FROM translation");
        return androidx.room.g.d(this.f27907a, false, new CancellationSignal(), new Z(this, a2, 6), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao
    public final InterfaceC2082i getAllFlow() {
        Z z10 = new Z(this, androidx.room.A.a(0, "SELECT * FROM translation"), 5);
        return androidx.room.g.a(this.f27907a, false, new String[]{"translation"}, z10);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao
    public final Object getByFileId(String str, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM translation WHERE file_id = ?");
        return androidx.room.g.d(this.f27907a, false, AbstractC1141j.e(a2, 1, str), new Z(this, a2, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao
    public final Object getByFileIdAndLanguage(long j, String str, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(2, "SELECT * FROM translation WHERE file_id = ? AND language = ?");
        a2.L(1, j);
        return androidx.room.g.d(this.f27907a, false, AbstractC1141j.e(a2, 2, str), new Z(this, a2, 4), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao
    public final Object getByFileIdAndTranscriptionId(String str, Long l3, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(2, "SELECT * FROM translation WHERE file_id = ? AND transcription_id = ?");
        if (str == null) {
            a2.W(1);
        } else {
            a2.H(1, str);
        }
        if (l3 == null) {
            a2.W(2);
        } else {
            a2.L(2, l3.longValue());
        }
        return androidx.room.g.d(this.f27907a, false, new CancellationSignal(), new Z(this, a2, 3), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao
    public final Object getById(long j, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM translation WHERE id = ?");
        return androidx.room.g.d(this.f27907a, false, AbstractC1141j.d(a2, 1, j), new Z(this, a2, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao
    public final Object getByUuid(String str, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM translation WHERE uuid = ?");
        return androidx.room.g.d(this.f27907a, false, AbstractC1141j.e(a2, 1, str), new Z(this, a2, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao, com.ugreen.db.room.base.b
    public final Object insert(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f27907a, new X(this, (TranslationEntity) obj, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao
    public final Object insertAndRemoveByFileId(TranslationEntity translationEntity, Continuation continuation) {
        return androidx.room.g.h(this.f27907a, new W(this, translationEntity, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao
    public final Object insertOrUpdate(Object obj, Continuation continuation) {
        return androidx.room.g.h(this.f27907a, new W(this, (TranslationEntity) obj, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao
    public final Object removeAllOfDataType(p281x9.b bVar, Continuation continuation) {
        return androidx.room.g.c(this.f27907a, new Z5.r(17, this, bVar), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao, com.ugreen.db.room.base.b
    public final Object update(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f27907a, new X(this, (TranslationEntity) obj, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao
    public final Object updateText(String str, String str2, String str3, Continuation continuation) {
        return androidx.room.g.c(this.f27907a, new Y(this, str3, str, str2, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao
    public final Object updateTextList(String str, String str2, String str3, Continuation continuation) {
        return androidx.room.g.c(this.f27907a, new Y(this, str3, str, str2, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao, com.ugreen.db.room.base.b
    public final Object getItemId(TranslationEntity translationEntity, Continuation continuation) {
        Long l3 = new Long(translationEntity.getId());
        if (l3.longValue() > 0) {
            return l3;
        }
        return null;
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao
    public final Object exists(TranslationEntity translationEntity, Continuation continuation) {
        return AbstractC1503a.f(this, translationEntity, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.TranslationDao
    public final Object insert(List list, Continuation continuation) {
        return androidx.room.g.c(this.f27907a, new Z5.r(15, this, list), continuation);
    }
}
