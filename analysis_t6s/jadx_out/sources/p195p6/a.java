package p195p6;

import C4.AbstractC0166a;
import C4.G;
import C4.w;
import Cc.b;
import Cd.i;
import Cd.j;
import Dd.l;
import Id.C0232d;
import J.c;
import R3.v;
import T.f;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.compose.foundation.text.o;
import b3.s;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.ugreen.aiaudio.contract.C1458n;
import com.ugreen.aiaudio.contract.C1460o;
import com.ugreen.aiaudio.contract.C1467s;
import com.ugreen.aiaudio.contract.C1469t;
import com.ugreen.aiaudio.contract.C1471u;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.aiaudio.vendor.sparkchain.z;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.J;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.n;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$PackageFragment;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.storage.k;
import kotlin.text.x;
import kotlinx.coroutines.C2130t;
import kotlinx.coroutines.D;
import kotlinx.coroutines.internal.q;
import p105hd.d;
import p130jd.C1922q;
import p269w4.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f37123a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static s f37124b = null;
    public static boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f37125d = false;

    public static g A(g gVar, String[] strArr, Map map) {
        int i3 = 0;
        if (gVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (g) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                g gVar2 = new g();
                int length = strArr.length;
                while (i3 < length) {
                    gVar2.a((g) map.get(strArr[i3]));
                    i3++;
                }
                return gVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                gVar.a((g) map.get(strArr[0]));
                return gVar;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i3 < length2) {
                    gVar.a((g) map.get(strArr[i3]));
                    i3++;
                }
            }
        }
        return gVar;
    }

    public static final Object B(Set set, Enum r3, Enum r5, Enum r8, boolean z10) {
        Set setJ1;
        Enum r10;
        if (!z10) {
            if (r8 != null && (setJ1 = kotlin.collections.s.j1(J.W(set, r8))) != null) {
                set = setJ1;
            }
            return kotlin.collections.s.U0(set);
        }
        if (set.contains(r3)) {
            r10 = r3;
        } else {
            r10 = set.contains(r5) ? r5 : null;
        }
        if (h.b(r10, r3) && h.b(r8, r5)) {
            return null;
        }
        return r8 == null ? r10 : r8;
    }

    public static final Object C(q qVar, q qVar2, Function2 function2) {
        Object c2130t;
        Object objZ;
        try {
            if (function2 instanceof BaseContinuationImpl) {
                n.e(2, function2);
                c2130t = function2.invoke(qVar2, qVar);
            } else {
                c2130t = c.g0(function2, qVar2, qVar);
            }
        } catch (Throwable th) {
            c2130t = new C2130t(th, false);
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (c2130t == coroutineSingletons || (objZ = qVar.Z(c2130t)) == D.f35044e) {
            return coroutineSingletons;
        }
        if (objZ instanceof C2130t) {
            throw ((C2130t) objZ).f35411a;
        }
        return D.L(objZ);
    }

    public static void D(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException(o.k(cls, "Unable to instantiate GlideModule implementation for "), reflectiveOperationException);
    }

    public static final C1471u E(z zVar, String str) {
        h.g(zVar, "<this>");
        String strValueOf = String.valueOf(zVar.f27468a);
        String str2 = zVar.f27469b;
        if (!kotlin.text.q.N0(str2)) {
            str = str2;
        }
        return new C1471u(strValueOf, str);
    }

    public static final E F(z zVar, String str) {
        h.g(zVar, "<this>");
        return new E(E(zVar, str));
    }

    public static final void G(BottomSheetBehavior bottomSheetBehavior, Integer num, Integer num2, Float f10, Integer num3) {
        bottomSheetBehavior.f21069J = false;
        bottomSheetBehavior.J(false);
        if (num != null) {
            bottomSheetBehavior.N(num.intValue());
        }
        if (num2 != null) {
            bottomSheetBehavior.M(num2.intValue());
        }
        if (f10 != null) {
            bottomSheetBehavior.K(f10.floatValue());
        }
        if (num3 != null) {
            bottomSheetBehavior.I(num3.intValue());
        }
    }

    public static /* synthetic */ void H(BottomSheetBehavior bottomSheetBehavior, Integer num, Float f10, Integer num2, int i3) {
        Integer num3 = (i3 & 1) != 0 ? null : 3;
        if ((i3 & 2) != 0) {
            num = null;
        }
        if ((i3 & 4) != 0) {
            f10 = null;
        }
        if ((i3 & 8) != 0) {
            num2 = null;
        }
        G(bottomSheetBehavior, num3, num, f10, num2);
    }

    public static final void I(BottomSheetBehavior bottomSheetBehavior, Integer num, Integer num2, Integer num3) {
        bottomSheetBehavior.f21069J = false;
        bottomSheetBehavior.J(true);
        if (num != null) {
            bottomSheetBehavior.N(num.intValue());
        }
        if (num2 != null) {
            bottomSheetBehavior.M(num2.intValue());
        }
        if (num3 != null) {
            bottomSheetBehavior.f21098l = num3.intValue();
        }
    }

    public static final long b(float f10, float f11) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
        int i3 = f.f4785d;
        return jFloatToRawIntBits;
    }

    public static final long c(float f10, float f11) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
        int i3 = T.g.f4788d;
        return jFloatToRawIntBits;
    }

    public static BleDisconnectedException d(p019b6.d dVar) {
        return dVar == null ? new BleDisconnectedException() : new BleDisconnectedException(dVar.f13884a.getAddress());
    }

    public static final com.ugreen.rnmodule.ear.ai.h e(InterfaceC1473v interfaceC1473v) {
        int iIntValue;
        String str;
        Integer numW0;
        if (interfaceC1473v instanceof C1469t) {
            iIntValue = -3;
        } else if (interfaceC1473v instanceof C1460o) {
            iIntValue = -4;
        } else if (interfaceC1473v instanceof C1467s) {
            iIntValue = -5;
        } else if (interfaceC1473v instanceof C1458n) {
            iIntValue = -6;
        } else {
            iIntValue = (!(interfaceC1473v instanceof C1471u) || (str = ((C1471u) interfaceC1473v).f27098a) == null || (numW0 = x.w0(str)) == null) ? -1 : numW0.intValue();
        }
        return new com.ugreen.rnmodule.ear.ai.h(iIntValue, interfaceC1473v.getMessage());
    }

    public static final String f(InterfaceC1473v interfaceC1473v) {
        return interfaceC1473v.getClass().getSimpleName();
    }

    public static boolean g(View view) {
        h.g(view, "view");
        return view.isPressed();
    }

    public static final int h(int i3, View view) {
        h.g(view, "<this>");
        Context context = view.getContext();
        h.f(context, "getContext(...)");
        return context.getColor(i3);
    }

    public static void i(long j, w wVar, v[] vVarArr) {
        int i3;
        int iQ;
        while (true) {
            if (wVar.b() <= 1) {
                return;
            }
            int i10 = 0;
            while (true) {
                if (wVar.b() == 0) {
                    i3 = -1;
                    break;
                }
                int iQ2 = wVar.q();
                i10 += iQ2;
                if (iQ2 != 255) {
                    i3 = i10;
                    break;
                }
            }
            int i11 = 0;
            do {
                if (wVar.b() == 0) {
                    i11 = -1;
                    break;
                } else {
                    iQ = wVar.q();
                    i11 += iQ;
                }
            } while (iQ == 255);
            int i12 = wVar.c + i11;
            if (i11 == -1 || i11 > wVar.b()) {
                Log.w("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i12 = wVar.f647d;
            } else if (i3 == 4 && i11 >= 8) {
                int iQ3 = wVar.q();
                int iV = wVar.v();
                int iF = iV == 49 ? wVar.f() : 0;
                int iQ4 = wVar.q();
                if (iV == 47) {
                    wVar.B(1);
                }
                boolean z10 = iQ3 == 181 && (iV == 49 || iV == 47) && iQ4 == 3;
                if (iV == 49) {
                    z10 &= iF == 1195456820;
                }
                if (z10) {
                    j(j, wVar, vVarArr);
                }
            }
            wVar.A(i12);
        }
    }

    public static void j(long j, w wVar, v[] vVarArr) {
        int iQ = wVar.q();
        if ((iQ & 64) != 0) {
            wVar.B(1);
            int i3 = (iQ & 31) * 3;
            int i10 = wVar.c;
            for (v vVar : vVarArr) {
                wVar.A(i10);
                vVar.c(i3, wVar);
                vVar.d(j, 1, i3, 0, null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    public static kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c l(kotlin.reflect.jvm.internal.impl.name.c fqName, k kVar, InterfaceC1982x module, InputStream inputStream) throws IOException {
        ProtoBuf$PackageFragment from;
        h.g(fqName, "fqName");
        h.g(module, "module");
        try {
            Cc.a aVar = Cc.a.f720f;
            Cc.a aVarQ = kotlin.reflect.full.a.Q(inputStream);
            Cc.a ourVersion = Cc.a.f720f;
            int i3 = aVarQ.c;
            h.g(ourVersion, "ourVersion");
            int i10 = ourVersion.c;
            int i11 = ourVersion.f1053b;
            int i12 = aVarQ.f1053b;
            if (i12 == 0) {
                if (i11 == 0 && i3 == i10) {
                    C2002h c2002h = new C2002h();
                    b.a(c2002h);
                    from = ProtoBuf$PackageFragment.parseFrom(inputStream, c2002h);
                } else {
                    from = null;
                }
            } else if (i12 != i11 || i3 > i10) {
                from = null;
            } else {
                C2002h c2002h2 = new C2002h();
                b.a(c2002h2);
                from = ProtoBuf$PackageFragment.parseFrom(inputStream, c2002h2);
            }
            Pair pair = new Pair(from, aVarQ);
            inputStream.close();
            ProtoBuf$PackageFragment protoBuf$PackageFragment = (ProtoBuf$PackageFragment) pair.component1();
            Cc.a aVar2 = (Cc.a) pair.component2();
            if (protoBuf$PackageFragment != null) {
                return new kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c(fqName, kVar, module, protoBuf$PackageFragment, aVar2);
            }
            throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + ourVersion + ", actual " + aVar2 + ". Please update Kotlin");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(inputStream, th);
                throw th2;
            }
        }
    }

    public static final int m(int i3, Context context) {
        h.g(context, "<this>");
        return context.getResources().getDimensionPixelSize(i3);
    }

    public static final int n(int i3, View view) {
        h.g(view, "<this>");
        Context context = view.getContext();
        h.f(context, "getContext(...)");
        return m(i3, context);
    }

    public static String o(String str, List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = list.size();
        int i3 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            i3++;
            if (i3 > 1) {
                sb2.append((CharSequence) str);
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) String.valueOf(obj));
            }
        }
        sb2.append((CharSequence) "");
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0034 A[RETURN] */
    public static final e p(Annotation[] annotationArr, kotlin.reflect.jvm.internal.impl.name.c fqName) {
        h.g(annotationArr, "<this>");
        h.g(fqName, "fqName");
        for (Annotation annotation : annotationArr) {
            if (h.b(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(ve.a.C(ve.a.A(annotation))).a(), fqName)) {
                if (annotation != null) {
                    return new e(annotation);
                }
                return null;
            }
        }
        annotation = null;
        if (annotation != null) {
            return new e(annotation);
        }
        return null;
    }

    public static String q(BigInteger bigInteger, C0232d c0232d) {
        byte[] bArrE = org.bouncycastle.util.d.e(bigInteger.toByteArray(), c0232d.f2797b.toByteArray(), c0232d.f2796a.toByteArray());
        l lVar = new l();
        lVar.update(bArrE, 0, bArrE.length);
        byte[] bArr = new byte[20];
        lVar.k(0, 20, bArr);
        StringBuffer stringBuffer = new StringBuffer();
        for (int i3 = 0; i3 != 20; i3++) {
            if (i3 > 0) {
                stringBuffer.append(":");
            }
            int i10 = (bArr[i3] >>> 4) & 15;
            char[] cArr = org.bouncycastle.util.d.f36692a;
            stringBuffer.append(cArr[i10]);
            stringBuffer.append(cArr[bArr[i3] & 15]);
        }
        return stringBuffer.toString();
    }

    public static final ArrayList s(Annotation[] annotationArr) {
        h.g(annotationArr, "<this>");
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new e(annotation));
        }
        return arrayList;
    }

    public static BluetoothAdapter t(Context context) {
        if (context == null) {
            return BluetoothAdapter.getDefaultAdapter();
        }
        BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService("bluetooth");
        if (bluetoothManager != null) {
            return bluetoothManager.getAdapter();
        }
        F6.b.k("Unable to initialize BluetoothManager.");
        return BluetoothAdapter.getDefaultAdapter();
    }

    public static i u(C1922q c1922q) {
        j jVar = (j) Cd.f.f744b.get(c1922q);
        i iVarB = jVar != null ? jVar.b() : null;
        if (iVarB == null) {
            j jVar2 = (j) p274wd.e.f38273b.get(c1922q);
            iVarB = jVar2 == null ? null : jVar2.b();
        }
        if (iVarB == null) {
            j jVar3 = (j) p284xd.a.f38484b.get(c1922q);
            iVarB = jVar3 != null ? jVar3.b() : null;
        }
        if (iVarB == null) {
            j jVar4 = (j) p141kd.a.f33819b.get(c1922q);
            iVarB = jVar4 == null ? null : jVar4.b();
        }
        if (iVarB == null) {
            iVarB = p178nd.b.b(c1922q);
        }
        if (iVarB != null) {
            return iVarB;
        }
        j jVar5 = (j) p202pd.a.f37322b.get(c1922q);
        if (jVar5 == null) {
            return null;
        }
        return jVar5.b();
    }

    public static final String v(Enum r3) {
        String strName;
        h.g(r3, "<this>");
        Class declaringClass = r3.getDeclaringClass();
        h.f(declaringClass, "this as java.lang.Enum<E>).declaringClass");
        com.squareup.moshi.h hVar = (com.squareup.moshi.h) declaringClass.getDeclaredField(r3.name()).getAnnotation(com.squareup.moshi.h.class);
        return (hVar == null || (strName = hVar.name()) == null) ? r3.name() : strName;
    }

    public static boolean w(String str) {
        Objects.requireNonNull(str);
        return BluetoothAdapter.checkBluetoothAddress(str) && (Integer.parseInt(str.split(":")[0], 16) & 192) == 192;
    }

    public static void x(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                throw new RuntimeException(androidx.media3.common.d.f(cls.getDeclaredConstructor(null).newInstance(null), "Expected instanceof GlideModule, but found: "));
            } catch (IllegalAccessException e10) {
                D(cls, e10);
                throw null;
            } catch (InstantiationException e11) {
                D(cls, e11);
                throw null;
            } catch (NoSuchMethodException e12) {
                D(cls, e12);
                throw null;
            } catch (InvocationTargetException e13) {
                D(cls, e13);
                throw null;
            }
        } catch (ClassNotFoundException e14) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e14);
        }
    }

    public static p212qa.c y(byte[] bytes) {
        byte b10;
        byte b11;
        h.g(bytes, "bytes");
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bytes).order(ByteOrder.BIG_ENDIAN);
        if (byteBufferOrder.hasRemaining()) {
            b10 = byteBufferOrder.get();
            b11 = byteBufferOrder.get();
        } else {
            b10 = 0;
            b11 = 0;
        }
        if (b10 == -95) {
            return new p212qa.c((byte) -95, (byte) 1, null, null, null, null, null, null, null, Byte.valueOf(byteBufferOrder.get()), 508);
        }
        if (b10 == 17) {
            return new p212qa.c((byte) 17, (byte) 5, Byte.valueOf(byteBufferOrder.get()), Integer.valueOf(byteBufferOrder.getInt()), null, null, null, null, null, null, 1008);
        }
        if (b10 == 49) {
            return new p212qa.c((byte) 49, (byte) 2, null, null, null, Byte.valueOf(byteBufferOrder.get()), Byte.valueOf(byteBufferOrder.get()), null, null, null, 924);
        }
        if (b10 == 65) {
            return new p212qa.c((byte) 65, (byte) 2, Byte.valueOf(byteBufferOrder.get()), null, null, null, null, Byte.valueOf(byteBufferOrder.get()), null, null, 888);
        }
        if (b10 != 32) {
            return b10 != 33 ? new p212qa.c(b10, b11, null, null, null, null, null, null, null, null, 1020) : new p212qa.c((byte) 33, (byte) 2, Byte.valueOf(byteBufferOrder.get()), null, Byte.valueOf(byteBufferOrder.get()), null, null, null, null, null, 1000);
        }
        return new p212qa.c((byte) 32, (byte) 2, Byte.valueOf(byteBufferOrder.get()), null, null, null, null, null, Byte.valueOf(byteBufferOrder.get()), null, 760);
    }

    public static p017b4.e z(R3.k kVar) {
        long j;
        byte[] bArr;
        kVar.getClass();
        w wVar = new w(16);
        if (B4.w.b(kVar, wVar).f303a != 1380533830) {
            return null;
        }
        kVar.a(0, 4, wVar.f646b);
        wVar.A(0);
        int iF = wVar.f();
        if (iF != 1463899717) {
            StringBuilder sb2 = new StringBuilder(36);
            sb2.append("Unsupported RIFF format: ");
            sb2.append(iF);
            Log.e("WavHeaderReader", sb2.toString());
            return null;
        }
        B4.w wVarB = B4.w.b(kVar, wVar);
        while (true) {
            j = wVarB.f304b;
            if (wVarB.f303a == 1718449184) {
                break;
            }
            kVar.j((int) j);
            wVarB = B4.w.b(kVar, wVar);
        }
        AbstractC0166a.i(j >= 16);
        kVar.a(0, 16, wVar.f646b);
        wVar.A(0);
        int iK = wVar.k();
        int iK2 = wVar.k();
        int iJ = wVar.j();
        wVar.j();
        int iK3 = wVar.k();
        int iK4 = wVar.k();
        int i3 = ((int) j) - 16;
        if (i3 > 0) {
            bArr = new byte[i3];
            kVar.a(0, i3, bArr);
        } else {
            bArr = G.f579f;
        }
        return new p017b4.e(iK, iK2, iJ, iK3, iK4, bArr);
    }

    public abstract boolean k(androidx.compose.ui.modifier.h hVar);

    public abstract Object r(androidx.compose.ui.modifier.h hVar);
}
