package Z5;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import com.polidea.rxandroidble3.exceptions.BleCharacteristicNotFoundException;
import com.ugreen.db.room.base.dao.datamanager.C1513k;
import com.ugreen.db.room.base.dao.datamanager.C1514l;
import com.ugreen.db.room.base.dao.datamanager.E;
import com.ugreen.db.room.base.dao.datamanager.O;
import com.ugreen.db.room.base.dao.datamanager.U;
import com.ugreen.db.room.base.dao.datamanager.V;
import com.ugreen.db.room.base.dao.datamanager.a0;
import com.ugreen.db.room.base.dao.languagepack.z;
import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.db.DeviceManagerDB_Impl;
import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import com.ugreen.db.room.base.model.datamanager.RecordingsEntity;
import com.ugreen.db.room.base.model.datamanager.TranscriptionEntity;
import com.ugreen.db.room.base.model.datamanager.TranslationEntity;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6647b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r(int i3, Object obj, Object obj2) {
        this.f6646a = i3;
        this.c = obj;
        this.f6647b = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f6646a) {
            case 0:
                UUID uuid = (UUID) this.f6647b;
                Iterator it = ((s) this.c).f6648a.iterator();
                while (it.hasNext()) {
                    BluetoothGattCharacteristic characteristic = ((BluetoothGattService) it.next()).getCharacteristic(uuid);
                    if (characteristic != null) {
                        return characteristic;
                    }
                }
                throw new BleCharacteristicNotFoundException(uuid);
            case 1:
                C1514l c1514l = (C1514l) this.c;
                DataManagerDB_Impl dataManagerDB_Impl = c1514l.f27943a;
                dataManagerDB_Impl.beginTransaction();
                try {
                    int iHandle = c1514l.f27945d.handle((TranscriptionEntity) this.f6647b);
                    dataManagerDB_Impl.setTransactionSuccessful();
                    return Integer.valueOf(iHandle);
                } finally {
                    dataManagerDB_Impl.endTransaction();
                }
            case 2:
                C1514l c1514l2 = (C1514l) this.c;
                DataManagerDB_Impl dataManagerDB_Impl2 = c1514l2.f27943a;
                dataManagerDB_Impl2.beginTransaction();
                try {
                    int iHandle2 = c1514l2.f27946e.handle((FilesEntity) this.f6647b);
                    dataManagerDB_Impl2.setTransactionSuccessful();
                    return Integer.valueOf(iHandle2);
                } finally {
                    dataManagerDB_Impl2.endTransaction();
                }
            case 3:
                C1514l c1514l3 = (C1514l) this.c;
                C1513k c1513k = c1514l3.f27947f;
                DataManagerDB_Impl dataManagerDB_Impl3 = c1514l3.f27943a;
                T0.e eVarAcquire = c1513k.acquire();
                eVarAcquire.H(1, (String) this.f6647b);
                try {
                    dataManagerDB_Impl3.beginTransaction();
                    try {
                        Integer numValueOf = Integer.valueOf(eVarAcquire.k());
                        dataManagerDB_Impl3.setTransactionSuccessful();
                        dataManagerDB_Impl3.endTransaction();
                        c1513k.release(eVarAcquire);
                        return numValueOf;
                    } catch (Throwable th) {
                        dataManagerDB_Impl3.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    c1513k.release(eVarAcquire);
                    throw th2;
                }
            case 4:
                C1514l c1514l4 = (C1514l) this.c;
                DataManagerDB_Impl dataManagerDB_Impl4 = c1514l4.f27943a;
                dataManagerDB_Impl4.beginTransaction();
                try {
                    Long lValueOf = Long.valueOf(c1514l4.f27944b.insertAndReturnId((TranslationEntity) this.f6647b));
                    dataManagerDB_Impl4.setTransactionSuccessful();
                    return lValueOf;
                } finally {
                    dataManagerDB_Impl4.endTransaction();
                }
            case 5:
                C1514l c1514l5 = (C1514l) this.c;
                DataManagerDB_Impl dataManagerDB_Impl5 = c1514l5.f27943a;
                dataManagerDB_Impl5.beginTransaction();
                try {
                    c1514l5.c.handle((RecordingsEntity) this.f6647b);
                    dataManagerDB_Impl5.setTransactionSuccessful();
                    return kotlin.m.f33901a;
                } finally {
                    dataManagerDB_Impl5.endTransaction();
                }
            case 6:
                com.ugreen.db.room.base.dao.datamanager.r rVar = (com.ugreen.db.room.base.dao.datamanager.r) this.c;
                C1513k c1513k2 = rVar.f27964e;
                DataManagerDB_Impl dataManagerDB_Impl6 = rVar.f27961a;
                T0.e eVarAcquire2 = c1513k2.acquire();
                eVarAcquire2.H(1, (String) this.f6647b);
                try {
                    dataManagerDB_Impl6.beginTransaction();
                    try {
                        Integer numValueOf2 = Integer.valueOf(eVarAcquire2.k());
                        dataManagerDB_Impl6.setTransactionSuccessful();
                        dataManagerDB_Impl6.endTransaction();
                        c1513k2.release(eVarAcquire2);
                        return numValueOf2;
                    } catch (Throwable th3) {
                        dataManagerDB_Impl6.endTransaction();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    c1513k2.release(eVarAcquire2);
                    throw th4;
                }
            case 7:
                com.ugreen.db.room.base.dao.datamanager.r rVar2 = (com.ugreen.db.room.base.dao.datamanager.r) this.c;
                C1513k c1513k3 = rVar2.j;
                DataManagerDB_Impl dataManagerDB_Impl7 = rVar2.f27961a;
                T0.e eVarAcquire3 = c1513k3.acquire();
                p281x9.b dataExtra = (p281x9.b) this.f6647b;
                kotlin.jvm.internal.h.g(dataExtra, "dataExtra");
                eVarAcquire3.H(1, dataExtra.f38432a);
                try {
                    dataManagerDB_Impl7.beginTransaction();
                    try {
                        Integer numValueOf3 = Integer.valueOf(eVarAcquire3.k());
                        dataManagerDB_Impl7.setTransactionSuccessful();
                        dataManagerDB_Impl7.endTransaction();
                        c1513k3.release(eVarAcquire3);
                        return numValueOf3;
                    } catch (Throwable th5) {
                        dataManagerDB_Impl7.endTransaction();
                        throw th5;
                    }
                } catch (Throwable th6) {
                    c1513k3.release(eVarAcquire3);
                    throw th6;
                }
            case 8:
                E e10 = (E) this.c;
                DataManagerDB_Impl dataManagerDB_Impl8 = e10.f27819a;
                dataManagerDB_Impl8.beginTransaction();
                try {
                    List<Long> listInsertAndReturnIdsList = e10.f27820b.insertAndReturnIdsList((List) this.f6647b);
                    dataManagerDB_Impl8.setTransactionSuccessful();
                    return listInsertAndReturnIdsList;
                } finally {
                    dataManagerDB_Impl8.endTransaction();
                }
            case 9:
                E e11 = (E) this.c;
                C1513k c1513k4 = e11.f27824g;
                DataManagerDB_Impl dataManagerDB_Impl9 = e11.f27819a;
                T0.e eVarAcquire4 = c1513k4.acquire();
                eVarAcquire4.H(1, (String) this.f6647b);
                try {
                    dataManagerDB_Impl9.beginTransaction();
                    try {
                        Integer numValueOf4 = Integer.valueOf(eVarAcquire4.k());
                        dataManagerDB_Impl9.setTransactionSuccessful();
                        dataManagerDB_Impl9.endTransaction();
                        c1513k4.release(eVarAcquire4);
                        return numValueOf4;
                    } catch (Throwable th7) {
                        dataManagerDB_Impl9.endTransaction();
                        throw th7;
                    }
                } catch (Throwable th8) {
                    c1513k4.release(eVarAcquire4);
                    throw th8;
                }
            case 10:
                E e12 = (E) this.c;
                C1513k c1513k5 = e12.f27828m;
                DataManagerDB_Impl dataManagerDB_Impl10 = e12.f27819a;
                T0.e eVarAcquire5 = c1513k5.acquire();
                p281x9.b dataExtra2 = (p281x9.b) this.f6647b;
                kotlin.jvm.internal.h.g(dataExtra2, "dataExtra");
                eVarAcquire5.H(1, dataExtra2.f38432a);
                try {
                    dataManagerDB_Impl10.beginTransaction();
                    try {
                        Integer numValueOf5 = Integer.valueOf(eVarAcquire5.k());
                        dataManagerDB_Impl10.setTransactionSuccessful();
                        dataManagerDB_Impl10.endTransaction();
                        c1513k5.release(eVarAcquire5);
                        return numValueOf5;
                    } catch (Throwable th9) {
                        dataManagerDB_Impl10.endTransaction();
                        throw th9;
                    }
                } catch (Throwable th10) {
                    c1513k5.release(eVarAcquire5);
                    throw th10;
                }
            case 11:
                O o3 = (O) this.c;
                DataManagerDB_Impl dataManagerDB_Impl11 = o3.f27869a;
                dataManagerDB_Impl11.beginTransaction();
                try {
                    List<Long> listInsertAndReturnIdsList2 = o3.f27870b.insertAndReturnIdsList((List) this.f6647b);
                    dataManagerDB_Impl11.setTransactionSuccessful();
                    return listInsertAndReturnIdsList2;
                } finally {
                    dataManagerDB_Impl11.endTransaction();
                }
            case 12:
                V v3 = (V) this.c;
                DataManagerDB_Impl dataManagerDB_Impl12 = v3.f27887a;
                dataManagerDB_Impl12.beginTransaction();
                try {
                    List<Long> listInsertAndReturnIdsList3 = v3.f27888b.insertAndReturnIdsList((List) this.f6647b);
                    dataManagerDB_Impl12.setTransactionSuccessful();
                    return listInsertAndReturnIdsList3;
                } finally {
                    dataManagerDB_Impl12.endTransaction();
                }
            case 13:
                V v8 = (V) this.c;
                C1513k c1513k6 = v8.f27891f;
                DataManagerDB_Impl dataManagerDB_Impl13 = v8.f27887a;
                T0.e eVarAcquire6 = c1513k6.acquire();
                eVarAcquire6.H(1, (String) this.f6647b);
                try {
                    dataManagerDB_Impl13.beginTransaction();
                    try {
                        Integer numValueOf6 = Integer.valueOf(eVarAcquire6.k());
                        dataManagerDB_Impl13.setTransactionSuccessful();
                        dataManagerDB_Impl13.endTransaction();
                        c1513k6.release(eVarAcquire6);
                        return numValueOf6;
                    } catch (Throwable th11) {
                        dataManagerDB_Impl13.endTransaction();
                        throw th11;
                    }
                } catch (Throwable th12) {
                    c1513k6.release(eVarAcquire6);
                    throw th12;
                }
            case 14:
                V v10 = (V) this.c;
                C1513k c1513k7 = v10.f27896m;
                DataManagerDB_Impl dataManagerDB_Impl14 = v10.f27887a;
                T0.e eVarAcquire7 = c1513k7.acquire();
                p281x9.b dataExtra3 = (p281x9.b) this.f6647b;
                kotlin.jvm.internal.h.g(dataExtra3, "dataExtra");
                eVarAcquire7.H(1, dataExtra3.f38432a);
                try {
                    dataManagerDB_Impl14.beginTransaction();
                    try {
                        Integer numValueOf7 = Integer.valueOf(eVarAcquire7.k());
                        dataManagerDB_Impl14.setTransactionSuccessful();
                        dataManagerDB_Impl14.endTransaction();
                        c1513k7.release(eVarAcquire7);
                        return numValueOf7;
                    } catch (Throwable th13) {
                        dataManagerDB_Impl14.endTransaction();
                        throw th13;
                    }
                } catch (Throwable th14) {
                    c1513k7.release(eVarAcquire7);
                    throw th14;
                }
            case 15:
                a0 a0Var = (a0) this.c;
                DataManagerDB_Impl dataManagerDB_Impl15 = a0Var.f27907a;
                dataManagerDB_Impl15.beginTransaction();
                try {
                    List<Long> listInsertAndReturnIdsList4 = a0Var.f27908b.insertAndReturnIdsList((List) this.f6647b);
                    dataManagerDB_Impl15.setTransactionSuccessful();
                    return listInsertAndReturnIdsList4;
                } finally {
                    dataManagerDB_Impl15.endTransaction();
                }
            case 16:
                a0 a0Var2 = (a0) this.c;
                U u3 = a0Var2.f27911f;
                DataManagerDB_Impl dataManagerDB_Impl16 = a0Var2.f27907a;
                T0.e eVarAcquire8 = u3.acquire();
                eVarAcquire8.H(1, (String) this.f6647b);
                try {
                    dataManagerDB_Impl16.beginTransaction();
                    try {
                        Integer numValueOf8 = Integer.valueOf(eVarAcquire8.k());
                        dataManagerDB_Impl16.setTransactionSuccessful();
                        dataManagerDB_Impl16.endTransaction();
                        u3.release(eVarAcquire8);
                        return numValueOf8;
                    } catch (Throwable th15) {
                        dataManagerDB_Impl16.endTransaction();
                        throw th15;
                    }
                } catch (Throwable th16) {
                    u3.release(eVarAcquire8);
                    throw th16;
                }
            case 17:
                a0 a0Var3 = (a0) this.c;
                U u5 = a0Var3.j;
                DataManagerDB_Impl dataManagerDB_Impl17 = a0Var3.f27907a;
                T0.e eVarAcquire9 = u5.acquire();
                p281x9.b dataExtra4 = (p281x9.b) this.f6647b;
                kotlin.jvm.internal.h.g(dataExtra4, "dataExtra");
                eVarAcquire9.H(1, dataExtra4.f38432a);
                try {
                    dataManagerDB_Impl17.beginTransaction();
                    try {
                        Integer numValueOf9 = Integer.valueOf(eVarAcquire9.k());
                        dataManagerDB_Impl17.setTransactionSuccessful();
                        dataManagerDB_Impl17.endTransaction();
                        u5.release(eVarAcquire9);
                        return numValueOf9;
                    } catch (Throwable th17) {
                        dataManagerDB_Impl17.endTransaction();
                        throw th17;
                    }
                } catch (Throwable th18) {
                    u5.release(eVarAcquire9);
                    throw th18;
                }
            case 18:
                com.ugreen.db.room.base.dao.devicemanager.e eVar = (com.ugreen.db.room.base.dao.devicemanager.e) this.c;
                U u9 = eVar.f28023f;
                DeviceManagerDB_Impl deviceManagerDB_Impl = eVar.f28019a;
                T0.e eVarAcquire10 = u9.acquire();
                p281x9.b dataExtra5 = (p281x9.b) this.f6647b;
                kotlin.jvm.internal.h.g(dataExtra5, "dataExtra");
                eVarAcquire10.H(1, dataExtra5.f38432a);
                try {
                    deviceManagerDB_Impl.beginTransaction();
                    try {
                        Integer numValueOf10 = Integer.valueOf(eVarAcquire10.k());
                        deviceManagerDB_Impl.setTransactionSuccessful();
                        deviceManagerDB_Impl.endTransaction();
                        u9.release(eVarAcquire10);
                        return numValueOf10;
                    } catch (Throwable th19) {
                        deviceManagerDB_Impl.endTransaction();
                        throw th19;
                    }
                } catch (Throwable th20) {
                    u9.release(eVarAcquire10);
                    throw th20;
                }
            case 19:
                com.ugreen.db.room.base.dao.devicemanager.e eVar2 = (com.ugreen.db.room.base.dao.devicemanager.e) this.c;
                DeviceManagerDB_Impl deviceManagerDB_Impl2 = eVar2.f28019a;
                deviceManagerDB_Impl2.beginTransaction();
                try {
                    List<Long> listInsertAndReturnIdsList5 = eVar2.f28020b.insertAndReturnIdsList((List) this.f6647b);
                    deviceManagerDB_Impl2.setTransactionSuccessful();
                    return listInsertAndReturnIdsList5;
                } finally {
                    deviceManagerDB_Impl2.endTransaction();
                }
            case 20:
                com.ugreen.db.room.base.dao.languagepack.f fVar = (com.ugreen.db.room.base.dao.languagepack.f) this.c;
                LanguagePackDB_Impl languagePackDB_Impl = fVar.f28032a;
                languagePackDB_Impl.beginTransaction();
                try {
                    List<Long> listInsertAndReturnIdsList6 = fVar.f28033b.insertAndReturnIdsList((List) this.f6647b);
                    languagePackDB_Impl.setTransactionSuccessful();
                    return listInsertAndReturnIdsList6;
                } finally {
                    languagePackDB_Impl.endTransaction();
                }
            case 21:
                com.ugreen.db.room.base.dao.languagepack.p pVar = (com.ugreen.db.room.base.dao.languagepack.p) this.c;
                LanguagePackDB_Impl languagePackDB_Impl2 = pVar.f28076a;
                languagePackDB_Impl2.beginTransaction();
                try {
                    List<Long> listInsertAndReturnIdsList7 = pVar.f28077b.insertAndReturnIdsList((List) this.f6647b);
                    languagePackDB_Impl2.setTransactionSuccessful();
                    return listInsertAndReturnIdsList7;
                } finally {
                    languagePackDB_Impl2.endTransaction();
                }
            case 22:
                com.ugreen.db.room.base.dao.languagepack.p pVar2 = (com.ugreen.db.room.base.dao.languagepack.p) this.c;
                U u10 = pVar2.f28080f;
                LanguagePackDB_Impl languagePackDB_Impl3 = pVar2.f28076a;
                T0.e eVarAcquire11 = u10.acquire();
                eVarAcquire11.H(1, (String) this.f6647b);
                try {
                    languagePackDB_Impl3.beginTransaction();
                    try {
                        Integer numValueOf11 = Integer.valueOf(eVarAcquire11.k());
                        languagePackDB_Impl3.setTransactionSuccessful();
                        languagePackDB_Impl3.endTransaction();
                        u10.release(eVarAcquire11);
                        return numValueOf11;
                    } catch (Throwable th21) {
                        languagePackDB_Impl3.endTransaction();
                        throw th21;
                    }
                } catch (Throwable th22) {
                    u10.release(eVarAcquire11);
                    throw th22;
                }
            default:
                z zVar = (z) this.c;
                LanguagePackDB_Impl languagePackDB_Impl4 = zVar.f28115a;
                languagePackDB_Impl4.beginTransaction();
                try {
                    List<Long> listInsertAndReturnIdsList8 = zVar.f28116b.insertAndReturnIdsList((List) this.f6647b);
                    languagePackDB_Impl4.setTransactionSuccessful();
                    return listInsertAndReturnIdsList8;
                } finally {
                    languagePackDB_Impl4.endTransaction();
                }
        }
    }
}
