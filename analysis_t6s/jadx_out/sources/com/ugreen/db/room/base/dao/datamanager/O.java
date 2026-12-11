package com.ugreen.db.room.base.dao.datamanager;

import android.os.CancellationSignal;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.model.datamanager.SummaryDetailEntity;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class O implements SummaryDetailDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataManagerDB_Impl f27869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1510h f27870b;
    public final C1511i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1511i f27871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1513k f27872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1513k f27873f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1513k f27874g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1513k f27875h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C1513k f27876i;
    public final C1513k j;
    public final C1513k k;

    public O(DataManagerDB_Impl dataManagerDB_Impl) {
        this.f27869a = dataManagerDB_Impl;
        this.f27870b = new C1510h(dataManagerDB_Impl, 3);
        this.c = new C1511i(dataManagerDB_Impl, 7);
        this.f27871d = new C1511i(dataManagerDB_Impl, 8);
        this.f27872e = new C1513k(dataManagerDB_Impl, 19);
        this.f27873f = new C1513k(dataManagerDB_Impl, 20);
        this.f27874g = new C1513k(dataManagerDB_Impl, 21);
        this.f27875h = new C1513k(dataManagerDB_Impl, 22);
        this.f27876i = new C1513k(dataManagerDB_Impl, 23);
        this.j = new C1513k(dataManagerDB_Impl, 24);
        this.k = new C1513k(dataManagerDB_Impl, 18);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao
    public final Object countByTranscriptionId(long j, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT COUNT(*) FROM summary_detail WHERE transcription_id = ?");
        return androidx.room.g.d(this.f27869a, false, AbstractC1141j.d(a2, 1, j), new N(this, a2, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao
    public final Object delete(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f27869a, new G(this, (SummaryDetailEntity) obj, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao
    public final Object deleteByTranscriptionId(long j, Continuation continuation) {
        return androidx.room.g.c(this.f27869a, new CallableC1508f(j, 1, this), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao, com.ugreen.db.room.base.b
    public final Object exists(Object obj, Continuation continuation) {
        return AbstractC1503a.d(this, (SummaryDetailEntity) obj, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao
    public final Object getById(long j, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM summary_detail WHERE id = ?");
        return androidx.room.g.d(this.f27869a, false, AbstractC1141j.d(a2, 1, j), new N(this, a2, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao
    public final Object getBySummaryKey(long j, String str, String str2, int i3, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(4, "SELECT * FROM summary_detail WHERE transcription_id = ? AND summary_template_id = ? AND target_language = ? AND ai_type = ? LIMIT 1");
        a2.L(1, j);
        a2.H(2, str);
        a2.H(3, str2);
        return androidx.room.g.d(this.f27869a, false, AbstractC1141j.d(a2, 4, i3), new N(this, a2, 5), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao
    public final Object getByTaskId(String str, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "SELECT * FROM summary_detail WHERE task_id = ?");
        return androidx.room.g.d(this.f27869a, false, AbstractC1141j.e(a2, 1, str), new N(this, a2, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao
    public final Object getByTranscriptionIdAndTemplateId(long j, String str, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(2, "SELECT * FROM summary_detail WHERE transcription_id = ? AND summary_template_id = ? ORDER BY update_time DESC, id DESC LIMIT 1");
        a2.L(1, j);
        return androidx.room.g.d(this.f27869a, false, AbstractC1141j.e(a2, 2, str), new N(this, a2, 3), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao
    public final Object getByTranscriptionIdTemplateAndTargetLanguage(long j, String str, String str2, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(3, "SELECT * FROM summary_detail WHERE transcription_id = ? AND summary_template_id = ? AND target_language = ? ORDER BY update_time DESC, id DESC LIMIT 1");
        a2.L(1, j);
        a2.H(2, str);
        a2.H(3, str2);
        return androidx.room.g.d(this.f27869a, false, new CancellationSignal(), new N(this, a2, 4), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao
    public final Object getLatestByTranscriptionId(long j, Continuation continuation) {
        androidx.room.A a2 = androidx.room.A.a(1, "\n        SELECT * FROM summary_detail\n        WHERE transcription_id = ?\n        AND summary IS NOT NULL\n        AND TRIM(summary) != ''\n        ORDER BY update_time DESC, id DESC\n        LIMIT 1\n        ");
        return androidx.room.g.d(this.f27869a, false, AbstractC1141j.d(a2, 1, j), new N(this, a2, 6), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao, com.ugreen.db.room.base.b
    public final Object insert(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f27869a, new G(this, (SummaryDetailEntity) obj, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao
    public final Object insertOrUpdate(Object obj, Continuation continuation) {
        return androidx.room.g.h(this.f27869a, new F(this, (SummaryDetailEntity) obj, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao, com.ugreen.db.room.base.b
    public final Object update(Object obj, Continuation continuation) {
        return androidx.room.g.c(this.f27869a, new G(this, (SummaryDetailEntity) obj, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao
    public final Object updateStatusBySummaryKey(long j, String str, String str2, int i3, int i10, long j2, Continuation continuation) {
        return androidx.room.g.c(this.f27869a, new M(this, i10, j2, j, str, str2, i3), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao
    public final Object updateStatusByTranscriptionIdAndTemplateId(long j, String str, int i3, long j2, Continuation continuation) {
        return androidx.room.g.c(this.f27869a, new L(this, i3, j2, j, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao
    public final Object updateSummaryResult(String str, String str2, int i3, long j, Continuation continuation) {
        return androidx.room.g.c(this.f27869a, new H(this, str2, i3, j, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao
    public final Object updateSummaryResultAndTitleBySummaryKey(long j, String str, String str2, int i3, String str3, String str4, int i10, long j2, Continuation continuation) {
        return androidx.room.g.c(this.f27869a, new K(this, str3, str4, i10, j2, j, str, str2, i3), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao
    public final Object updateSummaryResultBySummaryKey(long j, String str, String str2, int i3, String str3, int i10, long j2, Continuation continuation) {
        return androidx.room.g.c(this.f27869a, new J(this, str3, i10, j2, j, str, str2, i3), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao
    public final Object updateSummaryResultByTranscriptionIdAndTemplateId(long j, String str, String str2, int i3, long j2, Continuation continuation) {
        return androidx.room.g.c(this.f27869a, new I(this, str2, i3, j2, j, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao
    public final Object upsertByTranscriptionIdAndTemplateId(SummaryDetailEntity summaryDetailEntity, Continuation continuation) {
        return androidx.room.g.h(this.f27869a, new F(this, summaryDetailEntity, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao, com.ugreen.db.room.base.b
    public final Object getItemId(SummaryDetailEntity summaryDetailEntity, Continuation continuation) {
        Long l3 = new Long(summaryDetailEntity.getId());
        if (l3.longValue() > 0) {
            return l3;
        }
        return null;
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao
    public final Object exists(SummaryDetailEntity summaryDetailEntity, Continuation continuation) {
        return AbstractC1503a.d(this, summaryDetailEntity, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao
    public final Object insert(List list, Continuation continuation) {
        return androidx.room.g.c(this.f27869a, new Z5.r(11, this, list), continuation);
    }
}
