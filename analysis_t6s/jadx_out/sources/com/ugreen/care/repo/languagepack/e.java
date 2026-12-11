package com.ugreen.care.repo.languagepack;

import androidx.compose.foundation.text.o;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao;
import com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao;
import com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao;
import com.ugreen.rnmodule.ear.controller.w;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.internal.m;
import p281x9.k;
import p281x9.x;
import p281x9.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ConcurrentHashMap.KeySetView f27528h = ConcurrentHashMap.newKeySet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LanguageSoftwarePackDao f27529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LanguageSoftwareDao f27530b;
    public final LanguageResourceRefDao c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlinx.coroutines.internal.e f27531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w f27532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f27533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f27534g;

    public e(LanguageSoftwarePackDao packDao, LanguageSoftwareDao softwareDao, LanguageResourceRefDao refDao) {
        h.g(packDao, "packDao");
        h.g(softwareDao, "softwareDao");
        h.g(refDao, "refDao");
        this.f27529a = packDao;
        this.f27530b = softwareDao;
        this.c = refDao;
        this.f27533f = new AtomicBoolean(false);
        this.f27534g = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x0081  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object a(e eVar, String str, ContinuationImpl continuationImpl) {
        LanguagePackageDownloadManager$calculateProgress$1 languagePackageDownloadManager$calculateProgress$1;
        long j;
        long jLongValue;
        long j2;
        LanguageResourceRefDao languageResourceRefDao = eVar.c;
        if (continuationImpl instanceof LanguagePackageDownloadManager$calculateProgress$1) {
            languagePackageDownloadManager$calculateProgress$1 = (LanguagePackageDownloadManager$calculateProgress$1) continuationImpl;
            int i3 = languagePackageDownloadManager$calculateProgress$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                languagePackageDownloadManager$calculateProgress$1.label = i3 - Integer.MIN_VALUE;
            } else {
                languagePackageDownloadManager$calculateProgress$1 = new LanguagePackageDownloadManager$calculateProgress$1(eVar, continuationImpl);
            }
        } else {
            languagePackageDownloadManager$calculateProgress$1 = new LanguagePackageDownloadManager$calculateProgress$1(eVar, continuationImpl);
        }
        Object bySoftwarePackageSerialNo = languagePackageDownloadManager$calculateProgress$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = languagePackageDownloadManager$calculateProgress$1.label;
        if (i10 == 0) {
            kotlin.f.b(bySoftwarePackageSerialNo);
            LanguageSoftwarePackDao languageSoftwarePackDao = eVar.f27529a;
            languagePackageDownloadManager$calculateProgress$1.label = 1;
            bySoftwarePackageSerialNo = languageSoftwarePackDao.getBySoftwarePackageSerialNo(str, languagePackageDownloadManager$calculateProgress$1);
            if (bySoftwarePackageSerialNo != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i10 == 1) {
            kotlin.f.b(bySoftwarePackageSerialNo);
        } else {
            if (i10 == 2) {
                j = languagePackageDownloadManager$calculateProgress$1.J$0;
                kotlin.f.b(bySoftwarePackageSerialNo);
                jLongValue = ((Number) bySoftwarePackageSerialNo).longValue();
                languagePackageDownloadManager$calculateProgress$1.J$0 = jLongValue;
                languagePackageDownloadManager$calculateProgress$1.label = 3;
                bySoftwarePackageSerialNo = languageResourceRefDao.getResourceTotalSizeByPackId(j, languagePackageDownloadManager$calculateProgress$1);
                if (bySoftwarePackageSerialNo != coroutineSingletons) {
                    j2 = jLongValue;
                }
                return coroutineSingletons;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = languagePackageDownloadManager$calculateProgress$1.J$0;
            kotlin.f.b(bySoftwarePackageSerialNo);
        }
        long jLongValue2 = ((Number) bySoftwarePackageSerialNo).longValue();
        return new Integer(jLongValue2 > 0 ? p000a.a.p((int) ((j2 / jLongValue2) * 100), 0, 100) : 0);
        w9.c cVar = (w9.c) bySoftwarePackageSerialNo;
        if (cVar == null) {
            return new Integer(0);
        }
        j = cVar.f38221a;
        languagePackageDownloadManager$calculateProgress$1.J$0 = j;
        languagePackageDownloadManager$calculateProgress$1.label = 2;
        bySoftwarePackageSerialNo = languageResourceRefDao.getDownloadingTotalSizeByPackId(j, languagePackageDownloadManager$calculateProgress$1);
        if (bySoftwarePackageSerialNo != coroutineSingletons) {
            jLongValue = ((Number) bySoftwarePackageSerialNo).longValue();
            languagePackageDownloadManager$calculateProgress$1.J$0 = jLongValue;
            languagePackageDownloadManager$calculateProgress$1.label = 3;
            bySoftwarePackageSerialNo = languageResourceRefDao.getResourceTotalSizeByPackId(j, languagePackageDownloadManager$calculateProgress$1);
            if (bySoftwarePackageSerialNo != coroutineSingletons) {
                j2 = jLongValue;
                long jLongValue3 = ((Number) bySoftwarePackageSerialNo).longValue();
                return new Integer(jLongValue3 > 0 ? p000a.a.p((int) ((j2 / jLongValue3) * 100), 0, 100) : 0);
            }
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x014d  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0027  */
    public static final Object b(e eVar, String str, w9.b bVar, String str2, int i3, boolean z10, ContinuationImpl continuationImpl) {
        LanguagePackageDownloadManager$downloadSoftware$1 languagePackageDownloadManager$downloadSoftware$1;
        boolean z11;
        String str3;
        int i10;
        String str4;
        Exception e10;
        long j;
        k kVar;
        String str5;
        w9.b bVar2;
        boolean zBooleanValue;
        kotlinx.coroutines.android.d dVar;
        LanguagePackageDownloadManager$downloadSoftware$2 languagePackageDownloadManager$downloadSoftware$2;
        String str6 = str;
        w9.b bVar3 = bVar;
        eVar.getClass();
        LanguageSoftwareDao languageSoftwareDao = eVar.f27530b;
        if (continuationImpl instanceof LanguagePackageDownloadManager$downloadSoftware$1) {
            languagePackageDownloadManager$downloadSoftware$1 = (LanguagePackageDownloadManager$downloadSoftware$1) continuationImpl;
            int i11 = languagePackageDownloadManager$downloadSoftware$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                languagePackageDownloadManager$downloadSoftware$1.label = i11 - Integer.MIN_VALUE;
            } else {
                languagePackageDownloadManager$downloadSoftware$1 = new LanguagePackageDownloadManager$downloadSoftware$1(eVar, continuationImpl);
            }
        } else {
            languagePackageDownloadManager$downloadSoftware$1 = new LanguagePackageDownloadManager$downloadSoftware$1(eVar, continuationImpl);
        }
        LanguagePackageDownloadManager$downloadSoftware$1 languagePackageDownloadManager$downloadSoftware$3 = languagePackageDownloadManager$downloadSoftware$1;
        Object objI = languagePackageDownloadManager$downloadSoftware$3.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = languagePackageDownloadManager$downloadSoftware$3.label;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 == 3) {
                        e10 = (Exception) languagePackageDownloadManager$downloadSoftware$3.L$2;
                        bVar2 = (w9.b) languagePackageDownloadManager$downloadSoftware$3.L$1;
                        str5 = (String) languagePackageDownloadManager$downloadSoftware$3.L$0;
                        kotlin.f.b(objI);
                        Zc.e eVar2 = L.f35054a;
                        dVar = m.f35302a;
                        languagePackageDownloadManager$downloadSoftware$2 = new LanguagePackageDownloadManager$downloadSoftware$2(eVar, str5, bVar2, e10, null);
                        languagePackageDownloadManager$downloadSoftware$3.L$0 = null;
                        languagePackageDownloadManager$downloadSoftware$3.L$1 = null;
                        languagePackageDownloadManager$downloadSoftware$3.L$2 = null;
                        languagePackageDownloadManager$downloadSoftware$3.label = 4;
                        if (D.N(dVar, languagePackageDownloadManager$downloadSoftware$2, languagePackageDownloadManager$downloadSoftware$3) == obj) {
                            return obj;
                        }
                    } else {
                        if (i12 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.f.b(objI);
                    }
                    zBooleanValue = false;
                    return Boolean.valueOf(zBooleanValue);
                }
                w9.b bVar4 = (w9.b) languagePackageDownloadManager$downloadSoftware$3.L$1;
                String str7 = (String) languagePackageDownloadManager$downloadSoftware$3.L$0;
                try {
                    kotlin.f.b(objI);
                    bVar3 = bVar4;
                    str6 = str7;
                    zBooleanValue = ((Boolean) objI).booleanValue();
                } catch (Exception e11) {
                    e10 = e11;
                    bVar3 = bVar4;
                    str6 = str7;
                    j = bVar3.f38208a;
                    kVar = k.f38442d;
                    languagePackageDownloadManager$downloadSoftware$3.L$0 = str6;
                    languagePackageDownloadManager$downloadSoftware$3.L$1 = bVar3;
                    languagePackageDownloadManager$downloadSoftware$3.L$2 = e10;
                    languagePackageDownloadManager$downloadSoftware$3.L$3 = null;
                    languagePackageDownloadManager$downloadSoftware$3.label = 3;
                    if (languageSoftwareDao.updateStatus(j, kVar, System.currentTimeMillis(), languagePackageDownloadManager$downloadSoftware$3) == obj) {
                        return obj;
                    }
                    w9.b bVar5 = bVar3;
                    str5 = str6;
                    bVar2 = bVar5;
                    Zc.e eVar3 = L.f35054a;
                    dVar = m.f35302a;
                    languagePackageDownloadManager$downloadSoftware$2 = new LanguagePackageDownloadManager$downloadSoftware$2(eVar, str5, bVar2, e10, null);
                    languagePackageDownloadManager$downloadSoftware$3.L$0 = null;
                    languagePackageDownloadManager$downloadSoftware$3.L$1 = null;
                    languagePackageDownloadManager$downloadSoftware$3.L$2 = null;
                    languagePackageDownloadManager$downloadSoftware$3.label = 4;
                    if (D.N(dVar, languagePackageDownloadManager$downloadSoftware$2, languagePackageDownloadManager$downloadSoftware$3) == obj) {
                        return obj;
                    }
                    zBooleanValue = false;
                }
                return Boolean.valueOf(zBooleanValue);
            }
            boolean z12 = languagePackageDownloadManager$downloadSoftware$3.Z$0;
            int i13 = languagePackageDownloadManager$downloadSoftware$3.I$0;
            String str8 = (String) languagePackageDownloadManager$downloadSoftware$3.L$3;
            str4 = (String) languagePackageDownloadManager$downloadSoftware$3.L$2;
            w9.b bVar6 = (w9.b) languagePackageDownloadManager$downloadSoftware$3.L$1;
            String str9 = (String) languagePackageDownloadManager$downloadSoftware$3.L$0;
            try {
                kotlin.f.b(objI);
                str3 = str8;
                bVar3 = bVar6;
                i10 = i13;
                str6 = str9;
                z11 = z12;
            } catch (Exception e12) {
                e10 = e12;
                bVar3 = bVar6;
                str6 = str9;
                j = bVar3.f38208a;
                kVar = k.f38442d;
                languagePackageDownloadManager$downloadSoftware$3.L$0 = str6;
                languagePackageDownloadManager$downloadSoftware$3.L$1 = bVar3;
                languagePackageDownloadManager$downloadSoftware$3.L$2 = e10;
                languagePackageDownloadManager$downloadSoftware$3.L$3 = null;
                languagePackageDownloadManager$downloadSoftware$3.label = 3;
                if (languageSoftwareDao.updateStatus(j, kVar, System.currentTimeMillis(), languagePackageDownloadManager$downloadSoftware$3) == obj) {
                    return obj;
                }
                w9.b bVar7 = bVar3;
                str5 = str6;
                bVar2 = bVar7;
                Zc.e eVar4 = L.f35054a;
                dVar = m.f35302a;
                languagePackageDownloadManager$downloadSoftware$2 = new LanguagePackageDownloadManager$downloadSoftware$2(eVar, str5, bVar2, e10, null);
                languagePackageDownloadManager$downloadSoftware$3.L$0 = null;
                languagePackageDownloadManager$downloadSoftware$3.L$1 = null;
                languagePackageDownloadManager$downloadSoftware$3.L$2 = null;
                languagePackageDownloadManager$downloadSoftware$3.label = 4;
                if (D.N(dVar, languagePackageDownloadManager$downloadSoftware$2, languagePackageDownloadManager$downloadSoftware$3) == obj) {
                    return obj;
                }
                zBooleanValue = false;
            }
            j = bVar3.f38208a;
            kVar = k.f38442d;
            languagePackageDownloadManager$downloadSoftware$3.L$0 = str6;
            languagePackageDownloadManager$downloadSoftware$3.L$1 = bVar3;
            languagePackageDownloadManager$downloadSoftware$3.L$2 = e10;
            languagePackageDownloadManager$downloadSoftware$3.L$3 = null;
            languagePackageDownloadManager$downloadSoftware$3.label = 3;
            if (languageSoftwareDao.updateStatus(j, kVar, System.currentTimeMillis(), languagePackageDownloadManager$downloadSoftware$3) == obj) {
                return obj;
            }
            w9.b bVar8 = bVar3;
            str5 = str6;
            bVar2 = bVar8;
            Zc.e eVar5 = L.f35054a;
            dVar = m.f35302a;
            languagePackageDownloadManager$downloadSoftware$2 = new LanguagePackageDownloadManager$downloadSoftware$2(eVar, str5, bVar2, e10, null);
            languagePackageDownloadManager$downloadSoftware$3.L$0 = null;
            languagePackageDownloadManager$downloadSoftware$3.L$1 = null;
            languagePackageDownloadManager$downloadSoftware$3.L$2 = null;
            languagePackageDownloadManager$downloadSoftware$3.label = 4;
            if (D.N(dVar, languagePackageDownloadManager$downloadSoftware$2, languagePackageDownloadManager$downloadSoftware$3) == obj) {
                return obj;
            }
            zBooleanValue = false;
            return Boolean.valueOf(zBooleanValue);
        }
        kotlin.f.b(objI);
        if (eVar.f27534g.get() || eVar.f27533f.get()) {
            return Boolean.FALSE;
        }
        String strM = o.m(bVar3.f38209b, ".zip");
        File file = new File(str2, strM);
        if (!z10 && file.exists() && file.length() == bVar3.f38213g) {
            boolean z13 = l.f27667a;
            Log.i("LanguagePackDownload", "Software " + bVar3.f38209b + " zip already exists, skip download");
            kotlinx.coroutines.internal.e eVar6 = eVar.f27531d;
            if (eVar6 != null) {
                D.A(eVar6, null, null, new LanguagePackageDownloadManager$updateOverallProgress$1(eVar, str6, i3, null), 3);
            }
            return Boolean.TRUE;
        }
        try {
            long j2 = bVar3.f38208a;
            k kVar2 = k.c;
            languagePackageDownloadManager$downloadSoftware$3.L$0 = str6;
            languagePackageDownloadManager$downloadSoftware$3.L$1 = bVar3;
            languagePackageDownloadManager$downloadSoftware$3.L$2 = str2;
            languagePackageDownloadManager$downloadSoftware$3.L$3 = strM;
            languagePackageDownloadManager$downloadSoftware$3.I$0 = i3;
            languagePackageDownloadManager$downloadSoftware$3.Z$0 = z10;
            languagePackageDownloadManager$downloadSoftware$3.label = 1;
            if (languageSoftwareDao.updateStatus(j2, kVar2, System.currentTimeMillis(), languagePackageDownloadManager$downloadSoftware$3) == obj) {
                return obj;
            }
            z11 = z10;
            str3 = strM;
            i10 = i3;
            str4 = str2;
        } catch (Exception e13) {
            e10 = e13;
            j = bVar3.f38208a;
            kVar = k.f38442d;
            languagePackageDownloadManager$downloadSoftware$3.L$0 = str6;
            languagePackageDownloadManager$downloadSoftware$3.L$1 = bVar3;
            languagePackageDownloadManager$downloadSoftware$3.L$2 = e10;
            languagePackageDownloadManager$downloadSoftware$3.L$3 = null;
            languagePackageDownloadManager$downloadSoftware$3.label = 3;
            if (languageSoftwareDao.updateStatus(j, kVar, System.currentTimeMillis(), languagePackageDownloadManager$downloadSoftware$3) == obj) {
                return obj;
            }
            w9.b bVar9 = bVar3;
            str5 = str6;
            bVar2 = bVar9;
            Zc.e eVar7 = L.f35054a;
            dVar = m.f35302a;
            languagePackageDownloadManager$downloadSoftware$2 = new LanguagePackageDownloadManager$downloadSoftware$2(eVar, str5, bVar2, e10, null);
            languagePackageDownloadManager$downloadSoftware$3.L$0 = null;
            languagePackageDownloadManager$downloadSoftware$3.L$1 = null;
            languagePackageDownloadManager$downloadSoftware$3.L$2 = null;
            languagePackageDownloadManager$downloadSoftware$3.label = 4;
            if (D.N(dVar, languagePackageDownloadManager$downloadSoftware$2, languagePackageDownloadManager$downloadSoftware$3) == obj) {
                return obj;
            }
            zBooleanValue = false;
        }
        languagePackageDownloadManager$downloadSoftware$3.L$0 = str6;
        languagePackageDownloadManager$downloadSoftware$3.L$1 = bVar3;
        languagePackageDownloadManager$downloadSoftware$3.L$2 = null;
        languagePackageDownloadManager$downloadSoftware$3.L$3 = null;
        languagePackageDownloadManager$downloadSoftware$3.label = 2;
        objI = eVar.i(str6, bVar3, str4, str3, i10, z11, languagePackageDownloadManager$downloadSoftware$3);
        if (objI == obj) {
            return obj;
        }
        zBooleanValue = ((Boolean) objI).booleanValue();
        return Boolean.valueOf(zBooleanValue);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0295  */
    /* JADX WARN: Code duplicated, block: B:109:0x02a1 A[Catch: Exception -> 0x02b0, TryCatch #1 {Exception -> 0x02b0, blocks: (B:107:0x0297, B:109:0x02a1, B:114:0x02b7), top: B:190:0x0297 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:122:0x02df  */
    /* JADX WARN: Code duplicated, block: B:125:0x02e9 A[Catch: Exception -> 0x0322, TRY_LEAVE, TryCatch #21 {Exception -> 0x0322, blocks: (B:131:0x030b, B:123:0x02e1, B:125:0x02e9, B:137:0x0328, B:116:0x02cb), top: B:227:0x02cb }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0328 A[Catch: Exception -> 0x0322, TRY_LEAVE, TryCatch #21 {Exception -> 0x0322, blocks: (B:131:0x030b, B:123:0x02e1, B:125:0x02e9, B:137:0x0328, B:116:0x02cb), top: B:227:0x02cb }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0396  */
    /* JADX WARN: Code duplicated, block: B:180:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:188:0x0213 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0200  */
    /* JADX WARN: Code duplicated, block: B:86:0x0217 A[Catch: Exception -> 0x0220, TRY_ENTER, TRY_LEAVE, TryCatch #11 {Exception -> 0x0220, blocks: (B:82:0x020b, B:86:0x0217), top: B:209:0x020b }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0240  */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0307, code lost:
    
        if (r3.incrementReferenceCount(r13, java.lang.System.currentTimeMillis(), r17) == r9) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0366, code lost:
    
        if (kotlinx.coroutines.D.N(r7, r0, r12) == r9) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x03ae, code lost:
    
        if (r6.updateStatus(r0, r3, java.lang.System.currentTimeMillis(), r12) == r9) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0402, code lost:
    
        if (kotlinx.coroutines.D.N(r6, r0, r12) == r9) goto L183;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:137:0x0328, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r10v46 */
    /* JADX WARN: Type inference failed for: r10v47 */
    /* JADX WARN: Type inference failed for: r10v48 */
    /* JADX WARN: Type inference failed for: r10v49 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v50 */
    /* JADX WARN: Type inference failed for: r10v51 */
    /* JADX WARN: Type inference failed for: r10v52 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.lang.Object, w9.b] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v23, types: [w9.b] */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object, w9.b] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Object, w9.b] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v10 */
    /* JADX WARN: Type inference failed for: r24v11 */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v5 */
    /* JADX WARN: Type inference failed for: r24v6 */
    /* JADX WARN: Type inference failed for: r24v8 */
    /* JADX WARN: Type inference failed for: r24v9 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object, w9.b] */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44, types: [java.lang.Object, w9.b] */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58, types: [java.lang.Object, w9.b] */
    /* JADX WARN: Type inference failed for: r3v63 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [w9.b] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(com.ugreen.care.repo.languagepack.e r23, java.lang.String r24, w9.b r25, java.lang.String r26, java.lang.String r27, kotlin.coroutines.jvm.internal.ContinuationImpl r28) {
        /*
            Method dump skipped, instruction units count: 1062
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.care.repo.languagepack.e.c(com.ugreen.care.repo.languagepack.e, java.lang.String, w9.b, java.lang.String, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:161:0x08f0  */
    /* JADX WARN: Code duplicated, block: B:165:0x0922  */
    /* JADX WARN: Code duplicated, block: B:168:0x0932  */
    /* JADX WARN: Code duplicated, block: B:172:0x0978  */
    /* JADX WARN: Code duplicated, block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x035b  */
    /* JADX WARN: Code duplicated, block: B:60:0x037d  */
    /* JADX WARN: Code duplicated, block: B:63:0x038d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0395  */
    /* JADX WARN: Code duplicated, block: B:67:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:76:0x041b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0445  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r3v37, types: [int] */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r40v1 */
    /* JADX WARN: Type inference failed for: r40v3 */
    /* JADX WARN: Type inference failed for: r9v40, types: [int] */
    /* JADX WARN: Type inference failed for: r9v56 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:169:0x0966 -> B:171:0x096a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:172:0x0978 -> B:171:0x096a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object f(com.ugreen.care.repo.languagepack.e r49, p048d9.a r50, java.lang.String r51, boolean r52, kotlin.coroutines.jvm.internal.ContinuationImpl r53) {
        /*
            Method dump skipped, instruction units count: 2560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.care.repo.languagepack.e.f(com.ugreen.care.repo.languagepack.e, d9.a, java.lang.String, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static List j(List list) {
        ArrayList arrayList = new ArrayList(u.h0(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strN1 = (String) it.next();
            int iK0 = q.K0(strN1, '/', 0, 6);
            if (iK0 > 0) {
                strN1 = strN1.substring(0, iK0);
                h.f(strN1, "substring(...)");
            } else if (iK0 == 0) {
                int iK1 = q.K0(strN1, '/', 1, 4);
                if (iK1 > 1) {
                    strN1 = strN1.substring(1, iK1);
                    h.f(strN1, "substring(...)");
                } else {
                    strN1 = q.n1(strN1, '/');
                }
            }
            arrayList.add(strN1);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!q.N0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return s.y0(arrayList2);
    }

    public static String k(y yVar) {
        if (yVar.equals(x.c)) {
            return "";
        }
        if (yVar.equals(x.f38458d)) {
            return "xtts30";
        }
        if (yVar.equals(x.f38457b)) {
            return "MultilingualDictation/resource";
        }
        return yVar.equals(x.f38459e) ? "itrans/resource/nmt_core" : "";
    }

    public static void l(p048d9.b bVar) {
        if (com.bumptech.glide.e.u(bVar.getResourceType()).equals(x.f38460f)) {
            boolean z10 = l.f27667a;
            Log.w("LanguagePackDownload", "Unknown resourceType from backend, softwareSerialNo=" + bVar.getSoftwareSerialNo() + ", resourceType=" + bVar.getResourceType());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cd, code lost:
    
        if (h(r9, r10, r2) == r3) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.lang.String r9, java.lang.String r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.care.repo.languagepack.e.g(java.lang.String, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006b A[PHI: r2 r4 r10 r12 r13 r16 r23
  0x006b: PHI (r2v3 com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$deletePackageWithReferenceCount$1) = 
  (r2v2 com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$deletePackageWithReferenceCount$1)
  (r2v4 com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$deletePackageWithReferenceCount$1)
 binds: [B:15:0x0056, B:78:0x025b] A[DONT_GENERATE, DONT_INLINE]
  0x006b: PHI (r4v23 w9.b) = (r4v22 w9.b), (r4v26 w9.b) binds: [B:15:0x0056, B:78:0x025b] A[DONT_GENERATE, DONT_INLINE]
  0x006b: PHI (r10v7 long) = (r10v6 long), (r10v8 long) binds: [B:15:0x0056, B:78:0x025b] A[DONT_GENERATE, DONT_INLINE]
  0x006b: PHI (r12v12 java.util.Iterator) = (r12v11 java.util.Iterator), (r12v13 java.util.Iterator) binds: [B:15:0x0056, B:78:0x025b] A[DONT_GENERATE, DONT_INLINE]
  0x006b: PHI (r13v9 java.lang.String) = (r13v8 java.lang.String), (r13v10 java.lang.String) binds: [B:15:0x0056, B:78:0x025b] A[DONT_GENERATE, DONT_INLINE]
  0x006b: PHI (r16v2 com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao) = 
  (r16v1 com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao)
  (r16v3 com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao)
 binds: [B:15:0x0056, B:78:0x025b] A[DONT_GENERATE, DONT_INLINE]
  0x006b: PHI (r23v6 kotlin.m) = (r23v5 kotlin.m), (r23v7 kotlin.m) binds: [B:15:0x0056, B:78:0x025b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0098 A[PHI: r0 r2 r4 r8 r10 r12 r13 r23
  0x0098: PHI (r0v12 java.lang.Object) = (r0v1 java.lang.Object), (r0v38 java.lang.Object) binds: [B:18:0x0085, B:40:0x0162] A[DONT_GENERATE, DONT_INLINE]
  0x0098: PHI (r2v5 com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$deletePackageWithReferenceCount$1) = 
  (r2v2 com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$deletePackageWithReferenceCount$1)
  (r2v9 com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$deletePackageWithReferenceCount$1)
 binds: [B:18:0x0085, B:40:0x0162] A[DONT_GENERATE, DONT_INLINE]
  0x0098: PHI (r4v27 w9.b) = (r4v18 w9.b), (r4v28 w9.b) binds: [B:18:0x0085, B:40:0x0162] A[DONT_GENERATE, DONT_INLINE]
  0x0098: PHI (r8v4 com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao) = 
  (r8v0 com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao)
  (r8v10 com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao)
 binds: [B:18:0x0085, B:40:0x0162] A[DONT_GENERATE, DONT_INLINE]
  0x0098: PHI (r10v9 long) = (r10v4 long), (r10v17 long) binds: [B:18:0x0085, B:40:0x0162] A[DONT_GENERATE, DONT_INLINE]
  0x0098: PHI (r12v14 java.util.Iterator) = (r12v7 java.util.Iterator), (r12v17 java.util.Iterator) binds: [B:18:0x0085, B:40:0x0162] A[DONT_GENERATE, DONT_INLINE]
  0x0098: PHI (r13v11 java.lang.String) = (r13v4 java.lang.String), (r13v22 java.lang.String) binds: [B:18:0x0085, B:40:0x0162] A[DONT_GENERATE, DONT_INLINE]
  0x0098: PHI (r23v8 kotlin.m) = (r23v3 kotlin.m), (r23v9 kotlin.m) binds: [B:18:0x0085, B:40:0x0162] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x0120  */
    /* JADX WARN: Code duplicated, block: B:38:0x014c  */
    /* JADX WARN: Code duplicated, block: B:44:0x016c  */
    /* JADX WARN: Code duplicated, block: B:45:0x016f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0175  */
    /* JADX WARN: Code duplicated, block: B:51:0x0189 A[Catch: Exception -> 0x01b4, TryCatch #0 {Exception -> 0x01b4, blocks: (B:49:0x017f, B:51:0x0189, B:54:0x0192, B:57:0x019a, B:59:0x01a0, B:68:0x01c8, B:62:0x01a8, B:64:0x01af, B:67:0x01b6, B:69:0x01e5, B:70:0x01f7), top: B:92:0x017f }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01f7 A[Catch: Exception -> 0x01b4, TRY_LEAVE, TryCatch #0 {Exception -> 0x01b4, blocks: (B:49:0x017f, B:51:0x0189, B:54:0x0192, B:57:0x019a, B:59:0x01a0, B:68:0x01c8, B:62:0x01a8, B:64:0x01af, B:67:0x01b6, B:69:0x01e5, B:70:0x01f7), top: B:92:0x017f }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0242  */
    /* JADX WARN: Code duplicated, block: B:76:0x0246  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x025e -> B:81:0x027d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x02a2 -> B:86:0x02a7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object h(java.lang.String r21, java.lang.String r22, kotlin.coroutines.jvm.internal.ContinuationImpl r23) {
        /*
            Method dump skipped, instruction units count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.care.repo.languagepack.e.h(java.lang.String, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object i(String str, w9.b bVar, String str2, String str3, int i3, boolean z10, Continuation continuation) {
        int i10 = 1;
        C2122k c2122k = new C2122k(1, J.c.J(continuation));
        c2122k.r();
        c cVar = new c(bVar, this, str, i3, c2122k);
        kotlinx.coroutines.internal.e eVar = this.f27531d;
        if (eVar != null) {
            D.A(eVar, null, null, new LanguagePackageDownloadManager$downloadFile$2$1(bVar, str2, str3, z10, cVar, null), 3);
        }
        c2122k.t(new Gc.o(bVar, i10));
        Object objQ = c2122k.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objQ;
    }
}
