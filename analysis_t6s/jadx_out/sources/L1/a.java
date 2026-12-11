package L1;

import com.ugreen.db.room.base.dao.datamanager.C1513k;
import com.ugreen.db.room.base.dao.datamanager.E;
import com.ugreen.db.room.base.dao.datamanager.U;
import com.ugreen.db.room.base.dao.datamanager.V;
import com.ugreen.db.room.base.dao.datamanager.a0;
import com.ugreen.db.room.base.dao.datamanager.r;
import com.ugreen.db.room.base.dao.languagepack.p;
import com.ugreen.db.room.base.dao.languagepack.z;
import com.ugreen.db.room.base.dao.whitenoise.h;
import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import com.ugreen.db.room.base.db.WhiteNoiseDB_Impl;
import java.util.concurrent.Callable;
import kotlin.m;
import p045d6.C;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3146b;

    public /* synthetic */ a(Object obj, int i3) {
        this.f3145a = i3;
        this.f3146b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f3145a) {
            case 0:
                synchronized (((d) this.f3146b)) {
                    try {
                        d dVar = (d) this.f3146b;
                        if (dVar.f3160i == null) {
                            return null;
                        }
                        dVar.b0();
                        if (((d) this.f3146b).r()) {
                            ((d) this.f3146b).F();
                            ((d) this.f3146b).k = 0;
                        }
                        return null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                r rVar = (r) this.f3146b;
                C1513k c1513k = rVar.f27965f;
                DataManagerDB_Impl dataManagerDB_Impl = rVar.f27961a;
                T0.e eVarAcquire = c1513k.acquire();
                try {
                    dataManagerDB_Impl.beginTransaction();
                    try {
                        eVarAcquire.k();
                        dataManagerDB_Impl.setTransactionSuccessful();
                        dataManagerDB_Impl.endTransaction();
                        c1513k.release(eVarAcquire);
                        return m.f33901a;
                    } catch (Throwable th2) {
                        dataManagerDB_Impl.endTransaction();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    c1513k.release(eVarAcquire);
                    throw th3;
                }
            case 2:
                E e10 = (E) this.f3146b;
                C1513k c1513k2 = e10.f27825h;
                DataManagerDB_Impl dataManagerDB_Impl2 = e10.f27819a;
                T0.e eVarAcquire2 = c1513k2.acquire();
                try {
                    dataManagerDB_Impl2.beginTransaction();
                    try {
                        eVarAcquire2.k();
                        dataManagerDB_Impl2.setTransactionSuccessful();
                        dataManagerDB_Impl2.endTransaction();
                        c1513k2.release(eVarAcquire2);
                        return m.f33901a;
                    } catch (Throwable th4) {
                        dataManagerDB_Impl2.endTransaction();
                        throw th4;
                    }
                } catch (Throwable th5) {
                    c1513k2.release(eVarAcquire2);
                    throw th5;
                }
            case 3:
                V v3 = (V) this.f3146b;
                U u3 = v3.f27892g;
                DataManagerDB_Impl dataManagerDB_Impl3 = v3.f27887a;
                T0.e eVarAcquire3 = u3.acquire();
                try {
                    dataManagerDB_Impl3.beginTransaction();
                    try {
                        eVarAcquire3.k();
                        dataManagerDB_Impl3.setTransactionSuccessful();
                        dataManagerDB_Impl3.endTransaction();
                        u3.release(eVarAcquire3);
                        return m.f33901a;
                    } catch (Throwable th6) {
                        dataManagerDB_Impl3.endTransaction();
                        throw th6;
                    }
                } catch (Throwable th7) {
                    u3.release(eVarAcquire3);
                    throw th7;
                }
            case 4:
                a0 a0Var = (a0) this.f3146b;
                U u5 = a0Var.f27912g;
                DataManagerDB_Impl dataManagerDB_Impl4 = a0Var.f27907a;
                T0.e eVarAcquire4 = u5.acquire();
                try {
                    dataManagerDB_Impl4.beginTransaction();
                    try {
                        eVarAcquire4.k();
                        dataManagerDB_Impl4.setTransactionSuccessful();
                        dataManagerDB_Impl4.endTransaction();
                        u5.release(eVarAcquire4);
                        return m.f33901a;
                    } catch (Throwable th8) {
                        dataManagerDB_Impl4.endTransaction();
                        throw th8;
                    }
                } catch (Throwable th9) {
                    u5.release(eVarAcquire4);
                    throw th9;
                }
            case 5:
                com.ugreen.db.room.base.dao.languagepack.f fVar = (com.ugreen.db.room.base.dao.languagepack.f) this.f3146b;
                U u9 = fVar.f28039i;
                LanguagePackDB_Impl languagePackDB_Impl = fVar.f28032a;
                T0.e eVarAcquire5 = u9.acquire();
                try {
                    languagePackDB_Impl.beginTransaction();
                    try {
                        eVarAcquire5.k();
                        languagePackDB_Impl.setTransactionSuccessful();
                        languagePackDB_Impl.endTransaction();
                        u9.release(eVarAcquire5);
                        return m.f33901a;
                    } catch (Throwable th10) {
                        languagePackDB_Impl.endTransaction();
                        throw th10;
                    }
                } catch (Throwable th11) {
                    u9.release(eVarAcquire5);
                    throw th11;
                }
            case 6:
                p pVar = (p) this.f3146b;
                U u10 = pVar.f28081g;
                LanguagePackDB_Impl languagePackDB_Impl2 = pVar.f28076a;
                T0.e eVarAcquire6 = u10.acquire();
                try {
                    languagePackDB_Impl2.beginTransaction();
                    try {
                        eVarAcquire6.k();
                        languagePackDB_Impl2.setTransactionSuccessful();
                        languagePackDB_Impl2.endTransaction();
                        u10.release(eVarAcquire6);
                        return m.f33901a;
                    } catch (Throwable th12) {
                        languagePackDB_Impl2.endTransaction();
                        throw th12;
                    }
                } catch (Throwable th13) {
                    u10.release(eVarAcquire6);
                    throw th13;
                }
            case 7:
                z zVar = (z) this.f3146b;
                com.ugreen.db.room.base.dao.languagepack.r rVar2 = zVar.f28119f;
                LanguagePackDB_Impl languagePackDB_Impl3 = zVar.f28115a;
                T0.e eVarAcquire7 = rVar2.acquire();
                try {
                    languagePackDB_Impl3.beginTransaction();
                    try {
                        eVarAcquire7.k();
                        languagePackDB_Impl3.setTransactionSuccessful();
                        languagePackDB_Impl3.endTransaction();
                        rVar2.release(eVarAcquire7);
                        return m.f33901a;
                    } catch (Throwable th14) {
                        languagePackDB_Impl3.endTransaction();
                        throw th14;
                    }
                } catch (Throwable th15) {
                    rVar2.release(eVarAcquire7);
                    throw th15;
                }
            case 8:
                h hVar = (h) this.f3146b;
                com.ugreen.db.room.base.dao.languagepack.r rVar3 = hVar.f28142g;
                WhiteNoiseDB_Impl whiteNoiseDB_Impl = hVar.f28137a;
                T0.e eVarAcquire8 = rVar3.acquire();
                try {
                    whiteNoiseDB_Impl.beginTransaction();
                    try {
                        Integer numValueOf = Integer.valueOf(eVarAcquire8.k());
                        whiteNoiseDB_Impl.setTransactionSuccessful();
                        whiteNoiseDB_Impl.endTransaction();
                        rVar3.release(eVarAcquire8);
                        return numValueOf;
                    } catch (Throwable th16) {
                        whiteNoiseDB_Impl.endTransaction();
                        throw th16;
                    }
                } catch (Throwable th17) {
                    rVar3.release(eVarAcquire8);
                    throw th17;
                }
            default:
                return ((C) this.f3146b).f30035b.getServices();
        }
    }
}
