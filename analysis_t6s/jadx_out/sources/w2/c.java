package w2;

import Nb.o;
import Z5.q;
import android.graphics.Bitmap;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Visibility;
import kotlin.reflect.jvm.internal.impl.protobuf.r;
import p045d6.h;
import p191p1.j;
import we.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b, r, P1.a, bleshadow.dagger.internal.b, q, p083g2.c, Ob.d, j, g, p298z1.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c f38073b;
    public static c c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38074a;

    public /* synthetic */ c(int i3) {
        this.f38074a = i3;
    }

    public static final float p(float f10, float[] fArr, float[] fArr2) {
        float f11;
        float f12;
        float f13;
        float f14;
        float fAbs = Math.abs(f10);
        float fSignum = Math.signum(f10);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            return fSignum * fArr2[iBinarySearch];
        }
        int i3 = -(iBinarySearch + 1);
        int i10 = i3 - 1;
        if (i10 >= fArr.length - 1) {
            float f15 = fArr[fArr.length - 1];
            return f15 == CropImageView.DEFAULT_ASPECT_RATIO ? CropImageView.DEFAULT_ASPECT_RATIO : (fArr2[fArr.length - 1] / f15) * f10;
        }
        if (i10 == -1) {
            float f16 = fArr[0];
            f13 = fArr2[0];
            f14 = f16;
            f12 = 0.0f;
            f11 = 0.0f;
        } else {
            float f17 = fArr[i10];
            float f18 = fArr[i3];
            f11 = fArr2[i10];
            f12 = f17;
            f13 = fArr2[i3];
            f14 = f18;
        }
        return (((f13 - f11) * Math.max(CropImageView.DEFAULT_ASPECT_RATIO, Math.min(1.0f, f12 == f14 ? 0.0f : (fAbs - f12) / (f14 - f12)))) + f11) * fSignum;
    }

    public static synchronized c r() {
        try {
            if (f38073b == null) {
                f38073b = new c(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f38073b;
    }

    @Override // p298z1.b
    public boolean c(float f10) {
        throw new IllegalStateException("not implemented");
    }

    @Override // p191p1.j
    public p191p1.c d(p191p1.b bVar) {
        return null;
    }

    @Override // p298z1.b
    public J1.a e() {
        throw new IllegalStateException("not implemented");
    }

    @Override // p298z1.b
    public boolean f(float f10) {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.r
    public kotlin.reflect.jvm.internal.impl.protobuf.q findValueByNumber(int i3) {
        return ProtoBuf$Visibility.valueOf(i3);
    }

    @Override // p123j1.a
    public Object get() {
        return new com.ugreen.unisdk.h6magic.utlis.f(8);
    }

    @Override // p298z1.b
    public float h() {
        return CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // we.g
    public void i(Level level, String str, Throwable th) {
        System.out.println("[" + level + "] " + str);
        th.printStackTrace(System.out);
    }

    @Override // p298z1.b
    public boolean isEmpty() {
        return true;
    }

    @Override // we.g
    public void j(Level level, String str) {
        System.out.println("[" + level + "] " + str);
    }

    @Override // P1.a
    public File k(N1.d dVar) {
        return null;
    }

    @Override // Nb.s
    public Nb.r l(o oVar) {
        return oVar.g(new h(2), Integer.MAX_VALUE);
    }

    @Override // p298z1.b
    public float n() {
        return 1.0f;
    }

    public com.ugreen.common.h q() {
        com.ugreen.common.h hVar;
        com.ugreen.common.h hVar2 = com.ugreen.common.h.c;
        if (hVar2 != null) {
            return hVar2;
        }
        synchronized (this) {
            hVar = com.ugreen.common.h.c;
            if (hVar == null) {
                hVar = new com.ugreen.common.h();
                com.ugreen.common.h.c = hVar;
            }
        }
        return hVar;
    }

    public void s(int i3, String str) {
        AtomicReference atomicReference = p300z3.b.f39490a;
        p300z3.a[] aVarArr = (p300z3.a[]) atomicReference.get();
        if (aVarArr != null && aVarArr.length > 0) {
            p300z3.a aVar = aVarArr[0];
            throw null;
        }
        try {
            System.load(str);
            p300z3.a[] aVarArr2 = (p300z3.a[]) atomicReference.get();
            if (aVarArr2 == null || aVarArr2.length <= 0) {
                return;
            }
            p300z3.a aVar2 = aVarArr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                p300z3.a[] aVarArr3 = (p300z3.a[]) p300z3.b.f39490a.get();
                if (aVarArr3 == null || aVarArr3.length <= 0) {
                    throw th2;
                }
                p300z3.a aVar3 = aVarArr3[0];
                throw null;
            }
        }
    }

    public String toString() {
        switch (this.f38074a) {
            case 8:
                return "LogOptions{logLevel=" + ((Object) 3) + ", macAddressLogSetting=" + ((Object) 2) + ", uuidLogSetting=" + ((Object) 2) + ", shouldLogAttributeValues=" + Boolean.TRUE + ", shouldLogScannedPeripherals=" + Boolean.FALSE + ", logger=null}";
            default:
                return super.toString();
        }
    }

    public c() {
        this.f38074a = 14;
        new LinkedHashSet(20);
    }

    public c(p031c5.e eVar) {
        this.f38074a = 15;
    }

    @Override // p191p1.j
    public void b() {
    }

    @Override // p191p1.j
    public void a(int i3) {
    }

    @Override // p083g2.c
    public void g(Object obj) {
    }

    @Override // P1.a
    public void o(N1.d dVar, com.ugreen.unisdk.h6magic.jl.operate.c cVar) {
    }

    @Override // p191p1.j
    public void m(p191p1.b bVar, Bitmap bitmap, Map map, int i3) {
    }
}
