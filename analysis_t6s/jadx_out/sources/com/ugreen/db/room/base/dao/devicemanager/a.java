package com.ugreen.db.room.base.dao.devicemanager;

import com.ugreen.db.room.base.db.AppDatabase;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import kotlin.collections.s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.f;
import p281x9.g;
import p281x9.h;
import p281x9.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object a(e eVar, p264v9.a aVar, Continuation continuation) {
        DevicesDao.AnonymousClass1 anonymousClass1;
        if (continuation instanceof DevicesDao.AnonymousClass1) {
            anonymousClass1 = (DevicesDao.AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new DevicesDao.AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new DevicesDao.AnonymousClass1(continuation);
        }
        Object byId = anonymousClass1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            f.b(byId);
            long j = aVar.f37953a;
            anonymousClass1.label = 1;
            byId = eVar.getById(j, anonymousClass1);
            if (byId == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(byId);
        }
        return Boolean.valueOf(byId != null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Serializable b(DevicesDao devicesDao, Continuation continuation) {
        DevicesDao.C15281 c15281;
        Collection collection;
        if (continuation instanceof DevicesDao.C15281) {
            c15281 = (DevicesDao.C15281) continuation;
            int i3 = c15281.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c15281.label = i3 - Integer.MIN_VALUE;
            } else {
                c15281 = new DevicesDao.C15281(continuation);
            }
        } else {
            c15281 = new DevicesDao.C15281(continuation);
        }
        Object byTypeAndUserId = c15281.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c15281.label;
        if (i10 == 0) {
            f.b(byTypeAndUserId);
            c15281.L$0 = devicesDao;
            c15281.label = 1;
            byTypeAndUserId = devicesDao.getByTypeAndUserId(h.f38438b, null, c15281);
            if (byTypeAndUserId != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i10 == 1) {
            devicesDao = (DevicesDao) c15281.L$0;
            f.b(byTypeAndUserId);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            collection = (Collection) c15281.L$0;
            f.b(byTypeAndUserId);
        }
        return s.P0((Iterable) byTypeAndUserId, collection);
        Collection collection2 = (Collection) byTypeAndUserId;
        AppDatabase.Companion.getClass();
        String str = AppDatabase.userId;
        c15281.L$0 = collection2;
        c15281.label = 2;
        Object byTypeAndUserId2 = devicesDao.getByTypeAndUserId(g.f38437b, str, c15281);
        if (byTypeAndUserId2 != coroutineSingletons) {
            byTypeAndUserId = byTypeAndUserId2;
            collection = collection2;
            return s.P0((Iterable) byTypeAndUserId, collection);
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0116  */
    /* JADX WARN: Code duplicated, block: B:40:0x0127 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static Object c(DevicesDao devicesDao, String str, String str2, j jVar, String str3, String str4, String str5, Continuation continuation) {
        DevicesDao.C15291 c15291;
        String str6;
        String str7;
        String str8;
        j jVar2;
        String str9;
        String str10;
        DevicesDao devicesDao2;
        p264v9.a aVar;
        long jLongValue;
        if (continuation instanceof DevicesDao.C15291) {
            c15291 = (DevicesDao.C15291) continuation;
            int i3 = c15291.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c15291.label = i3 - Integer.MIN_VALUE;
            } else {
                c15291 = new DevicesDao.C15291(continuation);
            }
        } else {
            c15291 = new DevicesDao.C15291(continuation);
        }
        Object objInsertDeviceInternal = c15291.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c15291.label;
        if (i10 == 0) {
            f.b(objInsertDeviceInternal);
            c15291.L$0 = devicesDao;
            c15291.L$1 = str;
            c15291.L$2 = str2;
            c15291.L$3 = jVar;
            str6 = str3;
            c15291.L$4 = str6;
            c15291.L$5 = str4;
            c15291.L$6 = str5;
            c15291.label = 1;
            Object deviceByMacInternal = devicesDao.getDeviceByMacInternal(str, c15291);
            if (deviceByMacInternal != coroutineSingletons) {
                str7 = str;
                str8 = str2;
                jVar2 = jVar;
                objInsertDeviceInternal = deviceByMacInternal;
                str9 = str4;
                str10 = str5;
                devicesDao2 = devicesDao;
            }
            return coroutineSingletons;
        }
        if (i10 == 1) {
            String str11 = (String) c15291.L$6;
            String str12 = (String) c15291.L$5;
            String str13 = (String) c15291.L$4;
            j jVar3 = (j) c15291.L$3;
            String str14 = (String) c15291.L$2;
            String str15 = (String) c15291.L$1;
            devicesDao2 = (DevicesDao) c15291.L$0;
            f.b(objInsertDeviceInternal);
            str10 = str11;
            str9 = str12;
            jVar2 = jVar3;
            str8 = str14;
            str7 = str15;
            str6 = str13;
        } else {
            if (i10 == 2) {
                p264v9.a aVar2 = (p264v9.a) c15291.L$0;
                f.b(objInsertDeviceInternal);
                return aVar2;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p264v9.a aVar3 = (p264v9.a) c15291.L$0;
            f.b(objInsertDeviceInternal);
            aVar = aVar3;
        }
        jLongValue = ((Number) objInsertDeviceInternal).longValue();
        if (jLongValue > 0) {
            return p264v9.a.a(aVar, jLongValue, null, null, null, null, null, 1022);
        }
        return null;
        List list = (List) objInsertDeviceInternal;
        if (list.isEmpty()) {
            String str16 = str9;
            if (str6 == null) {
                str6 = "";
            }
            p264v9.a aVar4 = new p264v9.a(str6, str8, str7, str10, str16, jVar2, null, 643);
            c15291.L$0 = aVar4;
            c15291.L$1 = null;
            c15291.L$2 = null;
            c15291.L$3 = null;
            c15291.L$4 = null;
            c15291.L$5 = null;
            c15291.L$6 = null;
            c15291.label = 3;
            objInsertDeviceInternal = devicesDao2.insertDeviceInternal(aVar4, c15291);
            if (objInsertDeviceInternal != coroutineSingletons) {
                aVar = aVar4;
                jLongValue = ((Number) objInsertDeviceInternal).longValue();
                if (jLongValue > 0) {
                    return p264v9.a.a(aVar, jLongValue, null, null, null, null, null, 1022);
                }
                return null;
            }
        } else {
            p264v9.a aVar5 = (p264v9.a) s.C0(list);
            p264v9.a aVarA = p264v9.a.a(aVar5, 0L, null, str8, str10, str9, jVar2, 663);
            c15291.L$0 = aVar5;
            c15291.L$1 = null;
            c15291.L$2 = null;
            c15291.L$3 = null;
            c15291.L$4 = null;
            c15291.L$5 = null;
            c15291.L$6 = null;
            c15291.label = 2;
            if (devicesDao2.update(aVarA, c15291) != coroutineSingletons) {
                return aVar5;
            }
        }
        return coroutineSingletons;
    }
}
