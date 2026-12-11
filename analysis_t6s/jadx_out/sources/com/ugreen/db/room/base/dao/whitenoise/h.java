package com.ugreen.db.room.base.dao.whitenoise;

import android.os.CancellationSignal;
import androidx.room.A;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.db.room.base.dao.datamanager.C1510h;
import com.ugreen.db.room.base.dao.datamanager.C1511i;
import com.ugreen.db.room.base.dao.datamanager.CallableC1518p;
import com.ugreen.db.room.base.dao.languagepack.r;
import com.ugreen.db.room.base.db.WhiteNoiseDB_Impl;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements WhiteNoiseDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WhiteNoiseDB_Impl f28137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1510h f28138b;
    public final C1511i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1511i f28139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f28140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f28141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f28142g;

    public h(WhiteNoiseDB_Impl whiteNoiseDB_Impl) {
        this.f28137a = whiteNoiseDB_Impl;
        this.f28138b = new C1510h(whiteNoiseDB_Impl, 10);
        this.c = new C1511i(whiteNoiseDB_Impl, 21);
        this.f28139d = new C1511i(whiteNoiseDB_Impl, 22);
        this.f28140e = new r(whiteNoiseDB_Impl, 8);
        this.f28141f = new r(whiteNoiseDB_Impl, 9);
        this.f28142g = new r(whiteNoiseDB_Impl, 10);
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao
    public final Object clearAudioPath(String str, long j, Continuation continuation) {
        return androidx.room.g.c(this.f28137a, new CallableC1518p(this, j, str, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao
    public final Object delete(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f28137a, new d(this, (p293y9.b) obj, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao
    public final Object deleteAll(Continuation continuation) {
        return androidx.room.g.c(this.f28137a, new L1.a(this, 8), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao
    public final Object deleteBySerialNos(List list, Continuation continuation) {
        return androidx.room.g.c(this.f28137a, new g(this, list, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao, com.ugreen.db.room.base.b
    public final Object exists(Object obj, Continuation continuation) {
        return a.a(this, (p293y9.b) obj, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao
    public final Object getAll(Continuation continuation) {
        A a2 = A.a(0, "SELECT * FROM ug_white_noise ORDER BY sort ASC, id ASC");
        return androidx.room.g.d(this.f28137a, false, new CancellationSignal(), new f(this, a2, 3), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao
    public final Object getAllOnShelf(Continuation continuation) {
        A a2 = A.a(0, "SELECT * FROM ug_white_noise WHERE status = 2 ORDER BY sort ASC, id ASC");
        return androidx.room.g.d(this.f28137a, false, new CancellationSignal(), new f(this, a2, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao
    public final Object getAllSerialNos(Continuation continuation) {
        A a2 = A.a(0, "SELECT serialNo FROM ug_white_noise");
        return androidx.room.g.d(this.f28137a, false, new CancellationSignal(), new f(this, a2, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao
    public final Object getBySerialNo(String str, Continuation continuation) {
        A a2 = A.a(1, "SELECT * FROM ug_white_noise WHERE serialNo = ? LIMIT 1");
        return androidx.room.g.d(this.f28137a, false, AbstractC1141j.e(a2, 1, str), new f(this, a2, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao
    public final Object getDownloaded(Continuation continuation) {
        A a2 = A.a(0, "SELECT * FROM ug_white_noise WHERE audioPath IS NOT NULL AND audioPath != '' ORDER BY sort ASC, id ASC");
        return androidx.room.g.d(this.f28137a, false, new CancellationSignal(), new f(this, a2, 4), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao, com.ugreen.db.room.base.b
    public final Object getItemId(p293y9.b bVar, Continuation continuation) {
        Long l3 = new Long(bVar.f39370a);
        if (l3.longValue() > 0) {
            return l3;
        }
        return null;
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao, com.ugreen.db.room.base.b
    public final Object insert(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f28137a, new d(this, (p293y9.b) obj, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao
    public final Object insertOrUpdate(Object obj, Continuation continuation) {
        return androidx.room.g.h(this.f28137a, new c(this, (p293y9.b) obj, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao
    public final Object replaceLatestKeepAudioPath(List list, Continuation continuation) {
        return androidx.room.g.h(this.f28137a, new b(this, list, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao, com.ugreen.db.room.base.b
    public final Object update(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f28137a, new d(this, (p293y9.b) obj, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao
    public final Object updateAudioPath(String str, String str2, long j, Continuation continuation) {
        return androidx.room.g.c(this.f28137a, new e(this, str2, j, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao
    public final Object upsertAllKeepAudioPath(List list, Continuation continuation) {
        return androidx.room.g.h(this.f28137a, new b(this, list, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao
    public final Object upsertKeepAudioPath(p293y9.b bVar, Continuation continuation) {
        return androidx.room.g.h(this.f28137a, new c(this, bVar, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao
    public final Object exists(p293y9.b bVar, Continuation continuation) {
        return a.a(this, bVar, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao
    public final Object insert(List list, Continuation continuation) {
        return androidx.room.g.c(this.f28137a, new g(this, list, 1), continuation);
    }
}
