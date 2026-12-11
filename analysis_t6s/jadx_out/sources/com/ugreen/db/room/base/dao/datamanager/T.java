package com.ugreen.db.room.base.dao.datamanager;

import android.database.Cursor;
import com.ugreen.db.room.base.model.datamanager.TranscriptionEntity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import p281x9.C2185a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class T implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.room.A f27885b;
    public final /* synthetic */ V c;

    public /* synthetic */ T(V v3, androidx.room.A a2, int i3) {
        this.f27884a = i3;
        this.c = v3;
        this.f27885b = a2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r38v1, types: [x9.b] */
    private final Object a() throws IOException {
        int i3;
        Cursor cursorO = p000a.b.O(this.c.f27887a, this.f27885b, false);
        try {
            int iL = p000a.a.L(cursorO, "id");
            int iL2 = p000a.a.L(cursorO, "file_id");
            int iL3 = p000a.a.L(cursorO, "recording_id");
            int iL4 = p000a.a.L(cursorO, com.quick.qt.analytics.pro.j.f24301Q);
            int iL5 = p000a.a.L(cursorO, "text");
            int iL6 = p000a.a.L(cursorO, "text_list");
            int iL7 = p000a.a.L(cursorO, "summary");
            int iL8 = p000a.a.L(cursorO, "mind_map");
            int iL9 = p000a.a.L(cursorO, "model_code");
            int iL10 = p000a.a.L(cursorO, "model_name");
            int iL11 = p000a.a.L(cursorO, "use_key_point_content_summary");
            int iL12 = p000a.a.L(cursorO, "input_language");
            int iL13 = p000a.a.L(cursorO, "output_language");
            int iL14 = p000a.a.L(cursorO, "extra");
            int iL15 = p000a.a.L(cursorO, "updateTime");
            int iL16 = p000a.a.L(cursorO, "summary_updateTime");
            int iL17 = p000a.a.L(cursorO, "cur_is_show_spk");
            int iL18 = p000a.a.L(cursorO, "create_time");
            int i10 = iL14;
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                long j = cursorO.getLong(iL);
                String string = cursorO.getString(iL2);
                long j2 = cursorO.getLong(iL3);
                String string2 = cursorO.getString(iL4);
                Object obj = null;
                String string3 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                String string4 = cursorO.isNull(iL6) ? null : cursorO.getString(iL6);
                String string5 = cursorO.isNull(iL7) ? null : cursorO.getString(iL7);
                String string6 = cursorO.isNull(iL8) ? null : cursorO.getString(iL8);
                String string7 = cursorO.isNull(iL9) ? null : cursorO.getString(iL9);
                String string8 = cursorO.isNull(iL10) ? null : cursorO.getString(iL10);
                int i11 = cursorO.getInt(iL11);
                String string9 = cursorO.isNull(iL12) ? null : cursorO.getString(iL12);
                String string10 = cursorO.isNull(iL13) ? null : cursorO.getString(iL13);
                int i12 = i10;
                String string11 = cursorO.isNull(i12) ? null : cursorO.getString(i12);
                if (string11 == null) {
                    i3 = i12;
                } else {
                    C2185a c2185a = C2185a.c;
                    i3 = i12;
                    Iterator it = kotlin.collections.t.b0(c2185a, C2185a.f38431b).iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Iterator it2 = it;
                        if (((p281x9.b) next).f38432a.equals(string11)) {
                            obj = next;
                            break;
                        }
                        it = it2;
                    }
                    obj = (p281x9.b) obj;
                    if (obj == null) {
                        obj = c2185a;
                    }
                }
                int i13 = iL15;
                ?? r38 = obj;
                long j3 = cursorO.getLong(i13);
                int i14 = iL16;
                long j9 = cursorO.getLong(i14);
                iL15 = i13;
                int i15 = iL17;
                boolean z10 = cursorO.getInt(i15) != 0;
                iL17 = i15;
                int i16 = iL18;
                iL18 = i16;
                arrayList.add(new TranscriptionEntity(j, string, j2, string2, string3, string4, string5, string6, string7, string8, i11, string9, string10, r38, j3, j9, z10, cursorO.getLong(i16)));
                iL16 = i14;
                iL = iL;
                i10 = i3;
            }
            return arrayList;
        } finally {
            cursorO.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x032b  */
    /* JADX WARN: Code duplicated, block: B:197:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:264:0x0621  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r40v0, types: [x9.b] */
    /* JADX WARN: Type inference failed for: r40v1, types: [x9.b] */
    /* JADX WARN: Type inference failed for: r40v2, types: [x9.b] */
    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        androidx.room.A a2;
        boolean z10;
        androidx.room.A a10;
        androidx.room.A a11;
        androidx.room.A a12;
        Object next;
        p281x9.b bVar;
        int i3 = this.f27884a;
        Object transcriptionEntity = null;
        androidx.room.A a13 = this.f27885b;
        V v3 = this.c;
        switch (i3) {
            case 0:
                Cursor cursorO = p000a.b.O(v3.f27887a, a13, false);
                try {
                    int iL = p000a.a.L(cursorO, "id");
                    int iL2 = p000a.a.L(cursorO, "file_id");
                    int iL3 = p000a.a.L(cursorO, "recording_id");
                    int iL4 = p000a.a.L(cursorO, com.quick.qt.analytics.pro.j.f24301Q);
                    int iL5 = p000a.a.L(cursorO, "text");
                    int iL6 = p000a.a.L(cursorO, "text_list");
                    int iL7 = p000a.a.L(cursorO, "summary");
                    int iL8 = p000a.a.L(cursorO, "mind_map");
                    int iL9 = p000a.a.L(cursorO, "model_code");
                    int iL10 = p000a.a.L(cursorO, "model_name");
                    int iL11 = p000a.a.L(cursorO, "use_key_point_content_summary");
                    int iL12 = p000a.a.L(cursorO, "input_language");
                    int iL13 = p000a.a.L(cursorO, "output_language");
                    int iL14 = p000a.a.L(cursorO, "extra");
                    a2 = a13;
                    try {
                        int iL15 = p000a.a.L(cursorO, "updateTime");
                        int iL16 = p000a.a.L(cursorO, "summary_updateTime");
                        int iL17 = p000a.a.L(cursorO, "cur_is_show_spk");
                        int iL18 = p000a.a.L(cursorO, "create_time");
                        if (cursorO.moveToFirst()) {
                            long j = cursorO.getLong(iL);
                            String string = cursorO.getString(iL2);
                            long j2 = cursorO.getLong(iL3);
                            String string2 = cursorO.getString(iL4);
                            String string3 = cursorO.isNull(iL5) ? null : cursorO.getString(iL5);
                            String string4 = cursorO.isNull(iL6) ? null : cursorO.getString(iL6);
                            String string5 = cursorO.isNull(iL7) ? null : cursorO.getString(iL7);
                            String string6 = cursorO.isNull(iL8) ? null : cursorO.getString(iL8);
                            String string7 = cursorO.isNull(iL9) ? null : cursorO.getString(iL9);
                            String string8 = cursorO.isNull(iL10) ? null : cursorO.getString(iL10);
                            int i10 = cursorO.getInt(iL11);
                            String string9 = cursorO.isNull(iL12) ? null : cursorO.getString(iL12);
                            String string10 = cursorO.isNull(iL13) ? null : cursorO.getString(iL13);
                            String string11 = cursorO.isNull(iL14) ? null : cursorO.getString(iL14);
                            if (string11 == null) {
                                z10 = false;
                            } else {
                                C2185a c2185a = C2185a.c;
                                z10 = false;
                                for (Object obj : kotlin.collections.t.b0(c2185a, C2185a.f38431b)) {
                                    if (((p281x9.b) obj).f38432a.equals(string11)) {
                                        transcriptionEntity = obj;
                                        transcriptionEntity = (p281x9.b) transcriptionEntity;
                                        if (transcriptionEntity == null) {
                                            transcriptionEntity = c2185a;
                                        }
                                    }
                                }
                                transcriptionEntity = (p281x9.b) transcriptionEntity;
                                if (transcriptionEntity == null) {
                                    transcriptionEntity = c2185a;
                                }
                            }
                            transcriptionEntity = new TranscriptionEntity(j, string, j2, string2, string3, string4, string5, string6, string7, string8, i10, string9, string10, transcriptionEntity, cursorO.getLong(iL15), cursorO.getLong(iL16), cursorO.getInt(iL17) != 0 ? true : z10, cursorO.getLong(iL18));
                        }
                        cursorO.close();
                        a2.c();
                        return transcriptionEntity;
                    } catch (Throwable th) {
                        th = th;
                        cursorO.close();
                        a2.c();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    a2 = a13;
                }
                break;
            case 1:
                Cursor cursorO2 = p000a.b.O(v3.f27887a, a13, false);
                try {
                    int iL19 = p000a.a.L(cursorO2, "id");
                    int iL20 = p000a.a.L(cursorO2, "file_id");
                    int iL21 = p000a.a.L(cursorO2, "recording_id");
                    int iL22 = p000a.a.L(cursorO2, com.quick.qt.analytics.pro.j.f24301Q);
                    int iL23 = p000a.a.L(cursorO2, "text");
                    int iL24 = p000a.a.L(cursorO2, "text_list");
                    int iL25 = p000a.a.L(cursorO2, "summary");
                    int iL26 = p000a.a.L(cursorO2, "mind_map");
                    int iL27 = p000a.a.L(cursorO2, "model_code");
                    int iL28 = p000a.a.L(cursorO2, "model_name");
                    int iL29 = p000a.a.L(cursorO2, "use_key_point_content_summary");
                    int iL30 = p000a.a.L(cursorO2, "input_language");
                    int iL31 = p000a.a.L(cursorO2, "output_language");
                    int iL32 = p000a.a.L(cursorO2, "extra");
                    a10 = a13;
                    try {
                        int iL33 = p000a.a.L(cursorO2, "updateTime");
                        int iL34 = p000a.a.L(cursorO2, "summary_updateTime");
                        int iL35 = p000a.a.L(cursorO2, "cur_is_show_spk");
                        int iL36 = p000a.a.L(cursorO2, "create_time");
                        if (cursorO2.moveToFirst()) {
                            long j3 = cursorO2.getLong(iL19);
                            String string12 = cursorO2.getString(iL20);
                            long j9 = cursorO2.getLong(iL21);
                            String string13 = cursorO2.getString(iL22);
                            String string14 = cursorO2.isNull(iL23) ? null : cursorO2.getString(iL23);
                            String string15 = cursorO2.isNull(iL24) ? null : cursorO2.getString(iL24);
                            String string16 = cursorO2.isNull(iL25) ? null : cursorO2.getString(iL25);
                            String string17 = cursorO2.isNull(iL26) ? null : cursorO2.getString(iL26);
                            String string18 = cursorO2.isNull(iL27) ? null : cursorO2.getString(iL27);
                            String string19 = cursorO2.isNull(iL28) ? null : cursorO2.getString(iL28);
                            int i11 = cursorO2.getInt(iL29);
                            String string20 = cursorO2.isNull(iL30) ? null : cursorO2.getString(iL30);
                            String string21 = cursorO2.isNull(iL31) ? null : cursorO2.getString(iL31);
                            String string22 = cursorO2.isNull(iL32) ? null : cursorO2.getString(iL32);
                            if (string22 != null) {
                                C2185a c2185a2 = C2185a.c;
                                for (Object obj2 : kotlin.collections.t.b0(c2185a2, C2185a.f38431b)) {
                                    if (((p281x9.b) obj2).f38432a.equals(string22)) {
                                        transcriptionEntity = obj2;
                                        transcriptionEntity = (p281x9.b) transcriptionEntity;
                                        if (transcriptionEntity == null) {
                                            transcriptionEntity = c2185a2;
                                        }
                                    }
                                }
                                transcriptionEntity = (p281x9.b) transcriptionEntity;
                                if (transcriptionEntity == null) {
                                    transcriptionEntity = c2185a2;
                                }
                            }
                            transcriptionEntity = new TranscriptionEntity(j3, string12, j9, string13, string14, string15, string16, string17, string18, string19, i11, string20, string21, transcriptionEntity, cursorO2.getLong(iL33), cursorO2.getLong(iL34), cursorO2.getInt(iL35) != 0, cursorO2.getLong(iL36));
                        }
                        cursorO2.close();
                        a10.c();
                        return transcriptionEntity;
                    } catch (Throwable th3) {
                        th = th3;
                        cursorO2.close();
                        a10.c();
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    a10 = a13;
                }
                break;
            case 2:
                Cursor cursorO3 = p000a.b.O(v3.f27887a, a13, false);
                try {
                    int iL37 = p000a.a.L(cursorO3, "id");
                    int iL38 = p000a.a.L(cursorO3, "file_id");
                    int iL39 = p000a.a.L(cursorO3, "recording_id");
                    int iL40 = p000a.a.L(cursorO3, com.quick.qt.analytics.pro.j.f24301Q);
                    int iL41 = p000a.a.L(cursorO3, "text");
                    int iL42 = p000a.a.L(cursorO3, "text_list");
                    int iL43 = p000a.a.L(cursorO3, "summary");
                    int iL44 = p000a.a.L(cursorO3, "mind_map");
                    int iL45 = p000a.a.L(cursorO3, "model_code");
                    int iL46 = p000a.a.L(cursorO3, "model_name");
                    int iL47 = p000a.a.L(cursorO3, "use_key_point_content_summary");
                    int iL48 = p000a.a.L(cursorO3, "input_language");
                    int iL49 = p000a.a.L(cursorO3, "output_language");
                    int iL50 = p000a.a.L(cursorO3, "extra");
                    a11 = a13;
                    try {
                        int iL51 = p000a.a.L(cursorO3, "updateTime");
                        int iL52 = p000a.a.L(cursorO3, "summary_updateTime");
                        int iL53 = p000a.a.L(cursorO3, "cur_is_show_spk");
                        int iL54 = p000a.a.L(cursorO3, "create_time");
                        if (cursorO3.moveToFirst()) {
                            long j10 = cursorO3.getLong(iL37);
                            String string23 = cursorO3.getString(iL38);
                            long j11 = cursorO3.getLong(iL39);
                            String string24 = cursorO3.getString(iL40);
                            String string25 = cursorO3.isNull(iL41) ? null : cursorO3.getString(iL41);
                            String string26 = cursorO3.isNull(iL42) ? null : cursorO3.getString(iL42);
                            String string27 = cursorO3.isNull(iL43) ? null : cursorO3.getString(iL43);
                            String string28 = cursorO3.isNull(iL44) ? null : cursorO3.getString(iL44);
                            String string29 = cursorO3.isNull(iL45) ? null : cursorO3.getString(iL45);
                            String string30 = cursorO3.isNull(iL46) ? null : cursorO3.getString(iL46);
                            int i12 = cursorO3.getInt(iL47);
                            String string31 = cursorO3.isNull(iL48) ? null : cursorO3.getString(iL48);
                            String string32 = cursorO3.isNull(iL49) ? null : cursorO3.getString(iL49);
                            String string33 = cursorO3.isNull(iL50) ? null : cursorO3.getString(iL50);
                            if (string33 != null) {
                                C2185a c2185a3 = C2185a.c;
                                for (Object obj3 : kotlin.collections.t.b0(c2185a3, C2185a.f38431b)) {
                                    if (((p281x9.b) obj3).f38432a.equals(string33)) {
                                        transcriptionEntity = obj3;
                                        transcriptionEntity = (p281x9.b) transcriptionEntity;
                                        if (transcriptionEntity == null) {
                                            transcriptionEntity = c2185a3;
                                        }
                                    }
                                }
                                transcriptionEntity = (p281x9.b) transcriptionEntity;
                                if (transcriptionEntity == null) {
                                    transcriptionEntity = c2185a3;
                                }
                            }
                            transcriptionEntity = new TranscriptionEntity(j10, string23, j11, string24, string25, string26, string27, string28, string29, string30, i12, string31, string32, transcriptionEntity, cursorO3.getLong(iL51), cursorO3.getLong(iL52), cursorO3.getInt(iL53) != 0, cursorO3.getLong(iL54));
                        }
                        cursorO3.close();
                        a11.c();
                        return transcriptionEntity;
                    } catch (Throwable th5) {
                        th = th5;
                        cursorO3.close();
                        a11.c();
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    a11 = a13;
                }
                break;
            case 3:
                return a();
            default:
                Cursor cursorO4 = p000a.b.O(v3.f27887a, a13, false);
                try {
                    int iL55 = p000a.a.L(cursorO4, "id");
                    int iL56 = p000a.a.L(cursorO4, "file_id");
                    int iL57 = p000a.a.L(cursorO4, "recording_id");
                    int iL58 = p000a.a.L(cursorO4, com.quick.qt.analytics.pro.j.f24301Q);
                    int iL59 = p000a.a.L(cursorO4, "text");
                    int iL60 = p000a.a.L(cursorO4, "text_list");
                    int iL61 = p000a.a.L(cursorO4, "summary");
                    int iL62 = p000a.a.L(cursorO4, "mind_map");
                    int iL63 = p000a.a.L(cursorO4, "model_code");
                    int iL64 = p000a.a.L(cursorO4, "model_name");
                    int iL65 = p000a.a.L(cursorO4, "use_key_point_content_summary");
                    int iL66 = p000a.a.L(cursorO4, "input_language");
                    int iL67 = p000a.a.L(cursorO4, "output_language");
                    int iL68 = p000a.a.L(cursorO4, "extra");
                    a12 = a13;
                    try {
                        int iL69 = p000a.a.L(cursorO4, "updateTime");
                        int iL70 = p000a.a.L(cursorO4, "summary_updateTime");
                        int iL71 = p000a.a.L(cursorO4, "cur_is_show_spk");
                        int iL72 = p000a.a.L(cursorO4, "create_time");
                        int i13 = iL68;
                        ArrayList arrayList = new ArrayList(cursorO4.getCount());
                        while (cursorO4.moveToNext()) {
                            long j12 = cursorO4.getLong(iL55);
                            String string34 = cursorO4.getString(iL56);
                            long j13 = cursorO4.getLong(iL57);
                            String string35 = cursorO4.getString(iL58);
                            String string36 = cursorO4.isNull(iL59) ? null : cursorO4.getString(iL59);
                            String string37 = cursorO4.isNull(iL60) ? null : cursorO4.getString(iL60);
                            String string38 = cursorO4.isNull(iL61) ? null : cursorO4.getString(iL61);
                            String string39 = cursorO4.isNull(iL62) ? null : cursorO4.getString(iL62);
                            String string40 = cursorO4.isNull(iL63) ? null : cursorO4.getString(iL63);
                            String string41 = cursorO4.isNull(iL64) ? null : cursorO4.getString(iL64);
                            int i14 = cursorO4.getInt(iL65);
                            String string42 = cursorO4.isNull(iL66) ? null : cursorO4.getString(iL66);
                            String string43 = cursorO4.isNull(iL67) ? null : cursorO4.getString(iL67);
                            int i15 = i13;
                            String string44 = cursorO4.isNull(i15) ? null : cursorO4.getString(i15);
                            if (string44 == null) {
                                bVar = null;
                            } else {
                                p281x9.b bVar2 = C2185a.c;
                                Iterator it = kotlin.collections.t.b0(bVar2, C2185a.f38431b).iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        Iterator it2 = it;
                                        if (!((p281x9.b) next).f38432a.equals(string44)) {
                                            it = it2;
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                p281x9.b bVar3 = (p281x9.b) next;
                                if (bVar3 != null) {
                                    bVar2 = bVar3;
                                }
                                bVar = bVar2;
                            }
                            int i16 = iL69;
                            long j14 = cursorO4.getLong(i16);
                            int i17 = iL70;
                            long j15 = cursorO4.getLong(i17);
                            iL69 = i16;
                            int i18 = iL71;
                            boolean z11 = cursorO4.getInt(i18) != 0;
                            iL71 = i18;
                            int i19 = iL72;
                            iL72 = i19;
                            arrayList.add(new TranscriptionEntity(j12, string34, j13, string35, string36, string37, string38, string39, string40, string41, i14, string42, string43, bVar, j14, j15, z11, cursorO4.getLong(i19)));
                            iL70 = i17;
                            iL57 = iL57;
                            i13 = i15;
                            break;
                        }
                        cursorO4.close();
                        a12.c();
                        return arrayList;
                    } catch (Throwable th7) {
                        th = th7;
                        cursorO4.close();
                        a12.c();
                        throw th;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    a12 = a13;
                }
                break;
        }
    }

    public void finalize() throws Throwable {
        switch (this.f27884a) {
            case 3:
                this.f27885b.c();
                break;
            default:
                super.finalize();
                break;
        }
    }
}
