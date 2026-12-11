package T5;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Message;
import com.ugreen.db.room.base.dao.datamanager.C1513k;
import com.ugreen.db.room.base.dao.datamanager.C1514l;
import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4911b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f4912d;

    public /* synthetic */ r(int i3, Object obj, Object obj2, Object obj3) {
        this.f4910a = i3;
        this.f4912d = obj;
        this.c = obj2;
        this.f4911b = obj3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String string;
        switch (this.f4910a) {
            case 0:
                SharedPreferences sharedPreferences = ((Context) this.c).getSharedPreferences((String) this.f4911b, 0);
                p056e1.h hVar = (p056e1.h) this.f4912d;
                if (hVar != null && (string = sharedPreferences.getString("people_distinct_id", null)) != null) {
                    n nVar = (n) hVar.f30184b;
                    h hVar2 = nVar.f4880b;
                    e eVar = new e(string, nVar.f4882e);
                    hVar2.getClass();
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 4;
                    messageObtain.obj = eVar;
                    hVar2.f4847a.b(messageObtain);
                }
                return sharedPreferences;
            case 1:
                C1514l c1514l = (C1514l) this.f4912d;
                C1513k c1513k = c1514l.f27948g;
                DataManagerDB_Impl dataManagerDB_Impl = c1514l.f27943a;
                T0.e eVarAcquire = c1513k.acquire();
                p281x9.o oVar = (p281x9.o) this.c;
                Integer numValueOf = oVar != null ? Integer.valueOf(oVar.f38449a) : null;
                if (numValueOf == null) {
                    eVarAcquire.W(1);
                } else {
                    eVarAcquire.L(1, numValueOf.intValue());
                }
                eVarAcquire.H(2, (String) this.f4911b);
                try {
                    dataManagerDB_Impl.beginTransaction();
                    try {
                        eVarAcquire.k();
                        dataManagerDB_Impl.setTransactionSuccessful();
                        dataManagerDB_Impl.endTransaction();
                        c1513k.release(eVarAcquire);
                        return kotlin.m.f33901a;
                    } catch (Throwable th) {
                        dataManagerDB_Impl.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    c1513k.release(eVarAcquire);
                    throw th2;
                }
            case 2:
                com.ugreen.db.room.base.dao.datamanager.r rVar = (com.ugreen.db.room.base.dao.datamanager.r) this.f4912d;
                C1513k c1513k2 = rVar.f27966g;
                DataManagerDB_Impl dataManagerDB_Impl2 = rVar.f27961a;
                T0.e eVarAcquire2 = c1513k2.acquire();
                p281x9.o oVar2 = (p281x9.o) this.c;
                Integer numValueOf2 = oVar2 != null ? Integer.valueOf(oVar2.f38449a) : null;
                if (numValueOf2 == null) {
                    eVarAcquire2.W(1);
                } else {
                    eVarAcquire2.L(1, numValueOf2.intValue());
                }
                eVarAcquire2.H(2, (String) this.f4911b);
                try {
                    dataManagerDB_Impl2.beginTransaction();
                    try {
                        Integer numValueOf3 = Integer.valueOf(eVarAcquire2.k());
                        dataManagerDB_Impl2.setTransactionSuccessful();
                        dataManagerDB_Impl2.endTransaction();
                        c1513k2.release(eVarAcquire2);
                        return numValueOf3;
                    } catch (Throwable th3) {
                        dataManagerDB_Impl2.endTransaction();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    c1513k2.release(eVarAcquire2);
                    throw th4;
                }
            case 3:
                com.ugreen.db.room.base.dao.datamanager.r rVar2 = (com.ugreen.db.room.base.dao.datamanager.r) this.f4912d;
                C1513k c1513k3 = rVar2.f27968i;
                DataManagerDB_Impl dataManagerDB_Impl3 = rVar2.f27961a;
                T0.e eVarAcquire3 = c1513k3.acquire();
                eVarAcquire3.H(1, (String) this.f4911b);
                eVarAcquire3.H(2, (String) this.c);
                try {
                    dataManagerDB_Impl3.beginTransaction();
                    try {
                        Integer numValueOf4 = Integer.valueOf(eVarAcquire3.k());
                        dataManagerDB_Impl3.setTransactionSuccessful();
                        dataManagerDB_Impl3.endTransaction();
                        c1513k3.release(eVarAcquire3);
                        return numValueOf4;
                    } catch (Throwable th5) {
                        dataManagerDB_Impl3.endTransaction();
                        throw th5;
                    }
                } catch (Throwable th6) {
                    c1513k3.release(eVarAcquire3);
                    throw th6;
                }
            default:
                StringBuilder sbW = androidx.compose.foundation.text.o.w("UPDATE files SET status = ? WHERE id IN (");
                List list = (List) this.c;
                com.bumptech.glide.d.e(sbW, list.size());
                sbW.append(")");
                String string2 = sbW.toString();
                DataManagerDB_Impl dataManagerDB_Impl4 = ((com.ugreen.db.room.base.dao.datamanager.r) this.f4912d).f27961a;
                T0.e eVarCompileStatement = dataManagerDB_Impl4.compileStatement(string2);
                p281x9.o oVar3 = (p281x9.o) this.f4911b;
                Integer numValueOf5 = oVar3 != null ? Integer.valueOf(oVar3.f38449a) : null;
                if (numValueOf5 == null) {
                    eVarCompileStatement.W(1);
                } else {
                    eVarCompileStatement.L(1, numValueOf5.intValue());
                }
                Iterator it = list.iterator();
                int i3 = 2;
                while (it.hasNext()) {
                    eVarCompileStatement.H(i3, (String) it.next());
                    i3++;
                }
                dataManagerDB_Impl4.beginTransaction();
                try {
                    Integer numValueOf6 = Integer.valueOf(eVarCompileStatement.k());
                    dataManagerDB_Impl4.setTransactionSuccessful();
                    return numValueOf6;
                } finally {
                    dataManagerDB_Impl4.endTransaction();
                }
        }
    }

    public r(Context context, String str, p056e1.h hVar) {
        this.f4910a = 0;
        this.c = context;
        this.f4911b = str;
        this.f4912d = hVar;
    }

    public r(com.ugreen.db.room.base.dao.datamanager.r rVar, String str, String str2) {
        this.f4910a = 3;
        this.f4912d = rVar;
        this.f4911b = str;
        this.c = str2;
    }
}
