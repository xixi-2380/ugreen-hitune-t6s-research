package com.ugreen.db.room.base.dao.devicemanager;

import Z5.r;
import android.os.CancellationSignal;
import androidx.compose.foundation.text.o;
import androidx.room.A;
import androidx.room.g;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.db.room.base.dao.datamanager.C1510h;
import com.ugreen.db.room.base.dao.datamanager.C1511i;
import com.ugreen.db.room.base.dao.datamanager.CallableC1508f;
import com.ugreen.db.room.base.dao.datamanager.U;
import com.ugreen.db.room.base.db.DeviceManagerDB_Impl;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.InterfaceC2082i;
import p281x9.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements DevicesDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DeviceManagerDB_Impl f28019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1510h f28020b;
    public final C1511i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1511i f28021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final U f28022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final U f28023f;

    public e(DeviceManagerDB_Impl deviceManagerDB_Impl) {
        this.f28019a = deviceManagerDB_Impl;
        this.f28020b = new C1510h(deviceManagerDB_Impl, 6);
        this.c = new C1511i(deviceManagerDB_Impl, 13);
        this.f28021d = new C1511i(deviceManagerDB_Impl, 14);
        this.f28022e = new U(deviceManagerDB_Impl, 10);
        this.f28023f = new U(deviceManagerDB_Impl, 11);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object delete(Object obj, Continuation continuation) {
        return g.c(this.f28019a, new c(this, (p264v9.a) obj, 3), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object deleteById(long j, Continuation continuation) {
        return g.c(this.f28019a, new CallableC1508f(j, 4, this), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao, com.ugreen.db.room.base.b
    public final Object exists(Object obj, Continuation continuation) {
        return a.a(this, (p264v9.a) obj, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object getAll(Continuation continuation) {
        A a2 = A.a(0, "SELECT * FROM devices");
        return g.d(this.f28019a, false, new CancellationSignal(), new d(this, a2, 4), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object getAllEarAndUserChargeBaoDevices(String str, Continuation continuation) {
        return g.h(this.f28019a, new K5.d(this, str), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final InterfaceC2082i getAllFlow() {
        A a2 = A.a(0, "SELECT * FROM devices");
        return g.a(this.f28019a, false, new String[]{TmpConstant.DEVICES}, new d(this, a2, 3));
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object getByDeviceUniqueCode(String str, Continuation continuation) {
        A a2 = A.a(1, "SELECT * FROM devices WHERE deviceUniqueCode = ?");
        return g.d(this.f28019a, false, AbstractC1141j.e(a2, 1, str), new d(this, a2, 8), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object getById(long j, Continuation continuation) {
        A a2 = A.a(1, "SELECT * FROM devices WHERE id = ?");
        return g.d(this.f28019a, false, AbstractC1141j.d(a2, 1, j), new d(this, a2, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object getByIds(List list, Continuation continuation) {
        StringBuilder sbW = o.w("SELECT * FROM devices WHERE id IN (");
        int size = list.size();
        com.bumptech.glide.d.e(sbW, size);
        sbW.append(")");
        A a2 = A.a(size, sbW.toString());
        Iterator it = list.iterator();
        int i3 = 1;
        while (it.hasNext()) {
            a2.L(i3, ((Long) it.next()).longValue());
            i3++;
        }
        return g.d(this.f28019a, false, new CancellationSignal(), new d(this, a2, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object getByMac(String str, Continuation continuation) {
        A a2 = A.a(1, "SELECT * FROM devices WHERE mac = ?");
        return g.d(this.f28019a, false, AbstractC1141j.e(a2, 1, str), new d(this, a2, 7), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object getByMacOrDeviceUniqueCode(String str, String str2, Continuation continuation) {
        A a2 = A.a(4, "\n    SELECT * FROM devices \n    WHERE (mac = ? AND ? IS NOT NULL) \n    OR (deviceUniqueCode = ? AND ? IS NOT NULL)\n    ");
        if (str == null) {
            a2.W(1);
        } else {
            a2.H(1, str);
        }
        if (str == null) {
            a2.W(2);
        } else {
            a2.H(2, str);
        }
        if (str2 == null) {
            a2.W(3);
        } else {
            a2.H(3, str2);
        }
        if (str2 == null) {
            a2.W(4);
        } else {
            a2.H(4, str2);
        }
        return g.d(this.f28019a, false, new CancellationSignal(), new d(this, a2, 9), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object getByName(String str, Continuation continuation) {
        A a2 = A.a(1, "SELECT * FROM devices WHERE name = ?");
        return g.d(this.f28019a, false, AbstractC1141j.e(a2, 1, str), new d(this, a2, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object getByType(p281x9.e eVar, Continuation continuation) {
        A a2 = A.a(1, "SELECT * FROM devices WHERE status = ?");
        Integer numValueOf = eVar != null ? Integer.valueOf(eVar.f38435a) : null;
        if (numValueOf == null) {
            a2.W(1);
        } else {
            a2.L(1, numValueOf.intValue());
        }
        return g.d(this.f28019a, false, new CancellationSignal(), new d(this, a2, 6), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object getByTypeAndUserId(j jVar, String str, Continuation continuation) {
        A a2 = A.a(3, "SELECT * FROM devices WHERE type = ? AND (userId = ? OR ? IS NULL)");
        Integer numValueOf = jVar != null ? Integer.valueOf(jVar.f38440a) : null;
        if (numValueOf == null) {
            a2.W(1);
        } else {
            a2.L(1, numValueOf.intValue());
        }
        if (str == null) {
            a2.W(2);
        } else {
            a2.H(2, str);
        }
        if (str == null) {
            a2.W(3);
        } else {
            a2.H(3, str);
        }
        return g.d(this.f28019a, false, new CancellationSignal(), new d(this, a2, 11), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object getDeviceByMacInternal(String str, Continuation continuation) {
        A a2 = A.a(1, "SELECT * FROM devices WHERE mac = ?");
        return g.d(this.f28019a, false, AbstractC1141j.e(a2, 1, str), new d(this, a2, 12), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object getDeviceList(Continuation continuation) {
        A a2 = A.a(0, "SELECT DISTINCT name FROM devices;");
        return g.d(this.f28019a, false, new CancellationSignal(), new d(this, a2, 10), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao, com.ugreen.db.room.base.b
    public final Object getItemId(p264v9.a aVar, Continuation continuation) {
        Long l3 = new Long(aVar.f37953a);
        if (l3.longValue() > 0) {
            return l3;
        }
        return null;
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object getLatestDeviceId(Continuation continuation) {
        A a2 = A.a(0, "SELECT MAX(id) FROM devices");
        return g.d(this.f28019a, false, new CancellationSignal(), new d(this, a2, 5), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object getOrInsertDeviceByMac(final String str, final String str2, final j jVar, final String str3, final String str4, final String str5, Continuation continuation) {
        return g.h(this.f28019a, new Function1() { // from class: com.ugreen.db.room.base.dao.devicemanager.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                e eVar = this.f28009a;
                eVar.getClass();
                return a.c(eVar, str, str2, jVar, str3, str4, str5, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao, com.ugreen.db.room.base.b
    public final Object insert(Object obj, Continuation continuation) {
        return g.c(this.f28019a, new c(this, (p264v9.a) obj, 1), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object insertDeviceInternal(p264v9.a aVar, Continuation continuation) {
        return g.c(this.f28019a, new c(this, aVar, 2), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object insertOrUpdate(Object obj, Continuation continuation) {
        return g.h(this.f28019a, new com.facebook.react.runtime.o(5, this, (p264v9.a) obj), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object removeAllOfExtra(p281x9.b bVar, Continuation continuation) {
        return g.c(this.f28019a, new r(18, this, bVar), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao, com.ugreen.db.room.base.b
    public final Object update(Object obj, Continuation continuation) {
        return g.c(this.f28019a, new c(this, (p264v9.a) obj, 0), continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object exists(p264v9.a aVar, Continuation continuation) {
        return a.a(this, aVar, continuation);
    }

    @Override // com.ugreen.db.room.base.dao.devicemanager.DevicesDao
    public final Object insert(List list, Continuation continuation) {
        return g.c(this.f28019a, new r(19, this, list), continuation);
    }
}
