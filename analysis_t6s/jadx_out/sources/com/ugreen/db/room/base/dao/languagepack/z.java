package com.ugreen.db.room.base.dao.languagepack;

import android.os.CancellationSignal;
import androidx.room.A;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.db.room.base.dao.datamanager.C1510h;
import com.ugreen.db.room.base.dao.datamanager.C1511i;
import com.ugreen.db.room.base.dao.datamanager.CallableC1508f;
import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements LanguageSoftwarePackDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LanguagePackDB_Impl f28115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1510h f28116b;
    public final C1511i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1511i f28117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f28118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f28119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f28120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r f28121h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r f28122i;
    public final r j;
    public final r k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r f28123l;

    public z(LanguagePackDB_Impl languagePackDB_Impl) {
        this.f28115a = languagePackDB_Impl;
        this.f28116b = new C1510h(languagePackDB_Impl, 9);
        this.c = new C1511i(languagePackDB_Impl, 19);
        this.f28117d = new C1511i(languagePackDB_Impl, 20);
        this.f28118e = new r(languagePackDB_Impl, 2);
        this.f28119f = new r(languagePackDB_Impl, 3);
        this.f28120g = new r(languagePackDB_Impl, 4);
        this.f28121h = new r(languagePackDB_Impl, 5);
        this.f28122i = new r(languagePackDB_Impl, 6);
        this.j = new r(languagePackDB_Impl, 7);
        this.k = new r(languagePackDB_Impl, 0);
        this.f28123l = new r(languagePackDB_Impl, 1);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao
    public final Object delete(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f28115a, new s(this, (w9.c) obj, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao
    public final Object deleteAll(Continuation continuation) {
        return androidx.room.g.c(this.f28115a, new L1.a(this, 7), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao
    public final Object deleteById(long j, Continuation continuation) {
        return androidx.room.g.c(this.f28115a, new CallableC1508f(j, 6, this), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao, com.ugreen.db.room.base.b
    public final Object exists(Object obj, Continuation continuation) {
        return a.c(this, (w9.c) obj, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao
    public final Object getAll(Continuation continuation) {
        A a2 = A.a(0, "SELECT * FROM ug_language_software_packs ORDER BY create_time DESC");
        return androidx.room.g.d(this.f28115a, false, new CancellationSignal(), new y(this, a2, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao
    public final InterfaceC2082i getAllFlow() {
        y yVar = new y(this, A.a(0, "SELECT * FROM ug_language_software_packs ORDER BY create_time DESC"), 3);
        return androidx.room.g.a(this.f28115a, false, new String[]{"ug_language_software_packs"}, yVar);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao
    public final Object getByName(String str, Continuation continuation) {
        A a2 = A.a(1, "SELECT * FROM ug_language_software_packs WHERE name = ?");
        return androidx.room.g.d(this.f28115a, false, AbstractC1141j.e(a2, 1, str), new y(this, a2, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao
    public final Object getBySoftwarePackageSerialNo(String str, Continuation continuation) {
        A a2 = A.a(1, "SELECT * FROM ug_language_software_packs WHERE software_package_serial_no = ?");
        return androidx.room.g.d(this.f28115a, false, AbstractC1141j.e(a2, 1, str), new y(this, a2, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao
    public final Object getByState(p281x9.l lVar, Continuation continuation) {
        A a2 = A.a(1, "SELECT * FROM ug_language_software_packs WHERE state = ? ORDER BY create_time DESC");
        Integer numValueOf = lVar != null ? Integer.valueOf(lVar.f38445a) : null;
        if (numValueOf == null) {
            a2.W(1);
        } else {
            a2.L(1, numValueOf.intValue());
        }
        return androidx.room.g.d(this.f28115a, false, new CancellationSignal(), new y(this, a2, 4), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao, com.ugreen.db.room.base.b
    public final Object getItemId(w9.c cVar, Continuation continuation) {
        Long l3 = new Long(cVar.f38221a);
        if (l3.longValue() > 0) {
            return l3;
        }
        return null;
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao, com.ugreen.db.room.base.b
    public final Object insert(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f28115a, new s(this, (w9.c) obj, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao
    public final Object insertAndReturn(w9.c cVar, Continuation continuation) {
        return androidx.room.g.h(this.f28115a, new q(this, cVar, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao
    public final Object insertOrUpdate(Object obj, Continuation continuation) {
        return androidx.room.g.h(this.f28115a, new q(this, (w9.c) obj, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao, com.ugreen.db.room.base.b
    public final Object update(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f28115a, new s(this, (w9.c) obj, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao
    public final Object updateDownloadInfo(String str, p281x9.l lVar, int i3, boolean z10, double d10, Continuation continuation) {
        return androidx.room.g.c(this.f28115a, new x(this, lVar, i3, z10, d10, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao
    public final Object updateIsUpdate(String str, boolean z10, double d10, Continuation continuation) {
        return androidx.room.g.c(this.f28115a, new w(this, z10, d10, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao
    public final Object updateProgress(String str, int i3, double d10, Continuation continuation) {
        return androidx.room.g.c(this.f28115a, new v(this, i3, d10, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao
    public final Object updateStatus(String str, p281x9.l lVar, double d10, Continuation continuation) {
        return androidx.room.g.c(this.f28115a, new t(this, lVar, d10, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao
    public final Object updateStatusAndProgress(String str, p281x9.l lVar, int i3, double d10, Continuation continuation) {
        return androidx.room.g.c(this.f28115a, new u(this, lVar, i3, d10, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao
    public final Object updateTotalSize(String str, long j, double d10, Continuation continuation) {
        return androidx.room.g.c(this.f28115a, new i(this, j, d10, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao
    public final Object upsertKeepCreateTime(w9.c cVar, Continuation continuation) {
        return androidx.room.g.h(this.f28115a, new q(this, cVar, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao
    public final Object exists(w9.c cVar, Continuation continuation) {
        return a.c(this, cVar, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao
    public final Object insert(List list, Continuation continuation) {
        return androidx.room.g.c(this.f28115a, new Z5.r(23, this, list), continuation);
    }
}
