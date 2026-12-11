package com.bumptech.glide.load.engine.bitmap_recycle;

import android.os.ParcelUuid;
import android.util.ArrayMap;
import android.util.Log;
import android.util.SparseArray;
import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19367b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f19368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f19369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f19370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Serializable f19371g;

    public f(ArrayList arrayList, SparseArray sparseArray, ArrayMap arrayMap, int i3, int i10, String str) {
        this.f19366a = 1;
        this.f19368d = arrayList;
        this.f19369e = sparseArray;
        this.f19370f = arrayMap;
        this.f19371g = str;
        this.f19367b = i3;
        this.c = i10;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb  */
    public static f h(byte[] bArr) {
        ArrayList arrayList;
        if (bArr == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        SparseArray sparseArray = new SparseArray();
        ArrayMap arrayMap = new ArrayMap();
        String str = null;
        byte b10 = -2147483648;
        int i3 = -1;
        int i10 = 0;
        while (i10 < bArr.length) {
            try {
                int i11 = i10 + 1;
                int i12 = bArr[i10] & 255;
                if (i12 == 0) {
                    if (arrayList2.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = arrayList2;
                    }
                    return new f(arrayList, sparseArray, arrayMap, i3, b10, str);
                }
                int i13 = i12 - 1;
                int i14 = i10 + 2;
                int i15 = bArr[i11] & 255;
                int i16 = 2;
                if (i15 == 22) {
                    if (i15 == 32) {
                        i16 = 4;
                    } else if (i15 == 33) {
                        i16 = 16;
                    }
                    byte[] bArr2 = new byte[i16];
                    System.arraycopy(bArr, i14, bArr2, 0, i16);
                    ParcelUuid parcelUuidD = p254u6.b.d(bArr2);
                    int i17 = i14 + i16;
                    int i18 = i13 - i16;
                    byte[] bArr3 = new byte[i18];
                    System.arraycopy(bArr, i17, bArr3, 0, i18);
                    arrayMap.put(parcelUuidD, bArr3);
                } else if (i15 == 255) {
                    int i19 = ((bArr[i10 + 3] & 255) << 8) + (bArr[i14] & 255);
                    int i20 = i12 - 3;
                    byte[] bArr4 = new byte[i20];
                    System.arraycopy(bArr, i10 + 4, bArr4, 0, i20);
                    sparseArray.put(i19, bArr4);
                } else if (i15 != 32 && i15 != 33) {
                    switch (i15) {
                        case 1:
                            i3 = bArr[i14] & 255;
                            break;
                        case 2:
                        case 3:
                            int i21 = i13;
                            int i22 = i14;
                            while (i21 > 0) {
                                byte[] bArr5 = new byte[2];
                                System.arraycopy(bArr, i22, bArr5, 0, 2);
                                arrayList2.add(p254u6.b.d(bArr5));
                                i21 -= 2;
                                i22 += 2;
                            }
                            break;
                        case 4:
                        case 5:
                            int i23 = i13;
                            int i24 = i14;
                            while (i23 > 0) {
                                byte[] bArr6 = new byte[4];
                                System.arraycopy(bArr, i24, bArr6, 0, 4);
                                arrayList2.add(p254u6.b.d(bArr6));
                                i23 -= 4;
                                i24 += 4;
                            }
                            break;
                        case 6:
                        case 7:
                            int i25 = i13;
                            int i26 = i14;
                            while (i25 > 0) {
                                byte[] bArr7 = new byte[16];
                                System.arraycopy(bArr, i26, bArr7, 0, 16);
                                arrayList2.add(p254u6.b.d(bArr7));
                                i25 -= 16;
                                i26 += 16;
                            }
                            break;
                        case 8:
                        case 9:
                            byte[] bArr8 = new byte[i13];
                            System.arraycopy(bArr, i14, bArr8, 0, i13);
                            str = new String(bArr8);
                            break;
                        case 10:
                            b10 = bArr[i14];
                            break;
                    }
                } else {
                    if (i15 == 32) {
                        i16 = 4;
                    } else if (i15 == 33) {
                        i16 = 16;
                    }
                    byte[] bArr9 = new byte[i16];
                    System.arraycopy(bArr, i14, bArr9, 0, i16);
                    ParcelUuid parcelUuidD2 = p254u6.b.d(bArr9);
                    int i110 = i14 + i16;
                    int i111 = i13 - i16;
                    byte[] bArr10 = new byte[i111];
                    System.arraycopy(bArr, i110, bArr10, 0, i111);
                    arrayMap.put(parcelUuidD2, bArr10);
                }
                i10 = i14 + i13;
            } catch (Exception unused) {
                F6.b.k("unable to parse scan record: " + Arrays.toString(bArr));
                return new f(null, null, null, -1, Integer.MIN_VALUE, null);
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList = null;
        } else {
            arrayList = arrayList2;
        }
        return new f(arrayList, sparseArray, arrayMap, i3, b10, str);
    }

    public void a(int i3, Class cls) {
        NavigableMap navigableMapG = g(cls);
        Integer num = (Integer) navigableMapG.get(Integer.valueOf(i3));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapG.remove(Integer.valueOf(i3));
                return;
            } else {
                navigableMapG.put(Integer.valueOf(i3), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i3 + ", this: " + this);
    }

    public void b(int i3) {
        while (this.c > i3) {
            Object objJ = ((X1.b) this.f19368d).J();
            p071f2.f.b(objJ);
            b bVarD = d(objJ.getClass());
            this.c -= bVarD.b() * bVarD.a(objJ);
            a(bVarD.a(objJ), objJ.getClass());
            if (Log.isLoggable(bVarD.c(), 2)) {
                Log.v(bVarD.c(), "evicted: " + bVarD.a(objJ));
            }
        }
    }

    public synchronized Object c(int i3, Class cls) {
        d dVar;
        int i10;
        try {
            Integer num = (Integer) g(cls).ceilingKey(Integer.valueOf(i3));
            if (num == null || ((i10 = this.c) != 0 && this.f19367b / i10 < 2 && num.intValue() > i3 * 8)) {
                e eVar = (e) this.f19369e;
                h hVarE1 = (h) ((ArrayDeque) eVar.f158b).poll();
                if (hVarE1 == null) {
                    hVarE1 = eVar.E1();
                }
                dVar = (d) hVarE1;
                dVar.f19365b = i3;
                dVar.c = cls;
            } else {
                e eVar2 = (e) this.f19369e;
                int iIntValue = num.intValue();
                h hVarE2 = (h) ((ArrayDeque) eVar2.f158b).poll();
                if (hVarE2 == null) {
                    hVarE2 = eVar2.E1();
                }
                dVar = (d) hVarE2;
                dVar.f19365b = iIntValue;
                dVar.c = cls;
            }
        } catch (Throwable th) {
            throw th;
        }
        return e(dVar, cls);
    }

    public b d(Class cls) {
        b bVar;
        HashMap map = (HashMap) this.f19371g;
        b bVar2 = (b) map.get(cls);
        if (bVar2 != null) {
            return bVar2;
        }
        if (cls.equals(int[].class)) {
            bVar = new b(1);
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: ".concat(cls.getSimpleName()));
            }
            bVar = new b(0);
        }
        map.put(cls, bVar);
        return bVar;
    }

    public Object e(d dVar, Class cls) {
        b bVarD = d(cls);
        Object objY = ((X1.b) this.f19368d).y(dVar);
        if (objY != null) {
            this.c -= bVarD.b() * bVarD.a(objY);
            a(bVarD.a(objY), cls);
        }
        if (objY != null) {
            return objY;
        }
        if (Log.isLoggable(bVarD.c(), 2)) {
            Log.v(bVarD.c(), "Allocated " + dVar.f19365b + " bytes");
        }
        int i3 = dVar.f19365b;
        switch (bVarD.f19360a) {
            case 0:
                return new byte[i3];
            default:
                return new int[i3];
        }
    }

    public byte[] f(int i3) {
        SparseArray sparseArray = (SparseArray) this.f19369e;
        if (sparseArray != null) {
            return (byte[]) sparseArray.get(i3);
        }
        return null;
    }

    public NavigableMap g(Class cls) {
        HashMap map = (HashMap) this.f19370f;
        NavigableMap navigableMap = (NavigableMap) map.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(cls, treeMap);
        return treeMap;
    }

    public synchronized void i(Object obj) {
        Class<?> cls = obj.getClass();
        b bVarD = d(cls);
        int iA = bVarD.a(obj);
        int iB = bVarD.b() * iA;
        if (iB <= this.f19367b / 2) {
            e eVar = (e) this.f19369e;
            h hVarE1 = (h) ((ArrayDeque) eVar.f158b).poll();
            if (hVarE1 == null) {
                hVarE1 = eVar.E1();
            }
            d dVar = (d) hVarE1;
            dVar.f19365b = iA;
            dVar.c = cls;
            ((X1.b) this.f19368d).H(dVar, obj);
            NavigableMap navigableMapG = g(cls);
            Integer num = (Integer) navigableMapG.get(Integer.valueOf(dVar.f19365b));
            Integer numValueOf = Integer.valueOf(dVar.f19365b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapG.put(numValueOf, Integer.valueOf(iIntValue));
            this.c += iB;
            b(this.f19367b);
        }
    }

    public String toString() {
        String string;
        String string2;
        switch (this.f19366a) {
            case 1:
                StringBuilder sb2 = new StringBuilder("ScanRecord [mAdvertiseFlags=");
                sb2.append(this.f19367b);
                sb2.append(", mServiceUuids=");
                sb2.append((ArrayList) this.f19368d);
                sb2.append("\n, mManufacturerSpecificData=");
                SparseArray sparseArray = (SparseArray) this.f19369e;
                if (sparseArray == null) {
                    string = TmpConstant.GROUP_ROLE_UNKNOWN;
                } else if (sparseArray.size() == 0) {
                    string = "{}";
                } else {
                    StringBuilder sb3 = new StringBuilder("{");
                    for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                        byte[] bArr = (byte[]) sparseArray.valueAt(i3);
                        int length = bArr != null ? bArr.length : 0;
                        sb3.append(String.format("0x%04X", Integer.valueOf(sparseArray.keyAt(i3))));
                        sb3.append("=(");
                        sb3.append(length);
                        sb3.append(")");
                        sb3.append(com.th3rdwave.safeareacontext.g.e(bArr));
                    }
                    sb3.append('}');
                    string = sb3.toString();
                }
                sb2.append(string);
                sb2.append(", mServiceData=");
                Map map = this.f19370f;
                if (map == null) {
                    string2 = TmpConstant.GROUP_ROLE_UNKNOWN;
                } else if (map.isEmpty()) {
                    string2 = "{}";
                } else {
                    StringBuilder sb4 = new StringBuilder("{");
                    Iterator it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        Object key = ((Map.Entry) it.next()).getKey();
                        byte[] bArr2 = (byte[]) map.get(key);
                        int length2 = bArr2 != null ? bArr2.length : 0;
                        sb4.append(key);
                        sb4.append("=(");
                        sb4.append(length2);
                        sb4.append(")");
                        sb4.append(com.th3rdwave.safeareacontext.g.e(bArr2));
                        if (it.hasNext()) {
                            sb4.append(", ");
                        }
                    }
                    sb4.append('}');
                    string2 = sb4.toString();
                }
                sb2.append(string2);
                sb2.append(", mTxPowerLevel=");
                sb2.append(this.c);
                sb2.append(", mDeviceName=");
                return d1.p((String) this.f19371g, "]", sb2);
            default:
                return super.toString();
        }
    }

    public f(int i3) {
        this.f19366a = 0;
        this.f19368d = new X1.b(28);
        this.f19369e = new e(0);
        this.f19370f = new HashMap();
        this.f19371g = new HashMap();
        this.f19367b = i3;
    }
}
