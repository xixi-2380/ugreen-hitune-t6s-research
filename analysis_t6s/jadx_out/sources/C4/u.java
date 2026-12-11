package C4;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.compose.animation.core.AbstractC0385m;
import androidx.compose.animation.core.AbstractC0393v;
import androidx.compose.animation.core.InterfaceC0391t;
import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.b0;
import androidx.compose.animation.core.e0;
import androidx.compose.ui.graphics.AbstractC0720c;
import androidx.compose.ui.graphics.AbstractC0725h;
import androidx.compose.ui.graphics.AbstractC0738v;
import androidx.compose.ui.graphics.d0;
import androidx.recyclerview.widget.V0;
import com.ugreen.aiaudio.vendor.sparkchain.I;
import io.netty.util.internal.StringUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class u implements e0, com.journeyapps.barcodescanner.m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static u f635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static u f636g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f638b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f640e;

    public /* synthetic */ u(int i3, boolean z10) {
        this.f637a = i3;
    }

    public static void c(u uVar, int i3) {
        synchronized (uVar.f639d) {
            try {
                if (uVar.c == i3) {
                    return;
                }
                uVar.c = i3;
                for (WeakReference weakReference : (CopyOnWriteArrayList) uVar.f640e) {
                    B4.o oVar = (B4.o) weakReference.get();
                    if (oVar != null) {
                        oVar.a(i3);
                    } else {
                        ((CopyOnWriteArrayList) uVar.f640e).remove(weakReference);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(com.bumptech.glide.load.resource.bitmap.y yVar) {
        if (yVar != null) {
            com.google.zxing.pdf417.decoder.e eVar = (com.google.zxing.pdf417.decoder.e) yVar;
            V0 v1 = (V0) this.f638b;
            V0[] v0Arr = (V0[]) eVar.c;
            for (V0 v3 : v0Arr) {
                if (v3 != null) {
                    v3.d();
                }
            }
            eVar.H(v0Arr, v1);
            com.google.zxing.pdf417.decoder.b bVar = (com.google.zxing.pdf417.decoder.b) eVar.f19568b;
            boolean z10 = eVar.f22222d;
            com.google.zxing.g gVar = z10 ? bVar.f22212b : bVar.f22213d;
            com.google.zxing.g gVar2 = z10 ? bVar.c : bVar.f22214e;
            int iX = eVar.x((int) gVar.f22157b);
            int iX2 = eVar.x((int) gVar2.f22157b);
            int i3 = -1;
            int iMax = 1;
            int i10 = 0;
            while (iX < iX2) {
                V0 v8 = v0Arr[iX];
                if (v8 != null) {
                    int i11 = v8.f13432f;
                    int i12 = i11 - i3;
                    if (i12 == 0) {
                        i10++;
                    } else {
                        if (i12 == 1) {
                            iMax = Math.max(iMax, i10);
                            i3 = v8.f13432f;
                        } else if (i12 < 0 || i11 >= v1.f13432f || i12 > iX) {
                            v0Arr[iX] = null;
                        } else {
                            if (iMax > 2) {
                                i12 *= iMax - 2;
                            }
                            boolean z11 = i12 >= iX;
                            for (int i13 = 1; i13 <= i12 && !z11; i13++) {
                                z11 = v0Arr[iX - i13] != null;
                            }
                            if (z11) {
                                v0Arr[iX] = null;
                            } else {
                                i3 = v8.f13432f;
                            }
                        }
                        i10 = 1;
                    }
                }
                iX++;
            }
        }
    }

    public void e() {
        synchronized (this.f639d) {
            try {
                if (((Handler) this.f638b) == null) {
                    if (this.c <= 0) {
                        throw new IllegalStateException("CameraThread is not open");
                    }
                    HandlerThread handlerThread = new HandlerThread("CameraThread");
                    this.f640e = handlerThread;
                    handlerThread.start();
                    this.f638b = new Handler(((HandlerThread) this.f640e).getLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(Runnable runnable) {
        synchronized (this.f639d) {
            e();
            ((Handler) this.f638b).post(runnable);
        }
    }

    public int g() {
        Paint.Cap strokeCap = ((Paint) this.f638b).getStrokeCap();
        int i3 = strokeCap == null ? -1 : AbstractC0725h.f11239a[strokeCap.ordinal()];
        if (i3 == 1) {
            return 0;
        }
        if (i3 != 2) {
            return i3 != 3 ? 0 : 2;
        }
        return 1;
    }

    public int h() {
        Paint.Join strokeJoin = ((Paint) this.f638b).getStrokeJoin();
        int i3 = strokeJoin == null ? -1 : AbstractC0725h.f11240b[strokeJoin.ordinal()];
        if (i3 == 1) {
            return 0;
        }
        if (i3 != 2) {
            return i3 != 3 ? 0 : 1;
        }
        return 2;
    }

    @Override // androidx.compose.animation.core.e0
    public int i() {
        return 0;
    }

    public List j(String content) {
        kotlin.jvm.internal.h.g(content, "content");
        if (content.length() == 0) {
            return kotlin.reflect.full.a.H(new I(this.c, ""));
        }
        Pair pairK = k(content);
        String str = (String) pairK.component1();
        String str2 = (String) pairK.component2();
        ArrayList arrayList = new ArrayList();
        if (kotlin.collections.p.U0(new String[]{"，", ","}).contains(str)) {
            int i3 = this.c;
            if (i3 == 0) {
                arrayList.add(new I(0, str2));
                this.f638b = str2;
                this.c++;
                return arrayList;
            }
            arrayList.add(new I(i3, ""));
            String strO = androidx.compose.foundation.text.o.o((String) this.f638b, str, str2);
            this.f638b = strO;
            arrayList.add(new I(this.c - 1, strO));
            return arrayList;
        }
        if (str.length() > 0) {
            int i10 = this.c;
            if (i10 == 0) {
                arrayList.add(new I(0, str2));
            } else {
                arrayList.add(new I(i10 - 1, androidx.compose.foundation.text.o.m((String) this.f638b, str)));
                arrayList.add(new I(this.c, str2));
            }
            this.f638b = str2;
            this.c++;
            return arrayList;
        }
        String str3 = (String) this.f638b;
        kotlin.jvm.internal.h.g(str3, "<this>");
        Character chValueOf = str3.length() == 0 ? null : Character.valueOf(str3.charAt(str3.length() - 1));
        if (kotlin.collections.s.x0(chValueOf, (Set) this.f640e)) {
            if (!kotlin.collections.s.x0(chValueOf, (Set) this.f639d)) {
                arrayList.add(new I(this.c, str2));
                this.f638b = str2;
                this.c++;
                return arrayList;
            }
            arrayList.add(new I(this.c, ""));
            String strM = androidx.compose.foundation.text.o.m((String) this.f638b, str2);
            this.f638b = strM;
            arrayList.add(new I(this.c - 1, strM));
            return arrayList;
        }
        int i11 = this.c;
        if (i11 == 0) {
            arrayList.add(new I(0, str2));
            this.f638b = str2;
            this.c++;
            return arrayList;
        }
        arrayList.add(new I(i11, ""));
        String strM2 = androidx.compose.foundation.text.o.m((String) this.f638b, str2);
        this.f638b = strM2;
        arrayList.add(new I(this.c - 1, strM2));
        return arrayList;
    }

    public Pair k(String str) {
        if (str.length() == 0 || !((Set) this.f640e).contains(Character.valueOf(kotlin.text.q.F0(str)))) {
            return new Pair("", str);
        }
        String strValueOf = String.valueOf(kotlin.text.q.F0(str));
        String strSubstring = str.substring(1);
        kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
        return new Pair(strValueOf, strSubstring);
    }

    public void l(float f10) {
        ((Paint) this.f638b).setAlpha((int) Math.rint(f10 * 255.0f));
    }

    @Override // androidx.compose.animation.core.e0
    public int n() {
        return this.c;
    }

    public void o(int i3) {
        if (this.c == i3) {
            return;
        }
        this.c = i3;
        Paint paint = (Paint) this.f638b;
        if (Build.VERSION.SDK_INT >= 29) {
            d0.f11236a.a(paint, i3);
        } else {
            paint.setXfermode(new PorterDuffXfermode(AbstractC0720c.b(i3)));
        }
    }

    public void p(long j) {
        ((Paint) this.f638b).setColor(androidx.compose.ui.graphics.C.s(j));
    }

    public void q(AbstractC0738v abstractC0738v) {
        this.f639d = abstractC0738v;
        ((Paint) this.f638b).setColorFilter(abstractC0738v != null ? abstractC0738v.f11266a : null);
    }

    @Override // androidx.compose.animation.core.c0
    public AbstractC0385m r(long j, AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        long jR = p000a.a.r((j / 1000000) - ((long) 0), 0L, this.c);
        if (jR <= 0) {
            return abstractC0385m3;
        }
        AbstractC0385m abstractC0385mW = w((jR - 1) * 1000000, abstractC0385m, abstractC0385m2, abstractC0385m3);
        AbstractC0385m abstractC0385mW2 = w(jR * 1000000, abstractC0385m, abstractC0385m2, abstractC0385m3);
        if (((AbstractC0385m) this.f640e) == null) {
            this.f640e = abstractC0385m.c();
            this.f639d = abstractC0385m.c();
        }
        int iB = abstractC0385mW.b();
        for (int i3 = 0; i3 < iB; i3++) {
            AbstractC0385m abstractC0385m4 = (AbstractC0385m) this.f639d;
            if (abstractC0385m4 == null) {
                kotlin.jvm.internal.h.n("velocityVector");
                throw null;
            }
            abstractC0385m4.e((abstractC0385mW.a(i3) - abstractC0385mW2.a(i3)) * 1000.0f, i3);
        }
        AbstractC0385m abstractC0385m5 = (AbstractC0385m) this.f639d;
        if (abstractC0385m5 != null) {
            return abstractC0385m5;
        }
        kotlin.jvm.internal.h.n("velocityVector");
        throw null;
    }

    public void s(int i3) {
        ((Paint) this.f638b).setFilterBitmap(!(i3 == 0));
    }

    public void t(Shader shader) {
        this.f640e = shader;
        ((Paint) this.f638b).setShader(shader);
    }

    public String toString() {
        switch (this.f637a) {
            case 5:
                int i3 = this.c;
                com.bumptech.glide.load.resource.bitmap.y[] yVarArr = (com.bumptech.glide.load.resource.bitmap.y[]) this.f640e;
                com.bumptech.glide.load.resource.bitmap.y yVar = yVarArr[0];
                if (yVar == null) {
                    yVar = yVarArr[i3 + 1];
                }
                Formatter formatter = new Formatter();
                for (int i10 = 0; i10 < ((V0[]) yVar.c).length; i10++) {
                    try {
                        formatter.format("CW %3d:", Integer.valueOf(i10));
                        for (int i11 = 0; i11 < i3 + 2; i11++) {
                            com.bumptech.glide.load.resource.bitmap.y yVar2 = yVarArr[i11];
                            if (yVar2 == null) {
                                formatter.format("    |   ", new Object[0]);
                            } else {
                                V0 v1 = ((V0[]) yVar2.c)[i10];
                                if (v1 == null) {
                                    formatter.format("    |   ", new Object[0]);
                                } else {
                                    formatter.format(" %3d|%3d", Integer.valueOf(v1.f13432f), Integer.valueOf(v1.f13431e));
                                }
                            }
                        }
                        formatter.format("%n", new Object[0]);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            try {
                                formatter.close();
                                break;
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    }
                }
                String string = formatter.toString();
                formatter.close();
                return string;
            default:
                return super.toString();
        }
    }

    public void u(int i3) {
        Paint.Cap cap;
        Paint paint = (Paint) this.f638b;
        if (i3 == 2) {
            cap = Paint.Cap.SQUARE;
        } else if (i3 == 1) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = i3 == 0 ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        paint.setStrokeCap(cap);
    }

    public void v(int i3) {
        Paint.Join join;
        Paint paint = (Paint) this.f638b;
        if (i3 == 0) {
            join = Paint.Join.MITER;
        } else if (i3 == 2) {
            join = Paint.Join.BEVEL;
        } else {
            join = i3 == 1 ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        paint.setStrokeJoin(join);
    }

    @Override // androidx.compose.animation.core.c0
    public AbstractC0385m w(long j, AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        long j2 = (j / 1000000) - ((long) 0);
        int i3 = this.c;
        int iR = (int) p000a.a.r(j2, 0L, i3);
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f638b;
        if (linkedHashMap.containsKey(Integer.valueOf(iR))) {
            return (AbstractC0385m) ((Pair) kotlin.collections.E.K(Integer.valueOf(iR), linkedHashMap)).getFirst();
        }
        if (iR >= i3) {
            return abstractC0385m2;
        }
        if (iR <= 0) {
            return abstractC0385m;
        }
        InterfaceC0391t interfaceC0391t = AbstractC0393v.f8275d;
        AbstractC0385m abstractC0385m4 = abstractC0385m;
        int i10 = 0;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            Pair pair = (Pair) entry.getValue();
            if (iR > iIntValue && iIntValue >= i10) {
                abstractC0385m4 = (AbstractC0385m) pair.getFirst();
                interfaceC0391t = (InterfaceC0391t) pair.getSecond();
                i10 = iIntValue;
            } else if (iR < iIntValue && iIntValue <= i3) {
                abstractC0385m2 = (AbstractC0385m) pair.getFirst();
                i3 = iIntValue;
            }
        }
        float fA = interfaceC0391t.a((iR - i10) / (i3 - i10));
        if (((AbstractC0385m) this.f640e) == null) {
            this.f640e = abstractC0385m.c();
            this.f639d = abstractC0385m.c();
        }
        int iB = abstractC0385m4.b();
        for (int i11 = 0; i11 < iB; i11++) {
            AbstractC0385m abstractC0385m5 = (AbstractC0385m) this.f640e;
            if (abstractC0385m5 == null) {
                kotlin.jvm.internal.h.n("valueVector");
                throw null;
            }
            float fA2 = abstractC0385m4.a(i11);
            float fA3 = abstractC0385m2.a(i11);
            a0 a0Var = b0.f8220a;
            abstractC0385m5.e((fA3 * fA) + ((1 - fA) * fA2), i11);
        }
        AbstractC0385m abstractC0385m6 = (AbstractC0385m) this.f640e;
        if (abstractC0385m6 != null) {
            return abstractC0385m6;
        }
        kotlin.jvm.internal.h.n("valueVector");
        throw null;
    }

    public void x(float f10) {
        ((Paint) this.f638b).setStrokeWidth(f10);
    }

    public void y(int i3) {
        ((Paint) this.f638b).setStyle(i3 == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public u(int i3) {
        this.f637a = i3;
        switch (i3) {
            case 9:
                this.f638b = "";
                Character chValueOf = Character.valueOf(StringUtil.COMMA);
                this.f640e = kotlin.collections.p.U0(new Character[]{12290, 65311, 65281, 65292, 12289, '.', '?', '!', chValueOf});
                this.f639d = kotlin.collections.p.U0(new Character[]{65292, 12289, chValueOf});
                break;
            default:
                this.c = 0;
                this.f639d = new Object();
                break;
        }
    }

    public u(V0 v1, com.google.zxing.pdf417.decoder.b bVar) {
        this.f637a = 5;
        this.f638b = v1;
        int i3 = v1.f13429b;
        this.c = i3;
        this.f639d = bVar;
        this.f640e = new com.bumptech.glide.load.resource.bitmap.y[i3 + 2];
    }

    public u(Paint paint) {
        this.f637a = 4;
        this.f638b = paint;
        this.c = 3;
    }

    public u(String str, String str2) {
        this.f637a = 10;
        this.f638b = str;
        this.f640e = str2;
        this.f639d = new LinkedHashMap();
        this.c = -1;
    }

    public u(Context context) {
        this.f637a = 0;
        this.f638b = new Handler(Looper.getMainLooper());
        this.f640e = new CopyOnWriteArrayList();
        this.f639d = new Object();
        this.c = 0;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new B6.a(this, 2), intentFilter);
    }

    public u(N3.z zVar, byte[] bArr, C0168c[] c0168cArr, int i3) {
        this.f637a = 2;
        this.f638b = zVar;
        this.f640e = bArr;
        this.f639d = c0168cArr;
        this.c = i3;
    }

    public u(LinkedHashMap linkedHashMap, int i3) {
        this.f637a = 3;
        this.f638b = linkedHashMap;
        this.c = i3;
    }

    public u(io.mimi.sdk.ux.flow.d dVar, int i3, io.mimi.sdk.testflow.flowfactory.e eVar, io.mimi.sdk.testflow.flowfactory.e eVar2) {
        this.f637a = 11;
        this.f638b = dVar;
        this.c = i3;
        this.f640e = eVar;
        this.f639d = eVar2;
    }
}
