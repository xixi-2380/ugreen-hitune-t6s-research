package com.ugreen.db.room.base.dao.languagepack;

import android.os.CancellationSignal;
import androidx.room.A;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.db.room.base.dao.datamanager.B;
import com.ugreen.db.room.base.dao.datamanager.C1510h;
import com.ugreen.db.room.base.dao.datamanager.C1511i;
import com.ugreen.db.room.base.dao.datamanager.U;
import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements LanguageResourceRefDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LanguagePackDB_Impl f28032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1510h f28033b;
    public final C1511i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1511i f28034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final U f28035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final U f28036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final U f28037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final U f28038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final U f28039i;

    public f(LanguagePackDB_Impl languagePackDB_Impl) {
        this.f28032a = languagePackDB_Impl;
        this.f28033b = new C1510h(languagePackDB_Impl, 7);
        this.c = new C1511i(languagePackDB_Impl, 15);
        this.f28034d = new C1511i(languagePackDB_Impl, 16);
        this.f28035e = new U(languagePackDB_Impl, 12);
        this.f28036f = new U(languagePackDB_Impl, 13);
        this.f28037g = new U(languagePackDB_Impl, 14);
        this.f28038h = new U(languagePackDB_Impl, 15);
        this.f28039i = new U(languagePackDB_Impl, 16);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object countByPackId(long j, Continuation continuation) {
        A a2 = A.a(1, "SELECT COUNT(*) FROM ug_language_resource_ref WHERE language_pack_id = ?");
        return androidx.room.g.d(this.f28032a, false, AbstractC1141j.d(a2, 1, j), new e(this, a2, 8), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object countBySoftwareId(long j, Continuation continuation) {
        A a2 = A.a(1, "SELECT COUNT(*) FROM ug_language_resource_ref WHERE language_software_id = ?");
        return androidx.room.g.d(this.f28032a, false, AbstractC1141j.d(a2, 1, j), new e(this, a2, 12), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object delete(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f28032a, new c(this, (w9.a) obj, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object deleteAll(Continuation continuation) {
        return androidx.room.g.c(this.f28032a, new L1.a(this, 5), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object deleteById(long j, Continuation continuation) {
        return androidx.room.g.c(this.f28032a, new d(this, j, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object deleteByPackId(long j, Continuation continuation) {
        return androidx.room.g.c(this.f28032a, new d(this, j, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object deleteByPackIdAndSoftwareId(long j, long j2, Continuation continuation) {
        return androidx.room.g.c(this.f28032a, new B(this, j, j2, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object deleteBySoftwareId(long j, Continuation continuation) {
        return androidx.room.g.c(this.f28032a, new d(this, j, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao, com.ugreen.db.room.base.b
    public final Object exists(Object obj, Continuation continuation) {
        return a.a(this, (w9.a) obj, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object getAll(Continuation continuation) {
        A a2 = A.a(0, "SELECT * FROM ug_language_resource_ref ORDER BY create_time DESC");
        return androidx.room.g.d(this.f28032a, false, new CancellationSignal(), new e(this, a2, 4), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final InterfaceC2082i getAllFlow() {
        e eVar = new e(this, A.a(0, "SELECT * FROM ug_language_resource_ref ORDER BY create_time DESC"), 5);
        return androidx.room.g.a(this.f28032a, false, new String[]{"ug_language_resource_ref"}, eVar);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object getById(long j, Continuation continuation) {
        A a2 = A.a(1, "SELECT * FROM ug_language_resource_ref WHERE id = ?");
        return androidx.room.g.d(this.f28032a, false, AbstractC1141j.d(a2, 1, j), new e(this, a2, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object getByPackId(long j, Continuation continuation) {
        A a2 = A.a(1, "SELECT * FROM ug_language_resource_ref WHERE language_pack_id = ? ORDER BY create_time DESC");
        return androidx.room.g.d(this.f28032a, false, AbstractC1141j.d(a2, 1, j), new e(this, a2, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object getByPackIdAndSoftwareId(long j, long j2, Continuation continuation) {
        A a2 = A.a(2, "SELECT * FROM ug_language_resource_ref WHERE language_pack_id = ? AND language_software_id = ?");
        a2.L(1, j);
        return androidx.room.g.d(this.f28032a, false, AbstractC1141j.d(a2, 2, j2), new e(this, a2, 3), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object getBySoftwareId(long j, Continuation continuation) {
        A a2 = A.a(1, "SELECT * FROM ug_language_resource_ref WHERE language_software_id = ? ORDER BY create_time DESC");
        return androidx.room.g.d(this.f28032a, false, AbstractC1141j.d(a2, 1, j), new e(this, a2, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object getDownloadingTotalSizeByPackId(long j, Continuation continuation) {
        A a2 = A.a(1, "\n        SELECT COALESCE(SUM(s.downloaded_size), 0) FROM ug_language_software s\n        INNER JOIN ug_language_resource_ref r ON s.id = r.language_software_id\n        WHERE r.language_pack_id = ?\n    ");
        return androidx.room.g.d(this.f28032a, false, AbstractC1141j.d(a2, 1, j), new e(this, a2, 10), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao, com.ugreen.db.room.base.b
    public final Object getItemId(w9.a aVar, Continuation continuation) {
        Long l3 = new Long(aVar.f38204a);
        if (l3.longValue() > 0) {
            return l3;
        }
        return null;
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object getResourceTotalSizeByPackId(long j, Continuation continuation) {
        A a2 = A.a(1, "\n        SELECT COALESCE(SUM(s.resource_size), 0) FROM ug_language_software s\n        INNER JOIN ug_language_resource_ref r ON s.id = r.language_software_id\n        WHERE r.language_pack_id = ?\n    ");
        return androidx.room.g.d(this.f28032a, false, AbstractC1141j.d(a2, 1, j), new e(this, a2, 11), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object getSoftwareByPackId(long j, Continuation continuation) {
        A a2 = A.a(1, "\n        SELECT s.* FROM ug_language_software s\n        INNER JOIN ug_language_resource_ref r ON s.id = r.language_software_id\n        WHERE r.language_pack_id = ?\n        ORDER BY s.create_time DESC\n    ");
        return androidx.room.g.d(this.f28032a, false, AbstractC1141j.d(a2, 1, j), new e(this, a2, 6), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final InterfaceC2082i getSoftwareByPackIdFlow(long j) {
        A a2 = A.a(1, "\n        SELECT s.* FROM ug_language_software s\n        INNER JOIN ug_language_resource_ref r ON s.id = r.language_software_id\n        WHERE r.language_pack_id = ?\n        ORDER BY s.create_time DESC\n    ");
        a2.L(1, j);
        e eVar = new e(this, a2, 7);
        return androidx.room.g.a(this.f28032a, false, new String[]{"ug_language_software", "ug_language_resource_ref"}, eVar);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object getTotalDownloadedSizeByPackId(long j, Continuation continuation) {
        A a2 = A.a(1, "\n        SELECT COALESCE(SUM(s.downloaded_size), 0) FROM ug_language_software s\n        INNER JOIN ug_language_resource_ref r ON s.id = r.language_software_id\n        WHERE r.language_pack_id = ?\n    ");
        return androidx.room.g.d(this.f28032a, false, AbstractC1141j.d(a2, 1, j), new e(this, a2, 9), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao, com.ugreen.db.room.base.b
    public final Object insert(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f28032a, new c(this, (w9.a) obj, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object insertAndReturn(w9.a aVar, Continuation continuation) {
        return androidx.room.g.h(this.f28032a, new b(this, aVar, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object insertOrUpdate(Object obj, Continuation continuation) {
        return androidx.room.g.h(this.f28032a, new b(this, (w9.a) obj, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao, com.ugreen.db.room.base.b
    public final Object update(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f28032a, new c(this, (w9.a) obj, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object exists(w9.a aVar, Continuation continuation) {
        return a.a(this, aVar, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao
    public final Object insert(List list, Continuation continuation) {
        return androidx.room.g.c(this.f28032a, new Z5.r(20, this, list), continuation);
    }
}
