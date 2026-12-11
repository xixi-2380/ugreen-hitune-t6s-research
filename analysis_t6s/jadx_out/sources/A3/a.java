package A3;

import B4.k;
import B4.l;
import B4.q;
import B4.r;
import Ee.i;
import P1.g;
import Pc.f;
import Qd.t;
import Qd.u;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.util.Log;
import androidx.compose.foundation.text.o;
import androidx.compose.ui.graphics.InterfaceC0735s;
import com.airbnb.lottie.G;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.doubaosdk.doubaoagentsdk.api.IAliBt;
import com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback;
import com.doubaosdk.doubaoagentsdk.callback.IRegisterCallback;
import com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback;
import com.doubaosdk.doubaoagentsdk.domain.FGSInfoConfig;
import com.facebook.soloader.NoBaseApkException;
import com.google.common.reflect.x;
import com.google.gson.Gson;
import com.startburst.sdk.core.network.NetworkConstants;
import com.startburst.sdk.resp.AuthInfoRes;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2032q;
import kotlin.reflect.jvm.internal.impl.types.C2028m;
import kotlin.reflect.jvm.internal.impl.types.F;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.W;
import kotlin.reflect.jvm.internal.impl.types.checker.h;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.json.JSONException;
import p071f2.j;
import p071f2.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class a implements d, k, IAuthInfoGetCallback, Y2.a, kotlin.reflect.jvm.internal.impl.types.checker.b, ISend2BtCallback, IRegisterCallback, t, T0.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static a f47d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f49b;
    public Object c;

    public /* synthetic */ a(int i3, Object obj, Object obj2) {
        this.f48a = i3;
        this.f49b = obj;
        this.c = obj2;
    }

    public static a u0() {
        if (f47d == null) {
            f47d = new a(17, false);
        }
        return f47d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean A(f fVar) {
        return h.D(fVar);
    }

    public void A0() {
        com.bumptech.glide.d.g(((String) this.f49b).concat(""));
    }

    @Override // T0.d
    public String B() {
        return (String) this.f49b;
    }

    public InterfaceC0735s B0() {
        return ((G.b) this.c).f2092a.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public void C(Pc.c cVar) {
        h.M(cVar);
    }

    public int C0(int i3) {
        int[] iArr = (int[]) this.c;
        return iArr[(iArr.length - 1) - i3];
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean D(Pc.c cVar, Pc.c cVar2) {
        return h.w(cVar, cVar2);
    }

    public int D0() {
        return ((int[]) this.c).length - 1;
    }

    @Override // B4.k
    public l E() {
        return new q((Context) this.f49b, ((r) this.c).E());
    }

    public String E0(N1.d dVar) {
        String str;
        synchronized (((j) this.f49b)) {
            str = (String) ((j) this.f49b).a(dVar);
        }
        if (str == null) {
            g gVar = (g) ((x) this.c).acquire();
            try {
                dVar.b(gVar.f4003a);
                byte[] bArrDigest = gVar.f4003a.digest();
                char[] cArr = n.f30309b;
                synchronized (cArr) {
                    for (int i3 = 0; i3 < bArrDigest.length; i3++) {
                        byte b10 = bArrDigest[i3];
                        int i10 = i3 * 2;
                        char[] cArr2 = n.f30308a;
                        cArr[i10] = cArr2[(b10 & 255) >>> 4];
                        cArr[i10 + 1] = cArr2[b10 & 15];
                    }
                    str = new String(cArr);
                }
                ((x) this.c).release(gVar);
            } catch (Throwable th) {
                ((x) this.c).release(gVar);
                throw th;
            }
        }
        synchronized (((j) this.f49b)) {
            ((j) this.f49b).d(dVar, str);
        }
        return str;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean F(Pc.c cVar) {
        kotlin.jvm.internal.h.g(cVar, "<this>");
        return h.G(N(cVar)) && !h.H(cVar);
    }

    public long F0() {
        return ((G.b) this.c).f2092a.f2091d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public Pc.e G(Pc.c cVar, int i3) {
        kotlin.jvm.internal.h.g(cVar, "<this>");
        if (i3 < 0 || i3 >= h.c(cVar)) {
            return null;
        }
        return h.p(cVar, i3);
    }

    public synchronized Map G0() {
        try {
            if (((Map) this.c) == null) {
                this.c = Collections.unmodifiableMap(new HashMap((HashMap) this.f49b));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) this.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public Pc.b H(Pc.b bVar) {
        return h.Z(this, bVar);
    }

    public Object H0(J1.b bVar) {
        return (G) this.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public Q I(f fVar, int i3) {
        return h.q(fVar, i3);
    }

    public Object I0(float f10, float f11, Object obj, Object obj2, float f12, float f13, float f14) {
        J1.b bVar = (J1.b) this.f49b;
        bVar.f2859a = f10;
        bVar.f2860b = f11;
        bVar.f2863f = obj;
        bVar.f2864g = obj2;
        bVar.c = f12;
        bVar.f2861d = f13;
        bVar.f2862e = f14;
        return H0(bVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public CaptureStatus J(Pc.a aVar) {
        return h.k(aVar);
    }

    public boolean J0() {
        return ((int[]) this.c)[0] == 0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean K(f fVar) {
        return h.x(fVar);
    }

    public a K0(int i3) {
        int[] iArr = (int[]) this.c;
        A5.a aVar = (A5.a) this.f49b;
        if (i3 == 0) {
            return aVar.c;
        }
        if (i3 == 1) {
            return this;
        }
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr2[i10] = aVar.c(iArr[i10], i3);
        }
        return new a(aVar, iArr2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public int L(f fVar) {
        return h.R(fVar);
    }

    public a L0(a aVar) {
        A5.a aVar2 = (A5.a) this.f49b;
        if (!aVar2.equals((A5.a) aVar.f49b)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (J0() || aVar.J0()) {
            return aVar2.c;
        }
        int[] iArr = (int[]) this.c;
        int length = iArr.length;
        int[] iArr2 = (int[]) aVar.c;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i3 = 0; i3 < length; i3++) {
            int i10 = iArr[i3];
            for (int i11 = 0; i11 < length2; i11++) {
                int i12 = i3 + i11;
                iArr3[i12] = aVar2.a(iArr3[i12], aVar2.c(i10, iArr2[i11]));
            }
        }
        return new a(aVar2, iArr3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public W M(Pc.a aVar) {
        return h.O(aVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public K N(Pc.b bVar) {
        kotlin.jvm.internal.h.g(bVar, "<this>");
        A aH = h.h(bVar);
        if (aH == null) {
            aH = n(bVar);
        }
        return h.W(aH);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean O(Pc.c cVar) {
        kotlin.jvm.internal.h.g(cVar, "<this>");
        A aH = h.h(cVar);
        return (aH != null ? h.e(this, aH) : null) != null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public F P(Pc.b bVar) {
        return h.i(bVar);
    }

    public void P0(String str) {
        P1.b bVar;
        synchronized (this) {
            try {
                Object obj = ((HashMap) this.f49b).get(str);
                p071f2.f.c(obj, "Argument must not be null");
                bVar = (P1.b) obj;
                int i3 = bVar.f3992b;
                if (i3 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + bVar.f3992b);
                }
                int i10 = i3 - 1;
                bVar.f3992b = i10;
                if (i10 == 0) {
                    P1.b bVar2 = (P1.b) ((HashMap) this.f49b).remove(str);
                    if (!bVar2.equals(bVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + bVar + ", but actually removed: " + bVar2 + ", safeKey: " + str);
                    }
                    Ac.e eVar = (Ac.e) this.c;
                    synchronized (((ArrayDeque) eVar.f161b)) {
                        try {
                            if (((ArrayDeque) eVar.f161b).size() < 10) {
                                ((ArrayDeque) eVar.f161b).offer(bVar2);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        bVar.f3991a.unlock();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean Q(Q q3, f fVar) {
        return h.v(q3, fVar);
    }

    public void Q0(long j) {
        ((G.b) this.c).f2092a.f2091d = j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public Pc.e R(Pc.d dVar, int i3) {
        kotlin.jvm.internal.h.g(dVar, "<this>");
        if (dVar instanceof Pc.c) {
            return h.p((Pc.b) dVar, i3);
        }
        if (dVar instanceof ArgumentList) {
            Pc.e eVar = ((ArgumentList) dVar).get(i3);
            kotlin.jvm.internal.h.f(eVar, "get(...)");
            return eVar;
        }
        throw new IllegalStateException(("unknown type argument list type: " + dVar + ", " + kotlin.jvm.internal.k.f33897a.b(dVar.getClass())).toString());
    }

    public a R0(a aVar) {
        if (!((A5.a) this.f49b).equals((A5.a) aVar.f49b)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (aVar.J0()) {
            return this;
        }
        A5.a aVar2 = (A5.a) aVar.f49b;
        int[] iArr = (int[]) aVar.c;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            int i10 = iArr[i3];
            aVar2.getClass();
            iArr2[i3] = (929 - i10) % 929;
        }
        return x0(new a(aVar2, iArr2));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public W S(Pc.e eVar) {
        return h.r(eVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean T(f fVar) {
        return h.G(fVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean U(Pc.a aVar) {
        return aVar instanceof Hc.a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public Pc.e V(Pc.b bVar, int i3) {
        return h.p(bVar, i3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public W W(Pc.c cVar, Pc.c cVar2) {
        return h.m(this, cVar, cVar2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean X(f fVar) {
        return h.A(fVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public kotlin.reflect.jvm.internal.impl.types.checker.a Y(Pc.c cVar) {
        return h.U(this, cVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public Collection Z(f fVar) {
        return h.V(fVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean a(f c10, f c11) {
        kotlin.jvm.internal.h.g(c10, "c1");
        kotlin.jvm.internal.h.g(c11, "c2");
        if (!(c10 instanceof K)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!(c11 instanceof K)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (h.b(c10, c11)) {
            return true;
        }
        K k = (K) c10;
        K k2 = (K) c11;
        Map map = (Map) this.f49b;
        if (((kotlin.reflect.jvm.internal.impl.types.checker.c) this.c).a(k, k2)) {
            return true;
        }
        if (map == null) {
            return false;
        }
        K k10 = (K) map.get(k);
        K k11 = (K) map.get(k2);
        if (k10 == null || !k10.equals(k2)) {
            return k11 != null && k11.equals(k);
        }
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public A a0(AbstractC2032q abstractC2032q) {
        return h.Y(abstractC2032q);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean b(Pc.b receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        return receiver instanceof p307zc.e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public TypeVariance b0(Q receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        Variance varianceF = receiver.F();
        kotlin.jvm.internal.h.f(varianceF, "getVariance(...)");
        return com.th3rdwave.safeareacontext.g.o(varianceF);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public N c(Hc.b bVar) {
        return h.T(bVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public A c0(Pc.c cVar, CaptureStatus captureStatus) {
        return h.j(cVar, captureStatus);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public Pc.a d(Pc.c cVar) {
        return h.e(this, cVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean d0(f fVar) {
        return h.y(fVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public void e(Pc.c cVar) {
        h.L(cVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean e0(Pc.b bVar) {
        kotlin.jvm.internal.h.g(bVar, "<this>");
        return !kotlin.jvm.internal.h.b(h.W(n(bVar)), h.W(f(bVar)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public A f(Pc.b bVar) {
        A aY;
        kotlin.jvm.internal.h.g(bVar, "<this>");
        AbstractC2032q abstractC2032qG = h.g(bVar);
        if (abstractC2032qG != null && (aY = h.Y(abstractC2032qG)) != null) {
            return aY;
        }
        A aH = h.h(bVar);
        kotlin.jvm.internal.h.d(aH);
        return aH;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public A f0(C2028m c2028m) {
        return h.Q(c2028m);
    }

    @Override // Qd.t
    public u g(u uVar) {
        Qd.x xVar;
        Qd.h hVar = (Qd.h) this.f49b;
        Qd.r rVar = uVar instanceof Qd.r ? (Qd.r) uVar : null;
        BigInteger bigInteger = hVar.f4340d;
        int i3 = bigInteger == null ? hVar.i() + 1 : bigInteger.bitLength();
        int i10 = i3 > 250 ? 6 : 5;
        int i11 = 1 << i10;
        if (rVar != null && (xVar = rVar.f4358b) != null && xVar.h() >= i11) {
            return rVar;
        }
        int i12 = ((i3 + i10) - 1) / i10;
        Qd.q[] qVarArr = new Qd.q[i10 + 1];
        qVarArr[0] = (Qd.q) this.c;
        for (int i13 = 1; i13 < i10; i13++) {
            qVarArr[i13] = qVarArr[i13 - 1].t(i12);
        }
        qVarArr[i10] = qVarArr[0].s(qVarArr[1]);
        hVar.l(qVarArr);
        Qd.q[] qVarArr2 = new Qd.q[i11];
        qVarArr2[0] = qVarArr[0];
        for (int i14 = i10 - 1; i14 >= 0; i14--) {
            Qd.q qVar = qVarArr[i14];
            int i15 = 1 << i14;
            for (int i16 = i15; i16 < i11; i16 += i15 << 1) {
                qVarArr2[i16] = qVarArr2[i16 - i15].a(qVar);
            }
        }
        hVar.l(qVarArr2);
        Qd.r rVar2 = new Qd.r();
        rVar2.f4357a = null;
        rVar2.f4358b = null;
        rVar2.c = -1;
        rVar2.f4358b = hVar.b(qVarArr2, i11);
        rVar2.f4357a = qVarArr[i10];
        rVar2.c = i10;
        return rVar2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean g0(f fVar) {
        return h.z(fVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean h(Pc.c cVar) {
        return h.F(cVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean h0(W w) {
        kotlin.jvm.internal.h.g(w, "<this>");
        return h.F(n(w)) != h.F(f(w));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public kotlin.reflect.jvm.internal.impl.types.checker.k i(Pc.a aVar) {
        return h.X(aVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean i0(f fVar) {
        return h.E(fVar);
    }

    @Override // Y2.a
    public Drawable j(Z2.b bVar) {
        try {
            p058e3.a.s();
            if (!(bVar instanceof Z2.c)) {
                Y2.a aVar = (Y2.a) this.c;
                if (aVar == null || !aVar.l0(bVar)) {
                    return null;
                }
                return ((Y2.a) this.c).j(bVar);
            }
            Z2.c cVar = (Z2.c) bVar;
            BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) this.f49b, ((Z2.e) cVar).f6481e);
            if ((((Z2.e) cVar).f6483g == 0 || ((Z2.e) cVar).f6483g == -1) && (((Z2.e) cVar).f6484h == 1 || ((Z2.e) cVar).f6484h == 0)) {
                return bitmapDrawable;
            }
            return new com.facebook.drawee.drawable.g(bitmapDrawable, ((Z2.e) cVar).f6483g, ((Z2.e) cVar).f6484h);
        } finally {
            p058e3.a.s();
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean j0(Pc.c cVar) {
        return h.B(cVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean k(Pc.c cVar) {
        kotlin.jvm.internal.h.g(cVar, "<this>");
        return h.D(h.W(cVar));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public AbstractC2032q k0(Pc.b bVar) {
        return h.g(bVar);
    }

    @Override // Y2.a
    public boolean l0(Z2.b bVar) {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean m(Pc.b bVar) {
        kotlin.jvm.internal.h.g(bVar, "<this>");
        A aH = h.h(bVar);
        return (aH != null ? h.f(aH) : null) != null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public A m0(Pc.c cVar, boolean z10) {
        return h.a0(cVar, z10);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public A n(Pc.b bVar) {
        A aN;
        kotlin.jvm.internal.h.g(bVar, "<this>");
        AbstractC2032q abstractC2032qG = h.g(bVar);
        if (abstractC2032qG != null && (aN = h.N(abstractC2032qG)) != null) {
            return aN;
        }
        A aH = h.h(bVar);
        kotlin.jvm.internal.h.d(aH);
        return aH;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean n0(Pc.e eVar) {
        return h.K(eVar);
    }

    @Override // A3.d
    public boolean o(UnsatisfiedLinkError unsatisfiedLinkError, com.facebook.soloader.u[] uVarArr) {
        String str = ((Context) this.f49b).getApplicationInfo().sourceDir;
        if (!new File(str).exists()) {
            StringBuilder sbS = D0.c.s("Base apk does not exist: ", str, ". ");
            ((A.n) this.c).x(sbS);
            throw new NoBaseApkException(sbS.toString(), unsatisfiedLinkError);
        }
        Log.w("soloader.recovery.CheckBaseApkExists", "Base apk exists: " + str);
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public A o0(AbstractC2032q abstractC2032q) {
        return h.N(abstractC2032q);
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback
    public void onAuthInfoLoad(AuthInfoRes authInfoRes) {
        switch (this.f48a) {
            case 7:
                p169n2.a.b("AsrWsRequest", "AuthInfoManager.getAuthInfo onAuthInfoLoad... ");
                Ee.a aVar = (Ee.a) this.c;
                aVar.f1441p = authInfoRes;
                Log.d("AsrWsRequest", " handler = " + aVar.f1431d);
                aVar.f1431d.removeMessages(102);
                String str = (String) this.f49b;
                p169n2.a.b("AsrWsRequest", "initWs  " + aVar.f1441p);
                if (aVar.f1441p != null) {
                    OkHttpClient.Builder builder = new OkHttpClient.Builder();
                    builder.pingInterval(30, TimeUnit.SECONDS);
                    aVar.f1435h = builder.build();
                    p169n2.a.b("AsrWsRequest", "targetUrl ==> wss://ainf.tis.cn-beijing.volces.com/tis/ai/ws/audio/device/asr");
                    Request.Builder builderUrl = new Request.Builder().url(NetworkConstants.ASR_WSS_URL);
                    builderUrl.addHeader("appId", aVar.f1441p.getAppId()).addHeader("token", aVar.f1441p.getToken()).addHeader("productKey", aVar.f1441p.getProductKey()).addHeader("deviceName", aVar.f1441p.getDeviceName()).addHeader("timestamp", Oe.a.f3941h).addHeader(TmpConstant.KEY_SIGN_VALUE, aVar.f1441p.getBusinessSign()).addHeader(TmpConstant.KEY_SIGN_METHOD, "hmacsha256");
                    if (com.bumptech.glide.c.f19260a != null) {
                        p169n2.a.b("AsrWsRequest", "addHeader ==> " + new Gson().toJson(com.bumptech.glide.c.f19260a));
                        for (String str2 : com.bumptech.glide.c.f19260a.keySet()) {
                            String str3 = (String) com.bumptech.glide.c.f19260a.get(str2);
                            builderUrl.addHeader(str2, str3);
                            p169n2.a.b("AsrWsRequest", "addHeader ==> " + str2 + "==>" + str3);
                        }
                    }
                    aVar.f1436i = aVar.f1435h.newWebSocket(builderUrl.build(), new Ee.f(aVar, str, 0));
                    break;
                }
                break;
            case 8:
                p169n2.a.b("AsrWsRequestLeft", "AuthInfoManager.getAuthInfo onAuthInfoLoad... ");
                Ee.h hVar = (Ee.h) this.c;
                hVar.f1473p = authInfoRes;
                Log.d("AsrWsRequestLeft", " handler = " + hVar.f1463d);
                hVar.f1463d.removeMessages(102);
                String str4 = (String) this.f49b;
                p169n2.a.b("AsrWsRequestLeft", "initWs  " + hVar.f1473p);
                if (hVar.f1473p != null) {
                    OkHttpClient.Builder builder2 = new OkHttpClient.Builder();
                    builder2.pingInterval(30, TimeUnit.SECONDS);
                    hVar.f1467h = builder2.build();
                    p169n2.a.b("AsrWsRequestLeft", "targetUrl ==> wss://ainf.tis.cn-beijing.volces.com/tis/ai/ws/audio/device/asr");
                    Request.Builder builderUrl2 = new Request.Builder().url(NetworkConstants.ASR_WSS_URL);
                    builderUrl2.addHeader("appId", hVar.f1473p.getAppId()).addHeader("token", hVar.f1473p.getToken()).addHeader("productKey", hVar.f1473p.getProductKey()).addHeader("deviceName", hVar.f1473p.getDeviceName()).addHeader("timestamp", Oe.a.f3941h).addHeader(TmpConstant.KEY_SIGN_VALUE, hVar.f1473p.getBusinessSign()).addHeader(TmpConstant.KEY_SIGN_METHOD, "hmacsha256");
                    if (com.bumptech.glide.c.f19260a != null) {
                        p169n2.a.b("AsrWsRequestLeft", "addHeader ==> " + new Gson().toJson(com.bumptech.glide.c.f19260a));
                        for (String str5 : com.bumptech.glide.c.f19260a.keySet()) {
                            String str6 = (String) com.bumptech.glide.c.f19260a.get(str5);
                            builderUrl2.addHeader(str5, str6);
                            p169n2.a.b("AsrWsRequestLeft", "addHeader ==> " + str5 + "==>" + str6);
                        }
                    }
                    hVar.f1468i = hVar.f1467h.newWebSocket(builderUrl2.build(), new Ee.f(hVar, str4, 1));
                    break;
                }
                break;
            case 9:
                p169n2.a.b("AsrWsRequestRight", "AuthInfoManager.getAuthInfo onAuthInfoLoad... ");
                i iVar = (i) this.c;
                iVar.f1487p = authInfoRes;
                Log.d("AsrWsRequestRight", " handler = " + iVar.f1477d);
                iVar.f1477d.removeMessages(102);
                String str7 = (String) this.f49b;
                p169n2.a.b("AsrWsRequestRight", "initWs  " + iVar.f1487p);
                if (iVar.f1487p != null) {
                    OkHttpClient.Builder builder3 = new OkHttpClient.Builder();
                    builder3.pingInterval(30, TimeUnit.SECONDS);
                    iVar.f1481h = builder3.build();
                    p169n2.a.b("AsrWsRequestRight", "targetUrl ==> wss://ainf.tis.cn-beijing.volces.com/tis/ai/ws/audio/device/asr");
                    Request.Builder builderUrl3 = new Request.Builder().url(NetworkConstants.ASR_WSS_URL);
                    builderUrl3.addHeader("appId", iVar.f1487p.getAppId()).addHeader("token", iVar.f1487p.getToken()).addHeader("productKey", iVar.f1487p.getProductKey()).addHeader("deviceName", iVar.f1487p.getDeviceName()).addHeader("timestamp", Oe.a.f3941h).addHeader(TmpConstant.KEY_SIGN_VALUE, iVar.f1487p.getBusinessSign()).addHeader(TmpConstant.KEY_SIGN_METHOD, "hmacsha256");
                    if (com.bumptech.glide.c.f19260a != null) {
                        p169n2.a.b("AsrWsRequestRight", "addHeader ==> " + new Gson().toJson(com.bumptech.glide.c.f19260a));
                        for (String str8 : com.bumptech.glide.c.f19260a.keySet()) {
                            String str9 = (String) com.bumptech.glide.c.f19260a.get(str8);
                            builderUrl3.addHeader(str8, str9);
                            p169n2.a.b("AsrWsRequestRight", "addHeader ==> " + str8 + "==>" + str9);
                        }
                    }
                    iVar.f1482i = iVar.f1481h.newWebSocket(builderUrl3.build(), new Ee.f(iVar, str7, 3));
                    break;
                }
                break;
            default:
                p169n2.a.b("VoiceChatWs", "AuthInfoManager.getAuthInfo onAuthInfoLoad... ");
                StringBuilder sb2 = new StringBuilder("handler: ");
                Ee.n nVar = (Ee.n) this.c;
                sb2.append(nVar.c);
                Log.d("VoiceChatWs", sb2.toString());
                nVar.w = authInfoRes;
                Ba.b bVar = nVar.c;
                if (bVar != null) {
                    bVar.removeMessages(102);
                }
                Ee.n.d(nVar, (String) this.f49b);
                break;
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback
    public void onLoadFailed() {
        switch (this.f48a) {
            case 7:
            case 8:
            case 9:
                break;
            default:
                p169n2.a.b("VoiceChatWs", "AuthInfoManager.getAuthInfo onLoadFailed... ");
                break;
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IRegisterCallback
    public void onRegisterFailed(String str, int i3) {
        ((Oe.a) this.c).onFgsCheckFailed("register failed : " + str, 1);
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IRegisterCallback
    public void onRegisterSuccess(String str, String str2, String str3, String str4, String str5) {
        try {
            ((IAliBt) this.f49b).sendData(FGSInfoConfig.fgs2Byte(str2, str3, str, str4, str5), new p056e1.h(this, 8));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback
    public void onSendFailed(String str, int i3) {
        if (((String) this.f49b).equals("service/SendId2Provision")) {
            ((Oe.a) this.c).getClass();
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback
    public void onSendSuccess() {
        if (((String) this.f49b).equals("service/SendId2Provision")) {
            ((Oe.a) this.c).getClass();
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public Collection p(Pc.c cVar) {
        return h.S(this, cVar);
    }

    @Override // T0.d
    public void p0(T0.c cVar) {
        Q3.l.h(cVar, (Object[]) this.c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public TypeVariance q(Pc.e eVar) {
        return h.t(eVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public int q0(Pc.d dVar) {
        kotlin.jvm.internal.h.g(dVar, "<this>");
        if (dVar instanceof Pc.c) {
            return h.c((Pc.b) dVar);
        }
        if (dVar instanceof ArgumentList) {
            return ((ArgumentList) dVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + dVar + ", " + kotlin.jvm.internal.k.f33897a.b(dVar.getClass())).toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public K r(Pc.c cVar) {
        return h.W(cVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public W r0(Pc.b bVar) {
        return h.P(bVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public Pc.c s(Pc.c cVar) {
        A aQ;
        kotlin.jvm.internal.h.g(cVar, "<this>");
        C2028m c2028mF = h.f(cVar);
        return (c2028mF == null || (aQ = h.Q(c2028mF)) == null) ? cVar : aQ;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public C2028m s0(Pc.c cVar) {
        return h.f(cVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public int t(Pc.b bVar) {
        return h.c(bVar);
    }

    public boolean t0() {
        return ((Boolean) this.c) != null;
    }

    public String toString() {
        switch (this.f48a) {
            case 2:
                StringBuilder sb2 = new StringBuilder(D0() * 8);
                for (int iD0 = D0(); iD0 >= 0; iD0--) {
                    int iC0 = C0(iD0);
                    if (iC0 != 0) {
                        if (iC0 < 0) {
                            sb2.append(" - ");
                            iC0 = -iC0;
                        } else if (sb2.length() > 0) {
                            sb2.append(" + ");
                        }
                        if (iD0 == 0 || iC0 != 1) {
                            sb2.append(iC0);
                        }
                        if (iD0 != 0) {
                            if (iD0 == 1) {
                                sb2.append('x');
                            } else {
                                sb2.append("x^");
                                sb2.append(iD0);
                            }
                        }
                    }
                }
                return sb2.toString();
            case 28:
                String string = "[ ";
                if (((W.e) this.f49b) != null) {
                    for (int i3 = 0; i3 < 9; i3++) {
                        StringBuilder sbW = o.w(string);
                        sbW.append(((W.e) this.f49b).f5434h[i3]);
                        sbW.append(" ");
                        string = sbW.toString();
                    }
                }
                StringBuilder sbR = D0.c.r(string, "] ");
                sbR.append((W.e) this.f49b);
                return sbR.toString();
            default:
                return super.toString();
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean u(Pc.c cVar) {
        kotlin.jvm.internal.h.g(cVar, "<this>");
        return h.y(h.W(cVar));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public Pc.d v(Pc.c cVar) {
        return h.d(cVar);
    }

    public String v0(String str) {
        p169n2.a.c("SpUtils", "mContext--" + ((Context) this.f49b));
        Context context = (Context) this.f49b;
        return context == null ? "" : context.getSharedPreferences("hs_sdk_share", 0).getString(str, "");
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public void w(Pc.b bVar) {
        kotlin.jvm.internal.h.g(bVar, "<this>");
        h.g(bVar);
    }

    public void w0(String str, String str2) {
        p169n2.a.c("SpUtils", "mContext--" + ((Context) this.f49b));
        Context context = (Context) this.f49b;
        if (context == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("hs_sdk_share", 0).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public boolean x(Pc.a aVar) {
        return h.J(aVar);
    }

    public a x0(a aVar) {
        A5.a aVar2 = (A5.a) this.f49b;
        if (!aVar2.equals((A5.a) aVar.f49b)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (J0()) {
            return aVar;
        }
        if (aVar.J0()) {
            return this;
        }
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) aVar.c;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i3 = length; i3 < iArr.length; i3++) {
            iArr3[i3] = aVar2.a(iArr2[i3 - length], iArr[i3]);
        }
        return new a(aVar2, iArr3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public W y(ArrayList arrayList) {
        A a2;
        int size = arrayList.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (W) s.S0(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(arrayList));
        Iterator it = arrayList.iterator();
        boolean z10 = false;
        boolean z11 = false;
        while (it.hasNext()) {
            W w = (W) it.next();
            z10 = z10 || AbstractC2018c.j(w);
            if (w instanceof A) {
                a2 = (A) w;
            } else {
                if (!(w instanceof AbstractC2032q)) {
                    throw new NoWhenBranchMatchedException();
                }
                a2 = ((AbstractC2032q) w).f34890b;
                z11 = true;
            }
            arrayList2.add(a2);
        }
        if (z10) {
            return Oc.i.c(ErrorTypeKind.INTERSECTION_OF_ERROR_TYPES, arrayList.toString());
        }
        kotlin.reflect.jvm.internal.impl.types.checker.q qVar = kotlin.reflect.jvm.internal.impl.types.checker.q.f34873a;
        if (!z11) {
            return qVar.b(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(kotlin.collections.u.h0(arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(AbstractC2018c.D((W) it2.next()));
        }
        return AbstractC2018c.e(qVar.b(arrayList2), qVar.b(arrayList3));
    }

    public a y0(Object value, String str) {
        kotlin.jvm.internal.h.g(value, "value");
        String string = value.toString();
        ((ArrayList) this.c).add(str + ": " + string);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public A z(Pc.b bVar) {
        return h.h(bVar);
    }

    public int z0(int i3) {
        A5.a aVar = (A5.a) this.f49b;
        int[] iArr = (int[]) this.c;
        if (i3 == 0) {
            return C0(0);
        }
        if (i3 == 1) {
            int iA = 0;
            for (int i10 : iArr) {
                iA = aVar.a(iA, i10);
            }
            return iA;
        }
        int iA2 = iArr[0];
        int length = iArr.length;
        for (int i11 = 1; i11 < length; i11++) {
            iA2 = aVar.a(aVar.c(i3, iA2), iArr[i11]);
        }
        return iA2;
    }

    public /* synthetic */ a(int i3, boolean z10) {
        this.f48a = i3;
    }

    public /* synthetic */ a(Object obj, String str, int i3) {
        this.f48a = i3;
        this.c = obj;
        this.f49b = str;
    }

    public a(HashMap map, kotlin.reflect.jvm.internal.impl.types.checker.c equalityAxioms) {
        this.f48a = 13;
        kotlin.jvm.internal.h.g(equalityAxioms, "equalityAxioms");
        this.f49b = map;
        this.c = equalityAxioms;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(String query, int i3) {
        this(query, (Object[]) null);
        this.f48a = i3;
        switch (i3) {
            case 26:
                kotlin.jvm.internal.h.g(query, "query");
                break;
            default:
                this.f49b = query;
                this.c = new ArrayList();
                break;
        }
    }

    public a(A5.a aVar, int[] iArr) {
        this.f48a = 2;
        if (iArr.length != 0) {
            this.f49b = aVar;
            int length = iArr.length;
            int i3 = 1;
            if (length > 1 && iArr[0] == 0) {
                while (i3 < length && iArr[i3] == 0) {
                    i3++;
                }
                if (i3 == length) {
                    this.c = new int[]{0};
                    return;
                }
                int i10 = length - i3;
                int[] iArr2 = new int[i10];
                this.c = iArr2;
                System.arraycopy(iArr, i3, iArr2, 0, i10);
                return;
            }
            this.c = iArr;
            return;
        }
        throw new IllegalArgumentException();
    }

    private final void M0() {
    }

    private final void N0() {
    }

    private final void O0() {
    }

    public a(String query, Object[] objArr) {
        this.f48a = 26;
        kotlin.jvm.internal.h.g(query, "query");
        this.f49b = query;
        this.c = objArr;
    }

    public a(G g3) {
        this.f48a = 16;
        this.f49b = new J1.b();
        this.c = g3;
    }

    public a(W.d dVar) {
        this.f48a = 28;
        this.c = dVar;
    }

    public a(Context context) {
        this.f48a = 4;
        r rVar = new r();
        this.f49b = context.getApplicationContext();
        this.c = rVar;
    }

    public a(G.b bVar) {
        this.f48a = 11;
        this.c = bVar;
        this.f49b = new org.bouncycastle.jcajce.util.a(this, 5);
    }

    public a(int i3) {
        this.f48a = i3;
        switch (i3) {
            case 14:
                this.f49b = new Rect();
                this.c = new Rect();
                break;
            case 16:
                this.f49b = new J1.b();
                this.c = null;
                break;
            case 20:
                this.f49b = new HashMap();
                this.c = new Ac.e(10);
                break;
            case 21:
                this.f49b = new j(1000L);
                this.c = p083g2.d.a(10, new b3.s(5));
                break;
            default:
                this.f49b = new HashMap();
                break;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public void l(Pc.c cVar, f fVar) {
    }

    public a(MediaCodec.CryptoInfo cryptoInfo) {
        this.f48a = 18;
        this.f49b = cryptoInfo;
        this.c = new MediaCodec.CryptoInfo.Pattern(0, 0);
    }
}
