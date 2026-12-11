package com.ugreen.common.dbmigr;

import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import com.tencent.mars.xlog.Log;
import com.ugreen.db.room.base.dao.datamanager.FilesDao;
import com.ugreen.db.room.base.dao.datamanager.RecordingsDao;
import com.ugreen.db.room.base.dao.datamanager.TranscriptionDao;
import com.ugreen.db.room.base.dao.devicemanager.DevicesDao;
import com.ugreen.db.room.base.db.AppDatabase;
import com.ugreen.db.room.base.db.DataManagerDB;
import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import com.ugreen.db.room.base.model.datamanager.RecordingsEntity;
import com.ugreen.db.room.base.model.datamanager.TranscriptionEntity;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.json.JSONObject;
import p167n.B;
import p281x9.A;
import p281x9.p;
import p281x9.r;
import p281x9.u;
import p281x9.v;
import p281x9.w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f27568a = new d();

    /* JADX WARN: Code duplicated, block: B:100:0x056e  */
    /* JADX WARN: Code duplicated, block: B:103:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:106:0x0629  */
    /* JADX WARN: Code duplicated, block: B:108:0x062c  */
    /* JADX WARN: Code duplicated, block: B:110:0x062f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0634  */
    /* JADX WARN: Code duplicated, block: B:113:0x0640  */
    /* JADX WARN: Code duplicated, block: B:114:0x0645  */
    /* JADX WARN: Code duplicated, block: B:118:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:122:0x0704  */
    /* JADX WARN: Code duplicated, block: B:124:0x0707  */
    /* JADX WARN: Code duplicated, block: B:126:0x070a  */
    /* JADX WARN: Code duplicated, block: B:127:0x070d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0719  */
    /* JADX WARN: Code duplicated, block: B:130:0x071c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0762  */
    /* JADX WARN: Code duplicated, block: B:137:0x076f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:89:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:94:0x0532  */
    /* JADX WARN: Code duplicated, block: B:95:0x0535  */
    /* JADX WARN: Code duplicated, block: B:98:0x0552  */
    public final Object a(JSONObject jSONObject, String str, String str2, p281x9.b bVar, ContinuationImpl continuationImpl) throws Exception {
        DatabaseMigration$insertRecordingFromH5$1 databaseMigration$insertRecordingFromH5$1;
        d dVar;
        u uVar;
        DataManagerDB dataManagerDBC;
        FilesDao filesDao;
        String str3;
        v vVar;
        r rVar;
        String strOptString;
        CoroutineSingletons coroutineSingletons;
        String str4;
        String strOptString2;
        String strOptString3;
        long j;
        String strOptString4;
        p281x9.b bVar2;
        String str5;
        String str6;
        String str7;
        long j2;
        String str8;
        TranscriptionDao transcriptionDao;
        long j3;
        DevicesDao devicesDao;
        String str9;
        String str10;
        FilesDao filesDao2;
        RecordingsDao recordingsDao;
        String str11;
        c cVar;
        long j9;
        Integer num;
        String str12;
        String str13;
        int i3;
        long j10;
        String str14;
        CoroutineSingletons coroutineSingletons2;
        c cVar2;
        String str15;
        String str16;
        long j11;
        String str17;
        long j12;
        String str18;
        TranscriptionDao transcriptionDao2;
        DevicesDao devicesDao2;
        Object obj;
        int i10;
        RecordingsDao recordingsDao2;
        long j13;
        Integer num2;
        String str19;
        String str20;
        c cVar3;
        Integer num3;
        long j14;
        long j15;
        Object byMac;
        String str21;
        long j16;
        long j17;
        long j18;
        long j19;
        Object obj2;
        String str22;
        String str23;
        RecordingsDao recordingsDao3;
        String str24;
        String str25;
        TranscriptionDao transcriptionDao3;
        p281x9.b bVar3;
        String str26;
        String str27;
        c cVar4;
        Integer num4;
        long j20;
        int i11;
        CoroutineSingletons coroutineSingletons3;
        long j21;
        p281x9.b bVar4;
        TranscriptionDao transcriptionDao4;
        String str28;
        String str29;
        String str30;
        String str31;
        String str32;
        String str33;
        p264v9.a aVar;
        String str34;
        String str35;
        String str36;
        String str37;
        String str38;
        String str39;
        String str40;
        Integer num5;
        c cVar5;
        long j22;
        int i12;
        long j23;
        long j24;
        long j25;
        c cVar6;
        long j26;
        FilesDao filesDao3;
        long j27;
        RecordingsDao recordingsDao4;
        long j28;
        p281x9.b bVar5;
        String str41;
        long j29;
        long j30;
        String str42;
        Integer num6;
        long j31;
        long j32;
        A a2;
        FilesEntity filesEntity;
        p281x9.b bVar6;
        String str43;
        c cVar7;
        long j33;
        long j34;
        RecordingsDao recordingsDao5;
        Integer num7;
        long j35;
        String str44;
        FilesEntity filesEntity2;
        w wVar;
        String str45;
        p281x9.b bVar7;
        c cVar8;
        String str46;
        String str47;
        String str48;
        String str49;
        String str50;
        c cVar9;
        c cVar10;
        if (continuationImpl instanceof DatabaseMigration$insertRecordingFromH5$1) {
            databaseMigration$insertRecordingFromH5$1 = (DatabaseMigration$insertRecordingFromH5$1) continuationImpl;
            int i13 = databaseMigration$insertRecordingFromH5$1.label;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                databaseMigration$insertRecordingFromH5$1.label = i13 - Integer.MIN_VALUE;
                dVar = this;
            } else {
                dVar = this;
                databaseMigration$insertRecordingFromH5$1 = new DatabaseMigration$insertRecordingFromH5$1(dVar, continuationImpl);
            }
        } else {
            dVar = this;
            databaseMigration$insertRecordingFromH5$1 = new DatabaseMigration$insertRecordingFromH5$1(dVar, continuationImpl);
        }
        Object objInsert = databaseMigration$insertRecordingFromH5$1.result;
        CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i14 = databaseMigration$insertRecordingFromH5$1.label;
        u uVar2 = u.f38454b;
        r rVar2 = r.f38451b;
        v vVar2 = v.f38455b;
        switch (i14) {
            case 0:
                uVar = uVar2;
                kotlin.f.b(objInsert);
                c cVar11 = new c();
                cVar11.f27566a = "";
                cVar11.f27567b = 0L;
                cVar11.c = 0L;
                if (((str == null || str2 == null) ? dVar : null) != null) {
                    dataManagerDBC = com.ugreen.db.room.base.db.e.c(AppDatabase.Companion, null, null, 7);
                } else {
                    dataManagerDBC = com.ugreen.db.room.base.db.e.c(AppDatabase.Companion, str == null ? "" : str, str2 != null ? str2 : "", 1);
                }
                filesDao = dataManagerDBC.filesDao();
                RecordingsDao recordingsDao6 = dataManagerDBC.recordingsDao();
                TranscriptionDao transcriptionDao5 = dataManagerDBC.transcriptionDao();
                DevicesDao devicesDao3 = com.ugreen.db.room.base.db.e.e(AppDatabase.Companion, null, 3).devicesDao();
                str3 = "unknow migrate type：";
                long jOptLong = jSONObject.optLong("id", 0L);
                String strOptString5 = jSONObject.optString("name");
                if (strOptString5 == null) {
                    strOptString5 = "未命名";
                }
                String str51 = strOptString5;
                int iOptInt = jSONObject.optInt("type");
                Integer num8 = (!jSONObject.has("nameIndex") || jSONObject.isNull("nameIndex")) ? null : new Integer(jSONObject.optInt("nameIndex"));
                vVar = vVar2;
                long jOptLong2 = jSONObject.optLong(AUserTrack.UTKEY_START_TIME);
                long jOptLong3 = jSONObject.optLong("duration");
                String strOptString6 = jSONObject.optString("text");
                kotlin.jvm.internal.h.d(strOptString6);
                if (strOptString6.length() <= 0) {
                    strOptString6 = null;
                }
                rVar = rVar2;
                strOptString = jSONObject.optString("textList");
                kotlin.jvm.internal.h.d(strOptString);
                if (strOptString.length() <= 0) {
                    strOptString = null;
                }
                coroutineSingletons = coroutineSingletons4;
                String strOptString7 = jSONObject.optString("summary");
                kotlin.jvm.internal.h.d(strOptString7);
                if (strOptString7.length() <= 0) {
                    strOptString7 = null;
                }
                String strOptString8 = jSONObject.optString("filePath");
                kotlin.jvm.internal.h.d(strOptString8);
                if (strOptString8.length() <= 0) {
                    strOptString8 = null;
                }
                Integer num9 = num8;
                str4 = strOptString7;
                String str52 = strOptString6;
                long jOptLong4 = jSONObject.optLong("fileSize", 0L);
                strOptString2 = jSONObject.optString("inputLanguage");
                kotlin.jvm.internal.h.d(strOptString2);
                if (strOptString2.length() <= 0) {
                    strOptString2 = null;
                }
                strOptString3 = jSONObject.optString("outputLanguage");
                kotlin.jvm.internal.h.d(strOptString3);
                if (strOptString3.length() <= 0) {
                    strOptString3 = null;
                }
                j = jOptLong4;
                String strOptString9 = jSONObject.optString("device");
                kotlin.jvm.internal.h.d(strOptString9);
                if (strOptString9.length() <= 0) {
                    strOptString9 = null;
                }
                if (strOptString9 == null) {
                    strOptString9 = "{}";
                }
                JSONObject jSONObject2 = new JSONObject(strOptString9);
                String strOptString10 = jSONObject2.optString("name");
                strOptString4 = jSONObject2.optString("mac");
                Long l3 = new Long(jOptLong);
                if (l3.longValue() <= 0) {
                    l3 = null;
                }
                bVar2 = bVar;
                if (l3 == null) {
                    str5 = strOptString10;
                    str6 = strOptString8;
                    str7 = strOptString4;
                    j2 = jOptLong3;
                    str8 = str51;
                    transcriptionDao = transcriptionDao5;
                    j3 = jOptLong;
                    devicesDao = devicesDao3;
                    str9 = strOptString2;
                    str10 = strOptString3;
                    filesDao2 = filesDao;
                    recordingsDao = recordingsDao6;
                    str11 = strOptString;
                    cVar = cVar11;
                    j9 = jOptLong2;
                    num = num9;
                    str12 = str52;
                    str13 = null;
                    i3 = iOptInt;
                    j10 = j;
                    str14 = str4;
                    if (str13 != null) {
                    }
                    kotlin.jvm.internal.h.d(str7);
                    databaseMigration$insertRecordingFromH5$1.L$0 = bVar2;
                    databaseMigration$insertRecordingFromH5$1.L$1 = cVar;
                    databaseMigration$insertRecordingFromH5$1.L$2 = filesDao2;
                    databaseMigration$insertRecordingFromH5$1.L$3 = recordingsDao;
                    databaseMigration$insertRecordingFromH5$1.L$4 = transcriptionDao;
                    databaseMigration$insertRecordingFromH5$1.L$5 = devicesDao;
                    databaseMigration$insertRecordingFromH5$1.L$6 = str8;
                    databaseMigration$insertRecordingFromH5$1.L$7 = num;
                    databaseMigration$insertRecordingFromH5$1.L$8 = str11;
                    databaseMigration$insertRecordingFromH5$1.L$9 = str14;
                    databaseMigration$insertRecordingFromH5$1.L$10 = str6;
                    databaseMigration$insertRecordingFromH5$1.L$11 = str12;
                    databaseMigration$insertRecordingFromH5$1.L$12 = str9;
                    databaseMigration$insertRecordingFromH5$1.L$13 = str10;
                    databaseMigration$insertRecordingFromH5$1.L$14 = str5;
                    str19 = str5;
                    str20 = str7;
                    databaseMigration$insertRecordingFromH5$1.L$15 = str20;
                    cVar3 = cVar;
                    num3 = num;
                    databaseMigration$insertRecordingFromH5$1.J$0 = j3;
                    databaseMigration$insertRecordingFromH5$1.I$0 = i3;
                    databaseMigration$insertRecordingFromH5$1.J$1 = j9;
                    j14 = j2;
                    databaseMigration$insertRecordingFromH5$1.J$2 = j14;
                    j15 = j10;
                    databaseMigration$insertRecordingFromH5$1.J$3 = j15;
                    databaseMigration$insertRecordingFromH5$1.label = 2;
                    byMac = devicesDao.getByMac(str20, databaseMigration$insertRecordingFromH5$1);
                    coroutineSingletons4 = coroutineSingletons;
                    if (byMac == coroutineSingletons4) {
                        return coroutineSingletons4;
                    }
                    str21 = str8;
                    j16 = j9;
                    j17 = j3;
                    j18 = j14;
                    j19 = j15;
                    obj2 = byMac;
                    str22 = str6;
                    str23 = str14;
                    recordingsDao3 = recordingsDao;
                    str24 = str12;
                    str25 = str19;
                    transcriptionDao3 = transcriptionDao;
                    bVar3 = bVar2;
                    str26 = str10;
                    str27 = str20;
                    cVar4 = cVar3;
                    aVar = (p264v9.a) obj2;
                    if (aVar != null) {
                        long j36 = aVar.f37953a;
                        str36 = str23;
                        j28 = j36;
                        bVar5 = bVar3;
                        str38 = str24;
                        str41 = str22;
                        i12 = i3;
                        j29 = j18;
                        j30 = j16;
                        coroutineSingletons2 = coroutineSingletons4;
                        str42 = str26;
                        num6 = num3;
                        j31 = j19;
                        j32 = j17;
                    } else {
                        kotlin.jvm.internal.h.d(str25);
                        str34 = str23;
                        String str53 = str9;
                        CoroutineSingletons coroutineSingletons5 = coroutineSingletons4;
                        String str54 = str24;
                        int i15 = i3;
                        str35 = str21;
                        DevicesDao devicesDao4 = devicesDao;
                        Integer num10 = num3;
                        p264v9.a aVar2 = new p264v9.a(null, str25, str27, null, null, p281x9.h.f38438b, bVar3, 103);
                        databaseMigration$insertRecordingFromH5$1.L$0 = bVar3;
                        databaseMigration$insertRecordingFromH5$1.L$1 = cVar4;
                        databaseMigration$insertRecordingFromH5$1.L$2 = filesDao2;
                        databaseMigration$insertRecordingFromH5$1.L$3 = recordingsDao3;
                        databaseMigration$insertRecordingFromH5$1.L$4 = transcriptionDao3;
                        databaseMigration$insertRecordingFromH5$1.L$5 = str35;
                        databaseMigration$insertRecordingFromH5$1.L$6 = num10;
                        str11 = str11;
                        databaseMigration$insertRecordingFromH5$1.L$7 = str11;
                        databaseMigration$insertRecordingFromH5$1.L$8 = str36;
                        str37 = str22;
                        databaseMigration$insertRecordingFromH5$1.L$9 = str37;
                        str38 = str54;
                        databaseMigration$insertRecordingFromH5$1.L$10 = str38;
                        str39 = str53;
                        databaseMigration$insertRecordingFromH5$1.L$11 = str39;
                        str40 = str26;
                        databaseMigration$insertRecordingFromH5$1.L$12 = str40;
                        databaseMigration$insertRecordingFromH5$1.L$13 = null;
                        databaseMigration$insertRecordingFromH5$1.L$14 = null;
                        databaseMigration$insertRecordingFromH5$1.L$15 = null;
                        num5 = num10;
                        cVar5 = cVar4;
                        j22 = j17;
                        databaseMigration$insertRecordingFromH5$1.J$0 = j22;
                        i12 = i15;
                        databaseMigration$insertRecordingFromH5$1.I$0 = i12;
                        j23 = j16;
                        databaseMigration$insertRecordingFromH5$1.J$1 = j23;
                        long j37 = j18;
                        databaseMigration$insertRecordingFromH5$1.J$2 = j37;
                        j24 = j37;
                        long j38 = j19;
                        databaseMigration$insertRecordingFromH5$1.J$3 = j38;
                        j25 = j38;
                        databaseMigration$insertRecordingFromH5$1.label = 3;
                        objInsert = devicesDao4.insert(aVar2, databaseMigration$insertRecordingFromH5$1);
                        coroutineSingletons2 = coroutineSingletons5;
                        if (objInsert != coroutineSingletons2) {
                            str36 = str34;
                            cVar6 = cVar5;
                            j26 = j23;
                            filesDao3 = filesDao2;
                            j27 = j22;
                            recordingsDao4 = recordingsDao3;
                            long jLongValue = ((Number) objInsert).longValue();
                            bVar5 = bVar3;
                            recordingsDao3 = recordingsDao4;
                            filesDao2 = filesDao3;
                            cVar4 = cVar6;
                            j29 = j24;
                            j31 = j25;
                            j28 = jLongValue;
                            str21 = str35;
                            str41 = str37;
                            str9 = str39;
                            str42 = str40;
                            num6 = num5;
                            j32 = j27;
                            j30 = j26;
                        }
                    }
                    if (i12 == 1) {
                        a2 = uVar;
                    } else if (i12 == 2) {
                        a2 = rVar;
                    } else {
                        if (i12 != 3) {
                            throw new Exception(B.b(i12, str3));
                        }
                        a2 = vVar;
                    }
                    str3 = str3;
                    filesEntity = new FilesEntity(null, str21, p.f38450a, a2, str41, j31, j28, new Long(j32), j30, null, bVar5, 513, null);
                    String str55 = str21;
                    long j39 = j30;
                    CoroutineSingletons coroutineSingletons6 = coroutineSingletons2;
                    bVar6 = bVar5;
                    databaseMigration$insertRecordingFromH5$1.L$0 = bVar6;
                    databaseMigration$insertRecordingFromH5$1.L$1 = cVar4;
                    databaseMigration$insertRecordingFromH5$1.L$2 = recordingsDao3;
                    databaseMigration$insertRecordingFromH5$1.L$3 = transcriptionDao3;
                    databaseMigration$insertRecordingFromH5$1.L$4 = str55;
                    databaseMigration$insertRecordingFromH5$1.L$5 = num6;
                    databaseMigration$insertRecordingFromH5$1.L$6 = str11;
                    databaseMigration$insertRecordingFromH5$1.L$7 = str36;
                    databaseMigration$insertRecordingFromH5$1.L$8 = str38;
                    databaseMigration$insertRecordingFromH5$1.L$9 = str9;
                    databaseMigration$insertRecordingFromH5$1.L$10 = str42;
                    databaseMigration$insertRecordingFromH5$1.L$11 = filesEntity;
                    str43 = str55;
                    databaseMigration$insertRecordingFromH5$1.L$12 = f27568a;
                    databaseMigration$insertRecordingFromH5$1.L$13 = null;
                    databaseMigration$insertRecordingFromH5$1.L$14 = null;
                    databaseMigration$insertRecordingFromH5$1.L$15 = null;
                    databaseMigration$insertRecordingFromH5$1.J$0 = j32;
                    databaseMigration$insertRecordingFromH5$1.I$0 = i12;
                    cVar7 = cVar4;
                    databaseMigration$insertRecordingFromH5$1.J$1 = j39;
                    j33 = j39;
                    long j40 = j29;
                    databaseMigration$insertRecordingFromH5$1.J$2 = j40;
                    j34 = j40;
                    databaseMigration$insertRecordingFromH5$1.label = 4;
                    objInsert = filesDao2.insert(filesEntity, databaseMigration$insertRecordingFromH5$1);
                    coroutineSingletons3 = coroutineSingletons6;
                    if (objInsert == coroutineSingletons3) {
                        return coroutineSingletons3;
                    }
                    recordingsDao5 = recordingsDao3;
                    num7 = num6;
                    j35 = j32;
                    str44 = str42;
                    filesEntity2 = filesEntity;
                    Object obj3 = objInsert;
                    String str56 = str43;
                    ((Number) obj3).longValue();
                    String id2 = filesEntity2.getId();
                    boolean z10 = com.ugreen.common.l.f27667a;
                    Log.d("DatabaseMigration", "  ✓ 创建 file: originId=" + j35 + ", name=" + str56);
                    recordingsDao = recordingsDao5;
                    num4 = num7;
                    bVar4 = bVar6;
                    str31 = str38;
                    i11 = i12;
                    transcriptionDao4 = transcriptionDao3;
                    cVar = cVar7;
                    j20 = j33;
                    str29 = str9;
                    str30 = str44;
                    str28 = str36;
                    j21 = j34;
                    str33 = id2;
                    str32 = str11;
                    cVar.getClass();
                    kotlin.jvm.internal.h.g(str33, "<set-?>");
                    cVar.f27566a = str33;
                    if (i11 != 1) {
                        wVar = uVar;
                    } else if (i11 != 2) {
                        wVar = rVar;
                    } else {
                        if (i11 == 3) {
                            throw new Exception(B.b(i11, str3));
                        }
                        wVar = vVar;
                    }
                    String str57 = str33;
                    RecordingsEntity recordingsEntity = new RecordingsEntity(0L, null, str57, null, null, wVar, num4, j20, j21, bVar4, 27, null);
                    str45 = str57;
                    bVar7 = bVar4;
                    databaseMigration$insertRecordingFromH5$1.L$0 = bVar7;
                    databaseMigration$insertRecordingFromH5$1.L$1 = cVar;
                    databaseMigration$insertRecordingFromH5$1.L$2 = transcriptionDao4;
                    databaseMigration$insertRecordingFromH5$1.L$3 = str32;
                    databaseMigration$insertRecordingFromH5$1.L$4 = str28;
                    databaseMigration$insertRecordingFromH5$1.L$5 = str31;
                    databaseMigration$insertRecordingFromH5$1.L$6 = str29;
                    databaseMigration$insertRecordingFromH5$1.L$7 = str30;
                    databaseMigration$insertRecordingFromH5$1.L$8 = str45;
                    databaseMigration$insertRecordingFromH5$1.L$9 = cVar;
                    databaseMigration$insertRecordingFromH5$1.L$10 = null;
                    databaseMigration$insertRecordingFromH5$1.L$11 = null;
                    databaseMigration$insertRecordingFromH5$1.L$12 = null;
                    databaseMigration$insertRecordingFromH5$1.L$13 = null;
                    databaseMigration$insertRecordingFromH5$1.L$14 = null;
                    databaseMigration$insertRecordingFromH5$1.L$15 = null;
                    databaseMigration$insertRecordingFromH5$1.label = 5;
                    objInsert = recordingsDao.insert(recordingsEntity, databaseMigration$insertRecordingFromH5$1);
                    if (objInsert == coroutineSingletons3) {
                        return coroutineSingletons3;
                    }
                    cVar8 = cVar;
                    String str58 = str45;
                    str46 = str30;
                    str47 = str29;
                    str48 = str31;
                    str49 = str28;
                    str50 = str32;
                    p281x9.b bVar8 = bVar7;
                    cVar.f27567b = ((Number) objInsert).longValue();
                    if (str48 != null) {
                    }
                    TranscriptionEntity transcriptionEntity = new TranscriptionEntity(0L, str58, cVar8.f27567b, null, str48, str50, str49, null, null, null, 0, str47, str46, bVar8, 0L, 0L, false, 0L, 247689, null);
                    databaseMigration$insertRecordingFromH5$1.L$0 = cVar8;
                    databaseMigration$insertRecordingFromH5$1.L$1 = cVar8;
                    databaseMigration$insertRecordingFromH5$1.L$2 = null;
                    databaseMigration$insertRecordingFromH5$1.L$3 = null;
                    databaseMigration$insertRecordingFromH5$1.L$4 = null;
                    databaseMigration$insertRecordingFromH5$1.L$5 = null;
                    databaseMigration$insertRecordingFromH5$1.L$6 = null;
                    databaseMigration$insertRecordingFromH5$1.L$7 = null;
                    databaseMigration$insertRecordingFromH5$1.L$8 = null;
                    databaseMigration$insertRecordingFromH5$1.L$9 = null;
                    databaseMigration$insertRecordingFromH5$1.label = 6;
                    objInsert = transcriptionDao4.insertAndRemoveByFileId(transcriptionEntity, databaseMigration$insertRecordingFromH5$1);
                    if (objInsert == coroutineSingletons3) {
                        return coroutineSingletons3;
                    }
                    cVar9 = cVar8;
                    cVar10 = cVar9;
                    cVar9.c = ((Number) objInsert).longValue();
                    return cVar10;
                }
                databaseMigration$insertRecordingFromH5$1.L$0 = bVar2;
                databaseMigration$insertRecordingFromH5$1.L$1 = cVar11;
                databaseMigration$insertRecordingFromH5$1.L$2 = filesDao;
                databaseMigration$insertRecordingFromH5$1.L$3 = recordingsDao6;
                databaseMigration$insertRecordingFromH5$1.L$4 = transcriptionDao5;
                databaseMigration$insertRecordingFromH5$1.L$5 = devicesDao3;
                databaseMigration$insertRecordingFromH5$1.L$6 = str51;
                databaseMigration$insertRecordingFromH5$1.L$7 = num9;
                databaseMigration$insertRecordingFromH5$1.L$8 = strOptString;
                databaseMigration$insertRecordingFromH5$1.L$9 = str4;
                databaseMigration$insertRecordingFromH5$1.L$10 = strOptString8;
                databaseMigration$insertRecordingFromH5$1.L$11 = str52;
                databaseMigration$insertRecordingFromH5$1.L$12 = strOptString2;
                databaseMigration$insertRecordingFromH5$1.L$13 = strOptString3;
                databaseMigration$insertRecordingFromH5$1.L$14 = strOptString10;
                databaseMigration$insertRecordingFromH5$1.L$15 = strOptString4;
                databaseMigration$insertRecordingFromH5$1.J$0 = jOptLong;
                databaseMigration$insertRecordingFromH5$1.I$0 = iOptInt;
                databaseMigration$insertRecordingFromH5$1.J$1 = jOptLong2;
                databaseMigration$insertRecordingFromH5$1.J$2 = jOptLong3;
                databaseMigration$insertRecordingFromH5$1.J$3 = j;
                databaseMigration$insertRecordingFromH5$1.label = 1;
                Object byOriginalId = filesDao.getByOriginalId(jOptLong, databaseMigration$insertRecordingFromH5$1);
                coroutineSingletons2 = coroutineSingletons;
                if (byOriginalId != coroutineSingletons2) {
                    cVar2 = cVar11;
                    str15 = str52;
                    str16 = str51;
                    j11 = jOptLong;
                    str17 = strOptString8;
                    j12 = jOptLong3;
                    str18 = strOptString10;
                    transcriptionDao2 = transcriptionDao5;
                    devicesDao2 = devicesDao3;
                    obj = byOriginalId;
                    i10 = iOptInt;
                    recordingsDao2 = recordingsDao6;
                    j13 = jOptLong2;
                    num2 = num9;
                    i3 = i10;
                    j2 = j12;
                    str7 = strOptString4;
                    str8 = str16;
                    transcriptionDao = transcriptionDao2;
                    str5 = str18;
                    str10 = strOptString3;
                    coroutineSingletons = coroutineSingletons2;
                    str6 = str17;
                    num = num2;
                    devicesDao = devicesDao2;
                    j3 = j11;
                    str13 = (String) obj;
                    str9 = strOptString2;
                    cVar = cVar2;
                    long j41 = j13;
                    filesDao2 = filesDao;
                    str11 = strOptString;
                    str12 = str15;
                    recordingsDao = recordingsDao2;
                    j9 = j41;
                    str14 = str4;
                    j10 = j;
                    if (str13 != null || str13.length() <= 0) {
                        kotlin.jvm.internal.h.d(str7);
                        databaseMigration$insertRecordingFromH5$1.L$0 = bVar2;
                        databaseMigration$insertRecordingFromH5$1.L$1 = cVar;
                        databaseMigration$insertRecordingFromH5$1.L$2 = filesDao2;
                        databaseMigration$insertRecordingFromH5$1.L$3 = recordingsDao;
                        databaseMigration$insertRecordingFromH5$1.L$4 = transcriptionDao;
                        databaseMigration$insertRecordingFromH5$1.L$5 = devicesDao;
                        databaseMigration$insertRecordingFromH5$1.L$6 = str8;
                        databaseMigration$insertRecordingFromH5$1.L$7 = num;
                        databaseMigration$insertRecordingFromH5$1.L$8 = str11;
                        databaseMigration$insertRecordingFromH5$1.L$9 = str14;
                        databaseMigration$insertRecordingFromH5$1.L$10 = str6;
                        databaseMigration$insertRecordingFromH5$1.L$11 = str12;
                        databaseMigration$insertRecordingFromH5$1.L$12 = str9;
                        databaseMigration$insertRecordingFromH5$1.L$13 = str10;
                        databaseMigration$insertRecordingFromH5$1.L$14 = str5;
                        str19 = str5;
                        str20 = str7;
                        databaseMigration$insertRecordingFromH5$1.L$15 = str20;
                        cVar3 = cVar;
                        num3 = num;
                        databaseMigration$insertRecordingFromH5$1.J$0 = j3;
                        databaseMigration$insertRecordingFromH5$1.I$0 = i3;
                        databaseMigration$insertRecordingFromH5$1.J$1 = j9;
                        j14 = j2;
                        databaseMigration$insertRecordingFromH5$1.J$2 = j14;
                        j15 = j10;
                        databaseMigration$insertRecordingFromH5$1.J$3 = j15;
                        databaseMigration$insertRecordingFromH5$1.label = 2;
                        byMac = devicesDao.getByMac(str20, databaseMigration$insertRecordingFromH5$1);
                        coroutineSingletons4 = coroutineSingletons;
                        if (byMac == coroutineSingletons4) {
                            return coroutineSingletons4;
                        }
                        str21 = str8;
                        j16 = j9;
                        j17 = j3;
                        j18 = j14;
                        j19 = j15;
                        obj2 = byMac;
                        str22 = str6;
                        str23 = str14;
                        recordingsDao3 = recordingsDao;
                        str24 = str12;
                        str25 = str19;
                        transcriptionDao3 = transcriptionDao;
                        bVar3 = bVar2;
                        str26 = str10;
                        str27 = str20;
                        cVar4 = cVar3;
                        aVar = (p264v9.a) obj2;
                        if (aVar != null) {
                            long j310 = aVar.f37953a;
                            str36 = str23;
                            j28 = j310;
                            bVar5 = bVar3;
                            str38 = str24;
                            str41 = str22;
                            i12 = i3;
                            j29 = j18;
                            j30 = j16;
                            coroutineSingletons2 = coroutineSingletons4;
                            str42 = str26;
                            num6 = num3;
                            j31 = j19;
                            j32 = j17;
                        } else {
                            kotlin.jvm.internal.h.d(str25);
                            str34 = str23;
                            String str59 = str9;
                            CoroutineSingletons coroutineSingletons7 = coroutineSingletons4;
                            String str510 = str24;
                            int i16 = i3;
                            str35 = str21;
                            DevicesDao devicesDao5 = devicesDao;
                            Integer num11 = num3;
                            p264v9.a aVar3 = new p264v9.a(null, str25, str27, null, null, p281x9.h.f38438b, bVar3, 103);
                            databaseMigration$insertRecordingFromH5$1.L$0 = bVar3;
                            databaseMigration$insertRecordingFromH5$1.L$1 = cVar4;
                            databaseMigration$insertRecordingFromH5$1.L$2 = filesDao2;
                            databaseMigration$insertRecordingFromH5$1.L$3 = recordingsDao3;
                            databaseMigration$insertRecordingFromH5$1.L$4 = transcriptionDao3;
                            databaseMigration$insertRecordingFromH5$1.L$5 = str35;
                            databaseMigration$insertRecordingFromH5$1.L$6 = num11;
                            str11 = str11;
                            databaseMigration$insertRecordingFromH5$1.L$7 = str11;
                            databaseMigration$insertRecordingFromH5$1.L$8 = str36;
                            str37 = str22;
                            databaseMigration$insertRecordingFromH5$1.L$9 = str37;
                            str38 = str510;
                            databaseMigration$insertRecordingFromH5$1.L$10 = str38;
                            str39 = str59;
                            databaseMigration$insertRecordingFromH5$1.L$11 = str39;
                            str40 = str26;
                            databaseMigration$insertRecordingFromH5$1.L$12 = str40;
                            databaseMigration$insertRecordingFromH5$1.L$13 = null;
                            databaseMigration$insertRecordingFromH5$1.L$14 = null;
                            databaseMigration$insertRecordingFromH5$1.L$15 = null;
                            num5 = num11;
                            cVar5 = cVar4;
                            j22 = j17;
                            databaseMigration$insertRecordingFromH5$1.J$0 = j22;
                            i12 = i16;
                            databaseMigration$insertRecordingFromH5$1.I$0 = i12;
                            j23 = j16;
                            databaseMigration$insertRecordingFromH5$1.J$1 = j23;
                            long j311 = j18;
                            databaseMigration$insertRecordingFromH5$1.J$2 = j311;
                            j24 = j311;
                            long j312 = j19;
                            databaseMigration$insertRecordingFromH5$1.J$3 = j312;
                            j25 = j312;
                            databaseMigration$insertRecordingFromH5$1.label = 3;
                            objInsert = devicesDao5.insert(aVar3, databaseMigration$insertRecordingFromH5$1);
                            coroutineSingletons2 = coroutineSingletons7;
                            if (objInsert != coroutineSingletons2) {
                                str36 = str34;
                                cVar6 = cVar5;
                                j26 = j23;
                                filesDao3 = filesDao2;
                                j27 = j22;
                                recordingsDao4 = recordingsDao3;
                                long jLongValue2 = ((Number) objInsert).longValue();
                                bVar5 = bVar3;
                                recordingsDao3 = recordingsDao4;
                                filesDao2 = filesDao3;
                                cVar4 = cVar6;
                                j29 = j24;
                                j31 = j25;
                                j28 = jLongValue2;
                                str21 = str35;
                                str41 = str37;
                                str9 = str39;
                                str42 = str40;
                                num6 = num5;
                                j32 = j27;
                                j30 = j26;
                            }
                        }
                        if (i12 == 1) {
                            a2 = uVar;
                        } else if (i12 == 2) {
                            a2 = rVar;
                        } else {
                            if (i12 != 3) {
                                throw new Exception(B.b(i12, str3));
                            }
                            a2 = vVar;
                        }
                        str3 = str3;
                        filesEntity = new FilesEntity(null, str21, p.f38450a, a2, str41, j31, j28, new Long(j32), j30, null, bVar5, 513, null);
                        String str511 = str21;
                        long j313 = j30;
                        CoroutineSingletons coroutineSingletons8 = coroutineSingletons2;
                        bVar6 = bVar5;
                        databaseMigration$insertRecordingFromH5$1.L$0 = bVar6;
                        databaseMigration$insertRecordingFromH5$1.L$1 = cVar4;
                        databaseMigration$insertRecordingFromH5$1.L$2 = recordingsDao3;
                        databaseMigration$insertRecordingFromH5$1.L$3 = transcriptionDao3;
                        databaseMigration$insertRecordingFromH5$1.L$4 = str511;
                        databaseMigration$insertRecordingFromH5$1.L$5 = num6;
                        databaseMigration$insertRecordingFromH5$1.L$6 = str11;
                        databaseMigration$insertRecordingFromH5$1.L$7 = str36;
                        databaseMigration$insertRecordingFromH5$1.L$8 = str38;
                        databaseMigration$insertRecordingFromH5$1.L$9 = str9;
                        databaseMigration$insertRecordingFromH5$1.L$10 = str42;
                        databaseMigration$insertRecordingFromH5$1.L$11 = filesEntity;
                        str43 = str511;
                        databaseMigration$insertRecordingFromH5$1.L$12 = f27568a;
                        databaseMigration$insertRecordingFromH5$1.L$13 = null;
                        databaseMigration$insertRecordingFromH5$1.L$14 = null;
                        databaseMigration$insertRecordingFromH5$1.L$15 = null;
                        databaseMigration$insertRecordingFromH5$1.J$0 = j32;
                        databaseMigration$insertRecordingFromH5$1.I$0 = i12;
                        cVar7 = cVar4;
                        databaseMigration$insertRecordingFromH5$1.J$1 = j313;
                        j33 = j313;
                        long j42 = j29;
                        databaseMigration$insertRecordingFromH5$1.J$2 = j42;
                        j34 = j42;
                        databaseMigration$insertRecordingFromH5$1.label = 4;
                        objInsert = filesDao2.insert(filesEntity, databaseMigration$insertRecordingFromH5$1);
                        coroutineSingletons3 = coroutineSingletons8;
                        if (objInsert == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                        recordingsDao5 = recordingsDao3;
                        num7 = num6;
                        j35 = j32;
                        str44 = str42;
                        filesEntity2 = filesEntity;
                        Object obj4 = objInsert;
                        String str512 = str43;
                        ((Number) obj4).longValue();
                        String id3 = filesEntity2.getId();
                        boolean z11 = com.ugreen.common.l.f27667a;
                        Log.d("DatabaseMigration", "  ✓ 创建 file: originId=" + j35 + ", name=" + str512);
                        recordingsDao = recordingsDao5;
                        num4 = num7;
                        bVar4 = bVar6;
                        str31 = str38;
                        i11 = i12;
                        transcriptionDao4 = transcriptionDao3;
                        cVar = cVar7;
                        j20 = j33;
                        str29 = str9;
                        str30 = str44;
                        str28 = str36;
                        j21 = j34;
                        str33 = id3;
                        str32 = str11;
                    } else {
                        num4 = num;
                        j20 = j9;
                        i11 = i3;
                        coroutineSingletons3 = coroutineSingletons;
                        j21 = j2;
                        bVar4 = bVar2;
                        transcriptionDao4 = transcriptionDao;
                        str28 = str14;
                        str29 = str9;
                        str30 = str10;
                        str31 = str12;
                        str32 = str11;
                        str33 = str13;
                    }
                    cVar.getClass();
                    kotlin.jvm.internal.h.g(str33, "<set-?>");
                    cVar.f27566a = str33;
                    if (i11 != 1) {
                        wVar = uVar;
                    } else if (i11 != 2) {
                        wVar = rVar;
                    } else {
                        if (i11 == 3) {
                            throw new Exception(B.b(i11, str3));
                        }
                        wVar = vVar;
                    }
                    String str513 = str33;
                    RecordingsEntity recordingsEntity2 = new RecordingsEntity(0L, null, str513, null, null, wVar, num4, j20, j21, bVar4, 27, null);
                    str45 = str513;
                    bVar7 = bVar4;
                    databaseMigration$insertRecordingFromH5$1.L$0 = bVar7;
                    databaseMigration$insertRecordingFromH5$1.L$1 = cVar;
                    databaseMigration$insertRecordingFromH5$1.L$2 = transcriptionDao4;
                    databaseMigration$insertRecordingFromH5$1.L$3 = str32;
                    databaseMigration$insertRecordingFromH5$1.L$4 = str28;
                    databaseMigration$insertRecordingFromH5$1.L$5 = str31;
                    databaseMigration$insertRecordingFromH5$1.L$6 = str29;
                    databaseMigration$insertRecordingFromH5$1.L$7 = str30;
                    databaseMigration$insertRecordingFromH5$1.L$8 = str45;
                    databaseMigration$insertRecordingFromH5$1.L$9 = cVar;
                    databaseMigration$insertRecordingFromH5$1.L$10 = null;
                    databaseMigration$insertRecordingFromH5$1.L$11 = null;
                    databaseMigration$insertRecordingFromH5$1.L$12 = null;
                    databaseMigration$insertRecordingFromH5$1.L$13 = null;
                    databaseMigration$insertRecordingFromH5$1.L$14 = null;
                    databaseMigration$insertRecordingFromH5$1.L$15 = null;
                    databaseMigration$insertRecordingFromH5$1.label = 5;
                    objInsert = recordingsDao.insert(recordingsEntity2, databaseMigration$insertRecordingFromH5$1);
                    if (objInsert == coroutineSingletons3) {
                        return coroutineSingletons3;
                    }
                    cVar8 = cVar;
                    String str514 = str45;
                    str46 = str30;
                    str47 = str29;
                    str48 = str31;
                    str49 = str28;
                    str50 = str32;
                    p281x9.b bVar9 = bVar7;
                    cVar.f27567b = ((Number) objInsert).longValue();
                    if (str48 != null && str50 == null && str49 == null && str47 == null && str46 == null) {
                        return cVar8;
                    }
                    TranscriptionEntity transcriptionEntity2 = new TranscriptionEntity(0L, str514, cVar8.f27567b, null, str48, str50, str49, null, null, null, 0, str47, str46, bVar9, 0L, 0L, false, 0L, 247689, null);
                    databaseMigration$insertRecordingFromH5$1.L$0 = cVar8;
                    databaseMigration$insertRecordingFromH5$1.L$1 = cVar8;
                    databaseMigration$insertRecordingFromH5$1.L$2 = null;
                    databaseMigration$insertRecordingFromH5$1.L$3 = null;
                    databaseMigration$insertRecordingFromH5$1.L$4 = null;
                    databaseMigration$insertRecordingFromH5$1.L$5 = null;
                    databaseMigration$insertRecordingFromH5$1.L$6 = null;
                    databaseMigration$insertRecordingFromH5$1.L$7 = null;
                    databaseMigration$insertRecordingFromH5$1.L$8 = null;
                    databaseMigration$insertRecordingFromH5$1.L$9 = null;
                    databaseMigration$insertRecordingFromH5$1.label = 6;
                    objInsert = transcriptionDao4.insertAndRemoveByFileId(transcriptionEntity2, databaseMigration$insertRecordingFromH5$1);
                    if (objInsert == coroutineSingletons3) {
                        return coroutineSingletons3;
                    }
                    cVar9 = cVar8;
                    cVar10 = cVar9;
                    cVar9.c = ((Number) objInsert).longValue();
                    return cVar10;
                }
                str36 = str34;
                return coroutineSingletons2;
            case 1:
                uVar = uVar2;
                long j43 = databaseMigration$insertRecordingFromH5$1.J$3;
                long j44 = databaseMigration$insertRecordingFromH5$1.J$2;
                long j45 = databaseMigration$insertRecordingFromH5$1.J$1;
                int i17 = databaseMigration$insertRecordingFromH5$1.I$0;
                long j46 = databaseMigration$insertRecordingFromH5$1.J$0;
                String str60 = (String) databaseMigration$insertRecordingFromH5$1.L$15;
                String str61 = (String) databaseMigration$insertRecordingFromH5$1.L$14;
                String str62 = (String) databaseMigration$insertRecordingFromH5$1.L$13;
                String str63 = (String) databaseMigration$insertRecordingFromH5$1.L$12;
                str15 = (String) databaseMigration$insertRecordingFromH5$1.L$11;
                str17 = (String) databaseMigration$insertRecordingFromH5$1.L$10;
                String str64 = (String) databaseMigration$insertRecordingFromH5$1.L$9;
                String str65 = (String) databaseMigration$insertRecordingFromH5$1.L$8;
                num2 = (Integer) databaseMigration$insertRecordingFromH5$1.L$7;
                str16 = (String) databaseMigration$insertRecordingFromH5$1.L$6;
                devicesDao2 = (DevicesDao) databaseMigration$insertRecordingFromH5$1.L$5;
                transcriptionDao2 = (TranscriptionDao) databaseMigration$insertRecordingFromH5$1.L$4;
                recordingsDao2 = (RecordingsDao) databaseMigration$insertRecordingFromH5$1.L$3;
                FilesDao filesDao4 = (FilesDao) databaseMigration$insertRecordingFromH5$1.L$2;
                cVar2 = (c) databaseMigration$insertRecordingFromH5$1.L$1;
                p281x9.b bVar10 = (p281x9.b) databaseMigration$insertRecordingFromH5$1.L$0;
                kotlin.f.b(objInsert);
                strOptString2 = str63;
                j = j43;
                j11 = j46;
                strOptString = str65;
                obj = objInsert;
                coroutineSingletons2 = coroutineSingletons4;
                j13 = j45;
                i10 = i17;
                filesDao = filesDao4;
                strOptString3 = str62;
                rVar = rVar2;
                str3 = "unknow migrate type：";
                j12 = j44;
                str4 = str64;
                strOptString4 = str60;
                bVar2 = bVar10;
                vVar = vVar2;
                str18 = str61;
                i3 = i10;
                j2 = j12;
                str7 = strOptString4;
                str8 = str16;
                transcriptionDao = transcriptionDao2;
                str5 = str18;
                str10 = strOptString3;
                coroutineSingletons = coroutineSingletons2;
                str6 = str17;
                num = num2;
                devicesDao = devicesDao2;
                j3 = j11;
                str13 = (String) obj;
                str9 = strOptString2;
                cVar = cVar2;
                long j47 = j13;
                filesDao2 = filesDao;
                str11 = strOptString;
                str12 = str15;
                recordingsDao = recordingsDao2;
                j9 = j47;
                str14 = str4;
                j10 = j;
                if (str13 != null) {
                    break;
                }
                kotlin.jvm.internal.h.d(str7);
                databaseMigration$insertRecordingFromH5$1.L$0 = bVar2;
                databaseMigration$insertRecordingFromH5$1.L$1 = cVar;
                databaseMigration$insertRecordingFromH5$1.L$2 = filesDao2;
                databaseMigration$insertRecordingFromH5$1.L$3 = recordingsDao;
                databaseMigration$insertRecordingFromH5$1.L$4 = transcriptionDao;
                databaseMigration$insertRecordingFromH5$1.L$5 = devicesDao;
                databaseMigration$insertRecordingFromH5$1.L$6 = str8;
                databaseMigration$insertRecordingFromH5$1.L$7 = num;
                databaseMigration$insertRecordingFromH5$1.L$8 = str11;
                databaseMigration$insertRecordingFromH5$1.L$9 = str14;
                databaseMigration$insertRecordingFromH5$1.L$10 = str6;
                databaseMigration$insertRecordingFromH5$1.L$11 = str12;
                databaseMigration$insertRecordingFromH5$1.L$12 = str9;
                databaseMigration$insertRecordingFromH5$1.L$13 = str10;
                databaseMigration$insertRecordingFromH5$1.L$14 = str5;
                str19 = str5;
                str20 = str7;
                databaseMigration$insertRecordingFromH5$1.L$15 = str20;
                cVar3 = cVar;
                num3 = num;
                databaseMigration$insertRecordingFromH5$1.J$0 = j3;
                databaseMigration$insertRecordingFromH5$1.I$0 = i3;
                databaseMigration$insertRecordingFromH5$1.J$1 = j9;
                j14 = j2;
                databaseMigration$insertRecordingFromH5$1.J$2 = j14;
                j15 = j10;
                databaseMigration$insertRecordingFromH5$1.J$3 = j15;
                databaseMigration$insertRecordingFromH5$1.label = 2;
                byMac = devicesDao.getByMac(str20, databaseMigration$insertRecordingFromH5$1);
                coroutineSingletons4 = coroutineSingletons;
                if (byMac == coroutineSingletons4) {
                    return coroutineSingletons4;
                }
                str21 = str8;
                j16 = j9;
                j17 = j3;
                j18 = j14;
                j19 = j15;
                obj2 = byMac;
                str22 = str6;
                str23 = str14;
                recordingsDao3 = recordingsDao;
                str24 = str12;
                str25 = str19;
                transcriptionDao3 = transcriptionDao;
                bVar3 = bVar2;
                str26 = str10;
                str27 = str20;
                cVar4 = cVar3;
                aVar = (p264v9.a) obj2;
                if (aVar != null) {
                    kotlin.jvm.internal.h.d(str25);
                    str34 = str23;
                    String str515 = str9;
                    CoroutineSingletons coroutineSingletons9 = coroutineSingletons4;
                    String str516 = str24;
                    int i18 = i3;
                    str35 = str21;
                    DevicesDao devicesDao6 = devicesDao;
                    Integer num12 = num3;
                    p264v9.a aVar4 = new p264v9.a(null, str25, str27, null, null, p281x9.h.f38438b, bVar3, 103);
                    databaseMigration$insertRecordingFromH5$1.L$0 = bVar3;
                    databaseMigration$insertRecordingFromH5$1.L$1 = cVar4;
                    databaseMigration$insertRecordingFromH5$1.L$2 = filesDao2;
                    databaseMigration$insertRecordingFromH5$1.L$3 = recordingsDao3;
                    databaseMigration$insertRecordingFromH5$1.L$4 = transcriptionDao3;
                    databaseMigration$insertRecordingFromH5$1.L$5 = str35;
                    databaseMigration$insertRecordingFromH5$1.L$6 = num12;
                    str11 = str11;
                    databaseMigration$insertRecordingFromH5$1.L$7 = str11;
                    databaseMigration$insertRecordingFromH5$1.L$8 = str36;
                    str37 = str22;
                    databaseMigration$insertRecordingFromH5$1.L$9 = str37;
                    str38 = str516;
                    databaseMigration$insertRecordingFromH5$1.L$10 = str38;
                    str39 = str515;
                    databaseMigration$insertRecordingFromH5$1.L$11 = str39;
                    str40 = str26;
                    databaseMigration$insertRecordingFromH5$1.L$12 = str40;
                    databaseMigration$insertRecordingFromH5$1.L$13 = null;
                    databaseMigration$insertRecordingFromH5$1.L$14 = null;
                    databaseMigration$insertRecordingFromH5$1.L$15 = null;
                    num5 = num12;
                    cVar5 = cVar4;
                    j22 = j17;
                    databaseMigration$insertRecordingFromH5$1.J$0 = j22;
                    i12 = i18;
                    databaseMigration$insertRecordingFromH5$1.I$0 = i12;
                    j23 = j16;
                    databaseMigration$insertRecordingFromH5$1.J$1 = j23;
                    long j314 = j18;
                    databaseMigration$insertRecordingFromH5$1.J$2 = j314;
                    j24 = j314;
                    long j315 = j19;
                    databaseMigration$insertRecordingFromH5$1.J$3 = j315;
                    j25 = j315;
                    databaseMigration$insertRecordingFromH5$1.label = 3;
                    objInsert = devicesDao6.insert(aVar4, databaseMigration$insertRecordingFromH5$1);
                    coroutineSingletons2 = coroutineSingletons9;
                    if (objInsert != coroutineSingletons2) {
                        str36 = str34;
                        cVar6 = cVar5;
                        j26 = j23;
                        filesDao3 = filesDao2;
                        j27 = j22;
                        recordingsDao4 = recordingsDao3;
                        long jLongValue3 = ((Number) objInsert).longValue();
                        bVar5 = bVar3;
                        recordingsDao3 = recordingsDao4;
                        filesDao2 = filesDao3;
                        cVar4 = cVar6;
                        j29 = j24;
                        j31 = j25;
                        j28 = jLongValue3;
                        str21 = str35;
                        str41 = str37;
                        str9 = str39;
                        str42 = str40;
                        num6 = num5;
                        j32 = j27;
                        j30 = j26;
                    }
                    str36 = str34;
                    return coroutineSingletons2;
                }
                long j316 = aVar.f37953a;
                str36 = str23;
                j28 = j316;
                bVar5 = bVar3;
                str38 = str24;
                str41 = str22;
                i12 = i3;
                j29 = j18;
                j30 = j16;
                coroutineSingletons2 = coroutineSingletons4;
                str42 = str26;
                num6 = num3;
                j31 = j19;
                j32 = j17;
                if (i12 == 1) {
                    a2 = uVar;
                } else if (i12 == 2) {
                    a2 = rVar;
                } else {
                    if (i12 != 3) {
                        throw new Exception(B.b(i12, str3));
                    }
                    a2 = vVar;
                }
                str3 = str3;
                filesEntity = new FilesEntity(null, str21, p.f38450a, a2, str41, j31, j28, new Long(j32), j30, null, bVar5, 513, null);
                String str517 = str21;
                long j317 = j30;
                CoroutineSingletons coroutineSingletons10 = coroutineSingletons2;
                bVar6 = bVar5;
                databaseMigration$insertRecordingFromH5$1.L$0 = bVar6;
                databaseMigration$insertRecordingFromH5$1.L$1 = cVar4;
                databaseMigration$insertRecordingFromH5$1.L$2 = recordingsDao3;
                databaseMigration$insertRecordingFromH5$1.L$3 = transcriptionDao3;
                databaseMigration$insertRecordingFromH5$1.L$4 = str517;
                databaseMigration$insertRecordingFromH5$1.L$5 = num6;
                databaseMigration$insertRecordingFromH5$1.L$6 = str11;
                databaseMigration$insertRecordingFromH5$1.L$7 = str36;
                databaseMigration$insertRecordingFromH5$1.L$8 = str38;
                databaseMigration$insertRecordingFromH5$1.L$9 = str9;
                databaseMigration$insertRecordingFromH5$1.L$10 = str42;
                databaseMigration$insertRecordingFromH5$1.L$11 = filesEntity;
                str43 = str517;
                databaseMigration$insertRecordingFromH5$1.L$12 = f27568a;
                databaseMigration$insertRecordingFromH5$1.L$13 = null;
                databaseMigration$insertRecordingFromH5$1.L$14 = null;
                databaseMigration$insertRecordingFromH5$1.L$15 = null;
                databaseMigration$insertRecordingFromH5$1.J$0 = j32;
                databaseMigration$insertRecordingFromH5$1.I$0 = i12;
                cVar7 = cVar4;
                databaseMigration$insertRecordingFromH5$1.J$1 = j317;
                j33 = j317;
                long j48 = j29;
                databaseMigration$insertRecordingFromH5$1.J$2 = j48;
                j34 = j48;
                databaseMigration$insertRecordingFromH5$1.label = 4;
                objInsert = filesDao2.insert(filesEntity, databaseMigration$insertRecordingFromH5$1);
                coroutineSingletons3 = coroutineSingletons10;
                if (objInsert == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                recordingsDao5 = recordingsDao3;
                num7 = num6;
                j35 = j32;
                str44 = str42;
                filesEntity2 = filesEntity;
                Object obj5 = objInsert;
                String str518 = str43;
                ((Number) obj5).longValue();
                String id4 = filesEntity2.getId();
                boolean z12 = com.ugreen.common.l.f27667a;
                Log.d("DatabaseMigration", "  ✓ 创建 file: originId=" + j35 + ", name=" + str518);
                recordingsDao = recordingsDao5;
                num4 = num7;
                bVar4 = bVar6;
                str31 = str38;
                i11 = i12;
                transcriptionDao4 = transcriptionDao3;
                cVar = cVar7;
                j20 = j33;
                str29 = str9;
                str30 = str44;
                str28 = str36;
                j21 = j34;
                str33 = id4;
                str32 = str11;
                cVar.getClass();
                kotlin.jvm.internal.h.g(str33, "<set-?>");
                cVar.f27566a = str33;
                if (i11 != 1) {
                    wVar = uVar;
                } else if (i11 != 2) {
                    wVar = rVar;
                } else {
                    if (i11 == 3) {
                        throw new Exception(B.b(i11, str3));
                    }
                    wVar = vVar;
                }
                String str519 = str33;
                RecordingsEntity recordingsEntity3 = new RecordingsEntity(0L, null, str519, null, null, wVar, num4, j20, j21, bVar4, 27, null);
                str45 = str519;
                bVar7 = bVar4;
                databaseMigration$insertRecordingFromH5$1.L$0 = bVar7;
                databaseMigration$insertRecordingFromH5$1.L$1 = cVar;
                databaseMigration$insertRecordingFromH5$1.L$2 = transcriptionDao4;
                databaseMigration$insertRecordingFromH5$1.L$3 = str32;
                databaseMigration$insertRecordingFromH5$1.L$4 = str28;
                databaseMigration$insertRecordingFromH5$1.L$5 = str31;
                databaseMigration$insertRecordingFromH5$1.L$6 = str29;
                databaseMigration$insertRecordingFromH5$1.L$7 = str30;
                databaseMigration$insertRecordingFromH5$1.L$8 = str45;
                databaseMigration$insertRecordingFromH5$1.L$9 = cVar;
                databaseMigration$insertRecordingFromH5$1.L$10 = null;
                databaseMigration$insertRecordingFromH5$1.L$11 = null;
                databaseMigration$insertRecordingFromH5$1.L$12 = null;
                databaseMigration$insertRecordingFromH5$1.L$13 = null;
                databaseMigration$insertRecordingFromH5$1.L$14 = null;
                databaseMigration$insertRecordingFromH5$1.L$15 = null;
                databaseMigration$insertRecordingFromH5$1.label = 5;
                objInsert = recordingsDao.insert(recordingsEntity3, databaseMigration$insertRecordingFromH5$1);
                if (objInsert == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                cVar8 = cVar;
                String str5110 = str45;
                str46 = str30;
                str47 = str29;
                str48 = str31;
                str49 = str28;
                str50 = str32;
                p281x9.b bVar11 = bVar7;
                cVar.f27567b = ((Number) objInsert).longValue();
                if (str48 != null) {
                }
                TranscriptionEntity transcriptionEntity3 = new TranscriptionEntity(0L, str5110, cVar8.f27567b, null, str48, str50, str49, null, null, null, 0, str47, str46, bVar11, 0L, 0L, false, 0L, 247689, null);
                databaseMigration$insertRecordingFromH5$1.L$0 = cVar8;
                databaseMigration$insertRecordingFromH5$1.L$1 = cVar8;
                databaseMigration$insertRecordingFromH5$1.L$2 = null;
                databaseMigration$insertRecordingFromH5$1.L$3 = null;
                databaseMigration$insertRecordingFromH5$1.L$4 = null;
                databaseMigration$insertRecordingFromH5$1.L$5 = null;
                databaseMigration$insertRecordingFromH5$1.L$6 = null;
                databaseMigration$insertRecordingFromH5$1.L$7 = null;
                databaseMigration$insertRecordingFromH5$1.L$8 = null;
                databaseMigration$insertRecordingFromH5$1.L$9 = null;
                databaseMigration$insertRecordingFromH5$1.label = 6;
                objInsert = transcriptionDao4.insertAndRemoveByFileId(transcriptionEntity3, databaseMigration$insertRecordingFromH5$1);
                if (objInsert == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                cVar9 = cVar8;
                cVar10 = cVar9;
                cVar9.c = ((Number) objInsert).longValue();
                return cVar10;
            case 2:
                uVar = uVar2;
                long j49 = databaseMigration$insertRecordingFromH5$1.J$3;
                long j50 = databaseMigration$insertRecordingFromH5$1.J$2;
                long j51 = databaseMigration$insertRecordingFromH5$1.J$1;
                int i19 = databaseMigration$insertRecordingFromH5$1.I$0;
                long j52 = databaseMigration$insertRecordingFromH5$1.J$0;
                String str66 = (String) databaseMigration$insertRecordingFromH5$1.L$15;
                String str67 = (String) databaseMigration$insertRecordingFromH5$1.L$14;
                String str68 = (String) databaseMigration$insertRecordingFromH5$1.L$13;
                String str69 = (String) databaseMigration$insertRecordingFromH5$1.L$12;
                str24 = (String) databaseMigration$insertRecordingFromH5$1.L$11;
                str22 = (String) databaseMigration$insertRecordingFromH5$1.L$10;
                String str70 = (String) databaseMigration$insertRecordingFromH5$1.L$9;
                String str71 = (String) databaseMigration$insertRecordingFromH5$1.L$8;
                Integer num13 = (Integer) databaseMigration$insertRecordingFromH5$1.L$7;
                str21 = (String) databaseMigration$insertRecordingFromH5$1.L$6;
                DevicesDao devicesDao7 = (DevicesDao) databaseMigration$insertRecordingFromH5$1.L$5;
                TranscriptionDao transcriptionDao6 = (TranscriptionDao) databaseMigration$insertRecordingFromH5$1.L$4;
                RecordingsDao recordingsDao7 = (RecordingsDao) databaseMigration$insertRecordingFromH5$1.L$3;
                FilesDao filesDao5 = (FilesDao) databaseMigration$insertRecordingFromH5$1.L$2;
                c cVar12 = (c) databaseMigration$insertRecordingFromH5$1.L$1;
                p281x9.b bVar12 = (p281x9.b) databaseMigration$insertRecordingFromH5$1.L$0;
                kotlin.f.b(objInsert);
                j19 = j49;
                j18 = j50;
                j16 = j51;
                j17 = j52;
                str23 = str70;
                str11 = str71;
                transcriptionDao3 = transcriptionDao6;
                recordingsDao3 = recordingsDao7;
                filesDao2 = filesDao5;
                str9 = str69;
                bVar3 = bVar12;
                obj2 = objInsert;
                vVar = vVar2;
                i3 = i19;
                num3 = num13;
                devicesDao = devicesDao7;
                cVar4 = cVar12;
                str26 = str68;
                rVar = rVar2;
                str3 = "unknow migrate type：";
                str27 = str66;
                str25 = str67;
                aVar = (p264v9.a) obj2;
                if (aVar != null) {
                    kotlin.jvm.internal.h.d(str25);
                    str34 = str23;
                    String str5111 = str9;
                    CoroutineSingletons coroutineSingletons11 = coroutineSingletons4;
                    String str5112 = str24;
                    int i110 = i3;
                    str35 = str21;
                    DevicesDao devicesDao8 = devicesDao;
                    Integer num14 = num3;
                    p264v9.a aVar5 = new p264v9.a(null, str25, str27, null, null, p281x9.h.f38438b, bVar3, 103);
                    databaseMigration$insertRecordingFromH5$1.L$0 = bVar3;
                    databaseMigration$insertRecordingFromH5$1.L$1 = cVar4;
                    databaseMigration$insertRecordingFromH5$1.L$2 = filesDao2;
                    databaseMigration$insertRecordingFromH5$1.L$3 = recordingsDao3;
                    databaseMigration$insertRecordingFromH5$1.L$4 = transcriptionDao3;
                    databaseMigration$insertRecordingFromH5$1.L$5 = str35;
                    databaseMigration$insertRecordingFromH5$1.L$6 = num14;
                    str11 = str11;
                    databaseMigration$insertRecordingFromH5$1.L$7 = str11;
                    databaseMigration$insertRecordingFromH5$1.L$8 = str36;
                    str37 = str22;
                    databaseMigration$insertRecordingFromH5$1.L$9 = str37;
                    str38 = str5112;
                    databaseMigration$insertRecordingFromH5$1.L$10 = str38;
                    str39 = str5111;
                    databaseMigration$insertRecordingFromH5$1.L$11 = str39;
                    str40 = str26;
                    databaseMigration$insertRecordingFromH5$1.L$12 = str40;
                    databaseMigration$insertRecordingFromH5$1.L$13 = null;
                    databaseMigration$insertRecordingFromH5$1.L$14 = null;
                    databaseMigration$insertRecordingFromH5$1.L$15 = null;
                    num5 = num14;
                    cVar5 = cVar4;
                    j22 = j17;
                    databaseMigration$insertRecordingFromH5$1.J$0 = j22;
                    i12 = i110;
                    databaseMigration$insertRecordingFromH5$1.I$0 = i12;
                    j23 = j16;
                    databaseMigration$insertRecordingFromH5$1.J$1 = j23;
                    long j318 = j18;
                    databaseMigration$insertRecordingFromH5$1.J$2 = j318;
                    j24 = j318;
                    long j319 = j19;
                    databaseMigration$insertRecordingFromH5$1.J$3 = j319;
                    j25 = j319;
                    databaseMigration$insertRecordingFromH5$1.label = 3;
                    objInsert = devicesDao8.insert(aVar5, databaseMigration$insertRecordingFromH5$1);
                    coroutineSingletons2 = coroutineSingletons11;
                    if (objInsert != coroutineSingletons2) {
                        str36 = str34;
                        cVar6 = cVar5;
                        j26 = j23;
                        filesDao3 = filesDao2;
                        j27 = j22;
                        recordingsDao4 = recordingsDao3;
                        long jLongValue4 = ((Number) objInsert).longValue();
                        bVar5 = bVar3;
                        recordingsDao3 = recordingsDao4;
                        filesDao2 = filesDao3;
                        cVar4 = cVar6;
                        j29 = j24;
                        j31 = j25;
                        j28 = jLongValue4;
                        str21 = str35;
                        str41 = str37;
                        str9 = str39;
                        str42 = str40;
                        num6 = num5;
                        j32 = j27;
                        j30 = j26;
                    }
                    str36 = str34;
                    return coroutineSingletons2;
                }
                long j3110 = aVar.f37953a;
                str36 = str23;
                j28 = j3110;
                bVar5 = bVar3;
                str38 = str24;
                str41 = str22;
                i12 = i3;
                j29 = j18;
                j30 = j16;
                coroutineSingletons2 = coroutineSingletons4;
                str42 = str26;
                num6 = num3;
                j31 = j19;
                j32 = j17;
                if (i12 == 1) {
                    a2 = uVar;
                } else if (i12 == 2) {
                    a2 = rVar;
                } else {
                    if (i12 != 3) {
                        throw new Exception(B.b(i12, str3));
                    }
                    a2 = vVar;
                }
                str3 = str3;
                filesEntity = new FilesEntity(null, str21, p.f38450a, a2, str41, j31, j28, new Long(j32), j30, null, bVar5, 513, null);
                String str5113 = str21;
                long j3111 = j30;
                CoroutineSingletons coroutineSingletons12 = coroutineSingletons2;
                bVar6 = bVar5;
                databaseMigration$insertRecordingFromH5$1.L$0 = bVar6;
                databaseMigration$insertRecordingFromH5$1.L$1 = cVar4;
                databaseMigration$insertRecordingFromH5$1.L$2 = recordingsDao3;
                databaseMigration$insertRecordingFromH5$1.L$3 = transcriptionDao3;
                databaseMigration$insertRecordingFromH5$1.L$4 = str5113;
                databaseMigration$insertRecordingFromH5$1.L$5 = num6;
                databaseMigration$insertRecordingFromH5$1.L$6 = str11;
                databaseMigration$insertRecordingFromH5$1.L$7 = str36;
                databaseMigration$insertRecordingFromH5$1.L$8 = str38;
                databaseMigration$insertRecordingFromH5$1.L$9 = str9;
                databaseMigration$insertRecordingFromH5$1.L$10 = str42;
                databaseMigration$insertRecordingFromH5$1.L$11 = filesEntity;
                str43 = str5113;
                databaseMigration$insertRecordingFromH5$1.L$12 = f27568a;
                databaseMigration$insertRecordingFromH5$1.L$13 = null;
                databaseMigration$insertRecordingFromH5$1.L$14 = null;
                databaseMigration$insertRecordingFromH5$1.L$15 = null;
                databaseMigration$insertRecordingFromH5$1.J$0 = j32;
                databaseMigration$insertRecordingFromH5$1.I$0 = i12;
                cVar7 = cVar4;
                databaseMigration$insertRecordingFromH5$1.J$1 = j3111;
                j33 = j3111;
                long j410 = j29;
                databaseMigration$insertRecordingFromH5$1.J$2 = j410;
                j34 = j410;
                databaseMigration$insertRecordingFromH5$1.label = 4;
                objInsert = filesDao2.insert(filesEntity, databaseMigration$insertRecordingFromH5$1);
                coroutineSingletons3 = coroutineSingletons12;
                if (objInsert == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                recordingsDao5 = recordingsDao3;
                num7 = num6;
                j35 = j32;
                str44 = str42;
                filesEntity2 = filesEntity;
                Object obj6 = objInsert;
                String str5114 = str43;
                ((Number) obj6).longValue();
                String id5 = filesEntity2.getId();
                boolean z13 = com.ugreen.common.l.f27667a;
                Log.d("DatabaseMigration", "  ✓ 创建 file: originId=" + j35 + ", name=" + str5114);
                recordingsDao = recordingsDao5;
                num4 = num7;
                bVar4 = bVar6;
                str31 = str38;
                i11 = i12;
                transcriptionDao4 = transcriptionDao3;
                cVar = cVar7;
                j20 = j33;
                str29 = str9;
                str30 = str44;
                str28 = str36;
                j21 = j34;
                str33 = id5;
                str32 = str11;
                cVar.getClass();
                kotlin.jvm.internal.h.g(str33, "<set-?>");
                cVar.f27566a = str33;
                if (i11 != 1) {
                    wVar = uVar;
                } else if (i11 != 2) {
                    wVar = rVar;
                } else {
                    if (i11 == 3) {
                        throw new Exception(B.b(i11, str3));
                    }
                    wVar = vVar;
                }
                String str5115 = str33;
                RecordingsEntity recordingsEntity4 = new RecordingsEntity(0L, null, str5115, null, null, wVar, num4, j20, j21, bVar4, 27, null);
                str45 = str5115;
                bVar7 = bVar4;
                databaseMigration$insertRecordingFromH5$1.L$0 = bVar7;
                databaseMigration$insertRecordingFromH5$1.L$1 = cVar;
                databaseMigration$insertRecordingFromH5$1.L$2 = transcriptionDao4;
                databaseMigration$insertRecordingFromH5$1.L$3 = str32;
                databaseMigration$insertRecordingFromH5$1.L$4 = str28;
                databaseMigration$insertRecordingFromH5$1.L$5 = str31;
                databaseMigration$insertRecordingFromH5$1.L$6 = str29;
                databaseMigration$insertRecordingFromH5$1.L$7 = str30;
                databaseMigration$insertRecordingFromH5$1.L$8 = str45;
                databaseMigration$insertRecordingFromH5$1.L$9 = cVar;
                databaseMigration$insertRecordingFromH5$1.L$10 = null;
                databaseMigration$insertRecordingFromH5$1.L$11 = null;
                databaseMigration$insertRecordingFromH5$1.L$12 = null;
                databaseMigration$insertRecordingFromH5$1.L$13 = null;
                databaseMigration$insertRecordingFromH5$1.L$14 = null;
                databaseMigration$insertRecordingFromH5$1.L$15 = null;
                databaseMigration$insertRecordingFromH5$1.label = 5;
                objInsert = recordingsDao.insert(recordingsEntity4, databaseMigration$insertRecordingFromH5$1);
                if (objInsert == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                cVar8 = cVar;
                String str5116 = str45;
                str46 = str30;
                str47 = str29;
                str48 = str31;
                str49 = str28;
                str50 = str32;
                p281x9.b bVar13 = bVar7;
                cVar.f27567b = ((Number) objInsert).longValue();
                if (str48 != null) {
                }
                TranscriptionEntity transcriptionEntity4 = new TranscriptionEntity(0L, str5116, cVar8.f27567b, null, str48, str50, str49, null, null, null, 0, str47, str46, bVar13, 0L, 0L, false, 0L, 247689, null);
                databaseMigration$insertRecordingFromH5$1.L$0 = cVar8;
                databaseMigration$insertRecordingFromH5$1.L$1 = cVar8;
                databaseMigration$insertRecordingFromH5$1.L$2 = null;
                databaseMigration$insertRecordingFromH5$1.L$3 = null;
                databaseMigration$insertRecordingFromH5$1.L$4 = null;
                databaseMigration$insertRecordingFromH5$1.L$5 = null;
                databaseMigration$insertRecordingFromH5$1.L$6 = null;
                databaseMigration$insertRecordingFromH5$1.L$7 = null;
                databaseMigration$insertRecordingFromH5$1.L$8 = null;
                databaseMigration$insertRecordingFromH5$1.L$9 = null;
                databaseMigration$insertRecordingFromH5$1.label = 6;
                objInsert = transcriptionDao4.insertAndRemoveByFileId(transcriptionEntity4, databaseMigration$insertRecordingFromH5$1);
                if (objInsert == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                cVar9 = cVar8;
                cVar10 = cVar9;
                cVar9.c = ((Number) objInsert).longValue();
                return cVar10;
            case 3:
                uVar = uVar2;
                long j53 = databaseMigration$insertRecordingFromH5$1.J$3;
                long j54 = databaseMigration$insertRecordingFromH5$1.J$2;
                long j55 = databaseMigration$insertRecordingFromH5$1.J$1;
                int i20 = databaseMigration$insertRecordingFromH5$1.I$0;
                long j56 = databaseMigration$insertRecordingFromH5$1.J$0;
                String str72 = (String) databaseMigration$insertRecordingFromH5$1.L$12;
                String str73 = (String) databaseMigration$insertRecordingFromH5$1.L$11;
                String str74 = (String) databaseMigration$insertRecordingFromH5$1.L$10;
                String str75 = (String) databaseMigration$insertRecordingFromH5$1.L$9;
                String str76 = (String) databaseMigration$insertRecordingFromH5$1.L$8;
                String str77 = (String) databaseMigration$insertRecordingFromH5$1.L$7;
                Integer num15 = (Integer) databaseMigration$insertRecordingFromH5$1.L$6;
                String str78 = (String) databaseMigration$insertRecordingFromH5$1.L$5;
                TranscriptionDao transcriptionDao7 = (TranscriptionDao) databaseMigration$insertRecordingFromH5$1.L$4;
                recordingsDao4 = (RecordingsDao) databaseMigration$insertRecordingFromH5$1.L$3;
                filesDao3 = (FilesDao) databaseMigration$insertRecordingFromH5$1.L$2;
                cVar6 = (c) databaseMigration$insertRecordingFromH5$1.L$1;
                p281x9.b bVar14 = (p281x9.b) databaseMigration$insertRecordingFromH5$1.L$0;
                kotlin.f.b(objInsert);
                str38 = str74;
                rVar = rVar2;
                j25 = j53;
                j24 = j54;
                j27 = j56;
                i12 = i20;
                str36 = str76;
                transcriptionDao3 = transcriptionDao7;
                str37 = str75;
                coroutineSingletons2 = coroutineSingletons4;
                str3 = "unknow migrate type：";
                str35 = str78;
                str39 = str73;
                num5 = num15;
                vVar = vVar2;
                str40 = str72;
                bVar3 = bVar14;
                str11 = str77;
                j26 = j55;
                long jLongValue5 = ((Number) objInsert).longValue();
                bVar5 = bVar3;
                recordingsDao3 = recordingsDao4;
                filesDao2 = filesDao3;
                cVar4 = cVar6;
                j29 = j24;
                j31 = j25;
                j28 = jLongValue5;
                str21 = str35;
                str41 = str37;
                str9 = str39;
                str42 = str40;
                num6 = num5;
                j32 = j27;
                j30 = j26;
                if (i12 == 1) {
                    a2 = uVar;
                } else if (i12 == 2) {
                    a2 = rVar;
                } else {
                    if (i12 != 3) {
                        throw new Exception(B.b(i12, str3));
                    }
                    a2 = vVar;
                }
                str3 = str3;
                filesEntity = new FilesEntity(null, str21, p.f38450a, a2, str41, j31, j28, new Long(j32), j30, null, bVar5, 513, null);
                String str5117 = str21;
                long j3112 = j30;
                CoroutineSingletons coroutineSingletons13 = coroutineSingletons2;
                bVar6 = bVar5;
                databaseMigration$insertRecordingFromH5$1.L$0 = bVar6;
                databaseMigration$insertRecordingFromH5$1.L$1 = cVar4;
                databaseMigration$insertRecordingFromH5$1.L$2 = recordingsDao3;
                databaseMigration$insertRecordingFromH5$1.L$3 = transcriptionDao3;
                databaseMigration$insertRecordingFromH5$1.L$4 = str5117;
                databaseMigration$insertRecordingFromH5$1.L$5 = num6;
                databaseMigration$insertRecordingFromH5$1.L$6 = str11;
                databaseMigration$insertRecordingFromH5$1.L$7 = str36;
                databaseMigration$insertRecordingFromH5$1.L$8 = str38;
                databaseMigration$insertRecordingFromH5$1.L$9 = str9;
                databaseMigration$insertRecordingFromH5$1.L$10 = str42;
                databaseMigration$insertRecordingFromH5$1.L$11 = filesEntity;
                str43 = str5117;
                databaseMigration$insertRecordingFromH5$1.L$12 = f27568a;
                databaseMigration$insertRecordingFromH5$1.L$13 = null;
                databaseMigration$insertRecordingFromH5$1.L$14 = null;
                databaseMigration$insertRecordingFromH5$1.L$15 = null;
                databaseMigration$insertRecordingFromH5$1.J$0 = j32;
                databaseMigration$insertRecordingFromH5$1.I$0 = i12;
                cVar7 = cVar4;
                databaseMigration$insertRecordingFromH5$1.J$1 = j3112;
                j33 = j3112;
                long j411 = j29;
                databaseMigration$insertRecordingFromH5$1.J$2 = j411;
                j34 = j411;
                databaseMigration$insertRecordingFromH5$1.label = 4;
                objInsert = filesDao2.insert(filesEntity, databaseMigration$insertRecordingFromH5$1);
                coroutineSingletons3 = coroutineSingletons13;
                if (objInsert == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                recordingsDao5 = recordingsDao3;
                num7 = num6;
                j35 = j32;
                str44 = str42;
                filesEntity2 = filesEntity;
                Object obj7 = objInsert;
                String str5118 = str43;
                ((Number) obj7).longValue();
                String id6 = filesEntity2.getId();
                boolean z14 = com.ugreen.common.l.f27667a;
                Log.d("DatabaseMigration", "  ✓ 创建 file: originId=" + j35 + ", name=" + str5118);
                recordingsDao = recordingsDao5;
                num4 = num7;
                bVar4 = bVar6;
                str31 = str38;
                i11 = i12;
                transcriptionDao4 = transcriptionDao3;
                cVar = cVar7;
                j20 = j33;
                str29 = str9;
                str30 = str44;
                str28 = str36;
                j21 = j34;
                str33 = id6;
                str32 = str11;
                cVar.getClass();
                kotlin.jvm.internal.h.g(str33, "<set-?>");
                cVar.f27566a = str33;
                if (i11 != 1) {
                    wVar = uVar;
                } else if (i11 != 2) {
                    wVar = rVar;
                } else {
                    if (i11 == 3) {
                        throw new Exception(B.b(i11, str3));
                    }
                    wVar = vVar;
                }
                String str5119 = str33;
                RecordingsEntity recordingsEntity5 = new RecordingsEntity(0L, null, str5119, null, null, wVar, num4, j20, j21, bVar4, 27, null);
                str45 = str5119;
                bVar7 = bVar4;
                databaseMigration$insertRecordingFromH5$1.L$0 = bVar7;
                databaseMigration$insertRecordingFromH5$1.L$1 = cVar;
                databaseMigration$insertRecordingFromH5$1.L$2 = transcriptionDao4;
                databaseMigration$insertRecordingFromH5$1.L$3 = str32;
                databaseMigration$insertRecordingFromH5$1.L$4 = str28;
                databaseMigration$insertRecordingFromH5$1.L$5 = str31;
                databaseMigration$insertRecordingFromH5$1.L$6 = str29;
                databaseMigration$insertRecordingFromH5$1.L$7 = str30;
                databaseMigration$insertRecordingFromH5$1.L$8 = str45;
                databaseMigration$insertRecordingFromH5$1.L$9 = cVar;
                databaseMigration$insertRecordingFromH5$1.L$10 = null;
                databaseMigration$insertRecordingFromH5$1.L$11 = null;
                databaseMigration$insertRecordingFromH5$1.L$12 = null;
                databaseMigration$insertRecordingFromH5$1.L$13 = null;
                databaseMigration$insertRecordingFromH5$1.L$14 = null;
                databaseMigration$insertRecordingFromH5$1.L$15 = null;
                databaseMigration$insertRecordingFromH5$1.label = 5;
                objInsert = recordingsDao.insert(recordingsEntity5, databaseMigration$insertRecordingFromH5$1);
                if (objInsert == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                cVar8 = cVar;
                String str51110 = str45;
                str46 = str30;
                str47 = str29;
                str48 = str31;
                str49 = str28;
                str50 = str32;
                p281x9.b bVar15 = bVar7;
                cVar.f27567b = ((Number) objInsert).longValue();
                if (str48 != null) {
                }
                TranscriptionEntity transcriptionEntity5 = new TranscriptionEntity(0L, str51110, cVar8.f27567b, null, str48, str50, str49, null, null, null, 0, str47, str46, bVar15, 0L, 0L, false, 0L, 247689, null);
                databaseMigration$insertRecordingFromH5$1.L$0 = cVar8;
                databaseMigration$insertRecordingFromH5$1.L$1 = cVar8;
                databaseMigration$insertRecordingFromH5$1.L$2 = null;
                databaseMigration$insertRecordingFromH5$1.L$3 = null;
                databaseMigration$insertRecordingFromH5$1.L$4 = null;
                databaseMigration$insertRecordingFromH5$1.L$5 = null;
                databaseMigration$insertRecordingFromH5$1.L$6 = null;
                databaseMigration$insertRecordingFromH5$1.L$7 = null;
                databaseMigration$insertRecordingFromH5$1.L$8 = null;
                databaseMigration$insertRecordingFromH5$1.L$9 = null;
                databaseMigration$insertRecordingFromH5$1.label = 6;
                objInsert = transcriptionDao4.insertAndRemoveByFileId(transcriptionEntity5, databaseMigration$insertRecordingFromH5$1);
                if (objInsert == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                cVar9 = cVar8;
                cVar10 = cVar9;
                cVar9.c = ((Number) objInsert).longValue();
                return cVar10;
            case 4:
                long j57 = databaseMigration$insertRecordingFromH5$1.J$2;
                long j58 = databaseMigration$insertRecordingFromH5$1.J$1;
                int i21 = databaseMigration$insertRecordingFromH5$1.I$0;
                uVar = uVar2;
                long j59 = databaseMigration$insertRecordingFromH5$1.J$0;
                filesEntity2 = (FilesEntity) databaseMigration$insertRecordingFromH5$1.L$11;
                String str79 = (String) databaseMigration$insertRecordingFromH5$1.L$10;
                String str80 = (String) databaseMigration$insertRecordingFromH5$1.L$9;
                String str81 = (String) databaseMigration$insertRecordingFromH5$1.L$8;
                String str82 = (String) databaseMigration$insertRecordingFromH5$1.L$7;
                String str83 = (String) databaseMigration$insertRecordingFromH5$1.L$6;
                Integer num16 = (Integer) databaseMigration$insertRecordingFromH5$1.L$5;
                str43 = (String) databaseMigration$insertRecordingFromH5$1.L$4;
                TranscriptionDao transcriptionDao8 = (TranscriptionDao) databaseMigration$insertRecordingFromH5$1.L$3;
                RecordingsDao recordingsDao8 = (RecordingsDao) databaseMigration$insertRecordingFromH5$1.L$2;
                c cVar13 = (c) databaseMigration$insertRecordingFromH5$1.L$1;
                p281x9.b bVar16 = (p281x9.b) databaseMigration$insertRecordingFromH5$1.L$0;
                kotlin.f.b(objInsert);
                bVar6 = bVar16;
                coroutineSingletons3 = coroutineSingletons4;
                j35 = j59;
                str38 = str81;
                rVar = rVar2;
                str9 = str80;
                j33 = j58;
                j34 = j57;
                num7 = num16;
                transcriptionDao3 = transcriptionDao8;
                i12 = i21;
                str36 = str82;
                vVar = vVar2;
                str44 = str79;
                str11 = str83;
                recordingsDao5 = recordingsDao8;
                cVar7 = cVar13;
                str3 = "unknow migrate type：";
                Object obj8 = objInsert;
                String str51111 = str43;
                ((Number) obj8).longValue();
                String id7 = filesEntity2.getId();
                boolean z15 = com.ugreen.common.l.f27667a;
                Log.d("DatabaseMigration", "  ✓ 创建 file: originId=" + j35 + ", name=" + str51111);
                recordingsDao = recordingsDao5;
                num4 = num7;
                bVar4 = bVar6;
                str31 = str38;
                i11 = i12;
                transcriptionDao4 = transcriptionDao3;
                cVar = cVar7;
                j20 = j33;
                str29 = str9;
                str30 = str44;
                str28 = str36;
                j21 = j34;
                str33 = id7;
                str32 = str11;
                cVar.getClass();
                kotlin.jvm.internal.h.g(str33, "<set-?>");
                cVar.f27566a = str33;
                if (i11 != 1) {
                    wVar = uVar;
                } else if (i11 != 2) {
                    wVar = rVar;
                } else {
                    if (i11 == 3) {
                        throw new Exception(B.b(i11, str3));
                    }
                    wVar = vVar;
                }
                String str51112 = str33;
                RecordingsEntity recordingsEntity6 = new RecordingsEntity(0L, null, str51112, null, null, wVar, num4, j20, j21, bVar4, 27, null);
                str45 = str51112;
                bVar7 = bVar4;
                databaseMigration$insertRecordingFromH5$1.L$0 = bVar7;
                databaseMigration$insertRecordingFromH5$1.L$1 = cVar;
                databaseMigration$insertRecordingFromH5$1.L$2 = transcriptionDao4;
                databaseMigration$insertRecordingFromH5$1.L$3 = str32;
                databaseMigration$insertRecordingFromH5$1.L$4 = str28;
                databaseMigration$insertRecordingFromH5$1.L$5 = str31;
                databaseMigration$insertRecordingFromH5$1.L$6 = str29;
                databaseMigration$insertRecordingFromH5$1.L$7 = str30;
                databaseMigration$insertRecordingFromH5$1.L$8 = str45;
                databaseMigration$insertRecordingFromH5$1.L$9 = cVar;
                databaseMigration$insertRecordingFromH5$1.L$10 = null;
                databaseMigration$insertRecordingFromH5$1.L$11 = null;
                databaseMigration$insertRecordingFromH5$1.L$12 = null;
                databaseMigration$insertRecordingFromH5$1.L$13 = null;
                databaseMigration$insertRecordingFromH5$1.L$14 = null;
                databaseMigration$insertRecordingFromH5$1.L$15 = null;
                databaseMigration$insertRecordingFromH5$1.label = 5;
                objInsert = recordingsDao.insert(recordingsEntity6, databaseMigration$insertRecordingFromH5$1);
                if (objInsert == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                cVar8 = cVar;
                String str51113 = str45;
                str46 = str30;
                str47 = str29;
                str48 = str31;
                str49 = str28;
                str50 = str32;
                p281x9.b bVar17 = bVar7;
                cVar.f27567b = ((Number) objInsert).longValue();
                if (str48 != null) {
                }
                TranscriptionEntity transcriptionEntity6 = new TranscriptionEntity(0L, str51113, cVar8.f27567b, null, str48, str50, str49, null, null, null, 0, str47, str46, bVar17, 0L, 0L, false, 0L, 247689, null);
                databaseMigration$insertRecordingFromH5$1.L$0 = cVar8;
                databaseMigration$insertRecordingFromH5$1.L$1 = cVar8;
                databaseMigration$insertRecordingFromH5$1.L$2 = null;
                databaseMigration$insertRecordingFromH5$1.L$3 = null;
                databaseMigration$insertRecordingFromH5$1.L$4 = null;
                databaseMigration$insertRecordingFromH5$1.L$5 = null;
                databaseMigration$insertRecordingFromH5$1.L$6 = null;
                databaseMigration$insertRecordingFromH5$1.L$7 = null;
                databaseMigration$insertRecordingFromH5$1.L$8 = null;
                databaseMigration$insertRecordingFromH5$1.L$9 = null;
                databaseMigration$insertRecordingFromH5$1.label = 6;
                objInsert = transcriptionDao4.insertAndRemoveByFileId(transcriptionEntity6, databaseMigration$insertRecordingFromH5$1);
                if (objInsert == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                cVar9 = cVar8;
                cVar10 = cVar9;
                cVar9.c = ((Number) objInsert).longValue();
                return cVar10;
            case 5:
                c cVar14 = (c) databaseMigration$insertRecordingFromH5$1.L$9;
                str45 = (String) databaseMigration$insertRecordingFromH5$1.L$8;
                str30 = (String) databaseMigration$insertRecordingFromH5$1.L$7;
                str29 = (String) databaseMigration$insertRecordingFromH5$1.L$6;
                str31 = (String) databaseMigration$insertRecordingFromH5$1.L$5;
                str28 = (String) databaseMigration$insertRecordingFromH5$1.L$4;
                str32 = (String) databaseMigration$insertRecordingFromH5$1.L$3;
                transcriptionDao4 = (TranscriptionDao) databaseMigration$insertRecordingFromH5$1.L$2;
                cVar8 = (c) databaseMigration$insertRecordingFromH5$1.L$1;
                bVar7 = (p281x9.b) databaseMigration$insertRecordingFromH5$1.L$0;
                kotlin.f.b(objInsert);
                cVar = cVar14;
                coroutineSingletons3 = coroutineSingletons4;
                String str51114 = str45;
                str46 = str30;
                str47 = str29;
                str48 = str31;
                str49 = str28;
                str50 = str32;
                p281x9.b bVar18 = bVar7;
                cVar.f27567b = ((Number) objInsert).longValue();
                if (str48 != null) {
                }
                TranscriptionEntity transcriptionEntity7 = new TranscriptionEntity(0L, str51114, cVar8.f27567b, null, str48, str50, str49, null, null, null, 0, str47, str46, bVar18, 0L, 0L, false, 0L, 247689, null);
                databaseMigration$insertRecordingFromH5$1.L$0 = cVar8;
                databaseMigration$insertRecordingFromH5$1.L$1 = cVar8;
                databaseMigration$insertRecordingFromH5$1.L$2 = null;
                databaseMigration$insertRecordingFromH5$1.L$3 = null;
                databaseMigration$insertRecordingFromH5$1.L$4 = null;
                databaseMigration$insertRecordingFromH5$1.L$5 = null;
                databaseMigration$insertRecordingFromH5$1.L$6 = null;
                databaseMigration$insertRecordingFromH5$1.L$7 = null;
                databaseMigration$insertRecordingFromH5$1.L$8 = null;
                databaseMigration$insertRecordingFromH5$1.L$9 = null;
                databaseMigration$insertRecordingFromH5$1.label = 6;
                objInsert = transcriptionDao4.insertAndRemoveByFileId(transcriptionEntity7, databaseMigration$insertRecordingFromH5$1);
                if (objInsert == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                cVar9 = cVar8;
                cVar10 = cVar9;
                cVar9.c = ((Number) objInsert).longValue();
                return cVar10;
            case 6:
                cVar9 = (c) databaseMigration$insertRecordingFromH5$1.L$1;
                cVar10 = (c) databaseMigration$insertRecordingFromH5$1.L$0;
                kotlin.f.b(objInsert);
                cVar9.c = ((Number) objInsert).longValue();
                return cVar10;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b0 A[PHI: r11 r12 r14
  0x00b0: PHI (r11v4 com.ugreen.db.room.base.db.DataManagerDB) = (r11v3 com.ugreen.db.room.base.db.DataManagerDB), (r11v16 com.ugreen.db.room.base.db.DataManagerDB) binds: [B:29:0x00ad, B:19:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x00b0: PHI (r12v3 java.lang.String) = (r12v2 java.lang.String), (r12v11 java.lang.String) binds: [B:29:0x00ad, B:19:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x00b0: PHI (r14v7 java.lang.Object) = (r14v6 java.lang.Object), (r14v1 java.lang.Object) binds: [B:29:0x00ad, B:19:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00de, code lost:
    
        if (r14 == r2) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(com.ugreen.iot.base.MyApplication r11, java.lang.String r12, java.lang.String r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.common.dbmigr.d.b(com.ugreen.iot.base.MyApplication, java.lang.String, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
