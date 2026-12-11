package com.ugreen.common.dbmigr;

import android.content.Context;
import android.database.sqlite.SQLiteFullException;
import android.os.Build;
import androidx.compose.foundation.text.o;
import com.google.android.exoplayer2.AbstractC1141j;
import com.tencent.mars.xlog.Log;
import com.ugreen.db.room.base.dao.datamanager.FilesDao;
import com.ugreen.db.room.base.dao.datamanager.RecordingsDao;
import com.ugreen.db.room.base.dao.datamanager.TranscriptionDao;
import com.ugreen.db.room.base.dao.devicemanager.DevicesDao;
import com.ugreen.db.room.base.db.AppDatabase;
import com.ugreen.db.room.base.db.DataManagerDB;
import com.ugreen.db.room.base.db.DeviceManagerDB;
import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.collections.E;
import kotlin.collections.p;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.collections.u;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.q;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.E0;
import kotlinx.coroutines.flow.U0;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f27606a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f27607b = new AtomicBoolean(false);
    public static final kotlinx.coroutines.internal.e c = D.c(G2.a.H(L.f35055b, D.e()));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy f27608d = kotlin.d.b(new E9.a(14));

    /* JADX WARN: Code duplicated, block: B:115:0x036f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0392  */
    /* JADX WARN: Code duplicated, block: B:133:0x03b5 A[Catch: all -> 0x041d, TRY_ENTER, TRY_LEAVE, TryCatch #24 {all -> 0x041d, blocks: (B:126:0x0399, B:133:0x03b5), top: B:256:0x0399 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:163:0x0448  */
    /* JADX WARN: Code duplicated, block: B:165:0x044c  */
    /* JADX WARN: Code duplicated, block: B:166:0x0456  */
    /* JADX WARN: Code duplicated, block: B:169:0x047f  */
    /* JADX WARN: Code duplicated, block: B:172:0x048c  */
    /* JADX WARN: Code duplicated, block: B:175:0x0495  */
    /* JADX WARN: Code duplicated, block: B:178:0x049e  */
    /* JADX WARN: Code duplicated, block: B:181:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:183:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:186:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:189:0x0509  */
    /* JADX WARN: Code duplicated, block: B:197:0x0534  */
    /* JADX WARN: Code duplicated, block: B:200:0x053d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:202:0x0542  */
    /* JADX WARN: Code duplicated, block: B:205:0x0566  */
    /* JADX WARN: Code duplicated, block: B:207:0x057d  */
    /* JADX WARN: Code duplicated, block: B:214:0x0516 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x03a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x0323 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x01ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x0503 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x01e1 A[Catch: all -> 0x0264, TRY_LEAVE, TryCatch #3 {all -> 0x0264, blocks: (B:55:0x01d9, B:57:0x01e1), top: B:216:0x01d9 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x021f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0237  */
    /* JADX WARN: Code duplicated, block: B:79:0x026d A[Catch: all -> 0x025c, TRY_LEAVE, TryCatch #22 {all -> 0x025c, blocks: (B:72:0x023e, B:73:0x025b, B:79:0x026d), top: B:253:0x01df }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0025  */
    /* JADX WARN: Code duplicated, block: B:98:0x02db  */
    /* JADX WARN: Instruction removed from duplicated block: B:133:0x03b5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:166:0x0456, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:205:0x0566, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x026d, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, com.ugreen.db.room.base.db.DataManagerDB] */
    /* JADX WARN: Type inference failed for: r0v30, types: [T, com.ugreen.db.room.base.db.DataManagerDB] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17, types: [com.ugreen.common.dbmigr.k] */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23, types: [com.ugreen.common.dbmigr.k] */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25, types: [com.ugreen.common.dbmigr.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v34, types: [com.ugreen.common.dbmigr.k] */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v41 */
    /* JADX WARN: Type inference failed for: r11v42 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v16 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v23 */
    /* JADX WARN: Type inference failed for: r19v24 */
    /* JADX WARN: Type inference failed for: r19v25 */
    /* JADX WARN: Type inference failed for: r19v26 */
    /* JADX WARN: Type inference failed for: r19v27 */
    /* JADX WARN: Type inference failed for: r19v28 */
    /* JADX WARN: Type inference failed for: r19v29 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v30 */
    /* JADX WARN: Type inference failed for: r19v31 */
    /* JADX WARN: Type inference failed for: r19v32 */
    /* JADX WARN: Type inference failed for: r19v33 */
    /* JADX WARN: Type inference failed for: r19v34 */
    /* JADX WARN: Type inference failed for: r19v35 */
    /* JADX WARN: Type inference failed for: r19v36 */
    /* JADX WARN: Type inference failed for: r19v37 */
    /* JADX WARN: Type inference failed for: r19v38 */
    /* JADX WARN: Type inference failed for: r19v39 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v40 */
    /* JADX WARN: Type inference failed for: r19v41 */
    /* JADX WARN: Type inference failed for: r19v42 */
    /* JADX WARN: Type inference failed for: r19v43 */
    /* JADX WARN: Type inference failed for: r19v44 */
    /* JADX WARN: Type inference failed for: r19v45 */
    /* JADX WARN: Type inference failed for: r19v46 */
    /* JADX WARN: Type inference failed for: r19v47 */
    /* JADX WARN: Type inference failed for: r19v48 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r1v38, types: [T, com.ugreen.db.room.base.db.DeviceManagerDB] */
    /* JADX WARN: Type inference failed for: r25v0, types: [com.ugreen.common.dbmigr.m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v4, types: [T] */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v6, types: [T, com.ugreen.db.room.base.db.DeviceManagerDB] */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v19, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12, types: [T, com.ugreen.db.room.base.db.DataManagerDB] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v62 */
    /* JADX WARN: Type inference failed for: r5v67 */
    /* JADX WARN: Type inference failed for: r5v68 */
    /* JADX WARN: Type inference failed for: r5v69 */
    /* JADX WARN: Type inference failed for: r5v70 */
    /* JADX WARN: Type inference failed for: r5v71 */
    /* JADX WARN: Type inference failed for: r5v72 */
    /* JADX WARN: Type inference failed for: r5v73 */
    /* JADX WARN: Type inference failed for: r5v74 */
    /* JADX WARN: Type inference failed for: r5v75 */
    /* JADX WARN: Type inference failed for: r5v76 */
    /* JADX WARN: Type inference failed for: r5v77 */
    /* JADX WARN: Type inference failed for: r5v78 */
    /* JADX WARN: Type inference failed for: r5v79 */
    /* JADX WARN: Type inference failed for: r5v80 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [com.ugreen.common.dbmigr.k] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v9, types: [com.ugreen.common.dbmigr.k] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v9, types: [T, com.ugreen.db.room.base.db.DataManagerDB] */
    /* JADX WARN: Type inference failed for: r8v15, types: [com.ugreen.common.dbmigr.m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [com.ugreen.common.dbmigr.m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5, types: [com.ugreen.common.dbmigr.m] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v16 */
    public static final Object a(m mVar, Context context, k kVar, ContinuationImpl continuationImpl) {
        WrongDatabaseRepair$repairJob$1 wrongDatabaseRepair$repairJob$1;
        String str;
        boolean z10;
        ?? r19;
        ?? r3;
        Object obj;
        ?? r5;
        ?? r8;
        ?? r11;
        String str2;
        ?? M10;
        WrongDatabaseRepair$repairJob$1 wrongDatabaseRepair$repairJob$2;
        String str3;
        l lVar;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        Object obj2;
        Context context2;
        Ref$ObjectRef ref$ObjectRef3;
        Ref$ObjectRef ref$ObjectRef4;
        ?? r10;
        k kVar2;
        ?? r12;
        ?? r13;
        l lVar2;
        Ref$ObjectRef ref$ObjectRef5;
        Ref$ObjectRef ref$ObjectRef6;
        Context context3;
        Ref$ObjectRef ref$ObjectRef7;
        ?? r14;
        Ref$ObjectRef ref$ObjectRef8;
        Map map;
        File file;
        String str4;
        Ref$ObjectRef ref$ObjectRef9;
        DataManagerDB dataManagerDB;
        DataManagerDB dataManagerDB2;
        Object obj3;
        String str5;
        int i3;
        Ref$ObjectRef ref$ObjectRef10;
        Ref$ObjectRef ref$ObjectRef11;
        k kVar3;
        l lVar3;
        String str6;
        int i10;
        Ref$ObjectRef ref$ObjectRef12;
        String str7;
        Object obj4;
        ?? r15;
        k kVar4;
        DataManagerDB dataManagerDB3;
        DeviceManagerDB deviceManagerDB;
        ?? r16;
        l lVar4;
        ?? r110;
        ?? r17;
        Object objM708constructorimpl;
        ?? r18;
        ?? r111;
        ?? r20;
        ?? r21;
        ?? r22;
        ?? r23;
        Throwable thM711exceptionOrNullimpl;
        Boolean bool;
        boolean zBooleanValue;
        DataManagerDB dataManagerDB4;
        DataManagerDB dataManagerDB5;
        DeviceManagerDB deviceManagerDB2;
        DeviceManagerDB deviceManagerDB3;
        ?? r24;
        ?? r112;
        Object objM708constructorimpl2;
        Boolean bool2;
        ?? r113;
        ?? r114;
        Ref$ObjectRef ref$ObjectRef13;
        Ref$ObjectRef ref$ObjectRef14;
        Ref$ObjectRef ref$ObjectRef15;
        l lVar5;
        ?? r115;
        ?? r116;
        Ref$ObjectRef ref$ObjectRef16;
        Ref$ObjectRef ref$ObjectRef17;
        Ref$ObjectRef ref$ObjectRef18;
        int iIntValue;
        String str8;
        ?? r117;
        Ref$ObjectRef ref$ObjectRef19;
        ?? M11;
        DataManagerDB dataManagerDB6;
        l lVar6;
        Object obj5;
        ?? r25;
        Object obj6;
        Object obj7;
        Object obj8;
        k kVar5 = kVar;
        mVar.getClass();
        String str9 = "zero device fix skipped, no files: ";
        String str10 = "zero device fix failed, target device db not found: ";
        if (continuationImpl instanceof WrongDatabaseRepair$repairJob$1) {
            wrongDatabaseRepair$repairJob$1 = (WrongDatabaseRepair$repairJob$1) continuationImpl;
            int i11 = wrongDatabaseRepair$repairJob$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                wrongDatabaseRepair$repairJob$1.label = i11 - Integer.MIN_VALUE;
            } else {
                wrongDatabaseRepair$repairJob$1 = new WrongDatabaseRepair$repairJob$1(mVar, continuationImpl);
            }
        } else {
            wrongDatabaseRepair$repairJob$1 = new WrongDatabaseRepair$repairJob$1(mVar, continuationImpl);
        }
        WrongDatabaseRepair$repairJob$1 wrongDatabaseRepair$repairJob$3 = wrongDatabaseRepair$repairJob$1;
        Object obj9 = wrongDatabaseRepair$repairJob$3.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = wrongDatabaseRepair$repairJob$3.label;
        String str11 = "WrongDatabaseRepair";
        String str12 = "job migrated: ";
        if (i12 != 0) {
            if (i12 != 1) {
                try {
                    if (i12 != 2) {
                        if (i12 == 3) {
                            m mVar2 = (m) wrongDatabaseRepair$repairJob$3.L$7;
                            ref$ObjectRef3 = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$6;
                            ref$ObjectRef = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$5;
                            Ref$ObjectRef ref$ObjectRef20 = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$4;
                            Ref$ObjectRef ref$ObjectRef21 = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$3;
                            l lVar7 = (l) wrongDatabaseRepair$repairJob$3.L$2;
                            k kVar6 = (k) wrongDatabaseRepair$repairJob$3.L$1;
                            context2 = (Context) wrongDatabaseRepair$repairJob$3.L$0;
                            try {
                                kotlin.f.b(obj9);
                                r19 = 1;
                                z10 = false;
                                lVar = lVar7;
                                ref$ObjectRef2 = ref$ObjectRef21;
                                ref$ObjectRef4 = ref$ObjectRef20;
                                wrongDatabaseRepair$repairJob$2 = wrongDatabaseRepair$repairJob$3;
                                str3 = "job migrated: ";
                                str2 = "WrongDatabaseRepair";
                                r10 = mVar2;
                                obj2 = obj9;
                                kVar2 = kVar6;
                                try {
                                    map = (Map) obj2;
                                    file = kVar2.f27592d;
                                    str4 = kVar2.f27594f;
                                    if (file != null) {
                                        try {
                                            String name = file.getName();
                                            str = str2;
                                            try {
                                                kotlin.jvm.internal.h.f(name, "getName(...)");
                                                try {
                                                    r10.getClass();
                                                    ref$ObjectRef.element = l(context2, name);
                                                    ref$ObjectRef3.element = l(context2, str4);
                                                    Object obj10 = ref$ObjectRef.element;
                                                    kotlin.jvm.internal.h.d(obj10);
                                                    dataManagerDB = (DataManagerDB) obj10;
                                                    Object obj11 = ref$ObjectRef3.element;
                                                    kotlin.jvm.internal.h.d(obj11);
                                                    dataManagerDB2 = (DataManagerDB) obj11;
                                                    wrongDatabaseRepair$repairJob$2.L$0 = kVar2;
                                                    wrongDatabaseRepair$repairJob$2.L$1 = lVar;
                                                    wrongDatabaseRepair$repairJob$2.L$2 = ref$ObjectRef2;
                                                    wrongDatabaseRepair$repairJob$2.L$3 = ref$ObjectRef4;
                                                    wrongDatabaseRepair$repairJob$2.L$4 = ref$ObjectRef;
                                                    wrongDatabaseRepair$repairJob$2.L$5 = ref$ObjectRef3;
                                                    wrongDatabaseRepair$repairJob$2.L$6 = r10;
                                                    wrongDatabaseRepair$repairJob$2.L$7 = null;
                                                    wrongDatabaseRepair$repairJob$2.label = 4;
                                                    obj3 = null;
                                                    str5 = str3;
                                                    wrongDatabaseRepair$repairJob$3 = wrongDatabaseRepair$repairJob$2;
                                                    ref$ObjectRef9 = ref$ObjectRef2;
                                                    i3 = 5;
                                                    try {
                                                        if (r10.f(dataManagerDB, dataManagerDB2, map, lVar, wrongDatabaseRepair$repairJob$3) != coroutineSingletons) {
                                                            Ref$ObjectRef ref$ObjectRef22 = ref$ObjectRef4;
                                                            ref$ObjectRef10 = ref$ObjectRef9;
                                                            ref$ObjectRef11 = ref$ObjectRef22;
                                                            kVar3 = kVar2;
                                                            lVar3 = lVar;
                                                            r17 = r10;
                                                            r110 = r19;
                                                            i10 = i3;
                                                            str6 = str5;
                                                            r3 = ref$ObjectRef3;
                                                            obj = ref$ObjectRef;
                                                            r5 = ref$ObjectRef11;
                                                            r8 = ref$ObjectRef10;
                                                            lVar = lVar3;
                                                            kVar4 = kVar3;
                                                            obj4 = obj3;
                                                            str7 = str;
                                                            r15 = r17;
                                                            r19 = r110;
                                                            dataManagerDB3 = (DataManagerDB) r3.element;
                                                            Object obj12 = r5.element;
                                                            kotlin.jvm.internal.h.d(obj12);
                                                            deviceManagerDB = (DeviceManagerDB) obj12;
                                                            wrongDatabaseRepair$repairJob$3.L$0 = kVar4;
                                                            wrongDatabaseRepair$repairJob$3.L$1 = lVar;
                                                            wrongDatabaseRepair$repairJob$3.L$2 = r8;
                                                            wrongDatabaseRepair$repairJob$3.L$3 = r5;
                                                            wrongDatabaseRepair$repairJob$3.L$4 = obj;
                                                            wrongDatabaseRepair$repairJob$3.L$5 = r3;
                                                            wrongDatabaseRepair$repairJob$3.L$6 = obj4;
                                                            wrongDatabaseRepair$repairJob$3.L$7 = obj4;
                                                            wrongDatabaseRepair$repairJob$3.label = i10;
                                                            r11 = kVar4;
                                                            str11 = str7;
                                                            if (r15.d(dataManagerDB3, deviceManagerDB, r11, lVar, wrongDatabaseRepair$repairJob$3) != coroutineSingletons) {
                                                                r16 = r11;
                                                                lVar4 = lVar;
                                                                r3 = r3;
                                                                obj = obj;
                                                                r5 = r5;
                                                                r8 = r8;
                                                                r19 = r19;
                                                            }
                                                        }
                                                        return coroutineSingletons;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        r11 = kVar2;
                                                        r3 = ref$ObjectRef3;
                                                        obj = ref$ObjectRef;
                                                        r5 = ref$ObjectRef4;
                                                        r8 = ref$ObjectRef9;
                                                        r19 = r19;
                                                        str11 = str;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    ref$ObjectRef9 = ref$ObjectRef2;
                                                    r11 = kVar2;
                                                    r3 = ref$ObjectRef3;
                                                    obj = ref$ObjectRef;
                                                    r5 = ref$ObjectRef4;
                                                    r8 = ref$ObjectRef9;
                                                    r19 = r19;
                                                    str11 = str;
                                                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                                                    r18 = r11;
                                                    r23 = r3;
                                                    r22 = obj;
                                                    r21 = r5;
                                                    r20 = r8;
                                                    r111 = r19;
                                                    thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                                                    if (thM711exceptionOrNullimpl != null) {
                                                        if (thM711exceptionOrNullimpl instanceof SQLiteFullException) {
                                                            boolean z11 = com.ugreen.common.l.f27667a;
                                                            AbstractC1141j.z("job failed: SQLiteFullException ", r18.f27596h, str11);
                                                        } else {
                                                            boolean z12 = com.ugreen.common.l.f27667a;
                                                            Log.e(str11, "job failed: " + r18.f27596h + ", " + kotlin.d.d(thM711exceptionOrNullimpl));
                                                        }
                                                    }
                                                    bool = Boolean.FALSE;
                                                    if (Result.m714isFailureimpl(objM708constructorimpl)) {
                                                        objM708constructorimpl = bool;
                                                    }
                                                    zBooleanValue = ((Boolean) objM708constructorimpl).booleanValue();
                                                    dataManagerDB4 = (DataManagerDB) r22.element;
                                                    if (dataManagerDB4 != null) {
                                                        dataManagerDB4.close();
                                                    }
                                                    dataManagerDB5 = (DataManagerDB) r23.element;
                                                    if (dataManagerDB5 != null) {
                                                        dataManagerDB5.close();
                                                    }
                                                    deviceManagerDB2 = (DeviceManagerDB) r20.element;
                                                    if (deviceManagerDB2 != null) {
                                                        deviceManagerDB2.close();
                                                    }
                                                    deviceManagerDB3 = (DeviceManagerDB) r21.element;
                                                    if (deviceManagerDB3 != null) {
                                                        deviceManagerDB3.close();
                                                    }
                                                    if (zBooleanValue) {
                                                        r112 = r111;
                                                        for (File file2 : p.t0(new File[]{r18.f27592d, r18.f27593e})) {
                                                            for (File file3 : t.b0(file2, new File(o.m(file2.getAbsolutePath(), "-wal")), new File(o.m(file2.getAbsolutePath(), "-shm")), new File(o.m(file2.getAbsolutePath(), "-journal")))) {
                                                                if (file3.exists()) {
                                                                    try {
                                                                        objM708constructorimpl2 = Result.m708constructorimpl(Boolean.valueOf(file3.delete()));
                                                                    } catch (Throwable th3) {
                                                                        objM708constructorimpl2 = Result.m708constructorimpl(kotlin.f.a(th3));
                                                                    }
                                                                    bool2 = Boolean.FALSE;
                                                                    if (Result.m714isFailureimpl(objM708constructorimpl2)) {
                                                                        objM708constructorimpl2 = bool2;
                                                                    }
                                                                    boolean zBooleanValue2 = ((Boolean) objM708constructorimpl2).booleanValue();
                                                                    if (r112 == 0) {
                                                                        r112 = z10;
                                                                    } else {
                                                                        r112 = z10;
                                                                    }
                                                                    boolean z13 = com.ugreen.common.l.f27667a;
                                                                    Log.i(str11, "delete source " + file3.getName() + ": " + zBooleanValue2);
                                                                }
                                                            }
                                                        }
                                                        if (r112 == 0) {
                                                            boolean z14 = com.ugreen.common.l.f27667a;
                                                            Log.w(str11, "source delete incomplete, job will retry: " + r18.f27596h);
                                                        }
                                                        r24 = r112;
                                                    } else {
                                                        r24 = z10;
                                                    }
                                                    return Boolean.valueOf((boolean) r24);
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            str = str2;
                                        }
                                    } else {
                                        str6 = str3;
                                        i10 = 5;
                                        wrongDatabaseRepair$repairJob$3 = wrongDatabaseRepair$repairJob$2;
                                        ref$ObjectRef12 = ref$ObjectRef2;
                                        str7 = str2;
                                        obj4 = null;
                                        try {
                                            if (context2.getDatabasePath(str4).exists()) {
                                                try {
                                                    r10.getClass();
                                                    ref$ObjectRef3.element = l(context2, str4);
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    r11 = kVar2;
                                                    r3 = ref$ObjectRef3;
                                                    obj = ref$ObjectRef;
                                                    r5 = ref$ObjectRef4;
                                                    r8 = ref$ObjectRef12;
                                                    r19 = r19;
                                                    str11 = str7;
                                                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                                                    r18 = r11;
                                                    r23 = r3;
                                                    r22 = obj;
                                                    r21 = r5;
                                                    r20 = r8;
                                                    r111 = r19;
                                                    thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                                                    if (thM711exceptionOrNullimpl != null) {
                                                        if (thM711exceptionOrNullimpl instanceof SQLiteFullException) {
                                                            boolean z15 = com.ugreen.common.l.f27667a;
                                                            AbstractC1141j.z("job failed: SQLiteFullException ", r18.f27596h, str11);
                                                        } else {
                                                            boolean z16 = com.ugreen.common.l.f27667a;
                                                            Log.e(str11, "job failed: " + r18.f27596h + ", " + kotlin.d.d(thM711exceptionOrNullimpl));
                                                        }
                                                    }
                                                    bool = Boolean.FALSE;
                                                    if (Result.m714isFailureimpl(objM708constructorimpl)) {
                                                        objM708constructorimpl = bool;
                                                    }
                                                    zBooleanValue = ((Boolean) objM708constructorimpl).booleanValue();
                                                    dataManagerDB4 = (DataManagerDB) r22.element;
                                                    if (dataManagerDB4 != null) {
                                                        dataManagerDB4.close();
                                                    }
                                                    dataManagerDB5 = (DataManagerDB) r23.element;
                                                    if (dataManagerDB5 != null) {
                                                        dataManagerDB5.close();
                                                    }
                                                    deviceManagerDB2 = (DeviceManagerDB) r20.element;
                                                    if (deviceManagerDB2 != null) {
                                                        deviceManagerDB2.close();
                                                    }
                                                    deviceManagerDB3 = (DeviceManagerDB) r21.element;
                                                    if (deviceManagerDB3 != null) {
                                                        deviceManagerDB3.close();
                                                    }
                                                    if (zBooleanValue) {
                                                        r112 = r111;
                                                        while (r1.hasNext()) {
                                                            while (r2.hasNext()) {
                                                                if (file3.exists()) {
                                                                    objM708constructorimpl2 = Result.m708constructorimpl(Boolean.valueOf(file3.delete()));
                                                                    bool2 = Boolean.FALSE;
                                                                    if (Result.m714isFailureimpl(objM708constructorimpl2)) {
                                                                        objM708constructorimpl2 = bool2;
                                                                    }
                                                                    boolean zBooleanValue3 = ((Boolean) objM708constructorimpl2).booleanValue();
                                                                    if (r112 == 0) {
                                                                        r112 = z10;
                                                                    } else {
                                                                        r112 = z10;
                                                                    }
                                                                    boolean z17 = com.ugreen.common.l.f27667a;
                                                                    Log.i(str11, "delete source " + file3.getName() + ": " + zBooleanValue3);
                                                                }
                                                            }
                                                        }
                                                        if (r112 == 0) {
                                                            boolean z18 = com.ugreen.common.l.f27667a;
                                                            Log.w(str11, "source delete incomplete, job will retry: " + r18.f27596h);
                                                        }
                                                        r24 = r112;
                                                    } else {
                                                        r24 = z10;
                                                    }
                                                    return Boolean.valueOf((boolean) r24);
                                                }
                                            } else {
                                                boolean z19 = com.ugreen.common.l.f27667a;
                                                Log.i(str7, "skip zero device fix, target data db not found: " + str4);
                                            }
                                            r3 = ref$ObjectRef3;
                                            obj = ref$ObjectRef;
                                            r5 = ref$ObjectRef4;
                                            kVar4 = kVar2;
                                            r8 = ref$ObjectRef12;
                                            r15 = r10;
                                            r19 = r19;
                                            dataManagerDB3 = (DataManagerDB) r3.element;
                                            Object obj13 = r5.element;
                                            kotlin.jvm.internal.h.d(obj13);
                                            deviceManagerDB = (DeviceManagerDB) obj13;
                                            wrongDatabaseRepair$repairJob$3.L$0 = kVar4;
                                            wrongDatabaseRepair$repairJob$3.L$1 = lVar;
                                            wrongDatabaseRepair$repairJob$3.L$2 = r8;
                                            wrongDatabaseRepair$repairJob$3.L$3 = r5;
                                            wrongDatabaseRepair$repairJob$3.L$4 = obj;
                                            wrongDatabaseRepair$repairJob$3.L$5 = r3;
                                            wrongDatabaseRepair$repairJob$3.L$6 = obj4;
                                            wrongDatabaseRepair$repairJob$3.L$7 = obj4;
                                            wrongDatabaseRepair$repairJob$3.label = i10;
                                            r11 = kVar4;
                                            str11 = str7;
                                            if (r15.d(dataManagerDB3, deviceManagerDB, r11, lVar, wrongDatabaseRepair$repairJob$3) != coroutineSingletons) {
                                                r16 = r11;
                                                lVar4 = lVar;
                                                r3 = r3;
                                                obj = obj;
                                                r5 = r5;
                                                r8 = r8;
                                                r19 = r19;
                                            }
                                            return coroutineSingletons;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            str11 = str7;
                                            r8 = ref$ObjectRef12;
                                            r11 = kVar2;
                                            r3 = ref$ObjectRef3;
                                            obj = ref$ObjectRef;
                                            r5 = ref$ObjectRef4;
                                        }
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    str11 = str2;
                                    r8 = ref$ObjectRef2;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                obj8 = ref$ObjectRef3;
                                obj7 = ref$ObjectRef;
                                obj6 = ref$ObjectRef20;
                                r25 = ref$ObjectRef21;
                                obj5 = kVar6;
                                r3 = obj8;
                                obj = obj7;
                                r5 = obj6;
                                r8 = r25;
                                r11 = obj5;
                                r19 = 1;
                                z10 = false;
                            }
                        } else if (i12 == 4) {
                            i3 = 5;
                            m mVar3 = (m) wrongDatabaseRepair$repairJob$3.L$6;
                            ref$ObjectRef3 = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$5;
                            ref$ObjectRef = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$4;
                            ref$ObjectRef11 = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$3;
                            Ref$ObjectRef ref$ObjectRef23 = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$2;
                            lVar3 = (l) wrongDatabaseRepair$repairJob$3.L$1;
                            k kVar7 = (k) wrongDatabaseRepair$repairJob$3.L$0;
                            try {
                                kotlin.f.b(obj9);
                                str = "WrongDatabaseRepair";
                                r110 = 1;
                                obj3 = null;
                                z10 = false;
                                r17 = mVar3;
                                str5 = "job migrated: ";
                                ref$ObjectRef10 = ref$ObjectRef23;
                                kVar3 = kVar7;
                                i10 = i3;
                                str6 = str5;
                                r3 = ref$ObjectRef3;
                                obj = ref$ObjectRef;
                                r5 = ref$ObjectRef11;
                                r8 = ref$ObjectRef10;
                                lVar = lVar3;
                                kVar4 = kVar3;
                                obj4 = obj3;
                                str7 = str;
                                r15 = r17;
                                r19 = r110;
                                try {
                                    dataManagerDB3 = (DataManagerDB) r3.element;
                                    Object obj14 = r5.element;
                                    kotlin.jvm.internal.h.d(obj14);
                                    deviceManagerDB = (DeviceManagerDB) obj14;
                                    wrongDatabaseRepair$repairJob$3.L$0 = kVar4;
                                    wrongDatabaseRepair$repairJob$3.L$1 = lVar;
                                    wrongDatabaseRepair$repairJob$3.L$2 = r8;
                                    wrongDatabaseRepair$repairJob$3.L$3 = r5;
                                    wrongDatabaseRepair$repairJob$3.L$4 = obj;
                                    wrongDatabaseRepair$repairJob$3.L$5 = r3;
                                    wrongDatabaseRepair$repairJob$3.L$6 = obj4;
                                    wrongDatabaseRepair$repairJob$3.L$7 = obj4;
                                    wrongDatabaseRepair$repairJob$3.label = i10;
                                    r11 = kVar4;
                                    str11 = str7;
                                    try {
                                        if (r15.d(dataManagerDB3, deviceManagerDB, r11, lVar, wrongDatabaseRepair$repairJob$3) != coroutineSingletons) {
                                            r16 = r11;
                                            lVar4 = lVar;
                                            r3 = r3;
                                            obj = obj;
                                            r5 = r5;
                                            r8 = r8;
                                            r19 = r19;
                                        }
                                        return coroutineSingletons;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                                        r18 = r11;
                                        r23 = r3;
                                        r22 = obj;
                                        r21 = r5;
                                        r20 = r8;
                                        r111 = r19;
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    r11 = kVar4;
                                    r3 = r3;
                                    obj = obj;
                                    r5 = r5;
                                    r8 = r8;
                                    r19 = r19;
                                    str11 = str7;
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                r3 = ref$ObjectRef3;
                                obj = ref$ObjectRef;
                                r5 = ref$ObjectRef11;
                                r8 = ref$ObjectRef23;
                                r11 = kVar7;
                                r19 = 1;
                                z10 = false;
                            }
                        } else {
                            if (i12 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Ref$ObjectRef ref$ObjectRef24 = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$5;
                            Ref$ObjectRef ref$ObjectRef25 = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$4;
                            Ref$ObjectRef ref$ObjectRef26 = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$3;
                            Ref$ObjectRef ref$ObjectRef27 = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$2;
                            lVar4 = (l) wrongDatabaseRepair$repairJob$3.L$1;
                            k kVar8 = (k) wrongDatabaseRepair$repairJob$3.L$0;
                            kotlin.f.b(obj9);
                            str11 = "WrongDatabaseRepair";
                            str6 = "job migrated: ";
                            r19 = 1;
                            z10 = false;
                            r3 = ref$ObjectRef24;
                            obj = ref$ObjectRef25;
                            r5 = ref$ObjectRef26;
                            r8 = ref$ObjectRef27;
                            r16 = kVar8;
                        }
                        try {
                            boolean z20 = com.ugreen.common.l.f27667a;
                            Log.i(str11, str6 + r16.f27596h + ", stats=" + lVar4);
                            r3 = r3;
                            obj = obj;
                            r5 = r5;
                            r8 = r8;
                            r16 = r16;
                            r19 = r19;
                            objM708constructorimpl = Result.m708constructorimpl(Boolean.TRUE);
                            r23 = r3;
                            r22 = obj;
                            r21 = r5;
                            r20 = r8;
                            r18 = r16;
                            r111 = r19;
                        } catch (Throwable th13) {
                            th = th13;
                            r11 = r16;
                            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                            r18 = r11;
                            r23 = r3;
                            r22 = obj;
                            r21 = r5;
                            r20 = r8;
                            r111 = r19;
                        }
                    } else {
                        Ref$ObjectRef ref$ObjectRef28 = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$5;
                        Ref$ObjectRef ref$ObjectRef29 = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$4;
                        Ref$ObjectRef ref$ObjectRef30 = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$3;
                        Ref$ObjectRef ref$ObjectRef31 = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$2;
                        lVar5 = (l) wrongDatabaseRepair$repairJob$3.L$1;
                        k kVar9 = (k) wrongDatabaseRepair$repairJob$3.L$0;
                        kotlin.f.b(obj9);
                        r116 = kVar9;
                        str = "WrongDatabaseRepair";
                        r115 = 1;
                        z10 = false;
                        ref$ObjectRef7 = ref$ObjectRef30;
                        ref$ObjectRef18 = ref$ObjectRef28;
                        ref$ObjectRef17 = ref$ObjectRef29;
                        ref$ObjectRef16 = ref$ObjectRef31;
                        str12 = str;
                        ref$ObjectRef15 = ref$ObjectRef18;
                        ref$ObjectRef14 = ref$ObjectRef17;
                        ref$ObjectRef13 = ref$ObjectRef16;
                        r114 = r116;
                        r113 = r115;
                        try {
                            boolean z21 = com.ugreen.common.l.f27667a;
                            Log.i(str12, str12 + r114.f27596h + ", stats=" + lVar5);
                            r5 = ref$ObjectRef7;
                            str11 = str12;
                            r16 = r114;
                            r3 = ref$ObjectRef15;
                            obj = ref$ObjectRef14;
                            r8 = ref$ObjectRef13;
                            r19 = r113;
                            objM708constructorimpl = Result.m708constructorimpl(Boolean.TRUE);
                            r23 = r3;
                            r22 = obj;
                            r21 = r5;
                            r20 = r8;
                            r18 = r16;
                            r111 = r19;
                        } catch (Throwable th14) {
                            th = th14;
                            r5 = ref$ObjectRef7;
                            r3 = ref$ObjectRef15;
                            obj = ref$ObjectRef14;
                            r8 = ref$ObjectRef13;
                            r11 = r114;
                            r19 = r113;
                            str11 = str12;
                            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                            r18 = r11;
                            r23 = r3;
                            r22 = obj;
                            r21 = r5;
                            r20 = r8;
                            r111 = r19;
                        }
                    }
                } catch (Throwable th15) {
                    th = th15;
                    obj5 = context;
                    obj8 = str9;
                    obj7 = kVar5;
                    obj6 = str10;
                    r25 = i12;
                }
            } else {
                m mVar4 = (m) wrongDatabaseRepair$repairJob$3.L$7;
                ref$ObjectRef8 = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$6;
                ref$ObjectRef5 = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$5;
                ref$ObjectRef7 = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$4;
                Ref$ObjectRef ref$ObjectRef32 = (Ref$ObjectRef) wrongDatabaseRepair$repairJob$3.L$3;
                l lVar8 = (l) wrongDatabaseRepair$repairJob$3.L$2;
                r11 = (k) wrongDatabaseRepair$repairJob$3.L$1;
                context3 = (Context) wrongDatabaseRepair$repairJob$3.L$0;
                try {
                    kotlin.f.b(obj9);
                    str = "WrongDatabaseRepair";
                    r13 = mVar4;
                    lVar2 = lVar8;
                    ref$ObjectRef6 = ref$ObjectRef32;
                    r12 = 1;
                    r14 = r11;
                    try {
                        iIntValue = ((Number) obj9).intValue();
                        try {
                            if (iIntValue > 0) {
                                str8 = r14.f27595g;
                                if (context3.getDatabasePath(str8).exists()) {
                                    throw new IllegalStateException(("zero device fix failed, target device db not found: " + str8 + ", files=" + iIntValue).toString());
                                }
                                try {
                                    r13.getClass();
                                    M11 = m(context3, str8);
                                    ref$ObjectRef7.element = M11;
                                    dataManagerDB6 = (DataManagerDB) ref$ObjectRef8.element;
                                    wrongDatabaseRepair$repairJob$3.L$0 = r14;
                                    wrongDatabaseRepair$repairJob$3.L$1 = lVar2;
                                    wrongDatabaseRepair$repairJob$3.L$2 = ref$ObjectRef6;
                                    wrongDatabaseRepair$repairJob$3.L$3 = ref$ObjectRef7;
                                    wrongDatabaseRepair$repairJob$3.L$4 = ref$ObjectRef5;
                                    wrongDatabaseRepair$repairJob$3.L$5 = ref$ObjectRef8;
                                    wrongDatabaseRepair$repairJob$3.L$6 = null;
                                    wrongDatabaseRepair$repairJob$3.L$7 = null;
                                    wrongDatabaseRepair$repairJob$3.label = 2;
                                    lVar6 = lVar2;
                                    r117 = r12;
                                    ref$ObjectRef19 = ref$ObjectRef6;
                                    z10 = false;
                                    try {
                                        if (r13.d(dataManagerDB6, M11, r14, lVar6, wrongDatabaseRepair$repairJob$3) != coroutineSingletons) {
                                            ref$ObjectRef18 = ref$ObjectRef8;
                                            ref$ObjectRef17 = ref$ObjectRef5;
                                            ref$ObjectRef16 = ref$ObjectRef19;
                                            lVar5 = lVar6;
                                            r116 = r14;
                                            r115 = r117;
                                            str12 = str;
                                            ref$ObjectRef15 = ref$ObjectRef18;
                                            ref$ObjectRef14 = ref$ObjectRef17;
                                            ref$ObjectRef13 = ref$ObjectRef16;
                                            r114 = r116;
                                            r113 = r115;
                                        }
                                        return coroutineSingletons;
                                    } catch (Throwable th16) {
                                        th = th16;
                                        r3 = ref$ObjectRef8;
                                        obj = ref$ObjectRef5;
                                        r5 = ref$ObjectRef7;
                                        r8 = ref$ObjectRef19;
                                        r11 = r14;
                                        r19 = r117;
                                        str11 = str;
                                        objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                                        r18 = r11;
                                        r23 = r3;
                                        r22 = obj;
                                        r21 = r5;
                                        r20 = r8;
                                        r111 = r19;
                                    }
                                } catch (Throwable th17) {
                                    th = th17;
                                    r117 = r12;
                                    ref$ObjectRef19 = ref$ObjectRef6;
                                    z10 = false;
                                }
                            } else {
                                l lVar9 = lVar2;
                                r113 = r12;
                                str12 = "job migrated: ";
                                Ref$ObjectRef ref$ObjectRef33 = ref$ObjectRef6;
                                str12 = str;
                                z10 = false;
                                boolean z22 = com.ugreen.common.l.f27667a;
                                Log.i(str12, "zero device fix skipped, no files: " + r14.f27594f);
                                ref$ObjectRef15 = ref$ObjectRef8;
                                ref$ObjectRef14 = ref$ObjectRef5;
                                ref$ObjectRef13 = ref$ObjectRef33;
                                lVar5 = lVar9;
                                r114 = r14;
                            }
                            boolean z23 = com.ugreen.common.l.f27667a;
                            Log.i(str12, str12 + r114.f27596h + ", stats=" + lVar5);
                            r5 = ref$ObjectRef7;
                            str11 = str12;
                            r16 = r114;
                            r3 = ref$ObjectRef15;
                            obj = ref$ObjectRef14;
                            r8 = ref$ObjectRef13;
                            r19 = r113;
                            objM708constructorimpl = Result.m708constructorimpl(Boolean.TRUE);
                            r23 = r3;
                            r22 = obj;
                            r21 = r5;
                            r20 = r8;
                            r18 = r16;
                            r111 = r19;
                        } catch (Throwable th18) {
                            th = th18;
                            r3 = ref$ObjectRef8;
                            obj = ref$ObjectRef5;
                            r5 = ref$ObjectRef7;
                            r8 = r12;
                            r11 = r14;
                            str11 = str12;
                            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                            r18 = r11;
                            r23 = r3;
                            r22 = obj;
                            r21 = r5;
                            r20 = r8;
                            r111 = r19;
                            thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                            if (thM711exceptionOrNullimpl != null) {
                                if (thM711exceptionOrNullimpl instanceof SQLiteFullException) {
                                    boolean z110 = com.ugreen.common.l.f27667a;
                                    AbstractC1141j.z("job failed: SQLiteFullException ", r18.f27596h, str11);
                                } else {
                                    boolean z111 = com.ugreen.common.l.f27667a;
                                    Log.e(str11, "job failed: " + r18.f27596h + ", " + kotlin.d.d(thM711exceptionOrNullimpl));
                                }
                            }
                            bool = Boolean.FALSE;
                            if (Result.m714isFailureimpl(objM708constructorimpl)) {
                                objM708constructorimpl = bool;
                            }
                            zBooleanValue = ((Boolean) objM708constructorimpl).booleanValue();
                            dataManagerDB4 = (DataManagerDB) r22.element;
                            if (dataManagerDB4 != null) {
                                dataManagerDB4.close();
                            }
                            dataManagerDB5 = (DataManagerDB) r23.element;
                            if (dataManagerDB5 != null) {
                                dataManagerDB5.close();
                            }
                            deviceManagerDB2 = (DeviceManagerDB) r20.element;
                            if (deviceManagerDB2 != null) {
                                deviceManagerDB2.close();
                            }
                            deviceManagerDB3 = (DeviceManagerDB) r21.element;
                            if (deviceManagerDB3 != null) {
                                deviceManagerDB3.close();
                            }
                            if (zBooleanValue) {
                                r112 = r111;
                                while (r1.hasNext()) {
                                    while (r2.hasNext()) {
                                        if (file3.exists()) {
                                            objM708constructorimpl2 = Result.m708constructorimpl(Boolean.valueOf(file3.delete()));
                                            bool2 = Boolean.FALSE;
                                            if (Result.m714isFailureimpl(objM708constructorimpl2)) {
                                                objM708constructorimpl2 = bool2;
                                            }
                                            boolean zBooleanValue4 = ((Boolean) objM708constructorimpl2).booleanValue();
                                            if (r112 == 0) {
                                                r112 = z10;
                                            } else {
                                                r112 = z10;
                                            }
                                            boolean z112 = com.ugreen.common.l.f27667a;
                                            Log.i(str11, "delete source " + file3.getName() + ": " + zBooleanValue4);
                                        }
                                    }
                                }
                                if (r112 == 0) {
                                    boolean z113 = com.ugreen.common.l.f27667a;
                                    Log.w(str11, "source delete incomplete, job will retry: " + r18.f27596h);
                                }
                                r24 = r112;
                            } else {
                                r24 = z10;
                            }
                            return Boolean.valueOf((boolean) r24);
                        }
                    } catch (Throwable th19) {
                        th = th19;
                        r19 = r12;
                        r12 = ref$ObjectRef6;
                        str12 = str;
                        z10 = false;
                    }
                } catch (Throwable th20) {
                    th = th20;
                    r3 = ref$ObjectRef8;
                    obj = ref$ObjectRef5;
                    r5 = ref$ObjectRef7;
                    r8 = ref$ObjectRef32;
                    str11 = "WrongDatabaseRepair";
                    z10 = false;
                    r19 = 1;
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                    r18 = r11;
                    r23 = r3;
                    r22 = obj;
                    r21 = r5;
                    r20 = r8;
                    r111 = r19;
                }
            }
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            r18 = r11;
            r23 = r3;
            r22 = obj;
            r21 = r5;
            r20 = r8;
            r111 = r19;
        } else {
            kotlin.f.b(obj9);
            boolean z24 = com.ugreen.common.l.f27667a;
            String str13 = kVar5.f27596h;
            File file4 = kVar5.f27593e;
            Log.i("WrongDatabaseRepair", "start job: " + str13);
            l lVar10 = new l();
            lVar10.f27597a = 0;
            lVar10.f27598b = 0;
            lVar10.c = 0;
            lVar10.f27599d = 0;
            lVar10.f27600e = 0;
            lVar10.f27601f = 0;
            lVar10.f27602g = 0;
            lVar10.f27603h = 0;
            lVar10.f27604i = 0;
            lVar10.j = 0;
            lVar10.k = 0;
            lVar10.f27605l = 0;
            Ref$ObjectRef ref$ObjectRef34 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef35 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef36 = new Ref$ObjectRef();
            str = "WrongDatabaseRepair";
            Ref$ObjectRef ref$ObjectRef37 = new Ref$ObjectRef();
            try {
                if (kVar5.f27592d == null && file4 == null) {
                    try {
                        ?? L6 = l(context, kVar5.f27594f);
                        ref$ObjectRef37.element = L6;
                        FilesDao filesDao = L6.filesDao();
                        wrongDatabaseRepair$repairJob$3.L$0 = context;
                        wrongDatabaseRepair$repairJob$3.L$1 = kVar5;
                        wrongDatabaseRepair$repairJob$3.L$2 = lVar10;
                        wrongDatabaseRepair$repairJob$3.L$3 = ref$ObjectRef34;
                        wrongDatabaseRepair$repairJob$3.L$4 = ref$ObjectRef35;
                        wrongDatabaseRepair$repairJob$3.L$5 = ref$ObjectRef36;
                        wrongDatabaseRepair$repairJob$3.L$6 = ref$ObjectRef37;
                        wrongDatabaseRepair$repairJob$3.L$7 = mVar;
                        r12 = 1;
                        try {
                            wrongDatabaseRepair$repairJob$3.label = 1;
                            Object objCountZeroDeviceIdFiles = filesDao.countZeroDeviceIdFiles(wrongDatabaseRepair$repairJob$3);
                            if (objCountZeroDeviceIdFiles != coroutineSingletons) {
                                r13 = mVar;
                                lVar2 = lVar10;
                                obj9 = objCountZeroDeviceIdFiles;
                                ref$ObjectRef5 = ref$ObjectRef36;
                                ref$ObjectRef6 = ref$ObjectRef34;
                                context3 = context;
                                ref$ObjectRef7 = ref$ObjectRef35;
                                r14 = kVar5;
                                ref$ObjectRef8 = ref$ObjectRef37;
                                iIntValue = ((Number) obj9).intValue();
                                if (iIntValue > 0) {
                                    str8 = r14.f27595g;
                                    if (context3.getDatabasePath(str8).exists()) {
                                        throw new IllegalStateException(("zero device fix failed, target device db not found: " + str8 + ", files=" + iIntValue).toString());
                                    }
                                    r13.getClass();
                                    M11 = m(context3, str8);
                                    ref$ObjectRef7.element = M11;
                                    dataManagerDB6 = (DataManagerDB) ref$ObjectRef8.element;
                                    wrongDatabaseRepair$repairJob$3.L$0 = r14;
                                    wrongDatabaseRepair$repairJob$3.L$1 = lVar2;
                                    wrongDatabaseRepair$repairJob$3.L$2 = ref$ObjectRef6;
                                    wrongDatabaseRepair$repairJob$3.L$3 = ref$ObjectRef7;
                                    wrongDatabaseRepair$repairJob$3.L$4 = ref$ObjectRef5;
                                    wrongDatabaseRepair$repairJob$3.L$5 = ref$ObjectRef8;
                                    wrongDatabaseRepair$repairJob$3.L$6 = null;
                                    wrongDatabaseRepair$repairJob$3.L$7 = null;
                                    wrongDatabaseRepair$repairJob$3.label = 2;
                                    lVar6 = lVar2;
                                    r117 = r12;
                                    ref$ObjectRef19 = ref$ObjectRef6;
                                    z10 = false;
                                    if (r13.d(dataManagerDB6, M11, r14, lVar6, wrongDatabaseRepair$repairJob$3) != coroutineSingletons) {
                                        ref$ObjectRef18 = ref$ObjectRef8;
                                        ref$ObjectRef17 = ref$ObjectRef5;
                                        ref$ObjectRef16 = ref$ObjectRef19;
                                        lVar5 = lVar6;
                                        r116 = r14;
                                        r115 = r117;
                                        str12 = str;
                                        ref$ObjectRef15 = ref$ObjectRef18;
                                        ref$ObjectRef14 = ref$ObjectRef17;
                                        ref$ObjectRef13 = ref$ObjectRef16;
                                        r114 = r116;
                                        r113 = r115;
                                    }
                                } else {
                                    l lVar11 = lVar2;
                                    r113 = r12;
                                    str12 = "job migrated: ";
                                    Ref$ObjectRef ref$ObjectRef38 = ref$ObjectRef6;
                                    str12 = str;
                                    z10 = false;
                                    boolean z25 = com.ugreen.common.l.f27667a;
                                    Log.i(str12, "zero device fix skipped, no files: " + r14.f27594f);
                                    ref$ObjectRef15 = ref$ObjectRef8;
                                    ref$ObjectRef14 = ref$ObjectRef5;
                                    ref$ObjectRef13 = ref$ObjectRef38;
                                    lVar5 = lVar11;
                                    r114 = r14;
                                }
                                boolean z26 = com.ugreen.common.l.f27667a;
                                Log.i(str12, str12 + r114.f27596h + ", stats=" + lVar5);
                                r5 = ref$ObjectRef7;
                                str11 = str12;
                                r16 = r114;
                                r3 = ref$ObjectRef15;
                                obj = ref$ObjectRef14;
                                r8 = ref$ObjectRef13;
                                r19 = r113;
                                objM708constructorimpl = Result.m708constructorimpl(Boolean.TRUE);
                                r23 = r3;
                                r22 = obj;
                                r21 = r5;
                                r20 = r8;
                                r18 = r16;
                                r111 = r19;
                            }
                            return coroutineSingletons;
                        } catch (Throwable th21) {
                            th = th21;
                            r19 = 1;
                            str2 = str;
                            z10 = false;
                            r3 = ref$ObjectRef37;
                            str11 = str2;
                            r5 = ref$ObjectRef35;
                            r8 = ref$ObjectRef34;
                            r11 = kVar5;
                            obj = ref$ObjectRef36;
                            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                            r18 = r11;
                            r23 = r3;
                            r22 = obj;
                            r21 = r5;
                            r20 = r8;
                            r111 = r19;
                        }
                    } catch (Throwable th22) {
                        th = th22;
                        str2 = str;
                        z10 = false;
                        r19 = 1;
                    }
                } else {
                    str2 = str;
                    z10 = false;
                    r19 = 1;
                    r19 = 1;
                    r19 = 1;
                    if (file4 != null) {
                        try {
                            String name2 = file4.getName();
                            if (name2 != null) {
                                M10 = m(context, name2);
                            } else {
                                M10 = 0;
                            }
                        } catch (Throwable th23) {
                            th = th23;
                            r3 = ref$ObjectRef37;
                            str11 = str2;
                            r5 = ref$ObjectRef35;
                            r8 = ref$ObjectRef34;
                            r11 = kVar5;
                            obj = ref$ObjectRef36;
                        }
                    } else {
                        M10 = 0;
                    }
                    try {
                        ref$ObjectRef34.element = M10;
                        ?? M12 = m(context, kVar5.f27595g);
                        ref$ObjectRef35.element = M12;
                        DeviceManagerDB deviceManagerDB4 = (DeviceManagerDB) ref$ObjectRef34.element;
                        wrongDatabaseRepair$repairJob$3.L$0 = context;
                        wrongDatabaseRepair$repairJob$3.L$1 = kVar5;
                        wrongDatabaseRepair$repairJob$3.L$2 = lVar10;
                        wrongDatabaseRepair$repairJob$3.L$3 = ref$ObjectRef34;
                        wrongDatabaseRepair$repairJob$3.L$4 = ref$ObjectRef35;
                        wrongDatabaseRepair$repairJob$3.L$5 = ref$ObjectRef36;
                        wrongDatabaseRepair$repairJob$3.L$6 = ref$ObjectRef37;
                        wrongDatabaseRepair$repairJob$3.L$7 = mVar;
                        wrongDatabaseRepair$repairJob$3.label = 3;
                        wrongDatabaseRepair$repairJob$2 = wrongDatabaseRepair$repairJob$3;
                        str3 = "job migrated: ";
                        Object objG = mVar.g(deviceManagerDB4, M12, kVar5, lVar10, wrongDatabaseRepair$repairJob$2);
                        if (objG != coroutineSingletons) {
                            lVar = lVar10;
                            ref$ObjectRef = ref$ObjectRef36;
                            ref$ObjectRef2 = ref$ObjectRef34;
                            obj2 = objG;
                            context2 = context;
                            ref$ObjectRef3 = ref$ObjectRef37;
                            ref$ObjectRef4 = ref$ObjectRef35;
                            r10 = mVar;
                            kVar2 = kVar;
                            map = (Map) obj2;
                            file = kVar2.f27592d;
                            str4 = kVar2.f27594f;
                            if (file != null) {
                                String name3 = file.getName();
                                str = str2;
                                kotlin.jvm.internal.h.f(name3, "getName(...)");
                                r10.getClass();
                                ref$ObjectRef.element = l(context2, name3);
                                ref$ObjectRef3.element = l(context2, str4);
                                Object obj15 = ref$ObjectRef.element;
                                kotlin.jvm.internal.h.d(obj15);
                                dataManagerDB = (DataManagerDB) obj15;
                                Object obj16 = ref$ObjectRef3.element;
                                kotlin.jvm.internal.h.d(obj16);
                                dataManagerDB2 = (DataManagerDB) obj16;
                                wrongDatabaseRepair$repairJob$2.L$0 = kVar2;
                                wrongDatabaseRepair$repairJob$2.L$1 = lVar;
                                wrongDatabaseRepair$repairJob$2.L$2 = ref$ObjectRef2;
                                wrongDatabaseRepair$repairJob$2.L$3 = ref$ObjectRef4;
                                wrongDatabaseRepair$repairJob$2.L$4 = ref$ObjectRef;
                                wrongDatabaseRepair$repairJob$2.L$5 = ref$ObjectRef3;
                                wrongDatabaseRepair$repairJob$2.L$6 = r10;
                                wrongDatabaseRepair$repairJob$2.L$7 = null;
                                wrongDatabaseRepair$repairJob$2.label = 4;
                                obj3 = null;
                                str5 = str3;
                                wrongDatabaseRepair$repairJob$3 = wrongDatabaseRepair$repairJob$2;
                                ref$ObjectRef9 = ref$ObjectRef2;
                                i3 = 5;
                                if (r10.f(dataManagerDB, dataManagerDB2, map, lVar, wrongDatabaseRepair$repairJob$3) != coroutineSingletons) {
                                    Ref$ObjectRef ref$ObjectRef210 = ref$ObjectRef4;
                                    ref$ObjectRef10 = ref$ObjectRef9;
                                    ref$ObjectRef11 = ref$ObjectRef210;
                                    kVar3 = kVar2;
                                    lVar3 = lVar;
                                    r17 = r10;
                                    r110 = r19;
                                    i10 = i3;
                                    str6 = str5;
                                    r3 = ref$ObjectRef3;
                                    obj = ref$ObjectRef;
                                    r5 = ref$ObjectRef11;
                                    r8 = ref$ObjectRef10;
                                    lVar = lVar3;
                                    kVar4 = kVar3;
                                    obj4 = obj3;
                                    str7 = str;
                                    r15 = r17;
                                    r19 = r110;
                                    dataManagerDB3 = (DataManagerDB) r3.element;
                                    Object obj17 = r5.element;
                                    kotlin.jvm.internal.h.d(obj17);
                                    deviceManagerDB = (DeviceManagerDB) obj17;
                                    wrongDatabaseRepair$repairJob$3.L$0 = kVar4;
                                    wrongDatabaseRepair$repairJob$3.L$1 = lVar;
                                    wrongDatabaseRepair$repairJob$3.L$2 = r8;
                                    wrongDatabaseRepair$repairJob$3.L$3 = r5;
                                    wrongDatabaseRepair$repairJob$3.L$4 = obj;
                                    wrongDatabaseRepair$repairJob$3.L$5 = r3;
                                    wrongDatabaseRepair$repairJob$3.L$6 = obj4;
                                    wrongDatabaseRepair$repairJob$3.L$7 = obj4;
                                    wrongDatabaseRepair$repairJob$3.label = i10;
                                    r11 = kVar4;
                                    str11 = str7;
                                    if (r15.d(dataManagerDB3, deviceManagerDB, r11, lVar, wrongDatabaseRepair$repairJob$3) != coroutineSingletons) {
                                        r16 = r11;
                                        lVar4 = lVar;
                                        r3 = r3;
                                        obj = obj;
                                        r5 = r5;
                                        r8 = r8;
                                        r19 = r19;
                                        boolean z27 = com.ugreen.common.l.f27667a;
                                        Log.i(str11, str6 + r16.f27596h + ", stats=" + lVar4);
                                        r3 = r3;
                                        obj = obj;
                                        r5 = r5;
                                        r8 = r8;
                                        r16 = r16;
                                        r19 = r19;
                                        objM708constructorimpl = Result.m708constructorimpl(Boolean.TRUE);
                                        r23 = r3;
                                        r22 = obj;
                                        r21 = r5;
                                        r20 = r8;
                                        r18 = r16;
                                        r111 = r19;
                                    }
                                }
                            } else {
                                str6 = str3;
                                i10 = 5;
                                wrongDatabaseRepair$repairJob$3 = wrongDatabaseRepair$repairJob$2;
                                ref$ObjectRef12 = ref$ObjectRef2;
                                str7 = str2;
                                obj4 = null;
                                if (context2.getDatabasePath(str4).exists()) {
                                    r10.getClass();
                                    ref$ObjectRef3.element = l(context2, str4);
                                } else {
                                    boolean z114 = com.ugreen.common.l.f27667a;
                                    Log.i(str7, "skip zero device fix, target data db not found: " + str4);
                                }
                                r3 = ref$ObjectRef3;
                                obj = ref$ObjectRef;
                                r5 = ref$ObjectRef4;
                                kVar4 = kVar2;
                                r8 = ref$ObjectRef12;
                                r15 = r10;
                                r19 = r19;
                                dataManagerDB3 = (DataManagerDB) r3.element;
                                Object obj18 = r5.element;
                                kotlin.jvm.internal.h.d(obj18);
                                deviceManagerDB = (DeviceManagerDB) obj18;
                                wrongDatabaseRepair$repairJob$3.L$0 = kVar4;
                                wrongDatabaseRepair$repairJob$3.L$1 = lVar;
                                wrongDatabaseRepair$repairJob$3.L$2 = r8;
                                wrongDatabaseRepair$repairJob$3.L$3 = r5;
                                wrongDatabaseRepair$repairJob$3.L$4 = obj;
                                wrongDatabaseRepair$repairJob$3.L$5 = r3;
                                wrongDatabaseRepair$repairJob$3.L$6 = obj4;
                                wrongDatabaseRepair$repairJob$3.L$7 = obj4;
                                wrongDatabaseRepair$repairJob$3.label = i10;
                                r11 = kVar4;
                                str11 = str7;
                                if (r15.d(dataManagerDB3, deviceManagerDB, r11, lVar, wrongDatabaseRepair$repairJob$3) != coroutineSingletons) {
                                    r16 = r11;
                                    lVar4 = lVar;
                                    r3 = r3;
                                    obj = obj;
                                    r5 = r5;
                                    r8 = r8;
                                    r19 = r19;
                                    boolean z28 = com.ugreen.common.l.f27667a;
                                    Log.i(str11, str6 + r16.f27596h + ", stats=" + lVar4);
                                    r3 = r3;
                                    obj = obj;
                                    r5 = r5;
                                    r8 = r8;
                                    r16 = r16;
                                    r19 = r19;
                                    objM708constructorimpl = Result.m708constructorimpl(Boolean.TRUE);
                                    r23 = r3;
                                    r22 = obj;
                                    r21 = r5;
                                    r20 = r8;
                                    r18 = r16;
                                    r111 = r19;
                                }
                            }
                        }
                        return coroutineSingletons;
                    } catch (Throwable th24) {
                        th = th24;
                        str11 = str2;
                        r3 = ref$ObjectRef37;
                        obj = ref$ObjectRef36;
                        r5 = ref$ObjectRef35;
                        r8 = ref$ObjectRef34;
                        r11 = kVar;
                    }
                }
            } catch (Throwable th25) {
                th = th25;
                str11 = str;
                z10 = false;
                r19 = 1;
            }
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            r18 = r11;
            r23 = r3;
            r22 = obj;
            r21 = r5;
            r20 = r8;
            r111 = r19;
        }
        thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            if (thM711exceptionOrNullimpl instanceof SQLiteFullException) {
                boolean z115 = com.ugreen.common.l.f27667a;
                AbstractC1141j.z("job failed: SQLiteFullException ", r18.f27596h, str11);
            } else {
                boolean z116 = com.ugreen.common.l.f27667a;
                Log.e(str11, "job failed: " + r18.f27596h + ", " + kotlin.d.d(thM711exceptionOrNullimpl));
            }
        }
        bool = Boolean.FALSE;
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = bool;
        }
        zBooleanValue = ((Boolean) objM708constructorimpl).booleanValue();
        dataManagerDB4 = (DataManagerDB) r22.element;
        if (dataManagerDB4 != null) {
            dataManagerDB4.close();
        }
        dataManagerDB5 = (DataManagerDB) r23.element;
        if (dataManagerDB5 != null) {
            dataManagerDB5.close();
        }
        deviceManagerDB2 = (DeviceManagerDB) r20.element;
        if (deviceManagerDB2 != null) {
            deviceManagerDB2.close();
        }
        deviceManagerDB3 = (DeviceManagerDB) r21.element;
        if (deviceManagerDB3 != null) {
            deviceManagerDB3.close();
        }
        if (zBooleanValue) {
            r112 = r111;
            while (r1.hasNext()) {
                while (r2.hasNext()) {
                    if (file3.exists()) {
                        objM708constructorimpl2 = Result.m708constructorimpl(Boolean.valueOf(file3.delete()));
                        bool2 = Boolean.FALSE;
                        if (Result.m714isFailureimpl(objM708constructorimpl2)) {
                            objM708constructorimpl2 = bool2;
                        }
                        boolean zBooleanValue5 = ((Boolean) objM708constructorimpl2).booleanValue();
                        if (r112 == 0 && zBooleanValue5) {
                            r112 = r111;
                        } else {
                            r112 = z10;
                        }
                        boolean z117 = com.ugreen.common.l.f27667a;
                        Log.i(str11, "delete source " + file3.getName() + ": " + zBooleanValue5);
                    }
                }
            }
            if (r112 == 0) {
                boolean z118 = com.ugreen.common.l.f27667a;
                Log.w(str11, "source delete incomplete, job will retry: " + r18.f27596h);
            }
            r24 = r112;
        } else {
            r24 = z10;
        }
        return Boolean.valueOf((boolean) r24);
    }

    public static void b(LinkedHashSet linkedHashSet, JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        int length = jSONArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("countryId") : null;
            if (strOptString == null) {
                strOptString = "";
            }
            if (!q.N0(strOptString)) {
                linkedHashSet.add(strOptString);
            }
        }
    }

    public static String e(k kVar) {
        File file = kVar.f27592d;
        File file2 = kVar.f27593e;
        String str = null;
        String name = file != null ? file.getName() : null;
        String name2 = file2 != null ? file2.getName() : null;
        String str2 = kVar.f27594f;
        if (kVar.f27592d == null && file2 == null) {
            str = str2;
        }
        return D0.c.k("wrong_db_repair_v1_job_success_", s.I0(p.t0(new String[]{name, name2, str}), "_", null, null, null, 62));
    }

    public static DataManagerDB l(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
        androidx.room.s sVarB = androidx.room.g.b(applicationContext, DataManagerDB.class, str);
        sVarB.f13635d.add(com.ugreen.db.room.base.db.f.f28155a);
        AppDatabase.Companion.getClass();
        sVarB.a((R0.a[]) Arrays.copyOf(new R0.a[]{AppDatabase.MIGRATION_DATA_MANAGER_1_2, AppDatabase.MIGRATION_DATA_MANAGER_2_3, AppDatabase.MIGRATION_DATA_MANAGER_3_4, AppDatabase.MIGRATION_DATA_MANAGER_4_5, AppDatabase.MIGRATION_DATA_MANAGER_5_6, AppDatabase.MIGRATION_DATA_MANAGER_6_7}, 6));
        return (DataManagerDB) sVarB.b();
    }

    public static DeviceManagerDB m(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
        androidx.room.s sVarB = androidx.room.g.b(applicationContext, DeviceManagerDB.class, str);
        sVarB.f13635d.add(com.ugreen.db.room.base.db.f.f28155a);
        return (DeviceManagerDB) sVarB.b();
    }

    public static void n(int i3) {
        com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info").o(i3, "wrong_db_repair_v1_status");
        E0 e10 = (E0) f27608d.getValue();
        Integer numValueOf = Integer.valueOf(i3);
        U0 u3 = (U0) e10;
        u3.getClass();
        u3.l(null, numValueOf);
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("WrongDatabaseRepair", "set repair status: " + i3);
    }

    public static void o(Context context) {
        Context applicationContext = context.getApplicationContext();
        p162m9.k kVar = p162m9.k.f35923d;
        p162m9.j jVarA = kVar.a();
        jVarA.getClass();
        if (!(jVarA instanceof p162m9.h) && !(jVarA instanceof p162m9.c) && (Build.VERSION.SDK_INT >= 28 || !(jVarA instanceof p162m9.i))) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.d("WrongDatabaseRepair", "skip: DMMigr status=" + kVar.a());
            return;
        }
        if (com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info").g("wrong_db_repair_v1_status") == 2) {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.d("WrongDatabaseRepair", "skip: repair version 1 already success");
        } else if (!f27607b.compareAndSet(false, true)) {
            boolean z12 = com.ugreen.common.l.f27667a;
            Log.d("WrongDatabaseRepair", "skip: repair already running");
        } else {
            n(1);
            D.A(c, null, null, new WrongDatabaseRepair$start$1(applicationContext, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ContinuationImpl continuationImpl) {
        WrongDatabaseRepair$awaitCompletion$1 wrongDatabaseRepair$awaitCompletion$1;
        if (continuationImpl instanceof WrongDatabaseRepair$awaitCompletion$1) {
            wrongDatabaseRepair$awaitCompletion$1 = (WrongDatabaseRepair$awaitCompletion$1) continuationImpl;
            int i3 = wrongDatabaseRepair$awaitCompletion$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                wrongDatabaseRepair$awaitCompletion$1.label = i3 - Integer.MIN_VALUE;
            } else {
                wrongDatabaseRepair$awaitCompletion$1 = new WrongDatabaseRepair$awaitCompletion$1(this, continuationImpl);
            }
        } else {
            wrongDatabaseRepair$awaitCompletion$1 = new WrongDatabaseRepair$awaitCompletion$1(this, continuationImpl);
        }
        Object objN = wrongDatabaseRepair$awaitCompletion$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = wrongDatabaseRepair$awaitCompletion$1.label;
        if (i10 == 0) {
            kotlin.f.b(objN);
            E0 e10 = (E0) f27608d.getValue();
            WrongDatabaseRepair$awaitCompletion$2 wrongDatabaseRepair$awaitCompletion$2 = new WrongDatabaseRepair$awaitCompletion$2(null);
            wrongDatabaseRepair$awaitCompletion$1.label = 1;
            objN = AbstractC2086k.n(e10, wrongDatabaseRepair$awaitCompletion$2, wrongDatabaseRepair$awaitCompletion$1);
            if (objN == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objN);
        }
        return Boolean.valueOf(((Number) objN).intValue() == 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object d(DataManagerDB dataManagerDB, DeviceManagerDB deviceManagerDB, k kVar, l lVar, ContinuationImpl continuationImpl) {
        WrongDatabaseRepair$fixZeroDeviceIdFiles$1 wrongDatabaseRepair$fixZeroDeviceIdFiles$1;
        DeviceManagerDB deviceManagerDB2;
        l lVar2;
        DataManagerDB dataManagerDB2;
        k kVar2;
        k kVar3;
        List list;
        DataManagerDB dataManagerDB3;
        l lVar3;
        Long l3;
        Long l10;
        l lVar4;
        k kVar4;
        DataManagerDB dataManagerDB4;
        List list2;
        Iterator it;
        if (continuationImpl instanceof WrongDatabaseRepair$fixZeroDeviceIdFiles$1) {
            wrongDatabaseRepair$fixZeroDeviceIdFiles$1 = (WrongDatabaseRepair$fixZeroDeviceIdFiles$1) continuationImpl;
            int i3 = wrongDatabaseRepair$fixZeroDeviceIdFiles$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                wrongDatabaseRepair$fixZeroDeviceIdFiles$1.label = i3 - Integer.MIN_VALUE;
            } else {
                wrongDatabaseRepair$fixZeroDeviceIdFiles$1 = new WrongDatabaseRepair$fixZeroDeviceIdFiles$1(this, continuationImpl);
            }
        } else {
            wrongDatabaseRepair$fixZeroDeviceIdFiles$1 = new WrongDatabaseRepair$fixZeroDeviceIdFiles$1(this, continuationImpl);
        }
        Object zeroDeviceIdFiles = wrongDatabaseRepair$fixZeroDeviceIdFiles$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = wrongDatabaseRepair$fixZeroDeviceIdFiles$1.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i10 == 0) {
            kotlin.f.b(zeroDeviceIdFiles);
            if (dataManagerDB == null) {
                return mVar;
            }
            FilesDao filesDao = dataManagerDB.filesDao();
            wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$0 = dataManagerDB;
            deviceManagerDB2 = deviceManagerDB;
            wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$1 = deviceManagerDB2;
            wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$2 = kVar;
            lVar2 = lVar;
            wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$3 = lVar2;
            wrongDatabaseRepair$fixZeroDeviceIdFiles$1.label = 1;
            zeroDeviceIdFiles = filesDao.getZeroDeviceIdFiles(wrongDatabaseRepair$fixZeroDeviceIdFiles$1);
            if (zeroDeviceIdFiles != coroutineSingletons) {
                dataManagerDB2 = dataManagerDB;
                kVar2 = kVar;
            }
            return coroutineSingletons;
        }
        if (i10 == 1) {
            l lVar5 = (l) wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$3;
            k kVar5 = (k) wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$2;
            DeviceManagerDB deviceManagerDB3 = (DeviceManagerDB) wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$1;
            dataManagerDB2 = (DataManagerDB) wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$0;
            kotlin.f.b(zeroDeviceIdFiles);
            lVar2 = lVar5;
            kVar2 = kVar5;
            deviceManagerDB2 = deviceManagerDB3;
        } else if (i10 == 2) {
            list = (List) wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$3;
            lVar3 = (l) wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$2;
            kVar3 = (k) wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$1;
            dataManagerDB3 = (DataManagerDB) wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$0;
            kotlin.f.b(zeroDeviceIdFiles);
            l3 = (Long) zeroDeviceIdFiles;
            if (l3 != null || l3.longValue() <= 0) {
                lVar3.f27605l = list.size() + lVar3.f27605l;
                throw new IllegalStateException(("zero device fix failed, target device db is empty: " + kVar3.f27595g + ", files=" + list.size()).toString());
            }
            boolean z10 = com.ugreen.common.l.f27667a;
            String str = kVar3.f27594f;
            String str2 = kVar3.f27595g;
            ArrayList arrayList = new ArrayList(u.h0(list));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((FilesEntity) it2.next()).getId());
            }
            WrongDatabaseRepair$fixZeroDeviceIdFiles$1 wrongDatabaseRepair$fixZeroDeviceIdFiles$2 = wrongDatabaseRepair$fixZeroDeviceIdFiles$1;
            StringBuilder sbO = androidx.media3.common.d.o("zero device fix start: data=", str, ", device=", str2, ", targetDeviceId=");
            sbO.append(l3);
            sbO.append(", files=");
            sbO.append(arrayList);
            Log.i("WrongDatabaseRepair", sbO.toString());
            l10 = l3;
            lVar4 = lVar3;
            kVar4 = kVar3;
            dataManagerDB4 = dataManagerDB3;
            list2 = list;
            it = s.w0(list, 200).iterator();
            wrongDatabaseRepair$fixZeroDeviceIdFiles$1 = wrongDatabaseRepair$fixZeroDeviceIdFiles$2;
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$5;
            Long l11 = (Long) wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$4;
            list2 = (List) wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$3;
            l lVar6 = (l) wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$2;
            k kVar6 = (k) wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$1;
            DataManagerDB dataManagerDB5 = (DataManagerDB) wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$0;
            kotlin.f.b(zeroDeviceIdFiles);
            l10 = l11;
            lVar4 = lVar6;
            kVar4 = kVar6;
            dataManagerDB4 = dataManagerDB5;
        }
        while (it.hasNext()) {
            WrongDatabaseRepair$fixZeroDeviceIdFiles$3$1 wrongDatabaseRepair$fixZeroDeviceIdFiles$3$1 = new WrongDatabaseRepair$fixZeroDeviceIdFiles$3$1((List) it.next(), dataManagerDB4, l10, lVar4, null);
            wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$0 = dataManagerDB4;
            wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$1 = kVar4;
            wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$2 = lVar4;
            wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$3 = list2;
            wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$4 = l10;
            wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$5 = it;
            wrongDatabaseRepair$fixZeroDeviceIdFiles$1.label = 3;
            if (androidx.room.g.h(dataManagerDB4, wrongDatabaseRepair$fixZeroDeviceIdFiles$3$1, wrongDatabaseRepair$fixZeroDeviceIdFiles$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        if (lVar4.f27605l > 0) {
            throw new IllegalStateException(("zero device fix incomplete: " + kVar4.f27596h + ", failed=" + lVar4.f27605l).toString());
        }
        boolean z11 = com.ugreen.common.l.f27667a;
        Log.i("WrongDatabaseRepair", "zero device fix success: " + kVar4.f27594f + ", deviceId=" + l10 + ", count=" + list2.size());
        return mVar;
        List list3 = (List) zeroDeviceIdFiles;
        if (list3.isEmpty()) {
            boolean z12 = com.ugreen.common.l.f27667a;
            D0.c.B("zero device fix skipped, no files: ", kVar2.f27594f, "WrongDatabaseRepair");
            return mVar;
        }
        DevicesDao devicesDao = deviceManagerDB2.devicesDao();
        wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$0 = dataManagerDB2;
        wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$1 = kVar2;
        wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$2 = lVar2;
        wrongDatabaseRepair$fixZeroDeviceIdFiles$1.L$3 = list3;
        wrongDatabaseRepair$fixZeroDeviceIdFiles$1.label = 2;
        Object latestDeviceId = devicesDao.getLatestDeviceId(wrongDatabaseRepair$fixZeroDeviceIdFiles$1);
        if (latestDeviceId != coroutineSingletons) {
            kVar3 = kVar2;
            list = list3;
            zeroDeviceIdFiles = latestDeviceId;
            dataManagerDB3 = dataManagerDB2;
            lVar3 = lVar2;
            l3 = (Long) zeroDeviceIdFiles;
            if (l3 != null) {
            }
            lVar3.f27605l = list.size() + lVar3.f27605l;
            throw new IllegalStateException(("zero device fix failed, target device db is empty: " + kVar3.f27595g + ", files=" + list.size()).toString());
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b4 A[PHI: r2 r3 r5 r15
  0x00b4: PHI (r2v4 com.ugreen.db.room.base.db.DataManagerDB) = (r2v3 com.ugreen.db.room.base.db.DataManagerDB), (r2v6 com.ugreen.db.room.base.db.DataManagerDB) binds: [B:31:0x00b1, B:18:0x003b] A[DONT_GENERATE, DONT_INLINE]
  0x00b4: PHI (r3v2 com.ugreen.db.room.base.db.DataManagerDB) = (r3v1 com.ugreen.db.room.base.db.DataManagerDB), (r3v3 com.ugreen.db.room.base.db.DataManagerDB) binds: [B:31:0x00b1, B:18:0x003b] A[DONT_GENERATE, DONT_INLINE]
  0x00b4: PHI (r5v3 com.ugreen.common.dbmigr.l) = (r5v2 com.ugreen.common.dbmigr.l), (r5v5 com.ugreen.common.dbmigr.l) binds: [B:31:0x00b1, B:18:0x003b] A[DONT_GENERATE, DONT_INLINE]
  0x00b4: PHI (r15v5 java.lang.Object) = (r15v4 java.lang.Object), (r15v1 java.lang.Object) binds: [B:31:0x00b1, B:18:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c5, code lost:
    
        if (k(r2, r3, (java.util.Map) r15, r5, r6) == r0) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(com.ugreen.db.room.base.db.DataManagerDB r11, com.ugreen.db.room.base.db.DataManagerDB r12, java.util.Map r13, com.ugreen.common.dbmigr.l r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.common.dbmigr.m.f(com.ugreen.db.room.base.db.DataManagerDB, com.ugreen.db.room.base.db.DataManagerDB, java.util.Map, com.ugreen.common.dbmigr.l, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:? A[LOOP:0: B:25:0x009d->B:34:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object g(DeviceManagerDB deviceManagerDB, DeviceManagerDB deviceManagerDB2, k kVar, l lVar, ContinuationImpl continuationImpl) {
        WrongDatabaseRepair$migrateDevices$1 wrongDatabaseRepair$migrateDevices$1;
        l lVar2;
        Map map;
        DeviceManagerDB deviceManagerDB3;
        k kVar2;
        Map map2;
        Iterator it;
        k kVar3;
        l lVar3;
        DeviceManagerDB deviceManagerDB4;
        WrongDatabaseRepair$migrateDevices$2$1 wrongDatabaseRepair$migrateDevices$2$1;
        if (continuationImpl instanceof WrongDatabaseRepair$migrateDevices$1) {
            wrongDatabaseRepair$migrateDevices$1 = (WrongDatabaseRepair$migrateDevices$1) continuationImpl;
            int i3 = wrongDatabaseRepair$migrateDevices$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                wrongDatabaseRepair$migrateDevices$1.label = i3 - Integer.MIN_VALUE;
            } else {
                wrongDatabaseRepair$migrateDevices$1 = new WrongDatabaseRepair$migrateDevices$1(this, continuationImpl);
            }
        } else {
            wrongDatabaseRepair$migrateDevices$1 = new WrongDatabaseRepair$migrateDevices$1(this, continuationImpl);
        }
        Object obj = wrongDatabaseRepair$migrateDevices$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = wrongDatabaseRepair$migrateDevices$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            if (deviceManagerDB == null) {
                return E.J();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            DevicesDao devicesDao = deviceManagerDB.devicesDao();
            wrongDatabaseRepair$migrateDevices$1.L$0 = deviceManagerDB2;
            wrongDatabaseRepair$migrateDevices$1.L$1 = kVar;
            lVar2 = lVar;
            wrongDatabaseRepair$migrateDevices$1.L$2 = lVar2;
            wrongDatabaseRepair$migrateDevices$1.L$3 = linkedHashMap;
            wrongDatabaseRepair$migrateDevices$1.label = 1;
            Object all = devicesDao.getAll(wrongDatabaseRepair$migrateDevices$1);
            if (all != coroutineSingletons) {
                obj = all;
                map = linkedHashMap;
                deviceManagerDB3 = deviceManagerDB2;
                kVar2 = kVar;
            }
            return coroutineSingletons;
        }
        if (i10 == 1) {
            map = (Map) wrongDatabaseRepair$migrateDevices$1.L$3;
            l lVar4 = (l) wrongDatabaseRepair$migrateDevices$1.L$2;
            kVar2 = (k) wrongDatabaseRepair$migrateDevices$1.L$1;
            DeviceManagerDB deviceManagerDB5 = (DeviceManagerDB) wrongDatabaseRepair$migrateDevices$1.L$0;
            kotlin.f.b(obj);
            lVar2 = lVar4;
            deviceManagerDB3 = deviceManagerDB5;
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) wrongDatabaseRepair$migrateDevices$1.L$4;
            Map map3 = (Map) wrongDatabaseRepair$migrateDevices$1.L$3;
            l lVar5 = (l) wrongDatabaseRepair$migrateDevices$1.L$2;
            k kVar4 = (k) wrongDatabaseRepair$migrateDevices$1.L$1;
            deviceManagerDB4 = (DeviceManagerDB) wrongDatabaseRepair$migrateDevices$1.L$0;
            kotlin.f.b(obj);
            map2 = map3;
            lVar3 = lVar5;
            kVar3 = kVar4;
        }
        while (it.hasNext()) {
            wrongDatabaseRepair$migrateDevices$2$1 = new WrongDatabaseRepair$migrateDevices$2$1((List) it.next(), deviceManagerDB4, kVar3, map2, lVar3, null);
            wrongDatabaseRepair$migrateDevices$1.L$0 = deviceManagerDB4;
            wrongDatabaseRepair$migrateDevices$1.L$1 = kVar3;
            wrongDatabaseRepair$migrateDevices$1.L$2 = lVar3;
            wrongDatabaseRepair$migrateDevices$1.L$3 = map2;
            wrongDatabaseRepair$migrateDevices$1.L$4 = it;
            wrongDatabaseRepair$migrateDevices$1.label = 2;
            if (androidx.room.g.h(deviceManagerDB4, wrongDatabaseRepair$migrateDevices$2$1, wrongDatabaseRepair$migrateDevices$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return map2;
        map2 = map;
        it = s.w0((List) obj, 200).iterator();
        kVar3 = kVar2;
        lVar3 = lVar2;
        deviceManagerDB4 = deviceManagerDB3;
        while (it.hasNext()) {
            wrongDatabaseRepair$migrateDevices$2$1 = new WrongDatabaseRepair$migrateDevices$2$1((List) it.next(), deviceManagerDB4, kVar3, map2, lVar3, null);
            wrongDatabaseRepair$migrateDevices$1.L$0 = deviceManagerDB4;
            wrongDatabaseRepair$migrateDevices$1.L$1 = kVar3;
            wrongDatabaseRepair$migrateDevices$1.L$2 = lVar3;
            wrongDatabaseRepair$migrateDevices$1.L$3 = map2;
            wrongDatabaseRepair$migrateDevices$1.L$4 = it;
            wrongDatabaseRepair$migrateDevices$1.label = 2;
            if (androidx.room.g.h(deviceManagerDB4, wrongDatabaseRepair$migrateDevices$2$1, wrongDatabaseRepair$migrateDevices$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return map2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0083  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:? A[LOOP:0: B:20:0x007d->B:30:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006b, code lost:
    
        if (r15 == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(com.ugreen.db.room.base.db.DataManagerDB r11, com.ugreen.db.room.base.db.DataManagerDB r12, java.util.Map r13, com.ugreen.common.dbmigr.l r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) {
        /*
            r10 = this;
            boolean r0 = r15 instanceof com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateFiles$1
            if (r0 == 0) goto L13
            r0 = r15
            com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateFiles$1 r0 = (com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateFiles$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateFiles$1 r0 = new com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateFiles$1
            r0.<init>(r10, r15)
        L18:
            java.lang.Object r15 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L58
            if (r2 == r4) goto L45
            if (r2 != r3) goto L3d
            java.lang.Object r11 = r0.L$3
            java.util.Iterator r11 = (java.util.Iterator) r11
            java.lang.Object r12 = r0.L$2
            com.ugreen.common.dbmigr.l r12 = (com.ugreen.common.dbmigr.l) r12
            java.lang.Object r13 = r0.L$1
            java.util.Map r13 = (java.util.Map) r13
            java.lang.Object r14 = r0.L$0
            com.ugreen.db.room.base.db.DataManagerDB r14 = (com.ugreen.db.room.base.db.DataManagerDB) r14
            kotlin.f.b(r15)
            r7 = r12
            r8 = r13
            r6 = r14
            goto L7d
        L3d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L45:
            java.lang.Object r11 = r0.L$2
            r14 = r11
            com.ugreen.common.dbmigr.l r14 = (com.ugreen.common.dbmigr.l) r14
            java.lang.Object r11 = r0.L$1
            r13 = r11
            java.util.Map r13 = (java.util.Map) r13
            java.lang.Object r11 = r0.L$0
            r12 = r11
            com.ugreen.db.room.base.db.DataManagerDB r12 = (com.ugreen.db.room.base.db.DataManagerDB) r12
            kotlin.f.b(r15)
            goto L6e
        L58:
            kotlin.f.b(r15)
            com.ugreen.db.room.base.dao.datamanager.FilesDao r11 = r11.filesDao()
            r0.L$0 = r12
            r0.L$1 = r13
            r0.L$2 = r14
            r0.label = r4
            java.lang.Object r15 = r11.getAll(r0)
            if (r15 != r1) goto L6e
            goto La0
        L6e:
            java.lang.Iterable r15 = (java.lang.Iterable) r15
            r11 = 200(0xc8, float:2.8E-43)
            java.util.ArrayList r11 = kotlin.collections.s.w0(r15, r11)
            java.util.Iterator r11 = r11.iterator()
            r6 = r12
            r8 = r13
            r7 = r14
        L7d:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto La1
            java.lang.Object r12 = r11.next()
            r5 = r12
            java.util.List r5 = (java.util.List) r5
            com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateFiles$2$1 r4 = new com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateFiles$2$1
            r9 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            r0.L$0 = r6
            r0.L$1 = r8
            r0.L$2 = r7
            r0.L$3 = r11
            r0.label = r3
            java.lang.Object r12 = androidx.room.g.h(r6, r4, r0)
            if (r12 != r1) goto L7d
        La0:
            return r1
        La1:
            kotlin.m r11 = kotlin.m.f33901a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.common.dbmigr.m.h(com.ugreen.db.room.base.db.DataManagerDB, com.ugreen.db.room.base.db.DataManagerDB, java.util.Map, com.ugreen.common.dbmigr.l, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x008a  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:? A[LOOP:0: B:21:0x0084->B:30:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(DataManagerDB dataManagerDB, DataManagerDB dataManagerDB2, l lVar, ContinuationImpl continuationImpl) {
        WrongDatabaseRepair$migrateRecordings$1 wrongDatabaseRepair$migrateRecordings$1;
        Map map;
        Map map2;
        DataManagerDB dataManagerDB3;
        l lVar2;
        Iterator it;
        WrongDatabaseRepair$migrateRecordings$2$1 wrongDatabaseRepair$migrateRecordings$2$1;
        if (continuationImpl instanceof WrongDatabaseRepair$migrateRecordings$1) {
            wrongDatabaseRepair$migrateRecordings$1 = (WrongDatabaseRepair$migrateRecordings$1) continuationImpl;
            int i3 = wrongDatabaseRepair$migrateRecordings$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                wrongDatabaseRepair$migrateRecordings$1.label = i3 - Integer.MIN_VALUE;
            } else {
                wrongDatabaseRepair$migrateRecordings$1 = new WrongDatabaseRepair$migrateRecordings$1(this, continuationImpl);
            }
        } else {
            wrongDatabaseRepair$migrateRecordings$1 = new WrongDatabaseRepair$migrateRecordings$1(this, continuationImpl);
        }
        Object obj = wrongDatabaseRepair$migrateRecordings$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = wrongDatabaseRepair$migrateRecordings$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            RecordingsDao recordingsDao = dataManagerDB.recordingsDao();
            wrongDatabaseRepair$migrateRecordings$1.L$0 = dataManagerDB2;
            wrongDatabaseRepair$migrateRecordings$1.L$1 = lVar;
            wrongDatabaseRepair$migrateRecordings$1.L$2 = linkedHashMap;
            wrongDatabaseRepair$migrateRecordings$1.label = 1;
            Object all = recordingsDao.getAll(wrongDatabaseRepair$migrateRecordings$1);
            if (all != coroutineSingletons) {
                obj = all;
                map = linkedHashMap;
            }
            return coroutineSingletons;
        }
        if (i10 == 1) {
            map = (Map) wrongDatabaseRepair$migrateRecordings$1.L$2;
            lVar = (l) wrongDatabaseRepair$migrateRecordings$1.L$1;
            dataManagerDB2 = (DataManagerDB) wrongDatabaseRepair$migrateRecordings$1.L$0;
            kotlin.f.b(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) wrongDatabaseRepair$migrateRecordings$1.L$3;
            Map map3 = (Map) wrongDatabaseRepair$migrateRecordings$1.L$2;
            l lVar3 = (l) wrongDatabaseRepair$migrateRecordings$1.L$1;
            DataManagerDB dataManagerDB4 = (DataManagerDB) wrongDatabaseRepair$migrateRecordings$1.L$0;
            kotlin.f.b(obj);
            map2 = map3;
            lVar2 = lVar3;
            dataManagerDB3 = dataManagerDB4;
        }
        while (it.hasNext()) {
            wrongDatabaseRepair$migrateRecordings$2$1 = new WrongDatabaseRepair$migrateRecordings$2$1((List) it.next(), dataManagerDB3, map2, lVar2, null);
            wrongDatabaseRepair$migrateRecordings$1.L$0 = dataManagerDB3;
            wrongDatabaseRepair$migrateRecordings$1.L$1 = lVar2;
            wrongDatabaseRepair$migrateRecordings$1.L$2 = map2;
            wrongDatabaseRepair$migrateRecordings$1.L$3 = it;
            wrongDatabaseRepair$migrateRecordings$1.label = 2;
            if (androidx.room.g.h(dataManagerDB3, wrongDatabaseRepair$migrateRecordings$2$1, wrongDatabaseRepair$migrateRecordings$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return map2;
        map2 = map;
        dataManagerDB3 = dataManagerDB2;
        lVar2 = lVar;
        it = s.w0((Iterable) obj, 200).iterator();
        while (it.hasNext()) {
            wrongDatabaseRepair$migrateRecordings$2$1 = new WrongDatabaseRepair$migrateRecordings$2$1((List) it.next(), dataManagerDB3, map2, lVar2, null);
            wrongDatabaseRepair$migrateRecordings$1.L$0 = dataManagerDB3;
            wrongDatabaseRepair$migrateRecordings$1.L$1 = lVar2;
            wrongDatabaseRepair$migrateRecordings$1.L$2 = map2;
            wrongDatabaseRepair$migrateRecordings$1.L$3 = it;
            wrongDatabaseRepair$migrateRecordings$1.label = 2;
            if (androidx.room.g.h(dataManagerDB3, wrongDatabaseRepair$migrateRecordings$2$1, wrongDatabaseRepair$migrateRecordings$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return map2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x009d  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:? A[LOOP:0: B:21:0x0097->B:30:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object j(DataManagerDB dataManagerDB, DataManagerDB dataManagerDB2, Map map, l lVar, ContinuationImpl continuationImpl) {
        WrongDatabaseRepair$migrateTranscriptions$1 wrongDatabaseRepair$migrateTranscriptions$1;
        l lVar2;
        Map map2;
        DataManagerDB dataManagerDB3;
        Map map3;
        Map map4;
        Iterator it;
        DataManagerDB dataManagerDB4;
        l lVar3;
        Map map5;
        WrongDatabaseRepair$migrateTranscriptions$2$1 wrongDatabaseRepair$migrateTranscriptions$2$1;
        if (continuationImpl instanceof WrongDatabaseRepair$migrateTranscriptions$1) {
            wrongDatabaseRepair$migrateTranscriptions$1 = (WrongDatabaseRepair$migrateTranscriptions$1) continuationImpl;
            int i3 = wrongDatabaseRepair$migrateTranscriptions$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                wrongDatabaseRepair$migrateTranscriptions$1.label = i3 - Integer.MIN_VALUE;
            } else {
                wrongDatabaseRepair$migrateTranscriptions$1 = new WrongDatabaseRepair$migrateTranscriptions$1(this, continuationImpl);
            }
        } else {
            wrongDatabaseRepair$migrateTranscriptions$1 = new WrongDatabaseRepair$migrateTranscriptions$1(this, continuationImpl);
        }
        Object obj = wrongDatabaseRepair$migrateTranscriptions$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = wrongDatabaseRepair$migrateTranscriptions$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            TranscriptionDao transcriptionDao = dataManagerDB.transcriptionDao();
            wrongDatabaseRepair$migrateTranscriptions$1.L$0 = dataManagerDB2;
            wrongDatabaseRepair$migrateTranscriptions$1.L$1 = map;
            lVar2 = lVar;
            wrongDatabaseRepair$migrateTranscriptions$1.L$2 = lVar2;
            wrongDatabaseRepair$migrateTranscriptions$1.L$3 = linkedHashMap;
            wrongDatabaseRepair$migrateTranscriptions$1.label = 1;
            Object all = transcriptionDao.getAll(wrongDatabaseRepair$migrateTranscriptions$1);
            if (all != coroutineSingletons) {
                obj = all;
                map2 = linkedHashMap;
                dataManagerDB3 = dataManagerDB2;
                map3 = map;
            }
            return coroutineSingletons;
        }
        if (i10 == 1) {
            map2 = (Map) wrongDatabaseRepair$migrateTranscriptions$1.L$3;
            l lVar4 = (l) wrongDatabaseRepair$migrateTranscriptions$1.L$2;
            map3 = (Map) wrongDatabaseRepair$migrateTranscriptions$1.L$1;
            DataManagerDB dataManagerDB5 = (DataManagerDB) wrongDatabaseRepair$migrateTranscriptions$1.L$0;
            kotlin.f.b(obj);
            lVar2 = lVar4;
            dataManagerDB3 = dataManagerDB5;
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) wrongDatabaseRepair$migrateTranscriptions$1.L$4;
            Map map6 = (Map) wrongDatabaseRepair$migrateTranscriptions$1.L$3;
            l lVar5 = (l) wrongDatabaseRepair$migrateTranscriptions$1.L$2;
            Map map7 = (Map) wrongDatabaseRepair$migrateTranscriptions$1.L$1;
            DataManagerDB dataManagerDB6 = (DataManagerDB) wrongDatabaseRepair$migrateTranscriptions$1.L$0;
            kotlin.f.b(obj);
            map4 = map6;
            lVar3 = lVar5;
            dataManagerDB4 = dataManagerDB6;
            map5 = map7;
        }
        while (it.hasNext()) {
            wrongDatabaseRepair$migrateTranscriptions$2$1 = new WrongDatabaseRepair$migrateTranscriptions$2$1((List) it.next(), map5, lVar3, dataManagerDB4, map4, null);
            wrongDatabaseRepair$migrateTranscriptions$1.L$0 = dataManagerDB4;
            wrongDatabaseRepair$migrateTranscriptions$1.L$1 = map5;
            wrongDatabaseRepair$migrateTranscriptions$1.L$2 = lVar3;
            wrongDatabaseRepair$migrateTranscriptions$1.L$3 = map4;
            wrongDatabaseRepair$migrateTranscriptions$1.L$4 = it;
            wrongDatabaseRepair$migrateTranscriptions$1.label = 2;
            if (androidx.room.g.h(dataManagerDB4, wrongDatabaseRepair$migrateTranscriptions$2$1, wrongDatabaseRepair$migrateTranscriptions$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return map4;
        map4 = map2;
        it = s.w0((Iterable) obj, 200).iterator();
        dataManagerDB4 = dataManagerDB3;
        lVar3 = lVar2;
        map5 = map3;
        while (it.hasNext()) {
            wrongDatabaseRepair$migrateTranscriptions$2$1 = new WrongDatabaseRepair$migrateTranscriptions$2$1((List) it.next(), map5, lVar3, dataManagerDB4, map4, null);
            wrongDatabaseRepair$migrateTranscriptions$1.L$0 = dataManagerDB4;
            wrongDatabaseRepair$migrateTranscriptions$1.L$1 = map5;
            wrongDatabaseRepair$migrateTranscriptions$1.L$2 = lVar3;
            wrongDatabaseRepair$migrateTranscriptions$1.L$3 = map4;
            wrongDatabaseRepair$migrateTranscriptions$1.L$4 = it;
            wrongDatabaseRepair$migrateTranscriptions$1.label = 2;
            if (androidx.room.g.h(dataManagerDB4, wrongDatabaseRepair$migrateTranscriptions$2$1, wrongDatabaseRepair$migrateTranscriptions$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return map4;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0083  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:? A[LOOP:0: B:20:0x007d->B:30:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006b, code lost:
    
        if (r15 == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(com.ugreen.db.room.base.db.DataManagerDB r11, com.ugreen.db.room.base.db.DataManagerDB r12, java.util.Map r13, com.ugreen.common.dbmigr.l r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) {
        /*
            r10 = this;
            boolean r0 = r15 instanceof com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateTranslations$1
            if (r0 == 0) goto L13
            r0 = r15
            com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateTranslations$1 r0 = (com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateTranslations$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateTranslations$1 r0 = new com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateTranslations$1
            r0.<init>(r10, r15)
        L18:
            java.lang.Object r15 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L58
            if (r2 == r4) goto L45
            if (r2 != r3) goto L3d
            java.lang.Object r11 = r0.L$3
            java.util.Iterator r11 = (java.util.Iterator) r11
            java.lang.Object r12 = r0.L$2
            com.ugreen.common.dbmigr.l r12 = (com.ugreen.common.dbmigr.l) r12
            java.lang.Object r13 = r0.L$1
            java.util.Map r13 = (java.util.Map) r13
            java.lang.Object r14 = r0.L$0
            com.ugreen.db.room.base.db.DataManagerDB r14 = (com.ugreen.db.room.base.db.DataManagerDB) r14
            kotlin.f.b(r15)
            r7 = r12
            r6 = r13
            r8 = r14
            goto L7d
        L3d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L45:
            java.lang.Object r11 = r0.L$2
            r14 = r11
            com.ugreen.common.dbmigr.l r14 = (com.ugreen.common.dbmigr.l) r14
            java.lang.Object r11 = r0.L$1
            r13 = r11
            java.util.Map r13 = (java.util.Map) r13
            java.lang.Object r11 = r0.L$0
            r12 = r11
            com.ugreen.db.room.base.db.DataManagerDB r12 = (com.ugreen.db.room.base.db.DataManagerDB) r12
            kotlin.f.b(r15)
            goto L6e
        L58:
            kotlin.f.b(r15)
            com.ugreen.db.room.base.dao.datamanager.TranslationDao r11 = r11.translationDao()
            r0.L$0 = r12
            r0.L$1 = r13
            r0.L$2 = r14
            r0.label = r4
            java.lang.Object r15 = r11.getAll(r0)
            if (r15 != r1) goto L6e
            goto La0
        L6e:
            java.lang.Iterable r15 = (java.lang.Iterable) r15
            r11 = 200(0xc8, float:2.8E-43)
            java.util.ArrayList r11 = kotlin.collections.s.w0(r15, r11)
            java.util.Iterator r11 = r11.iterator()
            r8 = r12
            r6 = r13
            r7 = r14
        L7d:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto La1
            java.lang.Object r12 = r11.next()
            r5 = r12
            java.util.List r5 = (java.util.List) r5
            com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateTranslations$2$1 r4 = new com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateTranslations$2$1
            r9 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            r0.L$0 = r8
            r0.L$1 = r6
            r0.L$2 = r7
            r0.L$3 = r11
            r0.label = r3
            java.lang.Object r12 = androidx.room.g.h(r8, r4, r0)
            if (r12 != r1) goto L7d
        La0:
            return r1
        La1:
            kotlin.m r11 = kotlin.m.f33901a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.common.dbmigr.m.k(com.ugreen.db.room.base.db.DataManagerDB, com.ugreen.db.room.base.db.DataManagerDB, java.util.Map, com.ugreen.common.dbmigr.l, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
