package R5;

import D0.c;
import E8.k;
import Lc.n;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.provider.Settings;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.vector.e;
import androidx.compose.ui.platform.N;
import androidx.compose.ui.text.A;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.input.w;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.H;
import com.baidu.platform.comapi.UIMsg;
import com.jieli.jl_rcsp.BuildConfig;
import com.jmesh.blebase.bluetooth.broadcast.UgBroadcastData$DeviceColor;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.base.g;
import com.ugreen.common.l;
import com.ugreen.iot.R;
import com.ugreen.rnmodule.ear.model.ApiNoiseImageItem;
import com.ugreen.rnmodule.ear.model.ApiNoiseLanguageItem;
import com.ugreen.rnmodule.ear.model.ApiWhiteNoiseDto;
import io.mimi.sdk.profile.personalized.MimiPlayerView;
import io.reactivex.rxjava3.internal.operators.observable.C1876j;
import io.reactivex.rxjava3.internal.operators.observable.J;
import java.io.Closeable;
import java.lang.reflect.Array;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.E;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.F;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.U;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.d;
import kotlin.text.q;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.reactive.Mode;
import okhttp3.internal.CommonHttpUrl;
import org.json.JSONArray;
import org.json.JSONObject;
import p130jd.C1922q;
import p152lc.i;
import p201pc.AbstractC2180m;
import p201pc.AbstractC2181n;
import p201pc.P;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f4493a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static e f4494b;

    public static final f A(w wVar, int i3) {
        f fVar = wVar.f12344a;
        long j = wVar.f12345b;
        return fVar.subSequence(Math.max(0, A.f(j) - i3), A.f(j));
    }

    public static boolean B(int[] iArr, int[] iArr2) {
        for (int i3 = 6; i3 >= 0; i3--) {
            int i10 = iArr[i3] ^ Integer.MIN_VALUE;
            int i11 = Integer.MIN_VALUE ^ iArr2[i3];
            if (i10 < i11) {
                return false;
            }
            if (i10 > i11) {
                return true;
            }
        }
        return true;
    }

    public static final boolean C(BluetoothAdapter bluetoothAdapter) {
        h.g(bluetoothAdapter, "<this>");
        return Build.VERSION.SDK_INT >= 33 && bluetoothAdapter.getProfileConnectionState(22) == 2;
    }

    public static boolean D(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i3 = 1; i3 < 7; i3++) {
            if (iArr[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    public static final boolean E(AudioManager audioManager) {
        AudioDeviceInfo[] devices = audioManager.getDevices(2);
        h.f(devices, "getDevices(AudioManager.GET_DEVICES_OUTPUTS)");
        ArrayList arrayList = new ArrayList(devices.length);
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            arrayList.add(Integer.valueOf(audioDeviceInfo.getType()));
        }
        if (arrayList.contains(3) || arrayList.contains(4)) {
            return true;
        }
        return Build.VERSION.SDK_INT >= 26 ? arrayList.contains(22) : false;
    }

    public static boolean F(byte[] bArr) {
        Integer numValueOf = bArr.length <= 16 ? null : Integer.valueOf(bArr[16] & 255);
        if (numValueOf == null) {
            boolean z10 = l.f27667a;
            Log.d("UgBroadcastParser", "WS20003 广播缺少 Byte16 角色字段(size=" + bArr.length + ")，忽略该广播");
            return false;
        }
        boolean z11 = numValueOf.intValue() == 0 || numValueOf.intValue() == 1 || numValueOf.intValue() == 3;
        String str = String.format("0x%02X", Arrays.copyOf(new Object[]{numValueOf}, 1));
        boolean z12 = l.f27667a;
        Log.i("UgBroadcastParser", "WS20003 角色是否空闲: " + z11 + "，role=" + str);
        return z11;
    }

    public static boolean G(int[] iArr) {
        for (int i3 = 0; i3 < 7; i3++) {
            if (iArr[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    public static int H(int i3, int... iArr) {
        for (int i10 : iArr) {
            i3 = Math.max(i3, i10);
        }
        return i3;
    }

    public static void I(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((long) iArr2[0]) & 4294967295L;
        long j2 = ((long) iArr2[1]) & 4294967295L;
        long j3 = ((long) iArr2[2]) & 4294967295L;
        long j9 = ((long) iArr2[3]) & 4294967295L;
        long j10 = ((long) iArr2[4]) & 4294967295L;
        long j11 = ((long) iArr2[5]) & 4294967295L;
        long j12 = ((long) iArr2[6]) & 4294967295L;
        long j13 = ((long) iArr[0]) & 4294967295L;
        long j14 = j13 * j;
        iArr3[0] = (int) j14;
        long j15 = (j13 * j2) + (j14 >>> 32);
        iArr3[1] = (int) j15;
        long j16 = (j13 * j3) + (j15 >>> 32);
        iArr3[2] = (int) j16;
        long j17 = (j13 * j9) + (j16 >>> 32);
        iArr3[3] = (int) j17;
        long j18 = (j13 * j10) + (j17 >>> 32);
        iArr3[4] = (int) j18;
        long j19 = (j13 * j11) + (j18 >>> 32);
        iArr3[5] = (int) j19;
        long j20 = (j13 * j12) + (j19 >>> 32);
        iArr3[6] = (int) j20;
        iArr3[7] = (int) (j20 >>> 32);
        int i3 = 1;
        for (int i10 = 7; i3 < i10; i10 = 7) {
            long j21 = ((long) iArr[i3]) & 4294967295L;
            long j22 = (j21 * j) + (((long) iArr3[i3]) & 4294967295L);
            iArr3[i3] = (int) j22;
            int i11 = i3 + 1;
            long j23 = j10;
            long j24 = (j21 * j2) + (((long) iArr3[i11]) & 4294967295L) + (j22 >>> 32);
            iArr3[i11] = (int) j24;
            int i12 = i3 + 2;
            long j25 = (j21 * j3) + (((long) iArr3[i12]) & 4294967295L) + (j24 >>> 32);
            iArr3[i12] = (int) j25;
            int i13 = i3 + 3;
            long j26 = (j21 * j9) + (((long) iArr3[i13]) & 4294967295L) + (j25 >>> 32);
            iArr3[i13] = (int) j26;
            int i14 = i3 + 4;
            long j27 = (j21 * j23) + (((long) iArr3[i14]) & 4294967295L) + (j26 >>> 32);
            iArr3[i14] = (int) j27;
            int i15 = i3 + 5;
            long j28 = (j21 * j11) + (((long) iArr3[i15]) & 4294967295L) + (j27 >>> 32);
            iArr3[i15] = (int) j28;
            int i16 = i3 + 6;
            long j29 = (j21 * j12) + (((long) iArr3[i16]) & 4294967295L) + (j28 >>> 32);
            iArr3[i16] = (int) j29;
            iArr3[i3 + 7] = (int) (j29 >>> 32);
            i3 = i11;
            j10 = j23;
        }
    }

    public static int J(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((long) iArr2[0]) & 4294967295L;
        long j2 = ((long) iArr2[1]) & 4294967295L;
        long j3 = ((long) iArr2[2]) & 4294967295L;
        long j9 = ((long) iArr2[3]) & 4294967295L;
        long j10 = ((long) iArr2[4]) & 4294967295L;
        long j11 = ((long) iArr2[5]) & 4294967295L;
        long j12 = ((long) iArr2[6]) & 4294967295L;
        long j13 = 0;
        int i3 = 0;
        while (i3 < 7) {
            long j14 = j12;
            long j15 = ((long) iArr[i3]) & 4294967295L;
            long j16 = (((long) iArr3[i3]) & 4294967295L) + (j15 * j);
            iArr3[i3] = (int) j16;
            int i10 = i3 + 1;
            long j17 = (j15 * j2) + (((long) iArr3[i10]) & 4294967295L) + (j16 >>> 32);
            iArr3[i10] = (int) j17;
            int i11 = i3 + 2;
            long j18 = (j15 * j3) + (((long) iArr3[i11]) & 4294967295L) + (j17 >>> 32);
            int i12 = i3;
            iArr3[i11] = (int) j18;
            int i13 = i12 + 3;
            long j19 = (j15 * j9) + (((long) iArr3[i13]) & 4294967295L) + (j18 >>> 32);
            iArr3[i13] = (int) j19;
            int i14 = i12 + 4;
            long j20 = (j15 * j10) + (((long) iArr3[i14]) & 4294967295L) + (j19 >>> 32);
            iArr3[i14] = (int) j20;
            int i15 = i12 + 5;
            long j21 = (j15 * j11) + (((long) iArr3[i15]) & 4294967295L) + (j20 >>> 32);
            iArr3[i15] = (int) j21;
            int i16 = i12 + 6;
            long j22 = (j15 * j14) + (((long) iArr3[i16]) & 4294967295L) + (j21 >>> 32);
            iArr3[i16] = (int) j22;
            int i17 = i12 + 7;
            long j23 = (j22 >>> 32) + (((long) iArr3[i17]) & 4294967295L) + j13;
            iArr3[i17] = (int) j23;
            j13 = j23 >>> 32;
            i3 = i10;
            j12 = j14;
        }
        return (int) j13;
    }

    public static void K(g gVar, p015b1.a binding, Object item, int i3, List payloads, com.ugreen.common.base.a holder) {
        h.g(binding, "binding");
        h.g(item, "item");
        h.g(payloads, "payloads");
        h.g(holder, "holder");
        gVar.c(binding, item, i3, holder);
    }

    public static void L(InputConnection inputConnection, EditorInfo editorInfo, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static UgBroadcastData$DeviceColor M(int i3, byte[] bArr) {
        if (i3 != 2 || bArr.length <= 14) {
            return null;
        }
        int i10 = bArr[14] & 255;
        UgBroadcastData$DeviceColor.Companion.getClass();
        if (i10 == 0) {
            return UgBroadcastData$DeviceColor.UNKNOWN;
        }
        if (i10 == 1) {
            return UgBroadcastData$DeviceColor.WHITE;
        }
        if (i10 == 2) {
            return UgBroadcastData$DeviceColor.BLACK;
        }
        if (i10 == 3) {
            return UgBroadcastData$DeviceColor.GRAY;
        }
        if (i10 == 4) {
            return UgBroadcastData$DeviceColor.PINK;
        }
        if (i10 == 5) {
            return UgBroadcastData$DeviceColor.RED;
        }
        if (i10 == 6) {
            return UgBroadcastData$DeviceColor.ORANGE;
        }
        if (i10 == 7) {
            return UgBroadcastData$DeviceColor.YELLOW;
        }
        if (i10 == 8) {
            return UgBroadcastData$DeviceColor.GREEN;
        }
        if (i10 == 9) {
            return UgBroadcastData$DeviceColor.CYAN;
        }
        if (i10 == 10) {
            return UgBroadcastData$DeviceColor.BLUE;
        }
        if (i10 == 11) {
            return UgBroadcastData$DeviceColor.PURPLE;
        }
        if (i10 == 12) {
            return UgBroadcastData$DeviceColor.GOLD;
        }
        if (i10 == 13) {
            return UgBroadcastData$DeviceColor.SILVER;
        }
        if (i10 == 14) {
            return UgBroadcastData$DeviceColor.BROWN;
        }
        return (15 > i10 || i10 >= 256) ? UgBroadcastData$DeviceColor.UNKNOWN : UgBroadcastData$DeviceColor.RESERVED;
    }

    public static String N(int i3) {
        switch (i3) {
            case 257:
                return "PROGRESS_ORIGIN";
            case 258:
                return "PROGRESS_IMAGE_ACTIVE_SUCCESS";
            case 259:
                return "PROGRESS_ABORTED";
            case 260:
                return "PROGRESS_PROCESSING_ERROR";
            case 261:
                return "PROGRESS_COMPLETED";
            default:
                switch (i3) {
                    case 513:
                        return "PROGRESS_INITIALIZE";
                    case 514:
                        return "PROGRESS_STARTED";
                    case 515:
                        return "PROGRESS_SCAN_REMOTE";
                    case 516:
                        return "PROGRESS_CONNECT_REMOTE";
                    case 517:
                        return "PROGRESS_PREPARE_OTA_ENVIRONMENT";
                    case 518:
                        return "PROGRESS_REMOTE_ENTER_OTA";
                    case 519:
                        return "PROGRESS_SCAN_OTA_REMOTE";
                    case 520:
                        return "PROGRESS_CONNECT_OTA_REMOTE";
                    case 521:
                        return "PROGRESS_START_DFU_PROCESS";
                    case 522:
                        return "PROGRESS_HAND_OVER_PROCESSING";
                    case UIMsg.MsgDefine.MSG_COMMON_ENGINE /* 523 */:
                        return "PROGRESS_PENDING_ACTIVE_IMAGE";
                    case 524:
                        return "PROGRESS_ACTIVE_IMAGE_AND_RESET";
                    case UIMsg.MsgDefine.MSG_MSG_CENTER /* 525 */:
                        return "PROGRESS_ABORT_PROCESSING";
                    case 526:
                        return "PROGRESS_DOWNLOAD_FIRMWARE";
                    case BuildConfig.VERSION_CODE /* 527 */:
                        return "PROGRESS_SCAN_SECONDARY_BUD";
                    default:
                        return String.format("Unknown: 0x%04X", Integer.valueOf(i3));
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008f  */
    public static final AbstractC2037w O(AbstractC2037w abstractC2037w, ArrayList arrayList) {
        F f10;
        abstractC2037w.p().size();
        arrayList.size();
        ArrayList arrayList2 = new ArrayList(u.h0(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Rc.e eVar = (Rc.e) it.next();
            eVar.getClass();
            AbstractC2037w abstractC2037w2 = eVar.c;
            AbstractC2037w abstractC2037w3 = eVar.f4597b;
            Q q3 = eVar.f4596a;
            d.f34851a.b(abstractC2037w3, abstractC2037w2);
            if (h.b(abstractC2037w3, abstractC2037w2)) {
                f10 = new F(abstractC2037w3);
            } else {
                Variance varianceF = q3.F();
                Variance variance = Variance.IN_VARIANCE;
                if (varianceF == variance) {
                    f10 = new F(abstractC2037w3);
                } else if (i.D(abstractC2037w3) && q3.F() != variance) {
                    Variance variance2 = Variance.OUT_VARIANCE;
                    if (variance2 == q3.F()) {
                        variance2 = Variance.INVARIANT;
                    }
                    f10 = new F(abstractC2037w2, variance2);
                } else {
                    if (abstractC2037w2 == null) {
                        i.a(141);
                        throw null;
                    }
                    if (i.w(abstractC2037w2) && abstractC2037w2.t()) {
                        if (variance == q3.F()) {
                            variance = Variance.INVARIANT;
                        }
                        f10 = new F(abstractC2037w3, variance);
                    } else {
                        Variance variance3 = Variance.OUT_VARIANCE;
                        if (variance3 == q3.F()) {
                            variance3 = Variance.INVARIANT;
                        }
                        f10 = new F(abstractC2037w2, variance3);
                    }
                }
            }
            arrayList2.add(f10);
        }
        return AbstractC2018c.p(abstractC2037w, arrayList2, null, 6);
    }

    public static void Q(int[] iArr, int[] iArr2) {
        long j = ((long) iArr[0]) & 4294967295L;
        int i3 = 14;
        int i10 = 0;
        int i11 = 6;
        while (true) {
            int i12 = i11 - 1;
            long j2 = ((long) iArr[i11]) & 4294967295L;
            long j3 = j2 * j2;
            iArr2[i3 - 1] = (i10 << 31) | ((int) (j3 >>> 33));
            i3 -= 2;
            iArr2[i3] = (int) (j3 >>> 1);
            i10 = (int) j3;
            if (i12 <= 0) {
                long j9 = j * j;
                long j10 = (j9 >>> 33) | (((long) (i10 << 31)) & 4294967295L);
                iArr2[0] = (int) j9;
                int i13 = ((int) (j9 >>> 32)) & 1;
                long j11 = ((long) iArr[1]) & 4294967295L;
                long j12 = ((long) iArr2[2]) & 4294967295L;
                long j13 = (j11 * j) + j10;
                int i14 = (int) j13;
                iArr2[1] = i13 | (i14 << 1);
                long j14 = ((long) iArr[2]) & 4294967295L;
                long j15 = ((long) iArr2[3]) & 4294967295L;
                long j16 = ((long) iArr2[4]) & 4294967295L;
                long j17 = (j14 * j) + j12 + (j13 >>> 32);
                int i15 = (int) j17;
                iArr2[2] = (i15 << 1) | (i14 >>> 31);
                long jC = c.c(j14, j11, j17 >>> 32, j15);
                long j18 = j16 + (jC >>> 32);
                long j19 = ((long) iArr[3]) & 4294967295L;
                long j20 = (((long) iArr2[5]) & 4294967295L) + (j18 >>> 32);
                long j21 = j18 & 4294967295L;
                long j22 = (((long) iArr2[6]) & 4294967295L) + (j20 >>> 32);
                long j23 = j20 & 4294967295L;
                long j24 = (j19 * j) + (jC & 4294967295L);
                int i16 = (int) j24;
                iArr2[3] = (i15 >>> 31) | (i16 << 1);
                int i17 = i16 >>> 31;
                long jC2 = c.c(j19, j11, j24 >>> 32, j21);
                long jC3 = c.c(j19, j14, jC2 >>> 32, j23);
                long j25 = j22 + (jC3 >>> 32);
                long j26 = ((long) iArr[4]) & 4294967295L;
                long j27 = (((long) iArr2[7]) & 4294967295L) + (j25 >>> 32);
                long j28 = j25 & 4294967295L;
                long j29 = (((long) iArr2[8]) & 4294967295L) + (j27 >>> 32);
                long j30 = j27 & 4294967295L;
                long j31 = (j26 * j) + (jC2 & 4294967295L);
                int i18 = (int) j31;
                iArr2[4] = i17 | (i18 << 1);
                int i19 = i18 >>> 31;
                long jC4 = c.c(j26, j11, j31 >>> 32, jC3 & 4294967295L);
                long jC5 = c.c(j26, j14, jC4 >>> 32, j28);
                long jC6 = c.c(j26, j19, jC5 >>> 32, j30);
                long j32 = j29 + (jC6 >>> 32);
                long j33 = ((long) iArr[5]) & 4294967295L;
                long j34 = (((long) iArr2[9]) & 4294967295L) + (j32 >>> 32);
                long j35 = j32 & 4294967295L;
                long j36 = (((long) iArr2[10]) & 4294967295L) + (j34 >>> 32);
                long j37 = j34 & 4294967295L;
                long j38 = (j33 * j) + (jC4 & 4294967295L);
                int i20 = (int) j38;
                iArr2[5] = i19 | (i20 << 1);
                int i21 = i20 >>> 31;
                long jC7 = c.c(j33, j11, j38 >>> 32, jC5 & 4294967295L);
                long jC8 = c.c(j33, j14, jC7 >>> 32, jC6 & 4294967295L);
                long jC9 = c.c(j33, j19, jC8 >>> 32, j35);
                long j39 = jC8 & 4294967295L;
                long jC10 = c.c(j33, j26, jC9 >>> 32, j37);
                long j40 = j36 + (jC10 >>> 32);
                long j41 = jC10 & 4294967295L;
                long j42 = ((long) iArr[6]) & 4294967295L;
                long j43 = (((long) iArr2[11]) & 4294967295L) + (j40 >>> 32);
                long j44 = j40 & 4294967295L;
                long j45 = (((long) iArr2[12]) & 4294967295L) + (j43 >>> 32);
                long j46 = j43 & 4294967295L;
                long j47 = (j42 * j) + (jC7 & 4294967295L);
                int i22 = (int) j47;
                iArr2[6] = i21 | (i22 << 1);
                int i23 = i22 >>> 31;
                long jC11 = c.c(j42, j11, j47 >>> 32, j39);
                long jC12 = c.c(j42, j14, jC11 >>> 32, jC9 & 4294967295L);
                long jC13 = c.c(j42, j19, jC12 >>> 32, j41);
                long jC14 = c.c(j42, j26, jC13 >>> 32, j44);
                long jC15 = c.c(j42, j33, jC14 >>> 32, j46);
                long j48 = j45 + (jC15 >>> 32);
                int i24 = (int) jC11;
                iArr2[7] = (i24 << 1) | i23;
                int i25 = (int) jC12;
                iArr2[8] = (i24 >>> 31) | (i25 << 1);
                int i26 = i25 >>> 31;
                int i27 = (int) jC13;
                iArr2[9] = i26 | (i27 << 1);
                int i28 = i27 >>> 31;
                int i29 = (int) jC14;
                iArr2[10] = i28 | (i29 << 1);
                int i30 = i29 >>> 31;
                int i31 = (int) jC15;
                iArr2[11] = i30 | (i31 << 1);
                int i32 = i31 >>> 31;
                int i33 = (int) j48;
                iArr2[12] = i32 | (i33 << 1);
                iArr2[13] = ((iArr2[13] + ((int) (j48 >>> 32))) << 1) | (i33 >>> 31);
                return;
            }
            i11 = i12;
        }
    }

    public static final void R(H h10) {
        View view;
        MimiPlayerView mimiPlayerView;
        h.g(h10, "<this>");
        AbstractC0924k0 childFragmentManager = h10.getChildFragmentManager();
        List listF = childFragmentManager.c.f();
        h.f(listF, "it.fragments");
        if (listF.isEmpty()) {
            childFragmentManager = null;
        }
        if (childFragmentManager == null) {
            childFragmentManager = h10.getParentFragmentManager();
        }
        h.f(childFragmentManager, "childFragmentManager.tak… ?: parentFragmentManager");
        H hD = childFragmentManager.D(R.id.soundPersonalizationCard);
        if (hD == null || (view = hD.getView()) == null || (mimiPlayerView = (MimiPlayerView) view.findViewById(R.id.mimiPlayerView)) == null) {
            return;
        }
        mimiPlayerView.c();
    }

    public static final String S(InterfaceC0683j interfaceC0683j, int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.k(N.f11851a);
        return ((Context) c0691n.k(N.f11852b)).getResources().getString(i3);
    }

    public static int T(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & 4294967295L) - (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j;
        long j2 = ((((long) iArr[1]) & 4294967295L) - (((long) iArr2[1]) & 4294967295L)) + (j >> 32);
        iArr3[1] = (int) j2;
        long j3 = ((((long) iArr[2]) & 4294967295L) - (((long) iArr2[2]) & 4294967295L)) + (j2 >> 32);
        iArr3[2] = (int) j3;
        long j9 = ((((long) iArr[3]) & 4294967295L) - (((long) iArr2[3]) & 4294967295L)) + (j3 >> 32);
        iArr3[3] = (int) j9;
        long j10 = ((((long) iArr[4]) & 4294967295L) - (((long) iArr2[4]) & 4294967295L)) + (j9 >> 32);
        iArr3[4] = (int) j10;
        long j11 = ((((long) iArr[5]) & 4294967295L) - (((long) iArr2[5]) & 4294967295L)) + (j10 >> 32);
        iArr3[5] = (int) j11;
        long j12 = ((((long) iArr[6]) & 4294967295L) - (((long) iArr2[6]) & 4294967295L)) + (j11 >> 32);
        iArr3[6] = (int) j12;
        return (int) (j12 >> 32);
    }

    public static final ApiWhiteNoiseDto U(p063e9.c cVar) {
        String str = "<this>";
        h.g(cVar, "<this>");
        String str2 = cVar.f30266a;
        String str3 = cVar.f30267b;
        String str4 = cVar.c;
        int i3 = cVar.f30268d;
        int i10 = cVar.f30269e;
        int i11 = cVar.f30270f;
        String str5 = cVar.f30271g;
        int i12 = cVar.f30272h;
        int i13 = cVar.f30273i;
        ArrayList arrayList = cVar.j;
        ArrayList arrayList2 = new ArrayList(u.h0(arrayList));
        for (Iterator it = arrayList.iterator(); it.hasNext(); it = it) {
            p063e9.a aVar = (p063e9.a) it.next();
            h.g(aVar, "<this>");
            arrayList2.add(new ApiNoiseLanguageItem(aVar.f30262a, aVar.f30263b, aVar.c));
        }
        ArrayList<p063e9.b> arrayList3 = cVar.k;
        ArrayList arrayList4 = new ArrayList(u.h0(arrayList3));
        for (p063e9.b bVar : arrayList3) {
            h.g(bVar, str);
            arrayList4.add(new ApiNoiseImageItem(bVar.f30264a, bVar.f30265b));
            str = str;
        }
        return new ApiWhiteNoiseDto(0L, str2, str3, str4, i3, i10, i11, str5, i12, i13, arrayList2, arrayList4, cVar.f30275m, cVar.f30276n);
    }

    public static BigInteger V(int[] iArr) {
        byte[] bArr = new byte[28];
        for (int i3 = 0; i3 < 7; i3++) {
            int i10 = iArr[i3];
            if (i10 != 0) {
                org.bouncycastle.util.d.n(i10, (6 - i3) << 2, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static List W(String str) {
        Object objM708constructorimpl;
        if (str == null || q.N0(str)) {
            return EmptyList.INSTANCE;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList(jSONArray.length());
            int length = jSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("languageCode", "");
                    h.f(strOptString, "optString(...)");
                    String strOptString2 = jSONObjectOptJSONObject.optString("name", "");
                    h.f(strOptString2, "optString(...)");
                    String strOptString3 = jSONObjectOptJSONObject.optString("remark", "");
                    h.f(strOptString3, "optString(...)");
                    arrayList.add(new p293y9.a(strOptString, strOptString2, strOptString3));
                }
            }
            objM708constructorimpl = Result.m708constructorimpl(arrayList);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        EmptyList emptyList = EmptyList.INSTANCE;
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = emptyList;
        }
        return (List) objM708constructorimpl;
    }

    public static final String X(float f10) {
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f11 = f10 * fPow;
        int i3 = (int) f11;
        if (f11 - i3 >= 0.5f) {
            i3++;
        }
        float f12 = i3 / fPow;
        return iMax > 0 ? String.valueOf(f12) : String.valueOf((int) f12);
    }

    public static List Y(String str) {
        Object objM708constructorimpl;
        if (str == null || q.N0(str)) {
            return EmptyList.INSTANCE;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList(jSONArray.length());
            int length = jSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("imageType", 0);
                    String strOptString = jSONObjectOptJSONObject.optString("imageUrl", "");
                    h.f(strOptString, "optString(...)");
                    arrayList.add(new p293y9.c(iOptInt, strOptString));
                }
            }
            objM708constructorimpl = Result.m708constructorimpl(arrayList);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        EmptyList emptyList = EmptyList.INSTANCE;
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = emptyList;
        }
        return (List) objM708constructorimpl;
    }

    public static final p063e9.c Z(p293y9.b bVar) {
        h.g(bVar, "<this>");
        List<p293y9.a> list = bVar.k;
        ArrayList arrayList = new ArrayList(u.h0(list));
        for (p293y9.a aVar : list) {
            h.g(aVar, "<this>");
            arrayList.add(new p063e9.a(aVar.f39368a, aVar.f39369b, aVar.c));
        }
        List<p293y9.c> list2 = bVar.f39378l;
        ArrayList arrayList2 = new ArrayList(u.h0(list2));
        for (p293y9.c cVar : list2) {
            h.g(cVar, "<this>");
            arrayList2.add(new p063e9.b(cVar.f39382a, cVar.f39383b));
        }
        return new p063e9.c(bVar.f39371b, bVar.c, bVar.f39372d, bVar.f39373e, bVar.f39374f, bVar.f39375g, bVar.f39376h, bVar.f39377i, bVar.j, arrayList, arrayList2, bVar.f39379m, bVar.f39380n, bVar.f39381o);
    }

    public static final C1876j a(p034c8.e eVar, p149l8.a aVar, p149l8.a aVar2) {
        h.g(eVar, "<this>");
        return new C1876j(eVar.a(new p100h8.d(aVar, aVar2)), 1);
    }

    public static final J b(p034c8.e eVar, p149l8.a send) {
        h.g(eVar, "<this>");
        h.g(send, "send");
        return new J(eVar.a(new k(send)));
    }

    public static int c(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j;
        long j2 = (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L) + (j >>> 32);
        iArr3[1] = (int) j2;
        long j3 = (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L) + (j2 >>> 32);
        iArr3[2] = (int) j3;
        long j9 = (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L) + (j3 >>> 32);
        iArr3[3] = (int) j9;
        long j10 = (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L) + (j9 >>> 32);
        iArr3[4] = (int) j10;
        long j11 = (((long) iArr[5]) & 4294967295L) + (((long) iArr2[5]) & 4294967295L) + (j10 >>> 32);
        iArr3[5] = (int) j11;
        long j12 = (((long) iArr[6]) & 4294967295L) + (((long) iArr2[6]) & 4294967295L) + (j11 >>> 32);
        iArr3[6] = (int) j12;
        return (int) (j12 >>> 32);
    }

    public static int d(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L) + (((long) iArr3[0]) & 4294967295L);
        iArr3[0] = (int) j;
        long j2 = (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L) + (((long) iArr3[1]) & 4294967295L) + (j >>> 32);
        iArr3[1] = (int) j2;
        long j3 = (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L) + (((long) iArr3[2]) & 4294967295L) + (j2 >>> 32);
        iArr3[2] = (int) j3;
        long j9 = (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L) + (((long) iArr3[3]) & 4294967295L) + (j3 >>> 32);
        iArr3[3] = (int) j9;
        long j10 = (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L) + (((long) iArr3[4]) & 4294967295L) + (j9 >>> 32);
        iArr3[4] = (int) j10;
        long j11 = (((long) iArr[5]) & 4294967295L) + (((long) iArr2[5]) & 4294967295L) + (((long) iArr3[5]) & 4294967295L) + (j10 >>> 32);
        iArr3[5] = (int) j11;
        long j12 = (((long) iArr[6]) & 4294967295L) + (((long) iArr2[6]) & 4294967295L) + (((long) iArr3[6]) & 4294967295L) + (j11 >>> 32);
        iArr3[6] = (int) j12;
        return (int) (j12 >>> 32);
    }

    public static final Rc.a e(AbstractC2037w type) {
        Rc.e eVar;
        Variance varianceB;
        Rc.e eVar2;
        h.g(type, "type");
        if (AbstractC2018c.k(type)) {
            Rc.a aVarE = e(AbstractC2018c.l(type));
            Rc.a aVarE2 = e(AbstractC2018c.D(type));
            return new Rc.a(AbstractC2018c.h(AbstractC2018c.e(AbstractC2018c.l((AbstractC2037w) aVarE.f4592a), AbstractC2018c.D((AbstractC2037w) aVarE2.f4592a)), type), AbstractC2018c.h(AbstractC2018c.e(AbstractC2018c.l((AbstractC2037w) aVarE.f4593b), AbstractC2018c.D((AbstractC2037w) aVarE2.f4593b)), type));
        }
        K kS = type.s();
        if (type.s() instanceof Hc.b) {
            h.e(kS, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            kotlin.reflect.jvm.internal.impl.types.N projection = ((Hc.b) kS).getProjection();
            AbstractC2037w abstractC2037wB = projection.b();
            h.f(abstractC2037wB, "getType(...)");
            AbstractC2037w abstractC2037wH = U.h(abstractC2037wB, type.t());
            int i3 = Rc.c.f4595a[projection.a().ordinal()];
            if (i3 == 2) {
                return new Rc.a(abstractC2037wH, kotlin.reflect.full.a.u(type).n());
            }
            if (i3 == 3) {
                return new Rc.a(U.h(kotlin.reflect.full.a.u(type).m(), type.t()), abstractC2037wH);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + projection);
        }
        if (type.p().isEmpty() || type.p().size() != kS.getParameters().size()) {
            return new Rc.a(type, type);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List listP = type.p();
        List parameters = kS.getParameters();
        h.f(parameters, "getParameters(...)");
        Iterator it = s.l1(listP, parameters).iterator();
        while (true) {
            boolean z10 = true;
            if (!it.hasNext()) {
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            z10 = false;
                            break;
                        }
                        eVar = (Rc.e) it2.next();
                        eVar.getClass();
                    } while (d.f34851a.b(eVar.f4597b, eVar.c));
                } else {
                    z10 = false;
                    break;
                }
                return new Rc.a(z10 ? kotlin.reflect.full.a.u(type).m() : O(type, arrayList), O(type, arrayList2));
            }
            Pair pair = (Pair) it.next();
            kotlin.reflect.jvm.internal.impl.types.N n6 = (kotlin.reflect.jvm.internal.impl.types.N) pair.component1();
            Q q3 = (Q) pair.component2();
            h.d(q3);
            Variance varianceF = q3.F();
            if (varianceF == null) {
                S.a(35);
                throw null;
            }
            if (n6 == null) {
                S.a(36);
                throw null;
            }
            S s10 = S.f34842b;
            if (n6.c()) {
                varianceB = Variance.OUT_VARIANCE;
                if (varianceB == null) {
                    S.a(37);
                    throw null;
                }
            } else {
                varianceB = S.b(varianceF, n6.a());
            }
            int i10 = Rc.c.f4595a[varianceB.ordinal()];
            if (i10 == 1) {
                AbstractC2037w abstractC2037wB2 = n6.b();
                h.f(abstractC2037wB2, "getType(...)");
                AbstractC2037w abstractC2037wB3 = n6.b();
                h.f(abstractC2037wB3, "getType(...)");
                eVar2 = new Rc.e(q3, abstractC2037wB2, abstractC2037wB3);
            } else if (i10 == 2) {
                AbstractC2037w abstractC2037wB4 = n6.b();
                h.f(abstractC2037wB4, "getType(...)");
                kotlin.reflect.jvm.internal.impl.types.A aN = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.e(q3).n();
                h.f(aN, "getNullableAnyType(...)");
                eVar2 = new Rc.e(q3, abstractC2037wB4, aN);
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                kotlin.reflect.jvm.internal.impl.types.A aM = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.e(q3).m();
                AbstractC2037w abstractC2037wB5 = n6.b();
                h.f(abstractC2037wB5, "getType(...)");
                eVar2 = new Rc.e(q3, aM, abstractC2037wB5);
            }
            if (n6.c()) {
                arrayList.add(eVar2);
                arrayList2.add(eVar2);
            } else {
                Rc.a aVarE3 = e(eVar2.f4597b);
                AbstractC2037w abstractC2037w = (AbstractC2037w) aVarE3.f4592a;
                AbstractC2037w abstractC2037w2 = (AbstractC2037w) aVarE3.f4593b;
                Rc.a aVarE4 = e(eVar2.c);
                AbstractC2037w abstractC2037w3 = (AbstractC2037w) aVarE4.f4592a;
                AbstractC2037w abstractC2037w4 = (AbstractC2037w) aVarE4.f4593b;
                Q q6 = eVar2.f4596a;
                Rc.e eVar3 = new Rc.e(q6, abstractC2037w2, abstractC2037w3);
                Rc.e eVar4 = new Rc.e(q6, abstractC2037w, abstractC2037w4);
                arrayList.add(eVar3);
                arrayList2.add(eVar4);
            }
        }
    }

    public static void f(boolean z10) {
        if (!z10) {
            throw new AssertionError();
        }
    }

    public static void g(boolean z10, String str) {
        if (!z10) {
            throw new AssertionError(str);
        }
    }

    public static void h(Object obj) {
        if (obj == null) {
            throw new AssertionError();
        }
    }

    public static void i(Object obj, String str) {
        if (obj == null) {
            throw new AssertionError(str);
        }
    }

    public static Object j(Mode mode, ContinuationImpl continuationImpl) {
        new C2122k(1, J.c.J(continuationImpl)).r();
        kotlinx.coroutines.reactive.b[] bVarArr = kotlinx.coroutines.reactive.f.f35349a;
        if (bVarArr.length <= 0) {
            throw null;
        }
        kotlinx.coroutines.reactive.b bVar = bVarArr[0];
        throw null;
    }

    public static final void k(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                kotlin.d.a(th, th2);
            }
        }
    }

    public static int l(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static void m(int i3, int[] iArr, int[] iArr2) {
        iArr2[i3] = iArr[0];
        iArr2[i3 + 1] = iArr[1];
        iArr2[i3 + 2] = iArr[2];
        iArr2[i3 + 3] = iArr[3];
        iArr2[i3 + 4] = iArr[4];
        iArr2[i3 + 5] = iArr[5];
        iArr2[i3 + 6] = iArr[6];
    }

    public static void n(int[] iArr, int[] iArr2) {
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        iArr2[2] = iArr[2];
        iArr2[3] = iArr[3];
        iArr2[4] = iArr[4];
        iArr2[5] = iArr[5];
        iArr2[6] = iArr[6];
    }

    public static final ArrayList o(ArrayList arrayList, List oldValueParameters, InterfaceC1977s interfaceC1977s) {
        h.g(oldValueParameters, "oldValueParameters");
        arrayList.size();
        oldValueParameters.size();
        ArrayList<Pair> arrayListL1 = s.l1(arrayList, oldValueParameters);
        ArrayList arrayList2 = new ArrayList(u.h0(arrayListL1));
        for (Pair pair : arrayListL1) {
            AbstractC2037w abstractC2037w = (AbstractC2037w) pair.component1();
            Object obj = (kotlin.reflect.jvm.internal.impl.descriptors.U) pair.component2();
            P p3 = (P) obj;
            int i3 = p3.f37219g;
            p177nc.g annotations = ((Ac.c) obj).getAnnotations();
            kotlin.reflect.jvm.internal.impl.name.h name = ((AbstractC2180m) obj).getName();
            h.f(name, "getName(...)");
            boolean zG1 = p3.G1();
            boolean z10 = p3.f37221i;
            boolean z11 = p3.j;
            AbstractC2037w abstractC2037wF = p3.k != null ? kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.j(interfaceC1977s).f().f(abstractC2037w) : null;
            M mB = ((AbstractC2181n) obj).b();
            h.f(mB, "getSource(...)");
            arrayList2.add(new P(interfaceC1977s, null, i3, annotations, name, abstractC2037w, zG1, z10, z11, abstractC2037wF, mB));
        }
        return arrayList2;
    }

    public static re.a p(re.b bVar, re.e eVar) {
        int i3 = bVar.f37544a;
        int i10 = bVar.f37545b;
        int i11 = 1;
        int i12 = 1 << i3;
        int iE = eVar.e();
        int i13 = 0;
        Class cls = Integer.TYPE;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, iE, i12);
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) cls, iE, i12);
        int i14 = 0;
        while (i14 < i12) {
            int[] iArr3 = iArr2[0];
            int[] iArr4 = eVar.c;
            int i15 = eVar.f37549b;
            int iE2 = iArr4[i15];
            int i16 = i15 - i11;
            while (i16 >= 0) {
                iE2 = eVar.c[i16] ^ com.bumptech.glide.c.E(iE2, i14, eVar.f37548a.f37545b);
                i16--;
                i11 = i11;
            }
            iArr3[i14] = bVar.a(iE2);
            i14++;
            i11 = i11;
        }
        int i17 = i11;
        for (int i18 = i17; i18 < iE; i18++) {
            for (int i19 = 0; i19 < i12; i19++) {
                iArr2[i18][i19] = com.bumptech.glide.c.E(iArr2[i18 - 1][i19], i19, i10);
            }
        }
        for (int i20 = 0; i20 < iE; i20++) {
            for (int i21 = i13; i21 < i12; i21++) {
                int i22 = i13;
                while (i22 <= i20) {
                    int[] iArr5 = iArr[i20];
                    iArr5[i21] = com.bumptech.glide.c.E(iArr2[i22][i21], eVar.d((iE + i22) - i20), i10) ^ iArr5[i21];
                    i22++;
                    i13 = i13;
                }
            }
        }
        int i23 = i13;
        int i24 = i12 + 31;
        int[] iArr6 = new int[2];
        iArr6[i17] = i24 >>> 5;
        iArr6[i23] = iE * i3;
        int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) cls, iArr6);
        for (int i25 = i23; i25 < i12; i25++) {
            int i26 = i25 >>> 5;
            int i27 = i17 << (i25 & 31);
            for (int i28 = i23; i28 < iE; i28++) {
                int i29 = iArr[i28][i25];
                for (int i30 = i23; i30 < i3; i30++) {
                    if (((i29 >>> i30) & 1) != 0) {
                        int[] iArr8 = iArr7[(((i28 + 1) * i3) - i30) - 1];
                        iArr8[i26] = iArr8[i26] ^ i27;
                    }
                }
            }
        }
        re.a aVar = new re.a();
        int[] iArr9 = iArr7[i23];
        if (iArr9.length != (i24 >> 5)) {
            throw new ArithmeticException("Int array does not match given number of columns.");
        }
        aVar.f37542b = i12;
        aVar.f37541a = iArr7.length;
        aVar.f37543d = iArr9.length;
        int i31 = i12 & 31;
        int i32 = i31 == 0 ? -1 : (i17 << i31) - 1;
        for (int i33 = i23; i33 < aVar.f37541a; i33++) {
            int[] iArr10 = iArr7[i33];
            int i34 = aVar.f37543d - 1;
            iArr10[i34] = iArr10[i34] & i32;
        }
        aVar.c = iArr7;
        return aVar;
    }

    public static void q(Context context, String eventName, Map map) {
        Object objM708constructorimpl;
        h.g(context, "context");
        h.g(eventName, "eventName");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        if (p000a.a.c != null) {
            w2.c cVar = com.ugreen.common.h.f27662b;
            String strJ = com.ugreen.common.h.b(cVar.q(), "cur_info").j("userId", "");
            if (strJ == null) {
                strJ = "";
            }
            String str = null;
            if (q.N0(strJ)) {
                strJ = null;
            }
            String strJ2 = p000a.b.J(strJ);
            android.util.Log.d("TrackGlobalParams", "userIdHash: " + strJ2);
            linkedHashMap.put("event_time", String.valueOf(System.currentTimeMillis()));
            String strJ3 = com.ugreen.common.h.b(cVar.q(), "cur_info").j("countryId", "");
            String strI = strJ3 != null ? strJ3 : "";
            if (q.N0(strI)) {
                strI = null;
            }
            if (strI == null && ((strI = com.ugreen.iot.utils.a.f29074b.i(ak.f23976a)) == null || q.N0(strI))) {
                strI = null;
            }
            p000a.a.f0(linkedHashMap, "country_name", strI);
            p000a.a.f0(linkedHashMap, "user_id", strJ2);
            String str2 = Build.VERSION.RELEASE;
            h.d(str2);
            if (q.N0(str2)) {
                str2 = null;
            }
            p000a.a.f0(linkedHashMap, "os_os_version", str2);
            Context applicationContext = context.getApplicationContext();
            h.f(applicationContext, "getApplicationContext(...)");
            p000a.a.f0(linkedHashMap, "app_version", applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).versionName);
            String str3 = Build.MODEL;
            h.d(str3);
            if (q.N0(str3)) {
                str3 = null;
            }
            p000a.a.f0(linkedHashMap, "device_model", str3);
            try {
                objM708constructorimpl = Result.m708constructorimpl(Settings.Secure.getString(context.getContentResolver(), "android_id"));
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            if (Result.m714isFailureimpl(objM708constructorimpl)) {
                objM708constructorimpl = null;
            }
            String str4 = (String) objM708constructorimpl;
            if (str4 != null && !q.N0(str4)) {
                str = str4;
            }
            p000a.a.f0(linkedHashMap, "device_id", str);
        }
        android.util.Log.d("TrackEventDispatch", "dispatchEvent eventName=" + eventName + ", params=" + linkedHashMap);
        Y9.c.a().j(context, eventName, linkedHashMap);
    }

    public static boolean r(int[] iArr, int[] iArr2) {
        for (int i3 = 6; i3 >= 0; i3--) {
            if (iArr[i3] != iArr2[i3]) {
                return false;
            }
        }
        return true;
    }

    public static int[] s(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 224) {
            throw new IllegalArgumentException();
        }
        int[] iArr = new int[7];
        for (int i3 = 0; i3 < 7; i3++) {
            iArr[i3] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArr;
    }

    public static String t(List list) {
        if (list == null || list.isEmpty()) {
            return CommonHttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p293y9.a aVar = (p293y9.a) it.next();
            jSONArray.put(new JSONObject().put("languageCode", aVar.f39368a).put("name", aVar.f39369b).put("remark", aVar.c));
        }
        String string = jSONArray.toString();
        h.f(string, "toString(...)");
        return string;
    }

    public static String u(List list) {
        if (list == null || list.isEmpty()) {
            return CommonHttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p293y9.c cVar = (p293y9.c) it.next();
            jSONArray.put(new JSONObject().put("imageType", cVar.f39382a).put("imageUrl", cVar.f39383b));
        }
        String string = jSONArray.toString();
        h.f(string, "toString(...)");
        return string;
    }

    public static int v(int[] iArr) {
        return iArr[0] & 1;
    }

    public static Pd.b w(String str) {
        C1922q c1922q = (C1922q) p178nd.b.f36191a.get(str);
        Cd.i iVarB = c1922q == null ? null : p178nd.b.b(c1922q);
        if (iVarB == null) {
            try {
                iVarB = p178nd.b.b(new C1922q(str));
            } catch (IllegalArgumentException unused) {
            }
        }
        if (iVarB != null) {
            return new Pd.b(str, iVarB.f750b, iVarB.c.h(), iVarB.f751d, iVarB.f752e, org.bouncycastle.util.d.b(iVarB.f753f));
        }
        return null;
    }

    public static final E x(InterfaceC1964e interfaceC1964e) {
        InterfaceC1964e interfaceC1964e2;
        h.g(interfaceC1964e, "<this>");
        int i3 = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.f34642a;
        Iterator it = interfaceC1964e.l().s().r().iterator();
        while (true) {
            if (!it.hasNext()) {
                interfaceC1964e2 = null;
                break;
            }
            AbstractC2037w abstractC2037w = (AbstractC2037w) it.next();
            if (!i.w(abstractC2037w)) {
                InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
                int i10 = Gc.e.f2328a;
                if (Gc.e.n(interfaceC1966gA, ClassKind.CLASS) || Gc.e.n(interfaceC1966gA, ClassKind.ENUM_CLASS)) {
                    h.e(interfaceC1966gA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    interfaceC1964e2 = (InterfaceC1964e) interfaceC1966gA;
                    break;
                }
            }
        }
        if (interfaceC1964e2 == null) {
            return null;
        }
        n nVarT0 = interfaceC1964e2.t0();
        E e10 = nVarT0 instanceof E ? (E) nVarT0 : null;
        return e10 == null ? x(interfaceC1964e2) : e10;
    }

    public static final f y(w wVar) {
        f fVar = wVar.f12344a;
        long j = wVar.f12345b;
        fVar.getClass();
        return fVar.subSequence(A.f(j), A.e(j));
    }

    public static final f z(w wVar, int i3) {
        f fVar = wVar.f12344a;
        long j = wVar.f12345b;
        return fVar.subSequence(A.e(j), Math.min(A.e(j) + i3, wVar.f12344a.f12237a.length()));
    }

    public abstract void P(boolean z10);
}
