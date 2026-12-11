package com.ugreen.db.room.base.dao.languagepack;

import android.os.CancellationSignal;
import androidx.room.A;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.db.room.base.dao.datamanager.C1510h;
import com.ugreen.db.room.base.dao.datamanager.C1511i;
import com.ugreen.db.room.base.dao.datamanager.CallableC1508f;
import com.ugreen.db.room.base.dao.datamanager.U;
import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements LanguageSoftwareDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LanguagePackDB_Impl f28076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1510h f28077b;
    public final C1511i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1511i f28078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final U f28079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final U f28080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final U f28081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final U f28082h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final U f28083i;
    public final U j;
    public final U k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final U f28084l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final U f28085m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final U f28086n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final U f28087o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final U f28088p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final U f28089q;

    public p(LanguagePackDB_Impl languagePackDB_Impl) {
        this.f28076a = languagePackDB_Impl;
        this.f28077b = new C1510h(languagePackDB_Impl, 8);
        this.c = new C1511i(languagePackDB_Impl, 17);
        this.f28078d = new C1511i(languagePackDB_Impl, 18);
        this.f28079e = new U(languagePackDB_Impl, 24);
        this.f28080f = new U(languagePackDB_Impl, 25);
        this.f28081g = new U(languagePackDB_Impl, 26);
        this.f28082h = new U(languagePackDB_Impl, 27);
        this.f28083i = new U(languagePackDB_Impl, 28);
        this.j = new U(languagePackDB_Impl, 29);
        this.k = new U(languagePackDB_Impl, 17);
        this.f28084l = new U(languagePackDB_Impl, 18);
        this.f28085m = new U(languagePackDB_Impl, 19);
        this.f28086n = new U(languagePackDB_Impl, 20);
        this.f28087o = new U(languagePackDB_Impl, 21);
        this.f28088p = new U(languagePackDB_Impl, 22);
        this.f28089q = new U(languagePackDB_Impl, 23);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object decrementReferenceCount(long j, double d10, Continuation continuation) {
        return androidx.room.g.c(this.f28076a, new n(this, d10, j, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object delete(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f28076a, new h(this, (w9.b) obj, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object deleteAll(Continuation continuation) {
        return androidx.room.g.c(this.f28076a, new L1.a(this, 6), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object deleteById(long j, Continuation continuation) {
        return androidx.room.g.c(this.f28076a, new CallableC1508f(j, 5, this), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object deleteBySerialNo(String str, Continuation continuation) {
        return androidx.room.g.c(this.f28076a, new Z5.r(22, this, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao, com.ugreen.db.room.base.b
    public final Object exists(Object obj, Continuation continuation) {
        return a.b(this, (w9.b) obj, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object existsCompletedBySerialNo(String str, p281x9.l lVar, Continuation continuation) {
        A a2 = A.a(2, "SELECT EXISTS(SELECT 1 FROM ug_language_software WHERE software_serial_no = ? AND state = ?)");
        a2.H(1, str);
        Integer numValueOf = lVar != null ? Integer.valueOf(lVar.f38445a) : null;
        if (numValueOf == null) {
            a2.W(2);
        } else {
            a2.L(2, numValueOf.intValue());
        }
        return androidx.room.g.d(this.f28076a, false, new CancellationSignal(), new o(this, a2, 8), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object existsCompletedByType(p281x9.y yVar, p281x9.l lVar, Continuation continuation) {
        return existsCompletedByTypeValues(com.bumptech.glide.e.i(yVar), lVar, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object existsCompletedByTypeValues(List list, p281x9.l lVar, Continuation continuation) {
        StringBuilder sbW = androidx.compose.foundation.text.o.w("SELECT EXISTS(SELECT 1 FROM ug_language_software WHERE resource_type IN (");
        int size = list.size();
        com.bumptech.glide.d.e(sbW, size);
        sbW.append(") AND state = ");
        sbW.append("?");
        sbW.append(")");
        int i3 = size + 1;
        A a2 = A.a(i3, sbW.toString());
        Iterator it = list.iterator();
        int i10 = 1;
        while (it.hasNext()) {
            a2.H(i10, (String) it.next());
            i10++;
        }
        Integer numValueOf = lVar != null ? Integer.valueOf(lVar.f38445a) : null;
        if (numValueOf == null) {
            a2.W(i3);
        } else {
            a2.L(i3, numValueOf.intValue());
        }
        return androidx.room.g.d(this.f28076a, false, new CancellationSignal(), new o(this, a2, 9), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object getAll(Continuation continuation) {
        A a2 = A.a(0, "SELECT * FROM ug_language_software ORDER BY create_time DESC");
        return androidx.room.g.d(this.f28076a, false, new CancellationSignal(), new o(this, a2, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final InterfaceC2082i getAllFlow() {
        o oVar = new o(this, A.a(0, "SELECT * FROM ug_language_software ORDER BY create_time DESC"), 3);
        return androidx.room.g.a(this.f28076a, false, new String[]{"ug_language_software"}, oVar);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object getById(long j, Continuation continuation) {
        A a2 = A.a(1, "SELECT * FROM ug_language_software WHERE id = ?");
        return androidx.room.g.d(this.f28076a, false, AbstractC1141j.d(a2, 1, j), new o(this, a2, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object getByLanguage(String str, Continuation continuation) {
        A a2 = A.a(1, "SELECT * FROM ug_language_software WHERE resource_language = ? ORDER BY create_time DESC");
        return androidx.room.g.d(this.f28076a, false, AbstractC1141j.e(a2, 1, str), new o(this, a2, 5), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object getByResourceType(p281x9.y yVar, Continuation continuation) {
        return getByResourceTypeValues(com.bumptech.glide.e.i(yVar), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object getByResourceTypeValues(List list, Continuation continuation) {
        StringBuilder sbW = androidx.compose.foundation.text.o.w("SELECT * FROM ug_language_software WHERE resource_type IN (");
        int size = list.size();
        com.bumptech.glide.d.e(sbW, size);
        sbW.append(") ORDER BY create_time DESC");
        A a2 = A.a(size, sbW.toString());
        Iterator it = list.iterator();
        int i3 = 1;
        while (it.hasNext()) {
            a2.H(i3, (String) it.next());
            i3++;
        }
        return androidx.room.g.d(this.f28076a, false, new CancellationSignal(), new o(this, a2, 4), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object getBySerialNo(String str, Continuation continuation) {
        A a2 = A.a(1, "SELECT * FROM ug_language_software WHERE software_serial_no = ?");
        return androidx.room.g.d(this.f28076a, false, AbstractC1141j.e(a2, 1, str), new o(this, a2, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object getByStatus(p281x9.l lVar, Continuation continuation) {
        A a2 = A.a(1, "SELECT * FROM ug_language_software WHERE state = ? ORDER BY create_time DESC");
        Integer numValueOf = lVar != null ? Integer.valueOf(lVar.f38445a) : null;
        if (numValueOf == null) {
            a2.W(1);
        } else {
            a2.L(1, numValueOf.intValue());
        }
        return androidx.room.g.d(this.f28076a, false, new CancellationSignal(), new o(this, a2, 6), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object getByTypeAndLanguage(p281x9.y yVar, String str, Continuation continuation) {
        return getByTypeValuesAndLanguage(com.bumptech.glide.e.i(yVar), str, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object getByTypeValuesAndLanguage(List list, String str, Continuation continuation) {
        StringBuilder sbW = androidx.compose.foundation.text.o.w("SELECT * FROM ug_language_software WHERE resource_type IN (");
        int size = list.size();
        com.bumptech.glide.d.e(sbW, size);
        sbW.append(") AND resource_language = ");
        sbW.append("?");
        int i3 = size + 1;
        A a2 = A.a(i3, sbW.toString());
        Iterator it = list.iterator();
        int i10 = 1;
        while (it.hasNext()) {
            a2.H(i10, (String) it.next());
            i10++;
        }
        return androidx.room.g.d(this.f28076a, false, AbstractC1141j.e(a2, i3, str), new o(this, a2, 7), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao, com.ugreen.db.room.base.b
    public final Object getItemId(w9.b bVar, Continuation continuation) {
        Long l3 = new Long(bVar.f38208a);
        if (l3.longValue() > 0) {
            return l3;
        }
        return null;
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object getUnreferencedSoftware(Continuation continuation) {
        A a2 = A.a(0, "SELECT * FROM ug_language_software WHERE reference_count <= 0");
        return androidx.room.g.d(this.f28076a, false, new CancellationSignal(), new o(this, a2, 10), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object incrementReferenceCount(long j, double d10, Continuation continuation) {
        return androidx.room.g.c(this.f28076a, new n(this, d10, j, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao, com.ugreen.db.room.base.b
    public final Object insert(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f28076a, new h(this, (w9.b) obj, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object insertAndReturn(w9.b bVar, Continuation continuation) {
        return androidx.room.g.h(this.f28076a, new g(this, bVar, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object insertOrUpdate(Object obj, Continuation continuation) {
        return androidx.room.g.h(this.f28076a, new g(this, (w9.b) obj, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao, com.ugreen.db.room.base.b
    public final Object update(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f28076a, new h(this, (w9.b) obj, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object updateDownloadedSize(long j, long j2, double d10, Continuation continuation) {
        return androidx.room.g.c(this.f28076a, new j(this, j2, d10, j, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object updateETag(long j, String str, double d10, Continuation continuation) {
        return androidx.room.g.c(this.f28076a, new k(this, str, d10, j, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object updateForResume(long j, String str, p281x9.y yVar, long j2, String str2, String str3, double d10, Continuation continuation) {
        return androidx.room.g.c(this.f28076a, new m(this, str, yVar, j2, str2, str3, d10, j), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object updateForVersionUpgrade(long j, String str, p281x9.y yVar, long j2, String str2, String str3, long j3, p281x9.l lVar, String str4, double d10, Continuation continuation) {
        return androidx.room.g.c(this.f28076a, new l(this, str, yVar, j2, str2, str3, j3, lVar, str4, d10, j), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object updateResourceFiles(long j, String str, double d10, Continuation continuation) {
        return androidx.room.g.c(this.f28076a, new k(this, str, d10, j, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object updateResourcePath(long j, String str, double d10, Continuation continuation) {
        return androidx.room.g.c(this.f28076a, new k(this, str, d10, j, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object updateStatus(long j, p281x9.l lVar, double d10, Continuation continuation) {
        return androidx.room.g.c(this.f28076a, new i(this, lVar, d10, j), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object updateVersionCode(long j, long j2, double d10, Continuation continuation) {
        return androidx.room.g.c(this.f28076a, new j(this, j2, d10, j, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object exists(w9.b bVar, Continuation continuation) {
        return a.b(this, bVar, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao
    public final Object insert(List list, Continuation continuation) {
        return androidx.room.g.c(this.f28076a, new Z5.r(21, this, list), continuation);
    }
}
