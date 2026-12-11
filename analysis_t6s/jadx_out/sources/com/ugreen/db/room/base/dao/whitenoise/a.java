package com.ugreen.db.room.base.dao.whitenoise;

import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object a(h hVar, p293y9.b bVar, Continuation continuation) {
        WhiteNoiseDao.AnonymousClass1 anonymousClass1;
        if (continuation instanceof WhiteNoiseDao.AnonymousClass1) {
            anonymousClass1 = (WhiteNoiseDao.AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new WhiteNoiseDao.AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new WhiteNoiseDao.AnonymousClass1(continuation);
        }
        Object bySerialNo = anonymousClass1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            kotlin.f.b(bySerialNo);
            String str = bVar.f39371b;
            anonymousClass1.label = 1;
            bySerialNo = hVar.getBySerialNo(str, anonymousClass1);
            if (bySerialNo == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(bySerialNo);
        }
        return Boolean.valueOf(bySerialNo != null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d0, code lost:
    
        if (r2.upsertAllKeepAudioPath(r11, r0) == r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object b(com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao r10, java.util.List r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.db.room.base.dao.whitenoise.a.b(com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object c(WhiteNoiseDao whiteNoiseDao, List list, Continuation continuation) {
        WhiteNoiseDao.C15351 c15351;
        WhiteNoiseDao whiteNoiseDao2;
        Iterator it;
        if (continuation instanceof WhiteNoiseDao.C15351) {
            c15351 = (WhiteNoiseDao.C15351) continuation;
            int i3 = c15351.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c15351.label = i3 - Integer.MIN_VALUE;
            } else {
                c15351 = new WhiteNoiseDao.C15351(continuation);
            }
        } else {
            c15351 = new WhiteNoiseDao.C15351(continuation);
        }
        Object obj = c15351.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c15351.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            Iterator it2 = list.iterator();
            whiteNoiseDao2 = whiteNoiseDao;
            it = it2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) c15351.L$1;
            whiteNoiseDao2 = (WhiteNoiseDao) c15351.L$0;
            kotlin.f.b(obj);
        }
        while (it.hasNext()) {
            p293y9.b bVar = (p293y9.b) it.next();
            c15351.L$0 = whiteNoiseDao2;
            c15351.L$1 = it;
            c15351.label = 1;
            if (whiteNoiseDao2.upsertKeepAudioPath(bVar, c15351) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0111, code lost:
    
        if (r2 == r4) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object d(com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao r31, p293y9.b r32, kotlin.coroutines.Continuation r33) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.db.room.base.dao.whitenoise.a.d(com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao, y9.b, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
