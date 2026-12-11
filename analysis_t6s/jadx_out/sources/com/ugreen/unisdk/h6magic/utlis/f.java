package com.ugreen.unisdk.h6magic.utlis;

import C4.AbstractC0166a;
import Nb.AbstractC0241a;
import Nb.B;
import Nb.C;
import Nb.o;
import Nb.y;
import Nb.z;
import Q8.m;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import androidx.compose.ui.input.pointer.r;
import androidx.core.view.InterfaceC0879j;
import androidx.core.widget.NestedScrollView;
import coil.decode.DataSource;
import coil.decode.w;
import coil.p039size.Scale;
import coil.request.p;
import coil.util.k;
import com.google.common.reflect.x;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.jieli.jl_rcsp.constant.RcspErrorCode;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.custom.CustomCmd;
import com.jieli.jl_rcsp.model.response.CustomResponse;
import com.polidea.rxandroidble3.RxBleConnection$RxBleConnectionState;
import com.tencent.mars.xlog.Log;
import com.topstep.fitcloud.sdk.v2.features.builtin.ai.SpeechAigcFeature;
import com.topstep.fitcloud.sdk.v2.features.builtin.preview.PreviewFeature;
import com.topstep.wearkit.base.connector.ConnectorState;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.SplashActivity;
import com.yalantis.ucrop.view.CropImageView;
import io.mimi.sdk.core.api.auth.AuthApiClient;
import io.reactivex.rxjava3.internal.observers.EmptyCompletableObserver;
import io.reactivex.rxjava3.internal.operators.flowable.C1861h;
import io.reactivex.rxjava3.internal.operators.flowable.C1865l;
import io.reactivex.rxjava3.internal.operators.flowable.C1866m;
import io.reactivex.rxjava3.internal.operators.observable.C1876j;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlinx.coroutines.flow.C2074e;
import p045d6.A;
import p045d6.l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class f implements p212qa.d, bleshadow.dagger.internal.b, B, Ob.g, M, InterfaceC0879j, RcspCommandCallback, p182o4.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f29946b;

    public /* synthetic */ f(Object obj, int i3) {
        this.f29945a = i3;
        this.f29946b = obj;
    }

    public static p n(coil.intercept.c cVar, coil.request.j jVar, p191p1.b bVar, p191p1.c cVar2) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(jVar.f14391a.getResources(), cVar2.f36958a);
        DataSource dataSource = DataSource.MEMORY_CACHE;
        Map map = cVar2.f36959b;
        Object obj = map.get("coil#disk_cache_key");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("coil#is_sampled");
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean z10 = false;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Bitmap.Config[] configArr = k.f14464a;
        if ((cVar instanceof coil.intercept.d) && ((coil.intercept.d) cVar).f14331g) {
            z10 = true;
        }
        return new p(bitmapDrawable, jVar, dataSource, bVar, str, zBooleanValue, z10);
    }

    @Override // Nb.B
    public void a(z zVar) {
        p074f6.f fVar = (p074f6.f) this.f29946b;
        io.reactivex.rxjava3.internal.operators.single.b bVar = new io.reactivex.rxjava3.internal.operators.single.b(new p074f6.e(fVar, 1), 4);
        A a2 = fVar.c;
        int i3 = 0;
        io.reactivex.rxjava3.internal.operators.single.c cVar = new io.reactivex.rxjava3.internal.operators.single.c(bVar, new C1891z(a2.f30022e.c(0L, TimeUnit.SECONDS, a2.f30019a), new p192p2.d(19), i3), 1);
        o oVar = a2.c.c;
        oVar.getClass();
        C[] cArr = {cVar, new C1876j(oVar, 1)};
        int i10 = Nb.g.f3826a;
        C1866m c1866m = new C1866m(cArr, i3);
        io.reactivex.rxjava3.internal.functions.c.a(Integer.MAX_VALUE, "maxConcurrency");
        C1865l c1865l = new C1865l(c1866m);
        p113i6.k kVar = new p113i6.k(zVar, 0);
        try {
            c1865l.b(new C1861h(kVar));
            zVar.setDisposable(kVar);
            fVar.f30360g.f13882a.accept(RxBleConnection$RxBleConnectionState.CONNECTING);
            R1.z zVar2 = fVar.f30356b;
            BluetoothDevice bluetoothDevice = fVar.f30355a;
            boolean z10 = fVar.f30359f;
            p045d6.z zVar3 = a2.f30031p;
            p019b6.g.f("Connecting without reflection", new Object[0]);
            BluetoothGatt bluetoothGattConnectGatt = bluetoothDevice.connectGatt(zVar2.f4433b, z10, zVar3, 2);
            AtomicReference atomicReference = fVar.f30357d.f30039a;
            while (!atomicReference.compareAndSet(null, bluetoothGattConnectGatt) && atomicReference.get() == null) {
            }
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    @Override // Ob.g
    public void accept(Object obj) {
        BluetoothDevice bluetoothDeviceG;
        AbstractC0241a aVar;
        switch (this.f29945a) {
            case 13:
                ((Ob.a) this.f29946b).run();
                break;
            case 21:
                ConnectorState it = (ConnectorState) obj;
                kotlin.jvm.internal.h.g(it, "it");
                if (it == ConnectorState.CONNECTED) {
                    r rVar = (r) this.f29946b;
                    if (rVar.f11431a && (bluetoothDeviceG = ((p034c8.e) rVar.f11432b).f14163f.g()) != null) {
                        EmptyCompletableObserver emptyCompletableObserver = (EmptyCompletableObserver) rVar.f11434e;
                        if (emptyCompletableObserver != null) {
                            emptyCompletableObserver.dispose();
                        }
                        if (((BluetoothAdapter) rVar.f11433d) == null) {
                            Ne.b bVar = Ne.d.f3853a;
                            bVar.o("BindHidDeviceHelper");
                            bVar.l("startBind(%s) error:adapter is null", bluetoothDeviceG.getAddress());
                        } else if (Build.VERSION.SDK_INT >= 31 && T4.c.a((Context) rVar.c, "android.permission.BLUETOOTH_CONNECT") != 0) {
                            Ne.b bVar2 = Ne.d.f3853a;
                            bVar2.o("BindHidDeviceHelper");
                            bVar2.e("startBind(%s) error:no permission", bluetoothDeviceG.getAddress());
                        } else {
                            if (bluetoothDeviceG.getBondState() == 12) {
                                aVar = io.reactivex.rxjava3.internal.operators.completable.d.f32758a;
                            } else {
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                io.reactivex.rxjava3.internal.schedulers.d dVar = io.reactivex.rxjava3.schedulers.e.f33111b;
                                Objects.requireNonNull(timeUnit, "unit is null");
                                Objects.requireNonNull(dVar, "scheduler is null");
                                aVar = new io.reactivex.rxjava3.internal.operators.completable.a(new io.reactivex.rxjava3.internal.operators.completable.f(new io.reactivex.rxjava3.internal.operators.completable.j(0L, dVar), Mb.b.a(), 0).b(new io.reactivex.rxjava3.internal.operators.completable.c(new Q8.b(rVar, bluetoothDeviceG), 3)), io.reactivex.rxjava3.internal.functions.c.f32735f, 3);
                            }
                            rVar.f11434e = aVar.f();
                        }
                        break;
                    }
                }
                break;
            case 22:
                A8.a it2 = (A8.a) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                if (it2.f135a == 10005) {
                    int i3 = 1;
                    new io.reactivex.rxjava3.internal.operators.completable.a(new io.reactivex.rxjava3.internal.operators.single.e(new p074f6.g(i3, y.c(new m()), null, new m()), new F8.m((kotlin.reflect.jvm.internal.impl.load.java.z) this.f29946b, 16)), io.reactivex.rxjava3.internal.functions.c.f32735f, 3).f();
                }
                break;
            case 23:
                p235s8.h opus = (p235s8.h) obj;
                SpeechAigcFeature speechAigcFeature = (SpeechAigcFeature) this.f29946b;
                kotlin.jvm.internal.h.g(opus, "opus");
                Ne.b bVar3 = Ne.d.f3853a;
                StringBuilder sbM = androidx.media3.common.d.m(bVar3, "SpeechAigcFeature", "opus.status == ");
                int i10 = opus.f37661a;
                sbM.append(i10);
                bVar3.e(sbM.toString(), new Object[0]);
                if (i10 == -1) {
                    bVar3.o("SpeechAigcFeature");
                    bVar3.l("STATUS_ERROR", new Object[0]);
                    break;
                } else if (i10 == 0) {
                    bVar3.o("SpeechAigcFeature");
                    bVar3.e("STATUS_START -> start consuming queue", new Object[0]);
                    speechAigcFeature.startConsumeQueue();
                    break;
                } else if (i10 == 2) {
                    bVar3.o("SpeechAigcFeature");
                    bVar3.e("STATUS_END -> stopTransfer()", new Object[0]);
                    speechAigcFeature.stopTransfer();
                    break;
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                PreviewFeature previewFeature = (PreviewFeature) this.f29946b;
                if (!zBooleanValue) {
                    Ne.b bVar4 = Ne.d.f3853a;
                    bVar4.o("Fc#PreviewImpl feat");
                    bVar4.e("stop:%s", Thread.currentThread().getName());
                    previewFeature.clear();
                } else {
                    Ne.b bVar5 = Ne.d.f3853a;
                    bVar5.o("Fc#PreviewImpl feat");
                    bVar5.e("start:%s", Thread.currentThread().getName());
                    previewFeature.start(previewFeature.context);
                }
                break;
        }
    }

    @Override // androidx.core.view.InterfaceC0879j
    public boolean c(float f10) {
        if (f10 == CropImageView.DEFAULT_ASPECT_RATIO) {
            return false;
        }
        f();
        ((NestedScrollView) this.f29946b).e((int) f10);
        return true;
    }

    @Override // androidx.core.view.InterfaceC0879j
    public float d() {
        return -((NestedScrollView) this.f29946b).getVerticalScrollFactorCompat();
    }

    @Override // p182o4.e
    public int e(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // androidx.core.view.InterfaceC0879j
    public void f() {
        ((NestedScrollView) this.f29946b).f12816d.abortAnimation();
    }

    public int g(int i3, int[] iArr) {
        int[] iArr2;
        int[] iArr3;
        kotlin.reflect.jvm.internal.impl.load.java.z zVar;
        kotlin.reflect.jvm.internal.impl.load.java.z zVar2;
        kotlin.reflect.jvm.internal.impl.load.java.z zVar3;
        int iB;
        int i10;
        int i11 = i3;
        p232s5.a aVar = (p232s5.a) this.f29946b;
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        int length = iArr.length;
        int i12 = 0;
        int i13 = 1;
        if (length <= 1 || iArr[0] != 0) {
            iArr2 = iArr;
        } else {
            int i14 = 1;
            while (i14 < length && iArr[i14] == 0) {
                i14++;
            }
            if (i14 == length) {
                iArr2 = new int[]{0};
            } else {
                int i15 = length - i14;
                int[] iArr4 = new int[i15];
                System.arraycopy(iArr, i14, iArr4, 0, i15);
                iArr2 = iArr4;
            }
        }
        int[] iArr5 = new int[i11];
        boolean z10 = true;
        for (int i16 = 0; i16 < i11; i16++) {
            int i17 = aVar.f37599a[aVar.f37604g + i16];
            if (i17 == 0) {
                i10 = iArr2[iArr2.length - 1];
            } else {
                if (i17 == 1) {
                    iB = 0;
                    for (int i18 : iArr2) {
                        p232s5.a aVar2 = p232s5.a.f37593h;
                        iB ^= i18;
                    }
                } else {
                    iB = iArr2[0];
                    int length2 = iArr2.length;
                    for (int i19 = 1; i19 < length2; i19++) {
                        iB = aVar.b(i17, iB) ^ iArr2[i19];
                    }
                }
                i10 = iB;
            }
            iArr5[(i11 - 1) - i16] = i10;
            if (i10 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            return 0;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar4 = new kotlin.reflect.jvm.internal.impl.load.java.z(aVar, iArr5);
        aVar.getClass();
        kotlin.reflect.jvm.internal.impl.load.java.z zVar5 = aVar.c;
        if (i11 < 0) {
            throw new IllegalArgumentException();
        }
        int[] iArr6 = new int[i11 + 1];
        iArr6[0] = 1;
        kotlin.reflect.jvm.internal.impl.load.java.z zVar6 = new kotlin.reflect.jvm.internal.impl.load.java.z(aVar, iArr6);
        if (zVar6.Z() >= zVar4.Z()) {
            zVar6 = zVar4;
            zVar4 = zVar6;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVarX = zVar4;
        kotlin.reflect.jvm.internal.impl.load.java.z zVar7 = zVar6;
        kotlin.reflect.jvm.internal.impl.load.java.z zVar8 = aVar.f37601d;
        kotlin.reflect.jvm.internal.impl.load.java.z zVar9 = zVar5;
        while (zVar7.Z() * 2 >= i11) {
            if (zVar7.g0()) {
                throw new ReedSolomonException("r_{i-1} was zero");
            }
            int iA = aVar.a(zVar7.X(zVar7.Z()));
            kotlin.reflect.jvm.internal.impl.load.java.z zVarX2 = zVar5;
            while (zVarX.Z() >= zVar7.Z() && !zVarX.g0()) {
                int iZ = zVarX.Z() - zVar7.Z();
                int iB2 = aVar.b(zVarX.X(zVarX.Z()), iA);
                if (iZ < 0) {
                    throw new IllegalArgumentException();
                }
                if (iB2 == 0) {
                    zVar2 = zVar5;
                } else {
                    int[] iArr7 = new int[iZ + 1];
                    iArr7[i12] = iB2;
                    zVar2 = new kotlin.reflect.jvm.internal.impl.load.java.z(aVar, iArr7);
                }
                zVarX2 = zVarX2.x(zVar2);
                int[] iArr8 = (int[]) zVar7.c;
                p232s5.a aVar3 = (p232s5.a) zVar7.f34331b;
                if (iZ < 0) {
                    throw new IllegalArgumentException();
                }
                if (iB2 == 0) {
                    zVar3 = aVar3.c;
                } else {
                    int length3 = iArr8.length;
                    int[] iArr9 = new int[iZ + length3];
                    int i20 = 0;
                    while (i20 < length3) {
                        int i21 = i20;
                        iArr9[i21] = aVar3.b(iArr8[i21], iB2);
                        i20 = i21 + 1;
                    }
                    zVar3 = new kotlin.reflect.jvm.internal.impl.load.java.z(aVar3, iArr9);
                }
                zVarX = zVarX.x(zVar3);
                i13 = i13;
                i12 = 0;
            }
            int i22 = i13;
            p232s5.a aVar4 = (p232s5.a) zVarX2.f34331b;
            if (!aVar4.equals((p232s5.a) zVar8.f34331b)) {
                throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
            }
            if (zVarX2.g0() || zVar8.g0()) {
                zVar = aVar4.c;
            } else {
                int[] iArr10 = (int[]) zVarX2.c;
                int length4 = iArr10.length;
                int[] iArr11 = (int[]) zVar8.c;
                int length5 = iArr11.length;
                int[] iArr12 = new int[(length4 + length5) - 1];
                for (int i23 = 0; i23 < length4; i23++) {
                    int i24 = iArr10[i23];
                    int i25 = 0;
                    while (i25 < length5) {
                        int i26 = i23 + i25;
                        int i27 = i25;
                        iArr12[i26] = iArr12[i26] ^ aVar4.b(i24, iArr11[i27]);
                        i25 = i27 + 1;
                    }
                }
                zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(aVar4, iArr12);
            }
            kotlin.reflect.jvm.internal.impl.load.java.z zVarX3 = zVar.x(zVar9);
            if (zVarX.Z() >= zVar7.Z()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + zVarX + ", rLast: " + zVar7);
            }
            kotlin.reflect.jvm.internal.impl.load.java.z zVar10 = zVarX;
            zVarX = zVar7;
            zVar7 = zVar10;
            zVar9 = zVar8;
            i13 = i22;
            i12 = 0;
            zVar8 = zVarX3;
            i11 = i3;
        }
        int i28 = i12;
        int i29 = i13;
        int iX = zVar8.X(i28);
        if (iX == 0) {
            throw new ReedSolomonException("sigmaTilde(0) was zero");
        }
        int iA2 = aVar.a(iX);
        kotlin.reflect.jvm.internal.impl.load.java.z[] zVarArr = {zVar8.i0(iA2), zVar7.i0(iA2)};
        kotlin.reflect.jvm.internal.impl.load.java.z zVar11 = zVarArr[i28];
        kotlin.reflect.jvm.internal.impl.load.java.z zVar12 = zVarArr[i29];
        int iZ2 = zVar11.Z();
        if (iZ2 == i29) {
            iArr3 = new int[]{zVar11.X(i29)};
        } else {
            int[] iArr13 = new int[iZ2];
            int i30 = i28;
            for (int i31 = 1; i31 < aVar.f37602e && i30 < iZ2; i31++) {
                if (zVar11.V(i31) == 0) {
                    iArr13[i30] = aVar.a(i31);
                    i30++;
                }
            }
            if (i30 != iZ2) {
                throw new ReedSolomonException("Error locator degree does not match number of roots");
            }
            iArr3 = iArr13;
        }
        int length6 = iArr3.length;
        int[] iArr14 = new int[length6];
        for (int i32 = i28; i32 < length6; i32++) {
            int iA3 = aVar.a(iArr3[i32]);
            int iB3 = 1;
            for (int i33 = i28; i33 < length6; i33++) {
                if (i32 != i33) {
                    int iB4 = aVar.b(iArr3[i33], iA3);
                    iB3 = aVar.b(iB3, (iB4 & 1) == 0 ? iB4 | 1 : iB4 & (-2));
                }
            }
            int iB5 = aVar.b(zVar12.V(iA3), aVar.a(iB3));
            iArr14[i32] = iB5;
            if (aVar.f37604g != 0) {
                iArr14[i32] = aVar.b(iB5, iA3);
            }
        }
        for (int i34 = i28; i34 < iArr3.length; i34++) {
            int length7 = iArr.length - 1;
            int i35 = iArr3[i34];
            if (i35 == 0) {
                throw new IllegalArgumentException();
            }
            int i36 = length7 - aVar.f37600b[i35];
            if (i36 < 0) {
                throw new ReedSolomonException("Bad error location");
            }
            iArr[i36] = iArr[i36] ^ iArr14[i34];
        }
        return iArr3.length;
    }

    @Override // p123j1.a
    public Object get() {
        switch (this.f29945a) {
            case 1:
                return new com.ugreen.unisdk.h6magic.custom.ota.e((Ac.c) ((com.ugreen.unisdk.h6magic.jl.operate.c) this.f29946b).get(), 1);
            default:
                return new l((g) ((p183o6.a) this.f29946b).get(), 1);
        }
    }

    @Override // p182o4.e
    public List h(long j) {
        return j >= 0 ? (List) this.f29946b : Collections.EMPTY_LIST;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:29:0x006e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public p191p1.c i(coil.request.j jVar, p191p1.b bVar, coil.p039size.f fVar, Scale scale) {
        p191p1.c cVarD;
        int i3;
        boolean zEquals;
        ?? r8;
        if (jVar.f14405r.getReadEnabled()) {
            p191p1.d dVar = (p191p1.d) ((coil.i) this.f29946b).c.getValue();
            if (dVar != null) {
                p191p1.e eVar = (p191p1.e) dVar;
                cVarD = eVar.f36960a.d(bVar);
                if (cVarD == null) {
                    cVarD = eVar.f36961b.d(bVar);
                }
            } else {
                cVarD = null;
            }
            if (cVarD != null) {
                Bitmap bitmap = cVarD.f36958a;
                Bitmap.Config config = bitmap.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (x.u(jVar, config)) {
                    Object obj = cVarD.f36959b.get("coil#is_sampled");
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    if (!kotlin.jvm.internal.h.b(fVar, coil.p039size.f.c)) {
                        String str = (String) bVar.f36957b.get("coil#transformation_size");
                        if (str != null) {
                            zEquals = str.equals(fVar.toString());
                        } else {
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            p000a.a aVar = fVar.f14449a;
                            int i10 = aVar instanceof coil.p039size.a ? ((coil.p039size.a) aVar).f14444e : Integer.MAX_VALUE;
                            p000a.a aVar2 = fVar.f14450b;
                            int i11 = aVar2 instanceof coil.p039size.a ? ((coil.p039size.a) aVar2).f14444e : Integer.MAX_VALUE;
                            double dA = w.a(width, height, i10, i11, scale);
                            boolean zA = coil.util.h.a(jVar);
                            if (zA) {
                                double d10 = dA > 1.0d ? 1.0d : dA;
                                if (Math.abs(((double) i10) - (d10 * ((double) width))) <= 1.0d || Math.abs(((double) i11) - (d10 * ((double) height))) <= 1.0d) {
                                    i3 = 1;
                                } else {
                                    i3 = 1;
                                }
                                r8 = i3;
                            } else {
                                if (i10 == Integer.MIN_VALUE || i10 == Integer.MAX_VALUE) {
                                    i3 = 1;
                                } else {
                                    int iAbs = Math.abs(i10 - width);
                                    i3 = 1;
                                    if (iAbs <= 1) {
                                    }
                                }
                                if (i11 != Integer.MIN_VALUE && i11 != Integer.MAX_VALUE && Math.abs(i11 - height) > i3) {
                                }
                                r8 = i3;
                            }
                            if (!(dA == 1.0d || zA) || (dA > 1.0d && zBooleanValue)) {
                                r8 = 0;
                            } else {
                                r8 = i3;
                            }
                        }
                    } else if (zBooleanValue) {
                        r8 = 0;
                    } else {
                        i3 = 1;
                        r8 = i3;
                    }
                } else {
                    r8 = 0;
                }
                if (r8 != 0) {
                    r8 = zEquals;
                    return cVarD;
                }
            }
        }
        r8 = zEquals;
        return null;
    }

    public void j() {
        TypedValue typedValue = new TypedValue();
        SplashActivity splashActivity = (SplashActivity) this.f29946b;
        Resources.Theme theme = splashActivity.getTheme();
        theme.resolveAttribute(R.attr.windowSplashScreenBackground, typedValue, true);
        if (theme.resolveAttribute(R.attr.windowSplashScreenAnimatedIcon, typedValue, true)) {
            kotlin.reflect.full.a.v(typedValue.resourceId, splashActivity);
        }
        theme.resolveAttribute(R.attr.splashScreenIconSize, typedValue, true);
        r(theme, typedValue);
    }

    @Override // p212qa.d
    public void k(BluetoothDevice bluetoothDevice, byte[] bArr) {
        kotlin.jvm.internal.h.d(bArr);
        p212qa.c cVarY = p195p6.a.y(bArr);
        com.ugreen.webview.refactor.k kVar = (com.ugreen.webview.refactor.k) this.f29946b;
        Byte b10 = cVarY.f37479h;
        kotlin.jvm.internal.h.d(b10);
        kVar.invoke(Integer.valueOf(b10.byteValue()));
        String log = "获取电量：成功 battery: " + ((int) b10.byteValue());
        kotlin.jvm.internal.h.g(log, "log");
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.e("FatFileHelper", log);
    }

    public p191p1.b l(coil.request.j jVar, Object obj, coil.request.m mVar, coil.e eVar) {
        String strA;
        Map mapJ;
        p191p1.b bVar = jVar.f14394e;
        List list = jVar.j;
        if (bVar != null) {
            return bVar;
        }
        List list2 = ((coil.i) this.f29946b).k.c;
        int size = list2.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                strA = null;
                break;
            }
            Pair pair = (Pair) list2.get(i3);
            p168n1.b bVar2 = (p168n1.b) pair.component1();
            if (((Class) pair.component2()).isAssignableFrom(obj.getClass())) {
                kotlin.jvm.internal.h.e(bVar2, "null cannot be cast to non-null type coil.key.Keyer<kotlin.Any>");
                strA = bVar2.a(obj, mVar);
                if (strA != null) {
                    break;
                }
            }
            i3++;
        }
        if (strA == null) {
            return null;
        }
        Map map = jVar.f14383B.f14427a;
        if (map.isEmpty()) {
            mapJ = E.J();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = map.entrySet().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getValue().getClass();
                throw new ClassCastException();
            }
            mapJ = linkedHashMap;
        }
        if (list.isEmpty() && mapJ.isEmpty()) {
            return new p191p1.b(strA);
        }
        LinkedHashMap linkedHashMapU = E.U(mapJ);
        if (!list.isEmpty()) {
            int size2 = list.size();
            for (int i10 = 0; i10 < size2; i10++) {
                linkedHashMapU.put(p167n.B.b(i10, "coil#transformation_"), ((p218r1.b) list.get(i10)).a());
            }
            linkedHashMapU.put("coil#transformation_size", mVar.f14416d.toString());
        }
        return new p191p1.b(strA, linkedHashMapU);
    }

    @Override // p182o4.e
    public long m(int i3) {
        AbstractC0166a.e(i3 == 0);
        return 0L;
    }

    public void o(View view) {
        if (view.getParent() != null) {
            view.setVisibility(8);
        }
        ((p060e5.f) this.f29946b).a(0);
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
    public void onCommandResponse(BluetoothDevice device, CommandBase commandBase) {
        CustomCmd cmd = (CustomCmd) commandBase;
        kotlin.jvm.internal.h.g(device, "device");
        kotlin.jvm.internal.h.g(cmd, "cmd");
        if (cmd.getStatus() != 0) {
            onErrCode(device, RcspErrorCode.buildJsonError(cmd.getId(), 12292, cmd.getStatus(), null));
        } else if (cmd.getType() == 2 || cmd.getType() == 3) {
            CustomResponse response = cmd.getResponse();
            kotlin.jvm.internal.h.f(response, "getResponse(...)");
            ((p212qa.d) this.f29946b).k(device, response.getData());
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
    public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
        p212qa.d dVar = (p212qa.d) this.f29946b;
        if (dVar != null) {
            dVar.onError(bluetoothDevice, baseError);
        }
    }

    @Override // p212qa.d
    public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        String log = "获取电量：失败：" + (baseError != null ? baseError.getMessage() : null);
        kotlin.jvm.internal.h.g(log, "log");
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.e("FatFileHelper", log);
        if (baseError != null) {
            new BaseError(baseError.getCode(), baseError.getSubCode(), baseError.getMessage());
        }
        ((com.ugreen.webview.refactor.k) this.f29946b).invoke(-1);
    }

    @Override // p182o4.e
    public int p() {
        return 1;
    }

    public String q(int i3) {
        String strP;
        StringBuilder sb2 = new StringBuilder("[ ");
        for (int i10 : (int[]) this.f29946b) {
            if ((i3 & i10) != 0) {
                if (i10 == 2) {
                    strP = "READ";
                } else if (i10 == 8) {
                    strP = "WRITE";
                } else if (i10 == 4) {
                    strP = "WRITE_NO_RESPONSE";
                } else if (i10 == 64) {
                    strP = "SIGNED_WRITE";
                } else if (i10 == 32) {
                    strP = "INDICATE";
                } else if (i10 == 1) {
                    strP = "BROADCAST";
                } else if (i10 == 16) {
                    strP = "NOTIFY";
                } else if (i10 == 0) {
                    strP = "";
                } else {
                    p019b6.g.e(6, null, "Unknown property specified (%d)", Integer.valueOf(i10));
                    strP = androidx.compose.foundation.text.o.p(new StringBuilder("UNKNOWN ("), i10, " -> check android.bluetooth.BluetoothGattCharacteristic)");
                }
                sb2.append(strP);
                sb2.append(" ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public void r(Resources.Theme theme, TypedValue typedValue) {
        int i3;
        if (!theme.resolveAttribute(R.attr.postSplashScreenTheme, typedValue, true) || (i3 = typedValue.resourceId) == 0) {
            return;
        }
        ((SplashActivity) this.f29946b).setTheme(i3);
    }

    public String toString() {
        switch (this.f29945a) {
            case 15:
                StringBuilder sb2 = new StringBuilder();
                kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.r rVar = (kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.r) this.f29946b;
                sb2.append(rVar);
                sb2.append(": ");
                sb2.append(((Map) ve.a.G(rVar.k, kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.r.f34257o[0])).keySet());
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public f(int i3) {
        this.f29945a = i3;
        switch (i3) {
            case 8:
                this.f29946b = new int[]{1, 2, 4, 8, 16, 32, 64};
                break;
            case 14:
                this.f29946b = new PriorityBlockingQueue();
                break;
        }
    }

    public f(AuthApiClient apiClient) {
        this.f29945a = 10;
        kotlin.jvm.internal.h.g(apiClient, "apiClient");
        this.f29946b = apiClient;
    }

    public f(C2074e c2074e) {
        this.f29945a = 9;
    }

    public f(Sa.e testsController) {
        this.f29945a = 11;
        kotlin.jvm.internal.h.g(testsController, "testsController");
        this.f29946b = testsController;
    }

    public f(coil.i iVar, x xVar) {
        this.f29945a = 17;
        this.f29946b = iVar;
    }

    public f(ArrayList arrayList) {
        this.f29945a = 25;
        this.f29946b = Collections.unmodifiableList(arrayList);
    }
}
