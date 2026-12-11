package com.topstep.fitcloud.sdk.v2.features.builtin.preview;

import Nb.AbstractC0241a;
import Nb.y;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.quick.qt.analytics.pro.j;
import com.startburst.sdk.req.WsAsrReq;
import com.ugreen.unisdk.h6magic.utlis.f;
import io.reactivex.rxjava3.disposables.b;
import io.reactivex.rxjava3.internal.observers.ConsumerSingleObserver;
import io.reactivex.rxjava3.internal.operators.observable.C1875i;
import io.reactivex.rxjava3.internal.operators.observable.J;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.p;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import p034c8.e;
import p045d6.m;
import p045d6.n;
import p045d6.x;
import p080g.a;
import p235s8.c;
import p271w8.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@a
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001;B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u001a\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00190\u0016*\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\"\u001a\u00020\n2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\n¢\u0006\u0004\b$\u0010%J#\u0010)\u001a\u00020\n2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\n0&H\u0007¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\n¢\u0006\u0004\b+\u0010%J\u000f\u0010,\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010/R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00102R\u0018\u00104\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0018\u00105\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00107\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00102R\u0014\u00108\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b8\u00109¨\u0006<"}, d2 = {"Lcom/topstep/fitcloud/sdk/v2/features/builtin/preview/PreviewFeature;", "", "Landroid/content/Context;", j.al, "Lc8/e;", "connector", "Ls8/c;", "configFeature", "<init>", "(Landroid/content/Context;Lc8/e;Ls8/c;)V", "Lkotlin/m;", "start", "(Landroid/content/Context;)V", "", "bytes", "writeData", "([B)V", "", "sliceSize", "writeDataSlice", "([BI)V", "n", "", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "splitIntoNLists", "([BI)Ljava/util/List;", "LNb/a;", "sendData", "([B)LNb/a;", "byteArray", "Landroid/graphics/Bitmap;", "bitmap", "setCurrentPreviewBytesArray", "([BLandroid/graphics/Bitmap;)V", "clear", "()V", "Lkotlin/Function1;", "", "doIt", "init", "(Lkotlin/jvm/functions/Function1;)V", WsAsrReq.TYPE_STOP, "release", "Landroid/content/Context;", "Lc8/e;", "Ls8/c;", "Lio/reactivex/rxjava3/disposables/b;", "startDisposable", "Lio/reactivex/rxjava3/disposables/b;", "sendDisposable", "writeDataDisposable", "currentBytesArray", "[B", "connectStateDisposable", "MAX_RETRIES", "I", "Companion", "w8/a", "sdk-fitcloud_release"}, k = 1, mv = {1, 8, 0})
public final class PreviewFeature {
    public static final p271w8.a Companion = new p271w8.a();
    private static final String TAG = "Fc#PreviewImpl feat";
    private final int MAX_RETRIES;
    private final c configFeature;
    private final b connectStateDisposable;
    private final e connector;
    private final Context context;
    private byte[] currentBytesArray;
    private volatile b sendDisposable;
    private volatile b startDisposable;
    private volatile b writeDataDisposable;

    public PreviewFeature(Context context, e connector, c configFeature) {
        h.g(context, "context");
        h.g(connector, "connector");
        h.g(configFeature, "configFeature");
        this.context = context;
        this.connector = connector;
        this.configFeature = configFeature;
        this.connectStateDisposable = new C1875i(connector.f14163f.f3446n.k(p271w8.b.f38195b), 1).n(new f(this, 24), p271w8.c.f38199b, io.reactivex.rxjava3.internal.functions.c.c);
        this.MAX_RETRIES = 3;
    }

    @SuppressLint({"CheckResult"})
    private final AbstractC0241a sendData(byte[] bytes) {
        p115i8.b bVar = this.connector.f14163f.f3454v;
        if (bVar == null) {
            return new io.reactivex.rxjava3.internal.operators.completable.c(new BleDisconnectedException(), 2);
        }
        x xVar = bVar.f31127a;
        int i3 = bVar.c;
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        if (bytes.length <= i3) {
            return new io.reactivex.rxjava3.internal.operators.completable.a(new io.reactivex.rxjava3.internal.operators.completable.c(new io.reactivex.rxjava3.internal.operators.single.c(xVar.d(bytes, d.c).g(100000L, TimeUnit.MILLISECONDS), p271w8.c.c, 6), 5).d(new z(23, this, ref$IntRef)), io.reactivex.rxjava3.internal.functions.c.f32735f, 3);
        }
        n nVar = (n) xVar.c.get();
        nVar.f30066h = bytes;
        UUID uuid = d.c;
        y yVarA = nVar.f30061b.a();
        int i10 = 0;
        m mVar = new m(i10, uuid);
        yVarA.getClass();
        nVar.f30062d = new io.reactivex.rxjava3.internal.operators.single.d(yVarA, mVar, i10);
        nVar.f30063e = new A3.e(i3, 8);
        return new J(nVar.a());
    }

    public static /* synthetic */ void setCurrentPreviewBytesArray$default(PreviewFeature previewFeature, byte[] bArr, Bitmap bitmap, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            bArr = null;
        }
        if ((i3 & 2) != 0) {
            bitmap = null;
        }
        previewFeature.setCurrentPreviewBytesArray(bArr, bitmap);
    }

    private final List<ArrayList<Byte>> splitIntoNLists(byte[] bArr, int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException("Number of parts (n) must be greater than 0");
        }
        ArrayList arrayList = new ArrayList();
        int length = bArr.length / i3;
        int length2 = bArr.length % i3;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i3) {
            int i12 = (i10 < length2 ? length + 1 : length) + i11;
            arrayList.add(new ArrayList(p.O0(p.m0(i11, i12, bArr))));
            i10++;
            i11 = i12;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void start(Context context) {
        b bVar = this.startDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        p115i8.b bVar2 = this.connector.f14163f.f3454v;
        if (bVar2 == null) {
            Ne.b bVar3 = Ne.d.f3853a;
            bVar3.o(TAG);
            bVar3.l("connection is null", new Object[0]);
            return;
        }
        y yVarA = bVar2.f31127a.a();
        p271w8.b bVar4 = p271w8.b.c;
        yVarA.getClass();
        io.reactivex.rxjava3.internal.operators.single.d dVarD = new io.reactivex.rxjava3.internal.operators.single.d(yVarA, bVar4, 0).d(p271w8.b.f38196d);
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new p107i.J(this, bVar2, context), p271w8.c.f38200d);
        dVarD.e(consumerSingleObserver);
        this.startDisposable = consumerSingleObserver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeData(byte[] bytes) {
        p115i8.b bVar = this.connector.f14163f.f3454v;
        if (bVar == null) {
            return;
        }
        Ne.b bVar2 = Ne.d.f3853a;
        StringBuilder sbM = androidx.media3.common.d.m(bVar2, TAG, "writeData: connection.mtuMaxBatchSize === ");
        sbM.append(bVar.c);
        bVar2.e(sbM.toString(), new Object[0]);
        ArrayList arrayListW0 = s.w0(p.O0(bytes), bVar.c - 1);
        int i3 = 0;
        int size = 0;
        for (Object obj : arrayListW0) {
            int i10 = i3 + 1;
            if (i3 < 0) {
                t.g0();
                throw null;
            }
            List list = (List) obj;
            b bVar3 = this.writeDataDisposable;
            if (bVar3 == null || !bVar3.isDisposed()) {
                size += list.size();
                int length = (size * 100) / bytes.length;
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                if (i3 == t.a0(arrayListW0)) {
                    arrayList.add((byte) 1);
                    arrayList.add(Byte.valueOf((byte) (bytes.length >> 8)));
                    arrayList.add(Byte.valueOf((byte) bytes.length));
                    arrayList.add((byte) 0);
                } else {
                    arrayList.add((byte) 1);
                }
                sendData(s.a1(arrayList)).f();
            }
            i3 = i10;
        }
    }

    private final void writeDataSlice(byte[] bytes, int sliceSize) {
        p115i8.b bVar = this.connector.f14163f.f3454v;
        if (bVar == null) {
            return;
        }
        if (sliceSize == 1) {
            sendData(p.G0((byte) 0, p.G0((byte) bytes.length, p.G0((byte) (bytes.length >> 8), p.G0((byte) 0, bytes))))).f();
            return;
        }
        Ne.b bVar2 = Ne.d.f3853a;
        StringBuilder sbM = androidx.media3.common.d.m(bVar2, TAG, "writeData: connection.mtuMaxBatchSize === ");
        sbM.append(bVar.c);
        bVar2.e(sbM.toString(), new Object[0]);
        List<ArrayList<Byte>> listSplitIntoNLists = splitIntoNLists(bytes, sliceSize);
        int i3 = 0;
        for (Object obj : listSplitIntoNLists) {
            int i10 = i3 + 1;
            if (i3 < 0) {
                t.g0();
                throw null;
            }
            ArrayList arrayList = (ArrayList) obj;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            if (i3 == t.a0(listSplitIntoNLists)) {
                arrayList2.add(Byte.valueOf((byte) i3));
                arrayList2.add(Byte.valueOf((byte) (arrayList.size() >> 8)));
                arrayList2.add(Byte.valueOf((byte) arrayList.size()));
                arrayList2.add((byte) 0);
            } else {
                arrayList2.add((byte) 1);
            }
            sendData(s.a1(arrayList2)).f();
            i3 = i10;
        }
    }

    public final void clear() {
        Ne.b bVar = Ne.d.f3853a;
        bVar.o(TAG);
        bVar.e("clear", new Object[0]);
        this.currentBytesArray = null;
        StringBuilder sbM = androidx.media3.common.d.m(bVar, TAG, "currentBytesArray == null ; ");
        sbM.append(this.currentBytesArray == null);
        bVar.e(sbM.toString(), new Object[0]);
        b bVar2 = this.startDisposable;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        b bVar3 = this.sendDisposable;
        if (bVar3 != null) {
            bVar3.dispose();
        }
        b bVar4 = this.writeDataDisposable;
        if (bVar4 != null) {
            bVar4.dispose();
        }
        stop();
    }

    @SuppressLint({"CheckResult"})
    public final void init(Function1 doIt) {
        h.g(doIt, "doIt");
        start(this.context);
    }

    public void release() {
        Ne.b bVar = Ne.d.f3853a;
        bVar.o(TAG);
        bVar.e("release", new Object[0]);
        this.connectStateDisposable.dispose();
        b bVar2 = this.startDisposable;
        if (bVar2 != null) {
            bVar2.dispose();
        }
    }

    public final void setCurrentPreviewBytesArray(byte[] byteArray, Bitmap bitmap) {
        this.currentBytesArray = byteArray;
    }

    public final void stop() {
        b bVar = this.startDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        b bVar2 = this.sendDisposable;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        b bVar3 = this.writeDataDisposable;
        if (bVar3 != null) {
            bVar3.dispose();
        }
    }
}
