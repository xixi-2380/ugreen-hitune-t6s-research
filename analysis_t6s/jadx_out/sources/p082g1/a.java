package p082g1;

import Fc.f;
import Nb.o;
import Nb.r;
import Nb.s;
import Ne.d;
import Ob.i;
import Ob.j;
import Q3.l;
import Tb.b;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.ClipDescription;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import androidx.appcompat.widget.q1;
import androidx.compose.foundation.lazy.staggeredgrid.n;
import com.google.gson.Gson;
import com.jieli.lib.gif.GifError;
import com.realsil.sdk.bbpro.params.Mmi;
import com.startburst.sdk.api.IVoiceChatCallback;
import com.startburst.sdk.core.model.VoiceChatIntent;
import com.startburst.sdk.req.VcData;
import com.startburst.sdk.req.WsAsrReq;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuState;
import com.topstep.wearkit.base.connector.ConnectorState;
import io.mimi.sdk.ux.flow.g;
import io.reactivex.rxjava3.internal.operators.completable.c;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import io.reactivex.rxjava3.internal.operators.observable.g0;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.storage.m;
import kotlin.text.x;
import okio.Utf8;
import p107i.J;
import p130jd.AbstractC1924t;
import p130jd.InterfaceC1912g;
import p130jd.Z;
import p130jd.m0;
import p272wb.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements IVoiceChatCallback, s, q1, i, g, m, Ob.g, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f30455b;

    public /* synthetic */ a(Object obj, int i3) {
        this.f30454a = i3;
        this.f30455b = obj;
    }

    public static int h(int i3) {
        if (i3 < 128) {
            return 1;
        }
        int i10 = 2;
        while (true) {
            i3 >>>= 8;
            if (i3 == 0) {
                return i10;
            }
            i10++;
        }
    }

    public static int i(int i3, boolean z10) {
        return h(i3) + (z10 ? 1 : 0) + i3;
    }

    public static int j(int i3) {
        if (i3 < 31) {
            return 1;
        }
        int i10 = 2;
        while (true) {
            i3 >>>= 7;
            if (i3 == 0) {
                return i10;
            }
            i10++;
        }
    }

    @Override // com.startburst.sdk.api.IVoiceChatCallback
    public void OnAsr(int i3, boolean z10, boolean z11, String str) {
        b bVar = (b) this.f30455b;
        if (z10) {
            A3.a aVarU0 = A3.a.u0();
            VcData vcData = new VcData(0, str);
            ArrayList arrayListA = b.a(VcData.class, aVarU0.v0("key_msg_cache"));
            arrayListA.add(vcData);
            aVarU0.w0("key_msg_cache", new Gson().toJson(arrayListA));
        }
        bVar.f30461g.removeMessages(104);
        if (bVar.f30462h != bVar.f30459e) {
            bVar.c.c();
            bVar.f30462h = bVar.f30459e;
        }
        IVoiceChatCallback iVoiceChatCallback = bVar.f30457b;
        if (iVoiceChatCallback != null) {
            iVoiceChatCallback.OnAsr(i3, z10, z11, str);
        }
    }

    @Override // com.startburst.sdk.api.IVoiceChatCallback
    public void OnRespond(int i3, boolean z10, String str) {
        if (z10) {
            A3.a aVarU0 = A3.a.u0();
            VcData vcData = new VcData(1, str);
            ArrayList arrayListA = b.a(VcData.class, aVarU0.v0("key_msg_cache"));
            arrayListA.add(vcData);
            aVarU0.w0("key_msg_cache", new Gson().toJson(arrayListA));
        }
        IVoiceChatCallback iVoiceChatCallback = ((b) this.f30455b).f30457b;
        if (iVoiceChatCallback != null) {
            iVoiceChatCallback.OnRespond(i3, z10, str);
        }
    }

    @Override // com.startburst.sdk.api.IVoiceChatCallback
    public void OnSpeech(int i3, int i10, int i11, byte[] bArr) {
        Message message = new Message();
        message.obj = bArr;
        message.what = GifError.ERR_NO_IMAG_DSCR;
        ((b) this.f30455b).f30461g.sendMessage(message);
    }

    @Override // com.startburst.sdk.api.IVoiceChatCallback
    public void OnStateChange(String str, int i3) {
        IVoiceChatCallback iVoiceChatCallback = ((b) this.f30455b).f30457b;
        if (iVoiceChatCallback != null) {
            iVoiceChatCallback.OnStateChange(str, i3);
        }
    }

    @Override // io.mimi.sdk.ux.flow.g
    public void a() {
        ((io.mimi.sdk.authflow.fragment.b) this.f30455b).dismissAllowingStateLoss();
    }

    @Override // Ob.g
    public void accept(Object obj) {
        String address;
        switch (this.f30454a) {
            case 16:
                A8.a it = (A8.a) obj;
                h.g(it, "it");
                if (it.f135a == 10001) {
                    Object obj2 = it.f136b;
                    h.e(obj2, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) obj2;
                    BluetoothDevice bluetoothDeviceG = ((p034c8.e) ((n) this.f30455b).f9045b).f14163f.g();
                    if (bluetoothDeviceG != null && (address = bluetoothDeviceG.getAddress()) != null) {
                        ((SharedPreferences) ((n) this.f30455b).f9048f).edit().putString("ad2_".concat(x.s0(address, ":", "")), str).apply();
                    }
                    if (((p034c8.e) ((n) this.f30455b).f9045b).f14163f.h() == ConnectorState.CONNECTED) {
                        n nVar = (n) this.f30455b;
                        if (nVar.f9044a) {
                            BluetoothAdapter bluetoothAdapter = (BluetoothAdapter) nVar.f9047e;
                            final BluetoothDevice remoteDevice = bluetoothAdapter != null ? bluetoothAdapter.getRemoteDevice(str) : null;
                            if (remoteDevice != null) {
                                n nVar2 = (n) this.f30455b;
                                final com.google.common.reflect.x xVar = (com.google.common.reflect.x) nVar2.f9049g;
                                final boolean z10 = ((p034c8.e) nVar2.f9045b).f14173r.f1340e;
                                xVar.getClass();
                                Ne.b bVar = d.f3853a;
                                bVar.o((String) xVar.c);
                                bVar.l("createBond (%s) ensure:%b", remoteDevice.getAddress(), Boolean.valueOf(z10));
                                nVar2.f9050h = new io.reactivex.rxjava3.internal.operators.completable.a(new c(new j() { // from class: Q8.a
                                    @Override // Ob.j
                                    public final Object get() {
                                        com.google.common.reflect.x this$0 = xVar;
                                        kotlin.jvm.internal.h.g(this$0, "this$0");
                                        Context context = (Context) this$0.f22065b;
                                        kotlin.jvm.internal.h.g(context, "context");
                                        int i3 = Build.VERSION.SDK_INT;
                                        BluetoothDevice bluetoothDevice = remoteDevice;
                                        io.reactivex.rxjava3.internal.operators.completable.d dVar = io.reactivex.rxjava3.internal.operators.completable.d.f32758a;
                                        if (i3 < 31 || T4.c.a(context, "android.permission.BLUETOOTH_CONNECT") == 0) {
                                            if (bluetoothDevice.getBondState() == 12) {
                                                return z10 ? new io.reactivex.rxjava3.internal.operators.single.e(new O8.e(new C1869c(new F8.d(1, this$0, bluetoothDevice), 1).r(o.s(5L, TimeUnit.SECONDS, io.reactivex.rxjava3.schedulers.e.f33111b)), 1), new E8.e(3, this$0, bluetoothDevice)) : dVar;
                                            }
                                            return this$0.i(bluetoothDevice);
                                        }
                                        Ne.b bVar2 = Ne.d.f3853a;
                                        bVar2.o((String) this$0.c);
                                        bVar2.e("createBond(%s) skip:no permission", bluetoothDevice.getAddress());
                                        return dVar;
                                    }
                                }, 1), io.reactivex.rxjava3.internal.functions.c.f32735f, 3).f();
                            }
                        }
                    }
                }
                break;
            default:
                p210q8.b it2 = (p210q8.b) obj;
                h.g(it2, "it");
                ((Function1) this.f30455b).invoke(Integer.valueOf(it2.f37431b));
                break;
        }
    }

    @Override // io.mimi.sdk.ux.flow.g
    public void b() {
        ((io.mimi.sdk.authflow.fragment.b) this.f30455b).dismissAllowingStateLoss();
    }

    @Override // p272wb.e
    public void c(Canvas canvas) {
        e[] eVarArr = (e[]) this.f30455b;
        for (int i3 = 0; i3 < 3; i3++) {
            eVarArr[i3].c(canvas);
        }
    }

    public int d(byte[] bArr, int i3, int i10, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        if (i10 < 0) {
            return 0;
        }
        byte[] bArr2 = new byte[72];
        int i11 = i10;
        int i12 = 0;
        while (i11 > 0) {
            int iMin = Math.min(54, i11);
            byte[] bArr3 = (byte[]) this.f30455b;
            int i13 = i12 + iMin;
            int i14 = i13 - 2;
            int i15 = 0;
            int i16 = i12;
            while (i16 < i14) {
                byte b10 = bArr[i16];
                int i17 = i16 + 2;
                int i18 = bArr[i16 + 1] & 255;
                i16 += 3;
                byte b11 = bArr[i17];
                bArr2[i15] = bArr3[(b10 >>> 2) & 63];
                bArr2[i15 + 1] = bArr3[((b10 << 4) | (i18 >>> 4)) & 63];
                int i19 = i15 + 3;
                bArr2[i15 + 2] = bArr3[((i18 << 2) | ((b11 & 255) >>> 6)) & 63];
                i15 += 4;
                bArr2[i19] = bArr3[b11 & Utf8.REPLACEMENT_BYTE];
            }
            int i20 = iMin - (i16 - i12);
            if (i20 == 1) {
                int i21 = bArr[i16] & 255;
                bArr2[i15] = bArr3[(i21 >>> 2) & 63];
                bArr2[i15 + 1] = bArr3[(i21 << 4) & 63];
                int i22 = i15 + 3;
                bArr2[i15 + 2] = 61;
                i15 += 4;
                bArr2[i22] = 61;
            } else if (i20 == 2) {
                int i23 = i16 + 1;
                int i24 = bArr[i16] & 255;
                int i25 = bArr[i23] & 255;
                bArr2[i15] = bArr3[(i24 >>> 2) & 63];
                bArr2[i15 + 1] = bArr3[((i24 << 4) | (i25 >>> 4)) & 63];
                int i26 = i15 + 3;
                bArr2[i15 + 2] = bArr3[(i25 << 2) & 63];
                i15 += 4;
                bArr2[i26] = 61;
            }
            byteArrayOutputStream.write(bArr2, 0, i15);
            i11 -= iMin;
            i12 = i13;
        }
        return ((i10 + 2) / 3) * 4;
    }

    public com.ugreen.unisdk.h6magic.custom.ota.e e(kotlin.reflect.jvm.internal.impl.name.b classId, f jvmMetadataVersion) {
        p224rc.b bVarP;
        h.g(classId, "classId");
        h.g(jvmMetadataVersion, "jvmMetadataVersion");
        String strR0 = x.r0('.', classId.f34442b.b(), '$');
        kotlin.reflect.jvm.internal.impl.name.c cVar = classId.f34441a;
        if (!cVar.d()) {
            strR0 = cVar + '.' + strR0;
        }
        Class clsF0 = J.c.f0((ClassLoader) this.f30455b, strR0);
        if (clsF0 == null || (bVarP = l.p(clsF0)) == null) {
            return null;
        }
        return new com.ugreen.unisdk.h6magic.custom.ota.e(bVarP, 16);
    }

    public Z f() {
        return new Z((ByteArrayOutputStream) this.f30455b, 10);
    }

    public m0 g() {
        return new m0((ByteArrayOutputStream) this.f30455b, 10);
    }

    public void k(int i3) throws IOException {
        ((ByteArrayOutputStream) this.f30455b).write(i3);
    }

    @Override // Nb.s
    public r l(o oVar) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Nb.x xVar = (Nb.x) ((D1.e) this.f30455b).f801b;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(xVar, "scheduler is null");
        return new g0(oVar, xVar).k(new p045d6.h(8));
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.m
    public void lock() {
        ((ReentrantLock) this.f30455b).lock();
    }

    public void m(byte[] bArr, int i3, int i10) throws IOException {
        ((ByteArrayOutputStream) this.f30455b).write(bArr, i3, i10);
    }

    public void n(int i3) throws IOException {
        if (i3 < 128) {
            k(i3);
            return;
        }
        int i10 = 5;
        byte[] bArr = new byte[5];
        while (true) {
            int i11 = i10 - 1;
            bArr[i11] = (byte) i3;
            i3 >>>= 8;
            if (i3 == 0) {
                int i12 = i10 - 2;
                bArr[i12] = (byte) ((5 - i11) | 128);
                m(bArr, i12, 6 - i11);
                return;
            }
            i10 = i11;
        }
    }

    public void o(InterfaceC1912g[] interfaceC1912gArr) {
        for (InterfaceC1912g interfaceC1912g : interfaceC1912gArr) {
            interfaceC1912g.e().i(this, true);
        }
    }

    @Override // com.startburst.sdk.api.IVoiceChatCallback
    public void onAudioFileSave(String str) {
        IVoiceChatCallback iVoiceChatCallback = ((b) this.f30455b).f30457b;
        if (iVoiceChatCallback != null) {
            iVoiceChatCallback.onAudioFileSave(str);
        }
    }

    @Override // com.startburst.sdk.api.IVoiceChatCallback
    public void onError(int i3, String str) {
        b bVar = (b) this.f30455b;
        IVoiceChatCallback iVoiceChatCallback = bVar.f30457b;
        if (iVoiceChatCallback != null) {
            iVoiceChatCallback.onError(i3, str);
            bVar.f30457b.OnStateChange(WsAsrReq.TYPE_STOP, bVar.f30459e);
        }
        Me.c.a().d();
    }

    @Override // com.startburst.sdk.api.IVoiceChatCallback
    public void onIntensityData(int i3, float[][] fArr) {
        IVoiceChatCallback iVoiceChatCallback = ((b) this.f30455b).f30457b;
        if (iVoiceChatCallback != null) {
            iVoiceChatCallback.onIntensityData(i3, fArr);
        }
    }

    @Override // com.startburst.sdk.api.IVoiceChatCallback
    public void onOpen() {
        IVoiceChatCallback iVoiceChatCallback = ((b) this.f30455b).f30457b;
        if (iVoiceChatCallback != null) {
            iVoiceChatCallback.onOpen();
        }
    }

    @Override // com.startburst.sdk.api.IVoiceChatCallback
    public void onTtsSampleRate(int i3, int i10) {
        ((b) this.f30455b).f30463i.put(Integer.valueOf(i3), Integer.valueOf(i10));
    }

    public void p(int i3, byte[] bArr, boolean z10) throws IOException {
        s(i3, z10);
        n(bArr.length);
        m(bArr, 0, bArr.length);
    }

    public void q(int i3, boolean z10, InterfaceC1912g[] interfaceC1912gArr) throws IOException {
        s(i3, z10);
        k(128);
        o(interfaceC1912gArr);
        k(0);
        k(0);
    }

    public void r(int i3, int i10) throws IOException {
        if (i10 < 31) {
            k(i3 | i10);
            return;
        }
        byte[] bArr = new byte[6];
        int i11 = 5;
        bArr[5] = (byte) (i10 & 127);
        while (i10 > 127) {
            i10 >>>= 7;
            i11--;
            bArr[i11] = (byte) ((i10 & 127) | 128);
        }
        int i12 = i11 - 1;
        bArr[i12] = (byte) (i3 | 31);
        m(bArr, i12, 6 - i12);
    }

    public void s(int i3, boolean z10) throws IOException {
        if (z10) {
            k(i3);
        }
    }

    public void t(AbstractC1924t abstractC1924t) {
        abstractC1924t.i(this, true);
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        switch (this.f30454a) {
            case 3:
                return ((UUID) ((p113i6.c) obj).f31080a).equals((UUID) this.f30455b);
            default:
                com.topstep.wearkit.base.download.e it = (com.topstep.wearkit.base.download.e) obj;
                h.g(it, "it");
                int i3 = it.f26959a;
                p210q8.i iVar = (p210q8.i) this.f30455b;
                Object obj2 = iVar.f37451f.f33124a.get();
                p210q8.b bVar = (p210q8.b) ((NotificationLite.isComplete(obj2) || NotificationLite.isError(obj2)) ? null : NotificationLite.getValue(obj2));
                FcDfuManager$DfuState fcDfuManager$DfuState = bVar != null ? bVar.f37430a : null;
                FcDfuManager$DfuState fcDfuManager$DfuState2 = FcDfuManager$DfuState.DFU_ING;
                if (fcDfuManager$DfuState == fcDfuManager$DfuState2) {
                    iVar.f37451f.onNext(new p210q8.b(fcDfuManager$DfuState2, i3));
                }
                return i3 == 100 && h.b(it.f26960b, Boolean.TRUE);
        }
    }

    public void u(AbstractC1924t[] abstractC1924tArr) {
        for (AbstractC1924t abstractC1924t : abstractC1924tArr) {
            abstractC1924t.i(this, true);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.m
    public void unlock() {
        ((ReentrantLock) this.f30455b).unlock();
    }

    public a(int i3) {
        this.f30454a = i3;
        switch (i3) {
            case 17:
                this.f30455b = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, 81, 82, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_RELEASE, Mmi.AU_MMI_DEV_FACTORY_RESET_TO_DEFAULT, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_NFC_DETECT, Mmi.AU_MMI_AUDIO_EFFECT_NEXT, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_AUDIO_PASS_THROUGH, Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE, Mmi.AU_MMI_OUTPUT_INDICATION_1, Mmi.AU_MMI_OUTPUT_INDICATION_2, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_MIC_SWITCH, Mmi.AU_MMI_AUDIO_EQ_SWITCH, Mmi.AU_MMI_FORCE_ENTER_PAIR_MODE, Mmi.AU_MMI_LED2_SWITCH, 110, Mmi.AU_MMI_RESET_TO_UNINITIAL_STATE_BY_SPP, 112, Mmi.AU_MMI_RWS_LINKBACK, Mmi.AU_MMI_RWS_CANCEL_PAIRING, Mmi.AU_MMI_RWS_DISCONNECT, Mmi.AU_MMI_RWS_SWITCH_CHANNEL, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, Mmi.AU_MMI_RWS_RESET_TO_DEFAULT, Mmi.AU_MMI_RWS_POWER_OFF, Mmi.AU_MMI_RWS_TO_SPK1_EXIT_SNIFF, Mmi.AU_MMI_RWS_SYNC_RINGTONE, Mmi.AU_MMI_ENTER_PAIRING_MODE_LONG_PRESS, 48, 49, Mmi.AU_MMI_AV_PLAY_PAUSE, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMAU_MMI_AV_FWD, Mmi.AU_MMI_AV_BWD, Mmi.AU_MMI_AV_FASTFORWARD, Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_AV_EQ_MODE_UP, Mmi.AU_MMI_AV_EQ_MODE_DOWN, 43, 47};
                byte[] bArr = new byte[128];
                int i10 = 0;
                for (int i11 = 0; i11 < 128; i11++) {
                    bArr[i11] = -1;
                }
                while (true) {
                    byte[] bArr2 = (byte[]) this.f30455b;
                    if (i10 < bArr2.length) {
                        bArr[bArr2[i10]] = (byte) i10;
                        i10++;
                    }
                    break;
                }
                break;
            default:
                this.f30455b = new p189p.f();
                break;
        }
    }

    public a(Sa.e testsController) {
        this.f30454a = 8;
        h.g(testsController, "testsController");
        this.f30455b = testsController;
    }

    public a(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f30454a = 13;
        if (Build.VERSION.SDK_INT >= 25) {
            this.f30455b = new p190p0.e(uri, clipDescription, uri2);
        } else {
            this.f30455b = new J(7, uri, clipDescription, uri2);
        }
    }

    @Override // com.startburst.sdk.api.IVoiceChatCallback
    public void onIntent(VoiceChatIntent voiceChatIntent, int i3, String str) {
    }
}
