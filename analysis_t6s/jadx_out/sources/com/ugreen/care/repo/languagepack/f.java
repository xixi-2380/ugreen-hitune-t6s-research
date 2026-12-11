package com.ugreen.care.repo.languagepack;

import com.ugreen.care.domain.repo.g;
import com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao;
import com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao;
import com.ugreen.db.room.base.db.LanguagePackDB;
import com.ugreen.rnmodule.ear.controller.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import p281x9.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements g {
    public static final Object c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile e f27535d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27536a = kotlin.d.b(new E9.a(13));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f27537b = kotlin.d.b(new S8.a(this, 6));

    /* JADX WARN: Code duplicated, block: B:29:0x008a  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00ae -> B:33:0x00af). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.ugreen.care.domain.repo.g
    public final java.lang.Object a(kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.care.repo.languagepack.f.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ugreen.care.domain.repo.g
    public final Object b(String str, String str2, Continuation continuation) {
        return ((e) this.f27537b.getValue()).g(str, str2, (ContinuationImpl) continuation);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x011f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0148  */
    /* JADX WARN: Code duplicated, block: B:59:0x012d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[LOOP:0: B:45:0x0119->B:62:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0148 -> B:53:0x014b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instruction units count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.care.repo.languagepack.f.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(Continuation continuation) {
        LanguagePackageRepositoryImpl$getDownloadingPackNames$1 languagePackageRepositoryImpl$getDownloadingPackNames$1;
        if (continuation instanceof LanguagePackageRepositoryImpl$getDownloadingPackNames$1) {
            languagePackageRepositoryImpl$getDownloadingPackNames$1 = (LanguagePackageRepositoryImpl$getDownloadingPackNames$1) continuation;
            int i3 = languagePackageRepositoryImpl$getDownloadingPackNames$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                languagePackageRepositoryImpl$getDownloadingPackNames$1.label = i3 - Integer.MIN_VALUE;
            } else {
                languagePackageRepositoryImpl$getDownloadingPackNames$1 = new LanguagePackageRepositoryImpl$getDownloadingPackNames$1(this, continuation);
            }
        } else {
            languagePackageRepositoryImpl$getDownloadingPackNames$1 = new LanguagePackageRepositoryImpl$getDownloadingPackNames$1(this, continuation);
        }
        Object byState = languagePackageRepositoryImpl$getDownloadingPackNames$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = languagePackageRepositoryImpl$getDownloadingPackNames$1.label;
        if (i10 == 0) {
            kotlin.f.b(byState);
            LanguageSoftwarePackDao languageSoftwarePackDao = f().languageSoftwarePackDao();
            k kVar = k.c;
            languagePackageRepositoryImpl$getDownloadingPackNames$1.label = 1;
            byState = languageSoftwarePackDao.getByState(kVar, languagePackageRepositoryImpl$getDownloadingPackNames$1);
            if (byState == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(byState);
        }
        Iterable iterable = (Iterable) byState;
        ArrayList arrayList = new ArrayList(u.h0(iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((w9.c) it.next()).c);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, Continuation continuation) {
        LanguagePackageRepositoryImpl$getDownloadingPacksTotalSize$1 languagePackageRepositoryImpl$getDownloadingPacksTotalSize$1;
        if (continuation instanceof LanguagePackageRepositoryImpl$getDownloadingPacksTotalSize$1) {
            languagePackageRepositoryImpl$getDownloadingPacksTotalSize$1 = (LanguagePackageRepositoryImpl$getDownloadingPacksTotalSize$1) continuation;
            int i3 = languagePackageRepositoryImpl$getDownloadingPacksTotalSize$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                languagePackageRepositoryImpl$getDownloadingPacksTotalSize$1.label = i3 - Integer.MIN_VALUE;
            } else {
                languagePackageRepositoryImpl$getDownloadingPacksTotalSize$1 = new LanguagePackageRepositoryImpl$getDownloadingPacksTotalSize$1(this, continuation);
            }
        } else {
            languagePackageRepositoryImpl$getDownloadingPacksTotalSize$1 = new LanguagePackageRepositoryImpl$getDownloadingPacksTotalSize$1(this, continuation);
        }
        Object byState = languagePackageRepositoryImpl$getDownloadingPacksTotalSize$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = languagePackageRepositoryImpl$getDownloadingPacksTotalSize$1.label;
        if (i10 == 0) {
            kotlin.f.b(byState);
            LanguageSoftwarePackDao languageSoftwarePackDao = f().languageSoftwarePackDao();
            k kVar = k.c;
            languagePackageRepositoryImpl$getDownloadingPacksTotalSize$1.L$0 = str;
            languagePackageRepositoryImpl$getDownloadingPacksTotalSize$1.label = 1;
            byState = languageSoftwarePackDao.getByState(kVar, languagePackageRepositoryImpl$getDownloadingPacksTotalSize$1);
            if (byState == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) languagePackageRepositoryImpl$getDownloadingPacksTotalSize$1.L$0;
            kotlin.f.b(byState);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) byState) {
            if (!h.b(((w9.c) obj).f38222b, str)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += ((w9.c) it.next()).f38223d;
        }
        return new Long(j);
    }

    public final LanguagePackDB f() {
        return (LanguagePackDB) this.f27536a.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009b  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00d0 -> B:44:0x00d1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(java.lang.String r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.care.repo.languagepack.f.g(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0097  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(String str, Continuation continuation) {
        LanguagePackageRepositoryImpl$getRemainingDownloadSize$1 languagePackageRepositoryImpl$getRemainingDownloadSize$1;
        w9.c cVar;
        long jLongValue;
        long j;
        if (continuation instanceof LanguagePackageRepositoryImpl$getRemainingDownloadSize$1) {
            languagePackageRepositoryImpl$getRemainingDownloadSize$1 = (LanguagePackageRepositoryImpl$getRemainingDownloadSize$1) continuation;
            int i3 = languagePackageRepositoryImpl$getRemainingDownloadSize$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                languagePackageRepositoryImpl$getRemainingDownloadSize$1.label = i3 - Integer.MIN_VALUE;
            } else {
                languagePackageRepositoryImpl$getRemainingDownloadSize$1 = new LanguagePackageRepositoryImpl$getRemainingDownloadSize$1(this, continuation);
            }
        } else {
            languagePackageRepositoryImpl$getRemainingDownloadSize$1 = new LanguagePackageRepositoryImpl$getRemainingDownloadSize$1(this, continuation);
        }
        Object bySoftwarePackageSerialNo = languagePackageRepositoryImpl$getRemainingDownloadSize$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = languagePackageRepositoryImpl$getRemainingDownloadSize$1.label;
        if (i10 == 0) {
            kotlin.f.b(bySoftwarePackageSerialNo);
            LanguageSoftwarePackDao languageSoftwarePackDao = f().languageSoftwarePackDao();
            languagePackageRepositoryImpl$getRemainingDownloadSize$1.label = 1;
            bySoftwarePackageSerialNo = languageSoftwarePackDao.getBySoftwarePackageSerialNo(str, languagePackageRepositoryImpl$getRemainingDownloadSize$1);
            if (bySoftwarePackageSerialNo != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i10 == 1) {
            kotlin.f.b(bySoftwarePackageSerialNo);
        } else {
            if (i10 == 2) {
                cVar = (w9.c) languagePackageRepositoryImpl$getRemainingDownloadSize$1.L$0;
                kotlin.f.b(bySoftwarePackageSerialNo);
                jLongValue = ((Number) bySoftwarePackageSerialNo).longValue();
                LanguageResourceRefDao languageResourceRefDao = f().languageResourceRefDao();
                long j2 = cVar.f38221a;
                languagePackageRepositoryImpl$getRemainingDownloadSize$1.L$0 = null;
                languagePackageRepositoryImpl$getRemainingDownloadSize$1.J$0 = jLongValue;
                languagePackageRepositoryImpl$getRemainingDownloadSize$1.label = 3;
                bySoftwarePackageSerialNo = languageResourceRefDao.getTotalDownloadedSizeByPackId(j2, languagePackageRepositoryImpl$getRemainingDownloadSize$1);
                if (bySoftwarePackageSerialNo != coroutineSingletons) {
                    j = jLongValue;
                }
                return coroutineSingletons;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = languagePackageRepositoryImpl$getRemainingDownloadSize$1.J$0;
            kotlin.f.b(bySoftwarePackageSerialNo);
        }
        long jLongValue2 = j - ((Number) bySoftwarePackageSerialNo).longValue();
        return new Long(jLongValue2 >= 0 ? jLongValue2 : 0L);
        cVar = (w9.c) bySoftwarePackageSerialNo;
        if (cVar == null) {
            return new Long(0L);
        }
        LanguageResourceRefDao languageResourceRefDao2 = f().languageResourceRefDao();
        long j3 = cVar.f38221a;
        languagePackageRepositoryImpl$getRemainingDownloadSize$1.L$0 = cVar;
        languagePackageRepositoryImpl$getRemainingDownloadSize$1.label = 2;
        bySoftwarePackageSerialNo = languageResourceRefDao2.getResourceTotalSizeByPackId(j3, languagePackageRepositoryImpl$getRemainingDownloadSize$1);
        if (bySoftwarePackageSerialNo != coroutineSingletons) {
            jLongValue = ((Number) bySoftwarePackageSerialNo).longValue();
            LanguageResourceRefDao languageResourceRefDao3 = f().languageResourceRefDao();
            long j9 = cVar.f38221a;
            languagePackageRepositoryImpl$getRemainingDownloadSize$1.L$0 = null;
            languagePackageRepositoryImpl$getRemainingDownloadSize$1.J$0 = jLongValue;
            languagePackageRepositoryImpl$getRemainingDownloadSize$1.label = 3;
            bySoftwarePackageSerialNo = languageResourceRefDao3.getTotalDownloadedSizeByPackId(j9, languagePackageRepositoryImpl$getRemainingDownloadSize$1);
            if (bySoftwarePackageSerialNo != coroutineSingletons) {
                j = jLongValue;
                long jLongValue3 = j - ((Number) bySoftwarePackageSerialNo).longValue();
                return new Long(jLongValue3 >= 0 ? jLongValue3 : 0L);
            }
        }
        return coroutineSingletons;
    }

    public final void i(String softwarePackageSerialNo) {
        h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        e eVar = (e) this.f27537b.getValue();
        eVar.getClass();
        eVar.f27533f.set(true);
        com.ugreen.download.a aVar = com.ugreen.download.a.f28198a;
        Iterator it = com.ugreen.download.b.c.entrySet().iterator();
        while (it.hasNext()) {
            String key = (String) ((Map.Entry) it.next()).getKey();
            h.g(key, "key");
            com.ugreen.download.f fVar = (com.ugreen.download.f) com.ugreen.download.b.c.get(key);
            if (fVar != null) {
                fVar.a(key);
            }
            B b10 = (B) com.ugreen.download.b.f28200a.get(key);
            if (b10 != null && D.x(b10)) {
                D.i(b10, null);
            }
        }
        kotlinx.coroutines.internal.e eVar2 = eVar.f27531d;
        if (eVar2 != null) {
            D.A(eVar2, null, null, new LanguagePackageDownloadManager$pauseLanguagePackage$1(eVar, softwarePackageSerialNo, null), 3);
        }
    }

    public final m j(p048d9.a aVar, String str, String str2, w wVar) {
        e eVar = (e) this.f27537b.getValue();
        eVar.getClass();
        String softwarePackageSerialNo = aVar.getSoftwarePackageSerialNo();
        eVar.f27532e = wVar;
        eVar.f27533f.set(false);
        eVar.f27534g.set(false);
        e.f27528h.add(softwarePackageSerialNo);
        kotlinx.coroutines.internal.e eVarC = D.c(G2.a.H(L.f35055b, D.e()));
        eVar.f27531d = eVarC;
        D.A(eVarC, null, null, new LanguagePackageDownloadManager$startLanguagePackage$2(eVar, aVar, str, false, str2, softwarePackageSerialNo, wVar, null), 3);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return m.f33901a;
    }
}
