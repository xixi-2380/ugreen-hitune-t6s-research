package Y6;

import C4.E;
import C4.v;
import C4.w;
import Gc.o;
import Nb.p;
import Nb.q;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.appcompat.widget.d1;
import androidx.room.z;
import com.jieli.jl_rcsp.model.base.BaseError;
import io.reactivex.rxjava3.internal.observers.LambdaObserver;
import io.reactivex.rxjava3.internal.operators.observable.C1876j;
import io.reactivex.rxjava3.internal.operators.observable.l0;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.G;
import p003a4.B;
import p003a4.C;
import p003a4.D;
import p003a4.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements y, p212qa.d, q, p266vc.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6287b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f6288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f6289e;

    public a(U2.a c, InterfaceC1970k interfaceC1970k, yc.e typeParameterOwner, int i3) {
        kotlin.jvm.internal.h.g(c, "c");
        kotlin.jvm.internal.h.g(typeParameterOwner, "typeParameterOwner");
        this.f6287b = c;
        this.c = interfaceC1970k;
        this.f6286a = i3;
        ArrayList typeParameters = typeParameterOwner.getTypeParameters();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = typeParameters.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i10));
            i10++;
        }
        this.f6288d = linkedHashMap;
        this.f6289e = ((kotlin.reflect.jvm.internal.impl.storage.k) ((p266vc.a) ((U2.a) this.f6287b).f5075b).f37968a).d(new o(this, 23));
    }

    public static void e(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i3 = 0;
        boolean z10 = false;
        while (i3 <= length) {
            boolean z11 = kotlin.jvm.internal.h.i(str.charAt(!z10 ? i3 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                } else {
                    length--;
                }
            } else if (z11) {
                i3++;
            } else {
                z10 = true;
            }
        }
        if (str.subSequence(i3, length + 1).toString().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e10) {
            Log.w("SupportSQLite", "delete failed: ", e10);
        }
    }

    @Override // p266vc.e
    public Q a(x javaTypeParameter) {
        kotlin.jvm.internal.h.g(javaTypeParameter, "javaTypeParameter");
        G g3 = (G) ((kotlin.reflect.jvm.internal.impl.storage.j) this.f6289e).invoke(javaTypeParameter);
        return g3 != null ? g3 : ((p266vc.e) ((U2.a) this.f6287b).c).a(javaTypeParameter);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0134  */
    @Override // p003a4.y
    public void b(w wVar) {
        E e10;
        SparseArray sparseArray;
        E e11;
        int i3;
        int i10;
        char c;
        SparseArray sparseArray2;
        SparseArray sparseArray3 = (SparseArray) this.c;
        SparseIntArray sparseIntArray = (SparseIntArray) this.f6288d;
        v vVar = (v) this.f6287b;
        B b10 = (B) this.f6289e;
        SparseArray sparseArray4 = b10.f7117g;
        SparseBooleanArray sparseBooleanArray = b10.f7118h;
        G1.d dVar = b10.f7116f;
        List list = b10.c;
        int i11 = b10.f7112a;
        if (wVar.q() != 2) {
            return;
        }
        if (i11 == 1 || i11 == 2 || b10.f7121m == 1) {
            e10 = (E) list.get(0);
        } else {
            e10 = new E(((E) list.get(0)).c());
            list.add(e10);
        }
        if ((wVar.q() & 128) == 0) {
            return;
        }
        wVar.B(1);
        int iV = wVar.v();
        wVar.B(3);
        wVar.e(0, 2, vVar.f642b);
        vVar.n(0);
        vVar.q(3);
        b10.f7127s = vVar.h(13);
        wVar.e(0, 2, vVar.f642b);
        vVar.n(0);
        vVar.q(4);
        wVar.B(vVar.h(12));
        if (i11 == 2 && b10.f7125q == null) {
            p003a4.E eH = dVar.h(21, new com.ugreen.unisdk.h6magic.jl.operate.c(21, (String) null, (ArrayList) null, C4.G.f579f));
            b10.f7125q = eH;
            eH.c(e10, b10.f7120l, new D(iV, 21, 8192));
        }
        sparseArray3.clear();
        sparseIntArray.clear();
        int iB = wVar.b();
        while (iB > 0) {
            wVar.e(0, 5, vVar.f642b);
            vVar.n(0);
            int iH = vVar.h(8);
            vVar.q(3);
            int iH2 = vVar.h(13);
            vVar.q(4);
            int iH3 = vVar.h(12);
            int i12 = wVar.c;
            int i13 = i12 + iH3;
            int i14 = iB;
            SparseArray sparseArray5 = sparseArray4;
            E e12 = e10;
            int i15 = -1;
            ArrayList arrayList = null;
            v vVar2 = vVar;
            String strTrim = null;
            while (true) {
                if (wVar.c >= i13) {
                    i10 = iV;
                    break;
                }
                int iQ = wVar.q();
                i10 = iV;
                int iQ2 = wVar.c + wVar.q();
                if (iQ2 > i13) {
                    break;
                }
                SparseArray sparseArray6 = sparseArray3;
                if (iQ == 5) {
                    long jR = wVar.r();
                    if (jR == 1094921523) {
                        i15 = 129;
                    } else if (jR == 1161904947) {
                        i15 = 135;
                    } else if (jR == 1094921524) {
                        i15 = 172;
                    } else if (jR == 1212503619) {
                        i15 = 36;
                    }
                } else if (iQ == 106) {
                    i15 = 129;
                } else if (iQ == 122) {
                    i15 = 135;
                } else if (iQ == 127) {
                    if (wVar.q() == 21) {
                        i15 = 172;
                    }
                } else if (iQ == 123) {
                    i15 = 138;
                } else if (iQ == 10) {
                    iQ2 = iQ2;
                    strTrim = wVar.o(3, com.google.common.base.h.c).trim();
                } else if (iQ == 89) {
                    arrayList = new ArrayList();
                    while (wVar.c < iQ2) {
                        String strTrim2 = wVar.o(3, com.google.common.base.h.c).trim();
                        wVar.q();
                        byte[] bArr = new byte[4];
                        wVar.e(0, 4, bArr);
                        arrayList.add(new C(strTrim2, bArr));
                        iQ2 = iQ2;
                    }
                    iQ2 = iQ2;
                    i15 = 89;
                } else {
                    iQ2 = iQ2;
                    if (iQ == 111) {
                        i15 = 257;
                    }
                }
                wVar.B(iQ2 - wVar.c);
                iV = i10;
                sparseArray3 = sparseArray6;
            }
            SparseArray sparseArray7 = sparseArray3;
            wVar.A(i13);
            com.ugreen.unisdk.h6magic.jl.operate.c cVar = new com.ugreen.unisdk.h6magic.jl.operate.c(i15, strTrim, arrayList, Arrays.copyOfRange(wVar.f646b, i12, i13));
            if (iH == 6 || iH == 5) {
                iH = i15;
            }
            iB = i14 - (iH3 + 5);
            int i16 = i11 == 2 ? iH : iH2;
            if (sparseBooleanArray.get(i16)) {
                sparseArray2 = sparseArray7;
                c = 21;
            } else {
                c = 21;
                p003a4.E eH2 = (i11 == 2 && iH == 21) ? b10.f7125q : dVar.h(iH, cVar);
                if (i11 != 2 || iH2 < sparseIntArray.get(i16, 8192)) {
                    sparseIntArray.put(i16, iH2);
                    sparseArray2 = sparseArray7;
                    sparseArray2.put(i16, eH2);
                } else {
                    sparseArray2 = sparseArray7;
                }
            }
            sparseArray3 = sparseArray2;
            vVar = vVar2;
            sparseArray4 = sparseArray5;
            e10 = e12;
            iV = i10;
        }
        SparseArray sparseArray8 = sparseArray4;
        int i17 = iV;
        E e13 = e10;
        SparseArray sparseArray9 = sparseArray3;
        int size = sparseIntArray.size();
        int i18 = 0;
        while (i18 < size) {
            int iKeyAt = sparseIntArray.keyAt(i18);
            int iValueAt = sparseIntArray.valueAt(i18);
            sparseBooleanArray.put(iKeyAt, true);
            b10.f7119i.put(iValueAt, true);
            p003a4.E e14 = (p003a4.E) sparseArray9.valueAt(i18);
            if (e14 != null) {
                if (e14 != b10.f7125q) {
                    i3 = i17;
                    e11 = e13;
                    e14.c(e11, b10.f7120l, new D(i3, iKeyAt, 8192));
                } else {
                    e11 = e13;
                    i3 = i17;
                }
                sparseArray = sparseArray8;
                sparseArray.put(iValueAt, e14);
            } else {
                sparseArray = sparseArray8;
                e11 = e13;
                i3 = i17;
            }
            i18++;
            sparseArray8 = sparseArray;
            i17 = i3;
            e13 = e11;
        }
        SparseArray sparseArray10 = sparseArray8;
        if (i11 == 2) {
            if (b10.f7122n) {
                return;
            }
            b10.f7120l.k();
            b10.f7121m = 0;
            b10.f7122n = true;
            return;
        }
        sparseArray10.remove(this.f6286a);
        int i19 = i11 == 1 ? 0 : b10.f7121m - 1;
        b10.f7121m = i19;
        if (i19 == 0) {
            b10.f7120l.k();
            b10.f7122n = true;
        }
    }

    public void d(byte[] bArr) {
        if (((p115i8.b) this.f6287b).f31133h) {
            return;
        }
        Ne.b bVar = Ne.d.f3853a;
        bVar.o("Fc#FcConnection");
        bVar.e("Send Data:%s", Q8.l.c(bArr));
        if (bArr.length <= this.f6286a) {
            C1876j c1876jC = ((p045d6.x) this.c).c((BluetoothGattCharacteristic) this.f6288d, bArr);
            io.reactivex.rxjava3.internal.observers.d dVar = new io.reactivex.rxjava3.internal.observers.d(1);
            c1876jC.e(dVar);
            if (dVar.getCount() != 0) {
                try {
                    dVar.await();
                } catch (InterruptedException e10) {
                    dVar.f32746d = true;
                    io.reactivex.rxjava3.disposables.b bVar2 = dVar.c;
                    if (bVar2 != null) {
                        bVar2.dispose();
                    }
                    throw io.reactivex.rxjava3.internal.util.d.f(e10);
                }
            }
            Throwable th = dVar.f32745b;
            if (th != null) {
                throw io.reactivex.rxjava3.internal.util.d.f(th);
            }
            return;
        }
        p045d6.n nVar = (p045d6.n) ((p045d6.x) this.c).c.get();
        kotlin.jvm.internal.h.f(nVar, "rxBleConnection.createNewLongWriteBuilder()");
        nVar.f30066h = bArr;
        nVar.f30062d = Nb.y.c((BluetoothGattCharacteristic) this.f6288d);
        nVar.f30063e = new A3.e(this.f6286a, 8);
        io.reactivex.rxjava3.internal.operators.mixed.a aVarA = nVar.a();
        io.reactivex.rxjava3.internal.util.c cVar = new io.reactivex.rxjava3.internal.util.c(1);
        p183o6.a aVar = io.reactivex.rxjava3.internal.functions.c.f32733d;
        LambdaObserver lambdaObserver = new LambdaObserver(aVar, cVar, cVar, aVar);
        aVarA.subscribe(lambdaObserver);
        if (cVar.getCount() != 0) {
            try {
                cVar.await();
            } catch (InterruptedException e11) {
                lambdaObserver.dispose();
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Interrupted while waiting for subscription to complete.", e11);
            }
        }
        Throwable th2 = cVar.f33080a;
        if (th2 != null) {
            throw io.reactivex.rxjava3.internal.util.d.f(th2);
        }
    }

    public void g(androidx.sqlite.db.framework.b bVar) throws IOException {
        androidx.room.y yVar = (androidx.room.y) this.f6288d;
        Cursor cursorS = bVar.S("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z10 = false;
            if (cursorS.moveToFirst() && cursorS.getInt(0) == 0) {
                z10 = true;
            }
            cursorS.close();
            yVar.createAllTables(bVar);
            if (!z10) {
                z zVarOnValidateSchema = yVar.onValidateSchema(bVar);
                if (!zVarOnValidateSchema.f13651a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + zVarOnValidateSchema.f13652b);
                }
            }
            j(bVar);
            yVar.onCreate(bVar);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(cursorS, th);
                throw th2;
            }
        }
    }

    public void h(androidx.sqlite.db.framework.b bVar) throws IOException {
        androidx.room.y yVar = (androidx.room.y) this.f6288d;
        String str = (String) this.c;
        Cursor cursorS = bVar.S("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z10 = cursorS.moveToFirst() && cursorS.getInt(0) != 0;
            cursorS.close();
            if (z10) {
                Cursor cursorI = bVar.i(new A3.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1", 26));
                try {
                    String string = cursorI.moveToFirst() ? cursorI.getString(0) : null;
                    cursorI.close();
                    if (!str.equals(string) && !((String) this.f6289e).equals(string)) {
                        throw new IllegalStateException(androidx.media3.common.d.h("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: ", str, ", found: ", string));
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        R5.a.k(cursorI, th);
                        throw th2;
                    }
                }
            } else {
                z zVarOnValidateSchema = yVar.onValidateSchema(bVar);
                if (!zVarOnValidateSchema.f13651a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + zVarOnValidateSchema.f13652b);
                }
                yVar.onPostMigrate(bVar);
                j(bVar);
            }
            yVar.onOpen(bVar);
            this.f6287b = null;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                R5.a.k(cursorS, th3);
                throw th4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    /* JADX WARN: Code duplicated, block: B:19:0x0038 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[LOOP:1: B:12:0x0022->B:76:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0057 A[SYNTHETIC] */
    public void i(androidx.sqlite.db.framework.b bVar, int i3, int i10) {
        Set set;
        Iterable iterable;
        TreeMap treeMap;
        Set setKeySet;
        Iterator it;
        boolean z10;
        Integer targetVersion;
        int i11;
        int iIntValue;
        int iIntValue2;
        androidx.room.y yVar = (androidx.room.y) this.f6288d;
        androidx.room.h hVar = (androidx.room.h) this.f6287b;
        if (hVar != null) {
            androidx.room.v vVar = hVar.f13605d;
            vVar.getClass();
            if (i3 == i10) {
                iterable = EmptyList.INSTANCE;
            } else {
                boolean z11 = i10 > i3;
                ArrayList arrayList = new ArrayList();
                int iIntValue3 = i3;
                while (true) {
                    if (z11) {
                        if (iIntValue3 < i10) {
                            treeMap = (TreeMap) vVar.f13646a.get(Integer.valueOf(iIntValue3));
                            if (treeMap != null) {
                                if (z11) {
                                    setKeySet = treeMap.descendingKeySet();
                                } else {
                                    setKeySet = treeMap.keySet();
                                }
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        z10 = false;
                                        break;
                                    }
                                    targetVersion = (Integer) it.next();
                                    if (!z11) {
                                        kotlin.jvm.internal.h.f(targetVersion, "targetVersion");
                                        iIntValue2 = targetVersion.intValue();
                                        if (i10 <= iIntValue2 && iIntValue2 < iIntValue3) {
                                            Object obj = treeMap.get(targetVersion);
                                            kotlin.jvm.internal.h.d(obj);
                                            arrayList.add(obj);
                                            iIntValue3 = targetVersion.intValue();
                                            z10 = true;
                                            break;
                                            break;
                                        }
                                    } else {
                                        i11 = iIntValue3 + 1;
                                        kotlin.jvm.internal.h.f(targetVersion, "targetVersion");
                                        iIntValue = targetVersion.intValue();
                                        if (i11 <= iIntValue && iIntValue <= i10) {
                                            Object obj2 = treeMap.get(targetVersion);
                                            kotlin.jvm.internal.h.d(obj2);
                                            arrayList.add(obj2);
                                            iIntValue3 = targetVersion.intValue();
                                            z10 = true;
                                            break;
                                        }
                                    }
                                }
                                if (!z10) {
                                }
                            }
                            iterable = null;
                        } else {
                            iterable = arrayList;
                        }
                    } else if (iIntValue3 > i10) {
                        treeMap = (TreeMap) vVar.f13646a.get(Integer.valueOf(iIntValue3));
                        if (treeMap != null) {
                            if (z11) {
                                setKeySet = treeMap.descendingKeySet();
                            } else {
                                setKeySet = treeMap.keySet();
                            }
                            it = setKeySet.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z10 = false;
                                    break;
                                    break;
                                }
                                targetVersion = (Integer) it.next();
                                if (!z11) {
                                    i11 = iIntValue3 + 1;
                                    kotlin.jvm.internal.h.f(targetVersion, "targetVersion");
                                    iIntValue = targetVersion.intValue();
                                    if (i11 <= iIntValue) {
                                        continue;
                                    }
                                } else {
                                    kotlin.jvm.internal.h.f(targetVersion, "targetVersion");
                                    iIntValue2 = targetVersion.intValue();
                                    if (i10 <= iIntValue2) {
                                        continue;
                                    }
                                }
                            }
                            if (!z10) {
                            }
                        }
                        iterable = null;
                    } else {
                        iterable = arrayList;
                    }
                }
            }
            if (iterable != null) {
                yVar.onPreMigrate(bVar);
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    ((R0.a) it2.next()).migrate(bVar);
                }
                z zVarOnValidateSchema = yVar.onValidateSchema(bVar);
                if (zVarOnValidateSchema.f13651a) {
                    yVar.onPostMigrate(bVar);
                    j(bVar);
                    return;
                } else {
                    throw new IllegalStateException("Migration didn't properly handle: " + zVarOnValidateSchema.f13652b);
                }
            }
        }
        androidx.room.h hVar2 = (androidx.room.h) this.f6287b;
        if (hVar2 != null) {
            if (!((i3 <= i10 || !hVar2.k) && hVar2.j && ((set = hVar2.f13611l) == null || !set.contains(Integer.valueOf(i3))))) {
                yVar.dropAllTables(bVar);
                yVar.createAllTables(bVar);
                return;
            }
        }
        throw new IllegalStateException(d1.l(i3, i10, "A migration from ", " to ", " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."));
    }

    public void j(androidx.sqlite.db.framework.b bVar) {
        bVar.h("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        bVar.h("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((String) this.c) + "')");
    }

    @Override // p212qa.d
    public void k(BluetoothDevice bluetoothDevice, byte[] bArr) {
        ((com.ugreen.unisdk.h6magic.custom.ota.g) this.f6287b).getClass();
        com.ugreen.unisdk.h6magic.custom.ota.g.c("发送开始命令 success......");
        com.ugreen.unisdk.h6magic.custom.ota.g gVar = (com.ugreen.unisdk.h6magic.custom.ota.g) this.f6287b;
        com.facebook.react.runtime.j jVar = new com.facebook.react.runtime.j(gVar, (com.bumptech.glide.load.resource.bitmap.y) this.f6288d, (File) this.f6289e, this.f6286a, (String) this.c);
        if (com.ugreen.unisdk.h6magic.utlis.a.f29938i != null) {
            com.ugreen.unisdk.h6magic.utlis.a.f29938i = null;
        }
        com.ugreen.unisdk.h6magic.utlis.a.f29938i = jVar;
        byte[] bArrArray = ByteBuffer.allocate(6).order(ByteOrder.BIG_ENDIAN).put((byte) -95).put((byte) 4).putInt((int) gVar.f29890d).array();
        kotlin.jvm.internal.h.f(bArrArray, "array(...)");
        gVar.b(new com.ugreen.unisdk.h6magic.custom.ota.d((com.ugreen.unisdk.h6magic.custom.ota.g) this.f6287b, (com.bumptech.glide.load.resource.bitmap.y) this.f6288d, 1), false, bArrArray);
    }

    @Override // Nb.q
    public void o(p pVar) {
        p074f6.c cVar = (p074f6.c) this.f6289e;
        l0 l0Var = (l0) this.f6287b;
        p098h6.d dVar = new p098h6.d(pVar, 1);
        l0Var.subscribe(dVar);
        pVar.setDisposable(dVar);
        try {
            ByteBuffer byteBuffer = (ByteBuffer) this.c;
            int iMin = Math.min(byteBuffer.remaining(), this.f6286a);
            byte[] bArr = cVar.j;
            if (bArr == null || bArr.length != iMin) {
                cVar.j = new byte[iMin];
            }
            byteBuffer.get(cVar.j);
            cVar.c(cVar.j, (A.n) this.f6288d);
        } catch (Throwable th) {
            pVar.onError(th);
        }
    }

    @Override // p212qa.d
    public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        com.bumptech.glide.load.resource.bitmap.y yVar = (com.bumptech.glide.load.resource.bitmap.y) this.f6288d;
        if (baseError == null) {
            yVar.y(1001, "OTA 开始失败。");
            return;
        }
        int code = baseError.getCode();
        String message = baseError.getMessage();
        kotlin.jvm.internal.h.f(message, "getMessage(...)");
        yVar.y(code, message);
    }

    public a(androidx.room.h configuration, androidx.room.y yVar, String str, String str2) {
        kotlin.jvm.internal.h.g(configuration, "configuration");
        this.f6286a = yVar.version;
        this.f6287b = configuration;
        this.f6288d = yVar;
        this.c = str;
        this.f6289e = str2;
    }

    public void f(androidx.sqlite.db.framework.b bVar) {
    }

    @Override // p003a4.y
    public void c(E e10, R3.l lVar, D d10) {
    }
}
