package com.ugreen.db.room.base.dao.datamanager;

import android.database.Cursor;
import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.model.datamanager.SummaryDetailEntity;
import java.io.IOException;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class N implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.room.A f27868b;
    public final /* synthetic */ O c;

    public /* synthetic */ N(O o3, androidx.room.A a2, int i3) {
        this.f27867a = i3;
        this.c = o3;
        this.f27868b = a2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Callable
    public final Object call() throws IOException {
        switch (this.f27867a) {
            case 0:
                DataManagerDB_Impl dataManagerDB_Impl = this.c.f27869a;
                androidx.room.A a2 = this.f27868b;
                Cursor cursorO = p000a.b.O(dataManagerDB_Impl, a2, false);
                try {
                    return cursorO.moveToFirst() ? Integer.valueOf(cursorO.getInt(0)) : 0;
                } finally {
                    cursorO.close();
                    a2.c();
                }
            case 1:
                DataManagerDB_Impl dataManagerDB_Impl2 = this.c.f27869a;
                androidx.room.A a10 = this.f27868b;
                Cursor cursorO2 = p000a.b.O(dataManagerDB_Impl2, a10, false);
                try {
                    int iL = p000a.a.L(cursorO2, "id");
                    int iL2 = p000a.a.L(cursorO2, com.quick.qt.analytics.pro.j.f24301Q);
                    int iL3 = p000a.a.L(cursorO2, "transcription_id");
                    int iL4 = p000a.a.L(cursorO2, "summary_template_id");
                    int iL5 = p000a.a.L(cursorO2, "target_language");
                    int iL6 = p000a.a.L(cursorO2, "ai_type");
                    int iL7 = p000a.a.L(cursorO2, "task_id");
                    int iL8 = p000a.a.L(cursorO2, "summary");
                    int iL9 = p000a.a.L(cursorO2, "title");
                    int iL10 = p000a.a.L(cursorO2, "status");
                    int iL11 = p000a.a.L(cursorO2, "create_time");
                    int iL12 = p000a.a.L(cursorO2, "update_time");
                    Object summaryDetailEntity = null;
                    if (cursorO2.moveToFirst()) {
                        summaryDetailEntity = new SummaryDetailEntity(cursorO2.getLong(iL), cursorO2.getString(iL2), cursorO2.getLong(iL3), cursorO2.getString(iL4), cursorO2.getString(iL5), cursorO2.getInt(iL6), cursorO2.getString(iL7), cursorO2.isNull(iL8) ? null : cursorO2.getString(iL8), cursorO2.isNull(iL9) ? null : cursorO2.getString(iL9), cursorO2.getInt(iL10), cursorO2.getLong(iL11), cursorO2.getLong(iL12));
                    }
                    return summaryDetailEntity;
                } finally {
                    cursorO2.close();
                    a10.c();
                }
            case 2:
                DataManagerDB_Impl dataManagerDB_Impl3 = this.c.f27869a;
                androidx.room.A a11 = this.f27868b;
                Cursor cursorO3 = p000a.b.O(dataManagerDB_Impl3, a11, false);
                try {
                    int iL13 = p000a.a.L(cursorO3, "id");
                    int iL14 = p000a.a.L(cursorO3, com.quick.qt.analytics.pro.j.f24301Q);
                    int iL15 = p000a.a.L(cursorO3, "transcription_id");
                    int iL16 = p000a.a.L(cursorO3, "summary_template_id");
                    int iL17 = p000a.a.L(cursorO3, "target_language");
                    int iL18 = p000a.a.L(cursorO3, "ai_type");
                    int iL19 = p000a.a.L(cursorO3, "task_id");
                    int iL20 = p000a.a.L(cursorO3, "summary");
                    int iL21 = p000a.a.L(cursorO3, "title");
                    int iL22 = p000a.a.L(cursorO3, "status");
                    int iL23 = p000a.a.L(cursorO3, "create_time");
                    int iL24 = p000a.a.L(cursorO3, "update_time");
                    Object summaryDetailEntity2 = null;
                    if (cursorO3.moveToFirst()) {
                        summaryDetailEntity2 = new SummaryDetailEntity(cursorO3.getLong(iL13), cursorO3.getString(iL14), cursorO3.getLong(iL15), cursorO3.getString(iL16), cursorO3.getString(iL17), cursorO3.getInt(iL18), cursorO3.getString(iL19), cursorO3.isNull(iL20) ? null : cursorO3.getString(iL20), cursorO3.isNull(iL21) ? null : cursorO3.getString(iL21), cursorO3.getInt(iL22), cursorO3.getLong(iL23), cursorO3.getLong(iL24));
                    }
                    return summaryDetailEntity2;
                } finally {
                    cursorO3.close();
                    a11.c();
                }
            case 3:
                DataManagerDB_Impl dataManagerDB_Impl4 = this.c.f27869a;
                androidx.room.A a12 = this.f27868b;
                Cursor cursorO4 = p000a.b.O(dataManagerDB_Impl4, a12, false);
                try {
                    int iL25 = p000a.a.L(cursorO4, "id");
                    int iL26 = p000a.a.L(cursorO4, com.quick.qt.analytics.pro.j.f24301Q);
                    int iL27 = p000a.a.L(cursorO4, "transcription_id");
                    int iL28 = p000a.a.L(cursorO4, "summary_template_id");
                    int iL29 = p000a.a.L(cursorO4, "target_language");
                    int iL30 = p000a.a.L(cursorO4, "ai_type");
                    int iL31 = p000a.a.L(cursorO4, "task_id");
                    int iL32 = p000a.a.L(cursorO4, "summary");
                    int iL33 = p000a.a.L(cursorO4, "title");
                    int iL34 = p000a.a.L(cursorO4, "status");
                    int iL35 = p000a.a.L(cursorO4, "create_time");
                    int iL36 = p000a.a.L(cursorO4, "update_time");
                    Object summaryDetailEntity3 = null;
                    if (cursorO4.moveToFirst()) {
                        summaryDetailEntity3 = new SummaryDetailEntity(cursorO4.getLong(iL25), cursorO4.getString(iL26), cursorO4.getLong(iL27), cursorO4.getString(iL28), cursorO4.getString(iL29), cursorO4.getInt(iL30), cursorO4.getString(iL31), cursorO4.isNull(iL32) ? null : cursorO4.getString(iL32), cursorO4.isNull(iL33) ? null : cursorO4.getString(iL33), cursorO4.getInt(iL34), cursorO4.getLong(iL35), cursorO4.getLong(iL36));
                    }
                    return summaryDetailEntity3;
                } finally {
                    cursorO4.close();
                    a12.c();
                }
            case 4:
                DataManagerDB_Impl dataManagerDB_Impl5 = this.c.f27869a;
                androidx.room.A a13 = this.f27868b;
                Cursor cursorO5 = p000a.b.O(dataManagerDB_Impl5, a13, false);
                try {
                    int iL37 = p000a.a.L(cursorO5, "id");
                    int iL38 = p000a.a.L(cursorO5, com.quick.qt.analytics.pro.j.f24301Q);
                    int iL39 = p000a.a.L(cursorO5, "transcription_id");
                    int iL40 = p000a.a.L(cursorO5, "summary_template_id");
                    int iL41 = p000a.a.L(cursorO5, "target_language");
                    int iL42 = p000a.a.L(cursorO5, "ai_type");
                    int iL43 = p000a.a.L(cursorO5, "task_id");
                    int iL44 = p000a.a.L(cursorO5, "summary");
                    int iL45 = p000a.a.L(cursorO5, "title");
                    int iL46 = p000a.a.L(cursorO5, "status");
                    int iL47 = p000a.a.L(cursorO5, "create_time");
                    int iL48 = p000a.a.L(cursorO5, "update_time");
                    Object summaryDetailEntity4 = null;
                    if (cursorO5.moveToFirst()) {
                        summaryDetailEntity4 = new SummaryDetailEntity(cursorO5.getLong(iL37), cursorO5.getString(iL38), cursorO5.getLong(iL39), cursorO5.getString(iL40), cursorO5.getString(iL41), cursorO5.getInt(iL42), cursorO5.getString(iL43), cursorO5.isNull(iL44) ? null : cursorO5.getString(iL44), cursorO5.isNull(iL45) ? null : cursorO5.getString(iL45), cursorO5.getInt(iL46), cursorO5.getLong(iL47), cursorO5.getLong(iL48));
                    }
                    return summaryDetailEntity4;
                } finally {
                    cursorO5.close();
                    a13.c();
                }
            case 5:
                DataManagerDB_Impl dataManagerDB_Impl6 = this.c.f27869a;
                androidx.room.A a14 = this.f27868b;
                Cursor cursorO6 = p000a.b.O(dataManagerDB_Impl6, a14, false);
                try {
                    int iL49 = p000a.a.L(cursorO6, "id");
                    int iL50 = p000a.a.L(cursorO6, com.quick.qt.analytics.pro.j.f24301Q);
                    int iL51 = p000a.a.L(cursorO6, "transcription_id");
                    int iL52 = p000a.a.L(cursorO6, "summary_template_id");
                    int iL53 = p000a.a.L(cursorO6, "target_language");
                    int iL54 = p000a.a.L(cursorO6, "ai_type");
                    int iL55 = p000a.a.L(cursorO6, "task_id");
                    int iL56 = p000a.a.L(cursorO6, "summary");
                    int iL57 = p000a.a.L(cursorO6, "title");
                    int iL58 = p000a.a.L(cursorO6, "status");
                    int iL59 = p000a.a.L(cursorO6, "create_time");
                    int iL60 = p000a.a.L(cursorO6, "update_time");
                    Object summaryDetailEntity5 = null;
                    if (cursorO6.moveToFirst()) {
                        summaryDetailEntity5 = new SummaryDetailEntity(cursorO6.getLong(iL49), cursorO6.getString(iL50), cursorO6.getLong(iL51), cursorO6.getString(iL52), cursorO6.getString(iL53), cursorO6.getInt(iL54), cursorO6.getString(iL55), cursorO6.isNull(iL56) ? null : cursorO6.getString(iL56), cursorO6.isNull(iL57) ? null : cursorO6.getString(iL57), cursorO6.getInt(iL58), cursorO6.getLong(iL59), cursorO6.getLong(iL60));
                    }
                    return summaryDetailEntity5;
                } finally {
                    cursorO6.close();
                    a14.c();
                }
            default:
                DataManagerDB_Impl dataManagerDB_Impl7 = this.c.f27869a;
                androidx.room.A a15 = this.f27868b;
                Cursor cursorO7 = p000a.b.O(dataManagerDB_Impl7, a15, false);
                try {
                    int iL61 = p000a.a.L(cursorO7, "id");
                    int iL62 = p000a.a.L(cursorO7, com.quick.qt.analytics.pro.j.f24301Q);
                    int iL63 = p000a.a.L(cursorO7, "transcription_id");
                    int iL64 = p000a.a.L(cursorO7, "summary_template_id");
                    int iL65 = p000a.a.L(cursorO7, "target_language");
                    int iL66 = p000a.a.L(cursorO7, "ai_type");
                    int iL67 = p000a.a.L(cursorO7, "task_id");
                    int iL68 = p000a.a.L(cursorO7, "summary");
                    int iL69 = p000a.a.L(cursorO7, "title");
                    int iL70 = p000a.a.L(cursorO7, "status");
                    int iL71 = p000a.a.L(cursorO7, "create_time");
                    int iL72 = p000a.a.L(cursorO7, "update_time");
                    Object summaryDetailEntity6 = null;
                    if (cursorO7.moveToFirst()) {
                        summaryDetailEntity6 = new SummaryDetailEntity(cursorO7.getLong(iL61), cursorO7.getString(iL62), cursorO7.getLong(iL63), cursorO7.getString(iL64), cursorO7.getString(iL65), cursorO7.getInt(iL66), cursorO7.getString(iL67), cursorO7.isNull(iL68) ? null : cursorO7.getString(iL68), cursorO7.isNull(iL69) ? null : cursorO7.getString(iL69), cursorO7.getInt(iL70), cursorO7.getLong(iL71), cursorO7.getLong(iL72));
                    }
                    return summaryDetailEntity6;
                } finally {
                    cursorO7.close();
                    a15.c();
                }
        }
    }
}
