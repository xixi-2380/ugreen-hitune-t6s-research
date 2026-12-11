package androidx.compose.ui.platform;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Binder;
import android.os.Build;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import androidx.compose.ui.graphics.C0726i;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.node.InterfaceC0778j;
import com.yalantis.ucrop.view.CropImageView;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class F implements Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F.d f11832a = new F.d(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 10.0f, 10.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class[] f11833b = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    public static final boolean a(androidx.compose.ui.semantics.p pVar) {
        return androidx.compose.ui.semantics.l.c(pVar.h(), androidx.compose.ui.semantics.r.f12149i) == null;
    }

    public static final String b(int i3) {
        if (i3 == 0) {
            return "android.widget.Button";
        }
        if (i3 == 1) {
            return "android.widget.CheckBox";
        }
        if (i3 == 3) {
            return "android.widget.RadioButton";
        }
        if (i3 == 5) {
            return "android.widget.ImageView";
        }
        if (i3 == 6) {
            return "android.widget.Spinner";
        }
        return null;
    }

    public static final boolean c(Object obj) {
        if (obj instanceof androidx.compose.runtime.snapshots.n) {
            androidx.compose.runtime.snapshots.n nVar = (androidx.compose.runtime.snapshots.n) obj;
            if (nVar.c() == androidx.compose.runtime.T.c || nVar.c() == androidx.compose.runtime.T.f10671f || nVar.c() == androidx.compose.runtime.T.f10669d) {
                Object value = nVar.getValue();
                if (value == null) {
                    return true;
                }
                return c(value);
            }
        } else {
            if ((obj instanceof kotlin.a) && (obj instanceof Serializable)) {
                return false;
            }
            for (int i3 = 0; i3 < 7; i3++) {
                if (f11833b[i3].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final int d(float f10) {
        return ((int) (f10 >= CropImageView.DEFAULT_ASPECT_RATIO ? Math.ceil(f10) : Math.floor(f10))) * (-1);
    }

    public static final androidx.compose.ui.node.B e(androidx.compose.ui.node.B b10, Function1 function1) {
        for (androidx.compose.ui.node.B bP = b10.p(); bP != null; bP = bP.p()) {
            if (((Boolean) function1.invoke(bP)).booleanValue()) {
                return bP;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c7 A[EDGE_INSN: B:41:0x00c7->B:44:0x00dd BREAK  A[LOOP:1: B:38:0x00bc->B:42:0x00ca]] */
    public static final void f(Region region, androidx.compose.ui.semantics.p pVar, LinkedHashMap linkedHashMap, androidx.compose.ui.semantics.p pVar2, Region region2) {
        F.d dVar;
        androidx.compose.ui.node.B b10;
        InterfaceC0778j interfaceC0778jD;
        int i3 = pVar.f12135g;
        androidx.compose.ui.node.B b11 = pVar2.c;
        int i10 = pVar2.f12135g;
        boolean z10 = (b11.B() && b11.A()) ? false : true;
        if (!region.isEmpty() || i10 == i3) {
            if (!z10 || pVar2.f12133e) {
                InterfaceC0778j interfaceC0778j = pVar2.f12130a;
                androidx.compose.ui.semantics.k kVar = pVar2.f12132d;
                if (kVar.f12127b && (interfaceC0778jD = androidx.compose.ui.semantics.l.d(b11)) != null) {
                    interfaceC0778j = interfaceC0778jD;
                }
                androidx.compose.ui.o oVar = ((androidx.compose.ui.o) interfaceC0778j).f11757a;
                boolean z11 = androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.f12107b) != null;
                if (!oVar.f11757a.f11766m) {
                    dVar = F.d.f1554e;
                    break;
                }
                if (z11) {
                    androidx.compose.ui.node.Y y6 = androidx.compose.ui.node.E.y(oVar, 8);
                    if (!y6.O0().f11766m) {
                        dVar = F.d.f1554e;
                        break;
                    }
                    InterfaceC0759p interfaceC0759pG = AbstractC0760q.g(y6);
                    F.b bVar = y6.f11693v;
                    if (bVar == null) {
                        bVar = new F.b();
                        bVar.f1547b = CropImageView.DEFAULT_ASPECT_RATIO;
                        bVar.c = CropImageView.DEFAULT_ASPECT_RATIO;
                        bVar.f1548d = CropImageView.DEFAULT_ASPECT_RATIO;
                        bVar.f1549e = CropImageView.DEFAULT_ASPECT_RATIO;
                        y6.f11693v = bVar;
                    }
                    long jE0 = y6.E0(y6.N0());
                    bVar.f1547b = -F.f.d(jE0);
                    bVar.c = -F.f.b(jE0);
                    bVar.f1548d = F.f.d(jE0) + y6.W();
                    bVar.f1549e = F.f.b(jE0) + y6.T();
                    while (true) {
                        if (y6 == interfaceC0759pG) {
                            dVar = new F.d(bVar.f1547b, bVar.c, bVar.f1548d, bVar.f1549e);
                            break;
                        }
                        y6.a1(bVar, false, true);
                        if (bVar.b()) {
                            dVar = F.d.f1554e;
                            break;
                        } else {
                            y6 = y6.k;
                            kotlin.jvm.internal.h.d(y6);
                        }
                    }
                } else {
                    androidx.compose.ui.node.Y y10 = androidx.compose.ui.node.E.y(oVar, 8);
                    dVar = AbstractC0760q.g(y10).y(y10, true);
                }
                int iX = p078fc.b.X(dVar.f1555a);
                int iX2 = p078fc.b.X(dVar.f1556b);
                int iX3 = p078fc.b.X(dVar.c);
                int iX4 = p078fc.b.X(dVar.f1557d);
                region2.set(iX, iX2, iX3, iX4);
                if (i10 == i3) {
                    i10 = -1;
                }
                if (!region2.op(region, Region.Op.INTERSECT)) {
                    if (pVar2.f12133e) {
                        androidx.compose.ui.semantics.p pVarI = pVar2.i();
                        F.d dVarE = (pVarI == null || (b10 = pVarI.c) == null || !b10.B()) ? f11832a : pVarI.e();
                        linkedHashMap.put(Integer.valueOf(i10), new H0(pVar2, new Rect(p078fc.b.X(dVarE.f1555a), p078fc.b.X(dVarE.f1556b), p078fc.b.X(dVarE.c), p078fc.b.X(dVarE.f1557d))));
                        return;
                    } else {
                        if (i10 == -1) {
                            linkedHashMap.put(Integer.valueOf(i10), new H0(pVar2, region2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                linkedHashMap.put(Integer.valueOf(i10), new H0(pVar2, region2.getBounds()));
                List listG = pVar2.g(false, true);
                for (int size = listG.size() - 1; -1 < size; size--) {
                    f(region, pVar, linkedHashMap, (androidx.compose.ui.semantics.p) listG.get(size), region2);
                }
                if (i(pVar2)) {
                    region.op(iX, iX2, iX3, iX4, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final boolean g(float[] fArr, float[] fArr2) {
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2];
        float f13 = fArr[3];
        float f14 = fArr[4];
        float f15 = fArr[5];
        float f16 = fArr[6];
        float f17 = fArr[7];
        float f18 = fArr[8];
        float f19 = fArr[9];
        float f20 = fArr[10];
        float f21 = fArr[11];
        float f22 = fArr[12];
        float f23 = fArr[13];
        float f24 = fArr[14];
        float f25 = fArr[15];
        float f26 = (f10 * f15) - (f11 * f14);
        float f27 = (f10 * f16) - (f12 * f14);
        float f28 = (f10 * f17) - (f13 * f14);
        float f29 = (f11 * f16) - (f12 * f15);
        float f30 = (f11 * f17) - (f13 * f15);
        float f31 = (f12 * f17) - (f13 * f16);
        float f32 = (f18 * f23) - (f19 * f22);
        float f33 = (f18 * f24) - (f20 * f22);
        float f34 = (f18 * f25) - (f21 * f22);
        float f35 = (f19 * f24) - (f20 * f23);
        float f36 = (f19 * f25) - (f21 * f23);
        float f37 = (f20 * f25) - (f21 * f24);
        float f38 = (f31 * f32) + (((f29 * f34) + ((f28 * f35) + ((f26 * f37) - (f27 * f36)))) - (f30 * f33));
        if (f38 == CropImageView.DEFAULT_ASPECT_RATIO) {
            return false;
        }
        float f39 = 1.0f / f38;
        fArr2[0] = ((f17 * f35) + ((f15 * f37) - (f16 * f36))) * f39;
        fArr2[1] = (((f12 * f36) + ((-f11) * f37)) - (f13 * f35)) * f39;
        fArr2[2] = ((f25 * f29) + ((f23 * f31) - (f24 * f30))) * f39;
        fArr2[3] = (((f20 * f30) + ((-f19) * f31)) - (f21 * f29)) * f39;
        float f40 = -f14;
        fArr2[4] = (((f16 * f34) + (f40 * f37)) - (f17 * f33)) * f39;
        fArr2[5] = ((f13 * f33) + ((f37 * f10) - (f12 * f34))) * f39;
        float f41 = -f22;
        fArr2[6] = (((f24 * f28) + (f41 * f31)) - (f25 * f27)) * f39;
        fArr2[7] = ((f21 * f27) + ((f31 * f18) - (f20 * f28))) * f39;
        fArr2[8] = ((f17 * f32) + ((f14 * f36) - (f15 * f34))) * f39;
        fArr2[9] = (((f34 * f11) + ((-f10) * f36)) - (f13 * f32)) * f39;
        fArr2[10] = ((f25 * f26) + ((f22 * f30) - (f23 * f28))) * f39;
        fArr2[11] = (((f28 * f19) + ((-f18) * f30)) - (f21 * f26)) * f39;
        fArr2[12] = (((f15 * f33) + (f40 * f35)) - (f16 * f32)) * f39;
        fArr2[13] = ((f12 * f32) + ((f10 * f35) - (f11 * f33))) * f39;
        fArr2[14] = (((f23 * f27) + (f41 * f29)) - (f24 * f26)) * f39;
        fArr2[15] = ((f20 * f26) + ((f18 * f29) - (f19 * f27))) * f39;
        return true;
    }

    public static final boolean h(androidx.compose.ui.node.B b10, androidx.compose.ui.node.B b11) {
        androidx.compose.ui.node.B bP = b11.p();
        if (bP == null) {
            return false;
        }
        return bP.equals(b10) || h(b10, bP);
    }

    public static final boolean i(androidx.compose.ui.semantics.p pVar) {
        androidx.compose.ui.semantics.k kVar = pVar.f12132d;
        if (kVar.f12127b) {
            return true;
        }
        Set setKeySet = kVar.f12126a.keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return false;
        }
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            if (((androidx.compose.ui.semantics.u) it.next()).c) {
                return true;
            }
        }
        return false;
    }

    public static final boolean j(androidx.compose.ui.graphics.M m2, float f10, float f11) {
        F.d dVar = new F.d(f10 - 0.005f, f11 - 0.005f, f10 + 0.005f, f11 + 0.005f);
        C0726i c0726iG = androidx.compose.ui.graphics.C.g();
        c0726iG.a(dVar);
        C0726i c0726iG2 = androidx.compose.ui.graphics.C.g();
        c0726iG2.d(m2, c0726iG, 1);
        boolean zIsEmpty = c0726iG2.f11241a.isEmpty();
        c0726iG2.e();
        c0726iG.e();
        return !zIsEmpty;
    }

    public static final boolean k(float f10, float f11, float f12, float f13, long j) {
        float f14 = f10 - f12;
        float f15 = f11 - f13;
        float fB = F.a.b(j);
        float fC = F.a.c(j);
        return ((f15 * f15) / (fC * fC)) + ((f14 * f14) / (fB * fB)) <= 1.0f;
    }

    public static final androidx.compose.ui.viewinterop.c l(W w, int i3) {
        Object next;
        Iterator<T> it = w.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((androidx.compose.ui.node.B) ((Map.Entry) next).getKey()).f11558b != i3);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (androidx.compose.ui.viewinterop.c) entry.getValue();
        }
        return null;
    }

    public static final String m(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    public static void n(View view) {
        try {
            if (!T0.f11880t) {
                T0.f11880t = true;
                if (Build.VERSION.SDK_INT < 28) {
                    T0.f11878r = View.class.getDeclaredMethod("updateDisplayListIfDirty", null);
                    T0.f11879s = View.class.getDeclaredField("mRecreateDisplayList");
                } else {
                    T0.f11878r = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                    T0.f11879s = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                }
                Method method = T0.f11878r;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = T0.f11879s;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = T0.f11879s;
            if (field2 != null) {
                field2.setBoolean(view, true);
            }
            Method method2 = T0.f11878r;
            if (method2 != null) {
                method2.invoke(view, null);
            }
        } catch (Throwable unused) {
            T0.f11881u = true;
        }
    }
}
