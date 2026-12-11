package androidx.compose.foundation.lazy.staggeredgrid;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import androidx.compose.foundation.lazy.layout.z;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.L0;
import androidx.recyclerview.widget.K;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.reflect.x;
import com.ugreen.iot.adapter.G;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements L0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9045b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f9046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f9047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f9048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f9049g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f9050h;

    public n(p034c8.e eVar, p235s8.k kVar, Application context, BluetoothAdapter bluetoothAdapter, SharedPreferences sharedPreferences) {
        kotlin.jvm.internal.h.g(context, "context");
        this.f9045b = eVar;
        this.c = kVar;
        this.f9046d = context;
        this.f9047e = bluetoothAdapter;
        this.f9048f = sharedPreferences;
        this.f9049g = new x(context, bluetoothAdapter);
        this.f9044a = true;
        io.reactivex.rxjava3.subjects.h hVar = eVar.f14163f.f3446n;
        com.ugreen.unisdk.h6magic.custom.ota.e eVar2 = new com.ugreen.unisdk.h6magic.custom.ota.e(this, 22);
        p192p2.d dVar = io.reactivex.rxjava3.internal.functions.c.f32734e;
        io.reactivex.rxjava3.internal.functions.a aVar = io.reactivex.rxjava3.internal.functions.c.c;
        hVar.n(eVar2, dVar, aVar);
        io.reactivex.rxjava3.subjects.f fVar = eVar.c;
        p235s8.d dVar2 = p235s8.d.f37639d;
        fVar.getClass();
        new C1891z(fVar, dVar2, 0).n(new p082g1.a(this, 16), dVar, aVar);
    }

    public static int b(int[] iArr) {
        int i3 = Integer.MAX_VALUE;
        for (int i10 : iArr) {
            if (i10 <= 0) {
                return 0;
            }
            if (i3 > i10) {
                i3 = i10;
            }
        }
        if (i3 == Integer.MAX_VALUE) {
            return 0;
        }
        return i3;
    }

    public static int c(int[] iArr, int[] iArr2) {
        int iB = b(iArr);
        int length = iArr2.length;
        int iMin = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            if (iArr[i3] == iB) {
                iMin = Math.min(iMin, iArr2[i3]);
            }
        }
        if (iMin == Integer.MAX_VALUE) {
            return 0;
        }
        return iMin;
    }

    @Override // androidx.compose.runtime.L0
    public boolean a(Object obj, Object obj2) {
        return Arrays.equals((int[]) obj, (int[]) obj2);
    }

    public int d(Integer num) {
        return (int) TypedValue.applyDimension(1, num.floatValue(), ((RecyclerView) this.f9045b).getContext().getResources().getDisplayMetrics());
    }

    public FileInputStream e(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e10) {
            String message = e10.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((androidx.profileinstaller.c) this.c).d();
            return null;
        }
    }

    public void f(int i3, Serializable serializable) {
        ((Executor) this.f9045b).execute(new C4.h(this, i3, serializable, 3));
    }

    public void g() {
        Ba.l lVar = (Ba.l) this.f9049g;
        if (lVar != null) {
            ((Handler) this.f9048f).removeCallbacks(lVar);
            this.f9049g = null;
        }
    }

    public n(RecyclerView recyclerView, G adapter, com.ugreen.iot.ui.fragment.home.i iVar) {
        kotlin.jvm.internal.h.g(adapter, "adapter");
        this.f9045b = recyclerView;
        this.c = adapter;
        this.f9046d = iVar;
        this.f9048f = new Handler(Looper.getMainLooper());
        this.f9047e = new K(new com.ugreen.common.utils.c(this));
    }

    public n(int[] iArr, int[] iArr2, Function2 function2) {
        Integer numValueOf;
        this.f9045b = function2;
        this.c = C0663c.J(iArr, this);
        this.f9047e = C0663c.I(b(iArr));
        this.f9046d = C0663c.J(iArr2, this);
        this.f9048f = C0663c.I(c(iArr, iArr2));
        if (iArr.length == 0) {
            numValueOf = null;
        } else {
            int i3 = iArr[0];
            int i10 = 1;
            int length = iArr.length - 1;
            if (1 <= length) {
                while (true) {
                    int i11 = iArr[i10];
                    i3 = i3 > i11 ? i11 : i3;
                    if (i10 == length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            numValueOf = Integer.valueOf(i3);
        }
        this.f9050h = new z(numValueOf != null ? numValueOf.intValue() : 0, 90, 200);
    }

    public n(AssetManager assetManager, Executor executor, androidx.profileinstaller.c cVar, String str, File file) {
        byte[] bArr;
        this.f9044a = false;
        this.f9045b = executor;
        this.c = cVar;
        this.f9048f = str;
        this.f9047e = file;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 31) {
            bArr = androidx.profileinstaller.d.f13246d;
        } else {
            switch (i3) {
                case 24:
                case 25:
                    bArr = androidx.profileinstaller.d.f13250h;
                    break;
                case 26:
                    bArr = androidx.profileinstaller.d.f13249g;
                    break;
                case 27:
                    bArr = androidx.profileinstaller.d.f13248f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = androidx.profileinstaller.d.f13247e;
                    break;
                default:
                    bArr = null;
                    break;
            }
        }
        this.f9046d = bArr;
    }
}
