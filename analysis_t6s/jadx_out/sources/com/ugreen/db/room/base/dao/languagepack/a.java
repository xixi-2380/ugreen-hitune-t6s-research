package com.ugreen.db.room.base.dao.languagepack;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object a(f fVar, w9.a aVar, Continuation continuation) {
        LanguageResourceRefDao.AnonymousClass1 anonymousClass1;
        if (continuation instanceof LanguageResourceRefDao.AnonymousClass1) {
            anonymousClass1 = (LanguageResourceRefDao.AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new LanguageResourceRefDao.AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new LanguageResourceRefDao.AnonymousClass1(continuation);
        }
        Object byId = anonymousClass1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            kotlin.f.b(byId);
            long j = aVar.f38204a;
            anonymousClass1.label = 1;
            byId = fVar.getById(j, anonymousClass1);
            if (byId == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(byId);
        }
        return Boolean.valueOf(byId != null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object b(p pVar, w9.b bVar, Continuation continuation) {
        LanguageSoftwareDao.AnonymousClass1 anonymousClass1;
        if (continuation instanceof LanguageSoftwareDao.AnonymousClass1) {
            anonymousClass1 = (LanguageSoftwareDao.AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new LanguageSoftwareDao.AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new LanguageSoftwareDao.AnonymousClass1(continuation);
        }
        Object byId = anonymousClass1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            kotlin.f.b(byId);
            long j = bVar.f38208a;
            anonymousClass1.label = 1;
            byId = pVar.getById(j, anonymousClass1);
            if (byId == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(byId);
        }
        return Boolean.valueOf(byId != null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object c(z zVar, w9.c cVar, Continuation continuation) {
        LanguageSoftwarePackDao.AnonymousClass1 anonymousClass1;
        if (continuation instanceof LanguageSoftwarePackDao.AnonymousClass1) {
            anonymousClass1 = (LanguageSoftwarePackDao.AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new LanguageSoftwarePackDao.AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new LanguageSoftwarePackDao.AnonymousClass1(continuation);
        }
        Object bySoftwarePackageSerialNo = anonymousClass1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            kotlin.f.b(bySoftwarePackageSerialNo);
            String str = cVar.f38222b;
            anonymousClass1.label = 1;
            bySoftwarePackageSerialNo = zVar.getBySoftwarePackageSerialNo(str, anonymousClass1);
            if (bySoftwarePackageSerialNo == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(bySoftwarePackageSerialNo);
        }
        return Boolean.valueOf(bySoftwarePackageSerialNo != null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object d(LanguageResourceRefDao languageResourceRefDao, w9.a aVar, Continuation continuation) {
        LanguageResourceRefDao.C15301 c15301;
        if (continuation instanceof LanguageResourceRefDao.C15301) {
            c15301 = (LanguageResourceRefDao.C15301) continuation;
            int i3 = c15301.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c15301.label = i3 - Integer.MIN_VALUE;
            } else {
                c15301 = new LanguageResourceRefDao.C15301(continuation);
            }
        } else {
            c15301 = new LanguageResourceRefDao.C15301(continuation);
        }
        Object objInsert = c15301.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c15301.label;
        if (i10 == 0) {
            kotlin.f.b(objInsert);
            c15301.L$0 = languageResourceRefDao;
            c15301.label = 1;
            objInsert = languageResourceRefDao.insert(aVar, c15301);
            if (objInsert != coroutineSingletons) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objInsert);
            return objInsert;
        }
        languageResourceRefDao = (LanguageResourceRefDao) c15301.L$0;
        kotlin.f.b(objInsert);
        long jLongValue = ((Number) objInsert).longValue();
        if (jLongValue <= 0) {
            return null;
        }
        c15301.L$0 = null;
        c15301.label = 2;
        Object byId = languageResourceRefDao.getById(jLongValue, c15301);
        return byId == coroutineSingletons ? coroutineSingletons : byId;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object e(LanguageSoftwareDao languageSoftwareDao, w9.b bVar, Continuation continuation) {
        LanguageSoftwareDao.C15311 c15311;
        if (continuation instanceof LanguageSoftwareDao.C15311) {
            c15311 = (LanguageSoftwareDao.C15311) continuation;
            int i3 = c15311.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c15311.label = i3 - Integer.MIN_VALUE;
            } else {
                c15311 = new LanguageSoftwareDao.C15311(continuation);
            }
        } else {
            c15311 = new LanguageSoftwareDao.C15311(continuation);
        }
        Object objInsert = c15311.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c15311.label;
        if (i10 == 0) {
            kotlin.f.b(objInsert);
            c15311.L$0 = languageSoftwareDao;
            c15311.label = 1;
            objInsert = languageSoftwareDao.insert(bVar, c15311);
            if (objInsert != coroutineSingletons) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objInsert);
            return objInsert;
        }
        languageSoftwareDao = (LanguageSoftwareDao) c15311.L$0;
        kotlin.f.b(objInsert);
        long jLongValue = ((Number) objInsert).longValue();
        if (jLongValue <= 0) {
            return null;
        }
        c15311.L$0 = null;
        c15311.label = 2;
        Object byId = languageSoftwareDao.getById(jLongValue, c15311);
        return byId == coroutineSingletons ? coroutineSingletons : byId;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object f(LanguageSoftwarePackDao languageSoftwarePackDao, w9.c cVar, Continuation continuation) {
        LanguageSoftwarePackDao.C15321 c15321;
        if (continuation instanceof LanguageSoftwarePackDao.C15321) {
            c15321 = (LanguageSoftwarePackDao.C15321) continuation;
            int i3 = c15321.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c15321.label = i3 - Integer.MIN_VALUE;
            } else {
                c15321 = new LanguageSoftwarePackDao.C15321(continuation);
            }
        } else {
            c15321 = new LanguageSoftwarePackDao.C15321(continuation);
        }
        Object obj = c15321.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c15321.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            c15321.L$0 = languageSoftwarePackDao;
            c15321.L$1 = cVar;
            c15321.label = 1;
            if (languageSoftwarePackDao.insert(cVar, c15321) != coroutineSingletons) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return obj;
        }
        cVar = (w9.c) c15321.L$1;
        languageSoftwarePackDao = (LanguageSoftwarePackDao) c15321.L$0;
        kotlin.f.b(obj);
        String str = cVar.f38222b;
        c15321.L$0 = null;
        c15321.L$1 = null;
        c15321.label = 2;
        Object bySoftwarePackageSerialNo = languageSoftwarePackDao.getBySoftwarePackageSerialNo(str, c15321);
        return bySoftwarePackageSerialNo == coroutineSingletons ? coroutineSingletons : bySoftwarePackageSerialNo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e3, code lost:
    
        if (r2 == r4) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object j(com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao r26, w9.c r27, kotlin.coroutines.Continuation r28) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.db.room.base.dao.languagepack.a.j(com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao, w9.c, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
