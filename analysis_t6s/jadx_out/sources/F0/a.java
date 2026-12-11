package F0;

import C4.w;
import D0.c;
import Dd.l;
import F6.b;
import Gc.g;
import Id.AbstractC0230b;
import Id.x;
import N.f;
import R3.k;
import Zd.e;
import Zd.j;
import Zd.n;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillId;
import androidx.activity.M;
import com.aliyun.alink.linksdk.tools.BuildConfig;
import com.iflytek.sparkchain.plugins.music.MusicService;
import com.quick.qt.analytics.pro.az;
import com.reactnativecommunity.webview.i;
import com.ugreen.iot.base.MyApplication;
import com.ugreen.rnmodule.ear.model.BluetoothConnectionState;
import com.ugreen.rnmodule.ear.model.DeviceInitInfoData;
import com.ugreen.rnmodule.ear.model.InitialRouteConfig;
import com.ugreen.rnmodule.ear.model.NativeInitialPropsData;
import com.ugreen.rnmodule.ear.model.UserInitInfoData;
import com.ugreen.rnmodule.rn.ReactNativeEarActivity;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.AbstractC1940j;
import kotlin.collections.p;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import org.bouncycastle.pqc.crypto.xmss.r;
import org.bouncycastle.util.d;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;
import p130jd.C1922q;
import p130jd.Y;
import p152lc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static MyApplication f1568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Locale f1569b;

    public static String A(int i3) {
        String str = String.format("%03d", Arrays.copyOf(new Object[]{Integer.valueOf(i3)}, 1));
        ArrayList arrayList = new ArrayList(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            arrayList.add(Character.valueOf(str.charAt(i10)));
        }
        return s.I0(arrayList, ".", null, null, null, 62);
    }

    public static String B(BigInteger bigInteger, x xVar) {
        byte[] bArrE = d.e(bigInteger.toByteArray(), xVar.f2822a.toByteArray(), xVar.c.toByteArray());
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
            char[] cArr = d.f36692a;
            stringBuffer.append(cArr[i10]);
            stringBuffer.append(cArr[bArr[i3] & 15]);
        }
        return stringBuffer.toString();
    }

    public static N.a C(View view) {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        AutofillId autofillIdA = f.a(view);
        N.a aVar = new N.a();
        aVar.f3506a = autofillIdA;
        return aVar;
    }

    public static final long D(long j) {
        return ve.a.k(((int) (j >> 32)) / 2, ((int) (j & 4294967295L)) / 2);
    }

    public static int E(BluetoothProfile bluetoothProfile, String str, BluetoothDevice bluetoothDevice) {
        if (bluetoothProfile != null && bluetoothDevice != null) {
            try {
                Method method = bluetoothProfile.getClass().asSubclass(Class.forName(str)).getMethod("getConnectionState", BluetoothDevice.class);
                method.setAccessible(true);
                return ((Integer) method.invoke(bluetoothProfile, bluetoothDevice)).intValue();
            } catch (ClassNotFoundException e10) {
                StringBuilder sbS = c.s("Could not find clas: ", str, ", ignoring request.");
                sbS.append(e10.toString());
                b.k(sbS.toString());
                return 0;
            } catch (IllegalAccessException e11) {
                e = e11;
                b.k("Could not execute method 'connect' in profile CLASS_NAME, ignoring request." + e.toString());
                return 0;
            } catch (NoSuchMethodException unused) {
                b.k("No connect method in the CLASS_NAME class, ignoring request.");
            } catch (InvocationTargetException e12) {
                e = e12;
                b.k("Could not execute method 'connect' in profile CLASS_NAME, ignoring request." + e.toString());
                return 0;
            }
        }
        return 0;
    }

    public static int F(int i3, byte[] bArr) {
        int i10;
        int i11 = 0;
        if (!W("getHexValueFromByteArrayLittle", i3, 2, 4, bArr) && i3 <= (i10 = i3 + 1)) {
            int i12 = 8;
            while (true) {
                i11 |= (bArr[i10] & 255) << i12;
                i12 -= 8;
                if (i10 == i3) {
                    break;
                }
                i10--;
            }
        }
        return i11;
    }

    public static long G(byte[] bArr) {
        int i3 = 4;
        long j = 0;
        if (W("getLongFromByteArray", 1, 4, 8, bArr)) {
            return 0L;
        }
        int i10 = 24;
        while (true) {
            j |= (long) ((bArr[i3] & 255) << i10);
            i10 -= 8;
            if (i3 == 1) {
                return j;
            }
            i3--;
        }
    }

    public static int H(int i3, byte[] bArr) {
        if (bArr.length > i3) {
            return bArr[i3] & 255;
        }
        return 0;
    }

    public static byte[] I(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i3 = 0; i3 < length; i3++) {
            int i10 = i3 * 2;
            String strSubstring = str.substring(i10, i10 + 2);
            h.f(strSubstring, "substring(...)");
            l(16);
            int i11 = Integer.parseInt(strSubstring, 16);
            if (i11 >= 128) {
                i11 -= 256;
            }
            bArr[i3] = (byte) i11;
        }
        return bArr;
    }

    public static final int J(int i3, int i10) {
        return (i3 >> i10) & 31;
    }

    public static boolean K(String password) {
        int i3;
        int i10;
        h.g(password, "password");
        int length = password.length();
        if (8 <= length && length < 17) {
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            for (int i11 = 0; i11 < password.length(); i11++) {
                char cCharAt = password.charAt(i11);
                if (Character.isDigit(cCharAt)) {
                    z10 = true;
                } else if (Character.isLowerCase(cCharAt)) {
                    z11 = true;
                } else if (Character.isUpperCase(cCharAt)) {
                    z12 = true;
                } else if (!Character.isLetterOrDigit(cCharAt)) {
                    z13 = true;
                }
                List listB0 = t.b0(Boolean.valueOf(z10), Boolean.valueOf(z11), Boolean.valueOf(z12), Boolean.valueOf(z13));
                if (listB0 == null || !listB0.isEmpty()) {
                    Iterator it = listB0.iterator();
                    i10 = 0;
                    while (it.hasNext()) {
                        if (((Boolean) it.next()).booleanValue() && (i10 = i10 + 1) < 0) {
                            t.f0();
                            throw null;
                        }
                    }
                } else {
                    i10 = 0;
                }
                if (i10 >= 2) {
                    return true;
                }
            }
            List listB1 = t.b0(Boolean.valueOf(z10), Boolean.valueOf(z11), Boolean.valueOf(z12), Boolean.valueOf(z13));
            if (listB1 == null || !listB1.isEmpty()) {
                Iterator it2 = listB1.iterator();
                i3 = 0;
                while (it2.hasNext()) {
                    if (((Boolean) it2.next()).booleanValue() && (i3 = i3 + 1) < 0) {
                        t.f0();
                        throw null;
                    }
                }
            } else {
                i3 = 0;
            }
            if (i3 >= 2) {
                return true;
            }
        }
        return false;
    }

    public static boolean L(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    public static float M(float f10, float f11, float f12) {
        return (f12 * f11) + ((1.0f - f12) * f10);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00da  */
    /* JADX WARN: Code duplicated, block: B:40:0x00de  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:45:0x0103  */
    /* JADX WARN: Code duplicated, block: B:47:0x0109  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0115, code lost:
    
        if (kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g(r0).equals(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g(r2)) != false) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.reflect.jvm.internal.impl.load.kotlin.o N(kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s r8, kotlin.reflect.jvm.internal.impl.descriptors.U r9) {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F0.a.N(kotlin.reflect.jvm.internal.impl.descriptors.s, kotlin.reflect.jvm.internal.impl.descriptors.U):kotlin.reflect.jvm.internal.impl.load.kotlin.o");
    }

    public static int O(int[] iArr, int[] iArr2, int[] iArr3) {
        int length = iArr.length;
        int i3 = 1;
        int iNumberOfLeadingZeros = (length << 5) - Integer.numberOfLeadingZeros(iArr[length - 1]);
        int i10 = 30;
        int i11 = (iNumberOfLeadingZeros + 29) / 30;
        int[] iArr4 = new int[i11];
        int[] iArr5 = new int[i11];
        int[] iArr6 = new int[i11];
        int[] iArr7 = new int[i11];
        int[] iArr8 = new int[i11];
        int i12 = 0;
        iArr5[0] = 1;
        y(iNumberOfLeadingZeros, iArr2, iArr7);
        y(iNumberOfLeadingZeros, iArr, iArr8);
        System.arraycopy(iArr8, 0, iArr6, 0, i11);
        int i13 = iArr8[0];
        int i14 = (2 - (i13 * i13)) * i13;
        int i15 = (2 - (i13 * i14)) * i14;
        int i16 = (2 - (i13 * i15)) * i15;
        int i17 = (2 - (i13 * i16)) * i16;
        int i18 = ((iNumberOfLeadingZeros * 49) + (iNumberOfLeadingZeros < 46 ? 80 : 47)) / 17;
        int i19 = -1;
        int i20 = 0;
        while (i20 < i18) {
            int i21 = iArr6[i12];
            int i22 = iArr7[i12];
            int i23 = i19;
            int i24 = i21;
            int i25 = i18;
            int i26 = i3;
            int i27 = i11;
            int[] iArr9 = iArr4;
            int i28 = i12;
            int i29 = i28;
            int i30 = i26;
            int i31 = i30;
            int i32 = i29;
            while (i32 < i10) {
                int i33 = i23 >> 31;
                int i34 = i10;
                int i35 = -(i22 & 1);
                int i36 = i22 + (((i24 ^ i33) - i33) & i35);
                i29 += ((i31 ^ i33) - i33) & i35;
                i30 += ((i28 ^ i33) - i33) & i35;
                int i37 = i33 & i35;
                i23 = (i23 ^ i37) - (i37 + 1);
                i24 += i36 & i37;
                i22 = i36 >> 1;
                i31 = (i31 + (i29 & i37)) << 1;
                i28 = (i28 + (i37 & i30)) << 1;
                i32++;
                i10 = i34;
            }
            int[] iArr10 = {i31, i28, i29, i30};
            i11 = i27;
            iArr4 = iArr9;
            h0(i11, iArr4, iArr5, iArr10, i17, iArr8);
            i0(i11, iArr6, iArr7, iArr10);
            i20 += 30;
            i18 = i25;
            i19 = i23;
            i3 = i26;
            i12 = i29;
        }
        int i38 = i3;
        int i39 = i12;
        int i40 = i11 - 1;
        int i41 = iArr6[i40] >> 31;
        int i42 = i39;
        int i43 = i42;
        while (i42 < i40) {
            int i44 = ((iArr6[i42] ^ i41) - i41) + i43;
            iArr6[i42] = i44 & 1073741823;
            i43 = i44 >> 30;
            i42++;
        }
        iArr6[i40] = ((iArr6[i40] ^ i41) - i41) + i43;
        int i45 = iArr4[i40] >> 31;
        int i46 = i39;
        int i47 = i46;
        while (i46 < i40) {
            int i48 = (((iArr4[i46] + (iArr8[i46] & i45)) ^ i41) - i41) + i47;
            iArr4[i46] = i48 & 1073741823;
            i47 = i48 >> 30;
            i46++;
        }
        int i49 = (((iArr4[i40] + (i45 & iArr8[i40])) ^ i41) - i41) + i47;
        iArr4[i40] = i49;
        int i50 = i49 >> 31;
        int i51 = i39;
        int i52 = i51;
        while (i51 < i40) {
            int i53 = iArr4[i51] + (iArr8[i51] & i50) + i52;
            iArr4[i51] = i53 & 1073741823;
            i52 = i53 >> 30;
            i51++;
        }
        iArr4[i40] = iArr4[i40] + (i50 & iArr8[i40]) + i52;
        t(iNumberOfLeadingZeros, iArr4, iArr3);
        int i54 = iArr6[i39] ^ 1;
        for (int i55 = i38; i55 < i11; i55++) {
            i54 |= iArr6[i55];
        }
        int i56 = ((i54 & 1) | (i54 >>> 1)) - 1;
        for (int i57 = i39; i57 < i11; i57++) {
            i39 |= iArr7[i57];
        }
        return (i56 & (((i39 >>> 1) | (i39 & 1)) - 1)) >> 31;
    }

    public static void P(int[] iArr, int[] iArr2, int[] iArr3) {
        int i3;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int length = iArr.length;
        int iNumberOfLeadingZeros = (length << 5) - Integer.numberOfLeadingZeros(iArr[length - 1]);
        int i16 = 30;
        int i17 = (iNumberOfLeadingZeros + 29) / 30;
        int[] iArr4 = new int[i17];
        int[] iArr5 = new int[i17];
        int[] iArr6 = new int[i17];
        int[] iArr7 = new int[i17];
        int[] iArr8 = new int[i17];
        int i18 = 0;
        iArr5[0] = 1;
        y(iNumberOfLeadingZeros, iArr2, iArr7);
        y(iNumberOfLeadingZeros, iArr, iArr8);
        System.arraycopy(iArr8, 0, iArr6, 0, i17);
        int i19 = i17 - 1;
        int i20 = -1;
        int iNumberOfLeadingZeros2 = (-1) - (Integer.numberOfLeadingZeros(iArr7[i19] | 1) - (((i17 * 30) + 2) - iNumberOfLeadingZeros));
        int i21 = iArr8[0];
        int i22 = (2 - (i21 * i21)) * i21;
        int i23 = (2 - (i21 * i22)) * i22;
        int i24 = (2 - (i21 * i23)) * i23;
        int i25 = (2 - (i21 * i24)) * i24;
        int i26 = ((iNumberOfLeadingZeros * 49) + (iNumberOfLeadingZeros < 46 ? 80 : 47)) / 17;
        int i27 = i17;
        int i28 = 0;
        while (!com.facebook.imagepipeline.nativecode.b.O(i27, iArr7)) {
            if (i28 >= i26) {
                return;
            }
            int i29 = i28 + 30;
            int i30 = iArr6[i18];
            int i31 = iArr7[i18];
            int i32 = i16;
            int i33 = i18;
            int i34 = i20;
            int i35 = 1;
            int i36 = 1;
            int i37 = i30;
            while (true) {
                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i31 | (i34 << i32));
                int i38 = i31 >> iNumberOfTrailingZeros;
                i3 = i19;
                i10 = i36 << iNumberOfTrailingZeros;
                i11 = i29;
                i12 = i33 << iNumberOfTrailingZeros;
                iNumberOfLeadingZeros2 -= iNumberOfTrailingZeros;
                i13 = i17;
                int i39 = i32 - iNumberOfTrailingZeros;
                if (i39 <= 0) {
                    break;
                }
                int[] iArr9 = iArr5;
                int[] iArr10 = iArr4;
                if (iNumberOfLeadingZeros2 < 0) {
                    iNumberOfLeadingZeros2 = -iNumberOfLeadingZeros2;
                    int i40 = -i37;
                    int i41 = -i10;
                    int i42 = -i12;
                    int i43 = iNumberOfLeadingZeros2 + 1;
                    if (i43 > i39) {
                        i43 = i39;
                    }
                    i15 = (((i38 * i38) - 2) * i38 * i40) & (i34 >>> (32 - i43)) & 63;
                    int i44 = i35;
                    i35 = i42;
                    i12 = i44;
                    i38 = i40;
                    i37 = i38;
                    i14 = i18;
                    i18 = i41;
                } else {
                    i14 = i10;
                    int i45 = iNumberOfLeadingZeros2 + 1;
                    if (i45 > i39) {
                        i45 = i39;
                    }
                    i15 = ((-(i37 + (((i37 + 1) & 4) << 1))) * i38) & (i34 >>> (32 - i45)) & 15;
                }
                i31 = (i37 * i15) + i38;
                i18 = (i14 * i15) + i18;
                i35 += i15 * i12;
                i33 = i12;
                i29 = i11;
                i36 = i14;
                i32 = i39;
                i17 = i13;
                iArr4 = iArr10;
                iArr5 = iArr9;
                i19 = i3;
            }
            int[] iArr11 = {i10, i12, i18, i35};
            h0(i13, iArr4, iArr5, iArr11, i25, iArr8);
            int[] iArr12 = iArr5;
            int[] iArr13 = iArr4;
            i0(i27, iArr6, iArr7, iArr11);
            int i46 = i27 - 1;
            int i47 = iArr6[i46];
            int i48 = iArr7[i46];
            int i49 = i27 - 2;
            if (((i49 >> 31) | ((i47 >> 31) ^ i47) | ((i48 >> 31) ^ i48)) == 0) {
                iArr6[i49] = (i47 << 30) | iArr6[i49];
                iArr7[i49] = (i48 << 30) | iArr7[i49];
                i27--;
            }
            i20 = i34;
            i19 = i3;
            i17 = i13;
            iArr4 = iArr13;
            iArr5 = iArr12;
            iNumberOfLeadingZeros2 = iNumberOfLeadingZeros2;
            i28 = i11;
            i16 = 30;
            i18 = 0;
        }
        int i50 = i19;
        int[] iArr14 = iArr4;
        int i51 = i17;
        int i52 = iArr6[i27 - 1] >> 31;
        int iQ = iArr14[i50] >> 31;
        if (iQ < 0) {
            iQ = h(i51, iArr14, iArr8);
        }
        if (i52 < 0) {
            iQ = Q(i51, iArr14);
            Q(i27, iArr6);
        }
        if (com.facebook.imagepipeline.nativecode.b.N(i27, iArr6)) {
            if (iQ < 0) {
                h(i51, iArr14, iArr8);
            }
            t(iNumberOfLeadingZeros, iArr14, iArr3);
        }
    }

    public static int Q(int i3, int[] iArr) {
        int i10 = i3 - 1;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = i11 - iArr[i12];
            iArr[i12] = 1073741823 & i13;
            i11 = i13 >> 30;
        }
        int i14 = i11 - iArr[i10];
        iArr[i10] = i14;
        return i14 >> 30;
    }

    public static String R(int i3) {
        if (i3 == 1) {
            return "HEADSET";
        }
        if (i3 == 2) {
            return "A2DP";
        }
        if (i3 == 3) {
            return "HEALTH";
        }
        if (i3 == 4) {
            return "HID_HOST";
        }
        if (i3 == 7) {
            return "GATT";
        }
        if (i3 != 8) {
            return i3 != 10 ? "Unknown" : "SAP";
        }
        return "GATT_SERVER";
    }

    public static p044d4.c S(k kVar, boolean z10) {
        i iVar = z10 ? null : p111i4.h.f31066l;
        w wVar = new w(10);
        p044d4.c cVarE0 = null;
        int i3 = 0;
        while (true) {
            try {
                kVar.a(0, 10, wVar.f646b);
                wVar.A(0);
                if (wVar.s() != 4801587) {
                    break;
                }
                wVar.B(3);
                int iP = wVar.p();
                int i10 = iP + 10;
                if (cVarE0 == null) {
                    byte[] bArr = new byte[i10];
                    System.arraycopy(wVar.f646b, 0, bArr, 0, 10);
                    kVar.a(10, iP, bArr);
                    cVarE0 = new p111i4.h(iVar).e0(i10, bArr);
                } else {
                    kVar.j(iP);
                }
                i3 += i10;
            } catch (EOFException unused) {
            }
        }
        kVar.f();
        kVar.j(i3);
        if (cVarE0 == null || cVarE0.f30001a.length == 0) {
            return null;
        }
        return cVarE0;
    }

    public static String T(BigInteger bigInteger, x xVar) {
        StringBuffer stringBuffer = new StringBuffer("GOST3410 Private Key [");
        String str = org.bouncycastle.util.h.f36694a;
        BigInteger bigIntegerModPow = xVar.c.modPow(bigInteger, xVar.f2822a);
        stringBuffer.append(B(bigIntegerModPow, xVar));
        stringBuffer.append("]");
        stringBuffer.append(str);
        stringBuffer.append("                  Y: ");
        stringBuffer.append(bigIntegerModPow.toString(16));
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    public static String U(BigInteger bigInteger, x xVar) {
        StringBuffer stringBuffer = new StringBuffer("GOST3410 Public Key [");
        String str = org.bouncycastle.util.h.f36694a;
        stringBuffer.append(B(bigInteger, xVar));
        stringBuffer.append("]");
        stringBuffer.append(str);
        stringBuffer.append("                 Y: ");
        stringBuffer.append(bigInteger.toString(16));
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    public static A3.a V(w wVar) {
        wVar.B(1);
        int iS = wVar.s();
        long j = ((long) wVar.c) + ((long) iS);
        int i3 = iS / 18;
        long[] jArrCopyOf = new long[i3];
        long[] jArrCopyOf2 = new long[i3];
        for (int i10 = 0; i10 < i3; i10++) {
            long jL = wVar.l();
            if (jL == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i10);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i10);
                break;
            }
            jArrCopyOf[i10] = jL;
            jArrCopyOf2[i10] = wVar.l();
            wVar.B(2);
        }
        wVar.B((int) (j - ((long) wVar.c)));
        return new A3.a(25, jArrCopyOf, jArrCopyOf2);
    }

    public static boolean W(String str, int i3, int i10, int i11, byte[] bArr) {
        if (i3 < 0 || bArr.length <= i3) {
            Log.w("BytesUtil", String.format("[%1$s] Out of bound offset: offset=%2$s, source.length=%3$s", Arrays.copyOf(new Object[]{str, Integer.valueOf(i3), Integer.valueOf(bArr.length)}, 3)));
            return true;
        }
        if (i10 < 0 || i11 < i10) {
            Log.w("BytesUtil", String.format("[%1$s] Out of bound length: length=%2$s, expected=[0, %3$s].", Arrays.copyOf(new Object[]{str, Integer.valueOf(i10), Integer.valueOf(i11)}, 3)));
            return true;
        }
        if (bArr.length >= i3 + i10) {
            return false;
        }
        Log.w("BytesUtil", String.format("[%1$s] out of bound value: offset=%2$s, length=%3$s, source.length=%4$s", Arrays.copyOf(new Object[]{str, Integer.valueOf(i3), Integer.valueOf(i10), Integer.valueOf(bArr.length)}, 4)));
        return true;
    }

    public static final boolean X(AbstractC2037w abstractC2037w) {
        InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
        if (interfaceC1966gA != null && ((g.b(interfaceC1966gA) && g.f(interfaceC1966gA) && !kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g((InterfaceC1964e) interfaceC1966gA).equals(o.f35755h)) || g.h(abstractC2037w))) {
            return true;
        }
        InterfaceC1966g interfaceC1966gA2 = abstractC2037w.s().a();
        Q q3 = interfaceC1966gA2 instanceof Q ? (Q) interfaceC1966gA2 : null;
        return q3 != null && X(kotlin.reflect.full.a.A(q3));
    }

    public static final void Y(Object[] objArr, int i3, int i10) {
        h.g(objArr, "<this>");
        while (i3 < i10) {
            objArr[i3] = null;
            i3++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0125  */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object, java.util.Map] */
    public static Intent Z(Context context, NativeInitialPropsData nativeInitialPropsData, String mainComponentName) {
        int i3;
        Map map;
        String str;
        Object obj;
        Object obj2;
        Object obj3;
        h.g(context, "context");
        h.g(mainComponentName, "mainComponentName");
        Bundle bundle = new Bundle();
        DeviceInitInfoData deviceInfo = nativeInitialPropsData.getDeviceInfo();
        if (deviceInfo != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("macAddress", deviceInfo.getBoxMacAddress());
            Bundle bundle3 = new Bundle();
            bundle3.putBoolean("isEncryption", deviceInfo.isEncryption());
            bundle3.putString("productName", deviceInfo.getDeviceBluetoothName());
            bundle3.putString("deviceUniqueCode", deviceInfo.getMacAddress());
            bundle3.putString("productSerialNo", deviceInfo.getProductSerialNo());
            bundle3.putBundle("boxInfo", bundle2);
            bundle3.putString("deviceType", deviceInfo.getDeviceBluetoothName());
            BluetoothConnectionState bleConnectState = deviceInfo.getBleConnectState();
            int[] iArr = com.ugreen.rnmodule.rn.i.f29637a;
            int i10 = iArr[bleConnectState.ordinal()];
            int i11 = 2;
            if (i10 == 1) {
                i3 = 0;
            } else if (i10 == 2) {
                i3 = 1;
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i3 = 2;
            }
            bundle3.putInt("bleConnectState", i3);
            int i12 = iArr[deviceInfo.getBtConnectState().ordinal()];
            if (i12 == 1) {
                i11 = 0;
            } else if (i12 == 2) {
                i11 = 1;
            } else if (i12 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            bundle3.putInt("btConnectState", i11);
            bundle3.putString("deviceCustomName", deviceInfo.getDeviceCustomName());
            Integer deviceColor = deviceInfo.getDeviceColor();
            bundle3.putInt("deviceColor", deviceColor != null ? deviceColor.intValue() : 0);
            bundle3.putBoolean("isInDeviceList", deviceInfo.isInDeviceList());
            if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
            if (aVar != null) {
                String macAddress = deviceInfo.getMacAddress();
                String deviceBluetoothName = deviceInfo.getDeviceBluetoothName();
                aVar.f4692a = macAddress;
                aVar.f4693b = deviceBluetoothName;
                Object obj4 = com.ugreen.common.a.f27541a.get("Earphone");
                h.d(obj4);
                Map map2 = (Map) obj4;
                Object obj5 = map2.get(map2.containsKey(aVar.f4693b) ? aVar.f4693b : "default");
                h.e(obj5, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                Map map3 = (Map) obj5;
                aVar.k = map3;
                Object obj6 = map3.get("ISBLE");
                if (obj6 == null) {
                    obj6 = Boolean.FALSE;
                }
                boolean zBooleanValue = ((Boolean) obj6).booleanValue();
                aVar.f4700l = zBooleanValue;
                if (zBooleanValue) {
                    map = aVar.k;
                    if (map != null) {
                        str = "BLESERVICE_ID";
                        obj = map.get(str);
                    } else {
                        obj = null;
                    }
                } else {
                    map = aVar.k;
                    if (map != null) {
                        str = "SERVICE_ID";
                        obj = map.get(str);
                    } else {
                        obj = null;
                    }
                }
                h.e(obj, "null cannot be cast to non-null type kotlin.String");
                aVar.f4701m = (String) obj;
                Map map4 = aVar.k;
                if (map4 == null || (obj2 = map4.get("CHARACTERISTIC_SEND")) == null) {
                    obj2 = "";
                }
                Map map5 = aVar.k;
                if (map5 == null || (obj3 = map5.get("CHARACTERISTIC_RECEIVE")) == null) {
                    obj3 = "";
                }
            }
            if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            S9.a aVar2 = com.th3rdwave.safeareacontext.g.f26796b;
            if (aVar2 != null) {
                String macAddress2 = deviceInfo.getMacAddress();
                aVar2.b(macAddress2 != null ? macAddress2 : "", deviceInfo.getBtConnectState());
            }
            bundle.putBundle("deviceInfo", bundle3);
        }
        UserInitInfoData userInfo = nativeInitialPropsData.getUserInfo();
        if (userInfo != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putBoolean("isGuest", userInfo.isGuest());
            bundle4.putBoolean("isOverseas", userInfo.isOverseas());
            bundle4.putString("userId", userInfo.getUserId());
            bundle4.putString("countryCode", userInfo.getCountryCode());
            bundle4.putString(az.f24034N, userInfo.getLanguage());
            bundle4.putString("theme", "light");
            bundle.putBoolean(BuildConfig.BUILD_TYPE, userInfo.getDebug());
            bundle.putBundle("userInfo", bundle4);
        }
        InitialRouteConfig initialRoute = nativeInitialPropsData.getInitialRoute();
        if (initialRoute != null) {
            Bundle bundle5 = new Bundle();
            bundle5.putString("name", initialRoute.getName());
            Map<String, Object> params = initialRoute.getParams();
            if (params != null) {
                Bundle bundle6 = new Bundle();
                for (Map.Entry<String, Object> entry : params.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value == null) {
                        bundle6.putString(key, null);
                    } else if (value instanceof Boolean) {
                        bundle6.putBoolean(key, ((Boolean) value).booleanValue());
                    } else if (value instanceof Integer) {
                        bundle6.putInt(key, ((Number) value).intValue());
                    } else if (value instanceof Long) {
                        bundle6.putLong(key, ((Number) value).longValue());
                    } else if (value instanceof Double) {
                        bundle6.putDouble(key, ((Number) value).doubleValue());
                    } else if (value instanceof String) {
                        bundle6.putString(key, (String) value);
                    } else if (value instanceof Bundle) {
                        bundle6.putBundle(key, (Bundle) value);
                    } else if (value instanceof Serializable) {
                        bundle6.putSerializable(key, (Serializable) value);
                    } else {
                        bundle6.putString(key, value.toString());
                    }
                }
                bundle5.putBundle("params", bundle6);
            }
            bundle.putBundle("initialRoute", bundle5);
        }
        if (nativeInitialPropsData.getDeviceInfo() != null) {
            String deviceBluetoothName2 = nativeInitialPropsData.getDeviceInfo().getDeviceBluetoothName();
            boolean z10 = com.ugreen.common.l.f27667a;
            com.tencent.mars.xlog.Log.d("ReactNativeEarActivity", "device name: " + deviceBluetoothName2);
            p289y3.a.D(deviceBluetoothName2);
        } else if (nativeInitialPropsData.getInitialRoute() == null) {
            boolean z11 = com.ugreen.common.l.f27667a;
            com.tencent.mars.xlog.Log.w("ReactNativeEarActivity", "device name: null, ReactNative Config Nothing");
            p289y3.a.f(mainComponentName, "missing device info and initial route");
        } else if (h.b(nativeInitialPropsData.getInitialRoute().getName(), "RecordingDetail")) {
            p289y3.a.E();
        } else {
            boolean z12 = com.ugreen.common.l.f27667a;
            com.tencent.mars.xlog.Log.w("ReactNativeEarActivity", "No Route Name, ReactNative Config Nothing");
            p289y3.a.f(mainComponentName, "unsupported initial route: " + nativeInitialPropsData.getInitialRoute().getName());
        }
        Intent intent = new Intent(context, (Class<?>) ReactNativeEarActivity.class);
        intent.putExtra("extra_initial_props", bundle);
        intent.putExtra("extra_main_component", mainComponentName);
        intent.putExtra("extra_js_bundle_file", p289y3.a.f39307d);
        intent.putExtra("extra_js_component_name", p289y3.a.f39309f);
        intent.putExtra("extra_developer_support", p289y3.a.c);
        intent.addFlags(ClientDefaults.MAX_MSG_SIZE);
        return intent;
    }

    public static final long a(int i3, int i10) {
        return (((long) i10) & 4294967295L) | (((long) i3) << 32);
    }

    public static void a0(BluetoothProfile bluetoothProfile, BluetoothDevice bluetoothDevice) {
        if (bluetoothProfile == null) {
            return;
        }
        try {
            bluetoothProfile.getClass().getMethod("setPriority", BluetoothDevice.class, Integer.TYPE).invoke(bluetoothProfile, bluetoothDevice, 100);
        } catch (Exception e10) {
            b.k(e10.getMessage());
        }
    }

    public static AccessibilityNodeInfo b(MusicService musicService, String str) {
        AccessibilityNodeInfo rootInActiveWindow;
        if ((TextUtils.isEmpty(str) && TextUtils.isEmpty("")) || (rootInActiveWindow = musicService.getRootInActiveWindow()) == null) {
            return null;
        }
        for (AccessibilityNodeInfo accessibilityNodeInfo : rootInActiveWindow.findAccessibilityNodeInfosByViewId(str)) {
            String string = TextUtils.isEmpty(accessibilityNodeInfo.getText()) ? "" : accessibilityNodeInfo.getText().toString();
            String string2 = TextUtils.isEmpty(accessibilityNodeInfo.getContentDescription()) ? "" : accessibilityNodeInfo.getContentDescription().toString();
            StringBuilder sbO = androidx.media3.common.d.o("nText: ", string, " nDesc: ", string2, " name: ");
            sbO.append(accessibilityNodeInfo.getViewIdResourceName());
            Log.w("SparkChain", sbO.toString());
            if (TextUtils.isEmpty(string2)) {
                if ("".equals(string2)) {
                    return accessibilityNodeInfo;
                }
            } else if ("".equals(string)) {
                return accessibilityNodeInfo;
            }
        }
        return null;
    }

    public static void b0(int i3, long j, byte[] bArr) {
        if (W("putLongToByteArrayLittle", i3, 4, 8, bArr)) {
            return;
        }
        int i10 = 24;
        for (int i11 = 3; -1 < i11; i11--) {
            bArr[i11 + i3] = (byte) ((((long) (255 << i10)) & j) >> i10);
            i10 -= 8;
        }
    }

    public static void c(int i3, String str, String str2) {
        p169n2.a.b(str2, str + i3);
    }

    public static final Object[] d(Object[] objArr, int i3, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        p.l0(objArr, 0, objArr2, i3, 6);
        p.i0(objArr, i3 + 2, objArr2, i3, objArr.length);
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        return objArr2;
    }

    public static void d0(Context context, NativeInitialPropsData nativeInitialPropsData, String mainComponentName) {
        h.g(context, "context");
        h.g(mainComponentName, "mainComponentName");
        context.startActivity(Z(context, nativeInitialPropsData, mainComponentName));
    }

    public static final Object[] e(Object[] objArr, int i3) {
        Object[] objArr2 = new Object[objArr.length - 2];
        p.l0(objArr, 0, objArr2, i3, 6);
        p.i0(objArr, i3, objArr2, i3 + 2, objArr.length);
        return objArr2;
    }

    public static String e0(char c) {
        String strValueOf = String.valueOf(c);
        h.e(strValueOf, "null cannot be cast to non-null type java.lang.String");
        Locale locale = Locale.ROOT;
        String upperCase = strValueOf.toUpperCase(locale);
        h.f(upperCase, "toUpperCase(...)");
        if (upperCase.length() <= 1) {
            return String.valueOf(Character.toTitleCase(c));
        }
        if (c == 329) {
            return upperCase;
        }
        char cCharAt = upperCase.charAt(0);
        String strSubstring = upperCase.substring(1);
        h.f(strSubstring, "substring(...)");
        String lowerCase = strSubstring.toLowerCase(locale);
        h.f(lowerCase, "toLowerCase(...)");
        return cCharAt + lowerCase;
    }

    public static final Object[] f(Object[] objArr, int i3) {
        Object[] objArr2 = new Object[objArr.length - 1];
        p.l0(objArr, 0, objArr2, i3, 6);
        p.i0(objArr, i3, objArr2, i3 + 1, objArr.length);
        return objArr2;
    }

    public static String f0(char c, Locale locale) {
        h.g(locale, "locale");
        String strValueOf = String.valueOf(c);
        h.e(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(locale);
        h.f(upperCase, "toUpperCase(...)");
        if (upperCase.length() <= 1) {
            String strValueOf2 = String.valueOf(c);
            h.e(strValueOf2, "null cannot be cast to non-null type java.lang.String");
            String upperCase2 = strValueOf2.toUpperCase(Locale.ROOT);
            h.f(upperCase2, "toUpperCase(...)");
            if (upperCase.equals(upperCase2)) {
                return String.valueOf(Character.toTitleCase(c));
            }
        } else if (c != 329) {
            char cCharAt = upperCase.charAt(0);
            String strSubstring = upperCase.substring(1);
            h.f(strSubstring, "substring(...)");
            String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
            h.f(lowerCase, "toLowerCase(...)");
            return cCharAt + lowerCase;
        }
        return upperCase;
    }

    public static final String g(Object[] objArr, int i3, int i10, AbstractC1940j abstractC1940j) {
        StringBuilder sb2 = new StringBuilder((i10 * 3) + 2);
        sb2.append("[");
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            Object obj = objArr[i3 + i11];
            if (obj == abstractC1940j) {
                sb2.append("(this Collection)");
            } else {
                sb2.append(obj);
            }
        }
        sb2.append("]");
        String string = sb2.toString();
        h.f(string, "toString(...)");
        return string;
    }

    public static final long g0(long j) {
        return com.bumptech.glide.d.a((int) (j >> 32), (int) (j & 4294967295L));
    }

    public static int h(int i3, int[] iArr, int[] iArr2) {
        int i10 = i3 - 1;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = iArr[i12] + iArr2[i12] + i11;
            iArr[i12] = 1073741823 & i13;
            i11 = i13 >> 30;
        }
        int i14 = iArr[i10] + iArr2[i10] + i11;
        iArr[i10] = i14;
        return i14 >> 30;
    }

    public static void h0(int i3, int[] iArr, int[] iArr2, int[] iArr3, int i10, int[] iArr4) {
        int i11 = i3;
        int i12 = iArr3[0];
        int i13 = iArr3[1];
        int i14 = iArr3[2];
        int i15 = iArr3[3];
        int i16 = i11 - 1;
        int i17 = iArr[i16] >> 31;
        int i18 = iArr2[i16] >> 31;
        int i19 = (i12 & i17) + (i13 & i18);
        int i20 = (i17 & i14) + (i18 & i15);
        int i21 = iArr4[0];
        long j = i12;
        long j2 = iArr[0];
        long j3 = i13;
        long j9 = iArr2[0];
        long j10 = (j3 * j9) + (j * j2);
        long j11 = i14;
        long j12 = i15;
        long j13 = (j12 * j9) + (j2 * j11);
        int i22 = i19 - (((((int) j10) * i10) + i19) & 1073741823);
        long j14 = i21;
        long j15 = i22;
        long j16 = (j14 * j15) + j10;
        long j17 = i20 - (((((int) j13) * i10) + i20) & 1073741823);
        char c = 30;
        long j18 = j16 >> 30;
        long j19 = ((j14 * j17) + j13) >> 30;
        int i23 = 1;
        while (i23 < i11) {
            int i24 = iArr4[i23];
            char c10 = c;
            long j20 = j17;
            long j21 = iArr[i23];
            long j22 = j * j21;
            long j23 = iArr2[i23];
            long j24 = i24;
            long j25 = j15;
            long jC = c.c(j24, j25, (j3 * j23) + j22, j18);
            long jC2 = c.c(j24, j20, (j23 * j12) + (j11 * j21), j19);
            int i25 = i23 - 1;
            iArr[i25] = ((int) jC) & 1073741823;
            j18 = jC >> c10;
            iArr2[i25] = ((int) jC2) & 1073741823;
            j19 = jC2 >> c10;
            i23++;
            i11 = i3;
            c = c10;
            j15 = j25;
            j17 = j20;
        }
        iArr[i16] = (int) j18;
        iArr2[i16] = (int) j19;
    }

    public static void i0(int i3, int[] iArr, int[] iArr2, int[] iArr3) {
        int i10 = iArr3[0];
        int i11 = 1;
        int i12 = iArr3[1];
        int i13 = iArr3[2];
        int i14 = iArr3[3];
        long j = i10;
        long j2 = iArr[0];
        long j3 = i12;
        long j9 = iArr2[0];
        long j10 = (j3 * j9) + (j * j2);
        long j11 = i13;
        long j12 = i14;
        long j13 = ((j9 * j12) + (j2 * j11)) >> 30;
        int i15 = 1;
        long j14 = j10 >> 30;
        while (i15 < i3) {
            long j15 = iArr[i15];
            int i16 = i11;
            long j16 = j11;
            long j17 = iArr2[i15];
            long jC = c.c(j3, j17, j * j15, j14);
            long j18 = j12;
            long jC2 = c.c(j18, j17, j16 * j15, j13);
            int i17 = i15 - 1;
            iArr[i17] = ((int) jC) & 1073741823;
            j14 = jC >> 30;
            iArr2[i17] = ((int) jC2) & 1073741823;
            j13 = jC2 >> 30;
            i15++;
            i11 = i16;
            j12 = j18;
            j11 = j16;
        }
        int i18 = i3 - i11;
        iArr[i18] = (int) j14;
        iArr2[i18] = (int) j13;
    }

    public static String j(byte[] bArr) {
        String strO = "";
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            h.f(hexString, "toHexString(...)");
            strO = hexString.length() == 1 ? androidx.compose.foundation.text.o.o(strO, "0", hexString) : androidx.compose.foundation.text.o.m(strO, hexString);
        }
        Locale locale = Locale.getDefault();
        h.f(locale, "getDefault(...)");
        String upperCase = strO.toUpperCase(locale);
        h.f(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public static double k(double d10, double d11) {
        if (com.google.common.primitives.a.k(d10)) {
            return d11;
        }
        if (com.google.common.primitives.a.k(d11) || d10 == d11) {
            return d10;
        }
        return Double.NaN;
    }

    public static void l(int i3) {
        if (2 > i3 || i3 >= 37) {
            StringBuilder sbP = c.p(i3, "radix ", " was not in valid range ");
            sbP.append(new p119ic.i(2, 36, 1));
            throw new IllegalArgumentException(sbP.toString());
        }
    }

    public static void m(int[] iArr, int[] iArr2, int[] iArr3) {
        if (O(iArr, iArr2, iArr3) == 0) {
            throw new ArithmeticException("Inverse does not exist.");
        }
    }

    public static void n(View view, Function1 function1) {
        h.g(view, "<this>");
        view.setTag(999999998, 500L);
        view.setOnClickListener(new Y5.k(12, view, function1));
    }

    public static boolean o(BluetoothProfile bluetoothProfile, BluetoothDevice bluetoothDevice) {
        if (bluetoothProfile != null) {
            try {
                b.i("connectProfile(" + bluetoothProfile.getClass().getSimpleName() + ") for " + p058e3.a.j(bluetoothDevice.getAddress()));
                Method method = bluetoothProfile.getClass().getMethod("connect", BluetoothDevice.class);
                method.setAccessible(true);
                return ((Boolean) method.invoke(bluetoothProfile, bluetoothDevice)).booleanValue();
            } catch (IllegalAccessException e10) {
                b.k("Could not execute method 'connect' in profile " + bluetoothProfile.getClass().getName() + ", ignoring request." + e10.toString());
                return false;
            } catch (NoSuchMethodException unused) {
                b.k("No connect method in the " + bluetoothProfile.getClass().getName() + " class, ignoring request.");
            } catch (InvocationTargetException e11) {
                b.k("Could not execute method 'connect' in profile " + bluetoothProfile.getClass().getName() + ", ignoring request." + e11.toString());
                return false;
            }
        }
        return false;
    }

    public static final boolean p(F.d dVar, float f10, float f11) {
        float f12 = dVar.f1555a;
        if (f10 > dVar.c || f12 > f10) {
            return false;
        }
        return f11 <= dVar.f1557d && dVar.f1556b <= f11;
    }

    public static void q(int i3, byte[] source, byte[] bArr) {
        h.g(source, "source");
        if (i3 < 0 || bArr.length <= i3 || bArr.length < source.length + i3) {
            return;
        }
        System.arraycopy(source, 0, bArr, i3, source.length);
    }

    public static Dc.k r(ProtoBuf$VersionRequirementTable protoBuf$VersionRequirementTable) {
        if (protoBuf$VersionRequirementTable.getRequirementCount() == 0) {
            return Dc.k.f1097b;
        }
        List<ProtoBuf$VersionRequirement> requirementList = protoBuf$VersionRequirementTable.getRequirementList();
        h.f(requirementList, "getRequirementList(...)");
        return new Dc.k(requirementList);
    }

    public static Bd.g s(AbstractC0230b abstractC0230b) throws IOException {
        if (abstractC0230b instanceof p053de.b) {
            p053de.b bVar = (p053de.b) abstractC0230b;
            return new Bd.g(p106he.c.d(bVar.f30141b), d.b(bVar.c));
        }
        if (abstractC0230b instanceof p091ge.b) {
            p091ge.b bVar2 = (p091ge.b) abstractC0230b;
            return new Bd.g(new Bd.a(e.f6854d, new Zd.h(p106he.c.e(bVar2.f13929b))), d.b(bVar2.c));
        }
        if (abstractC0230b instanceof p038ce.b) {
            return new Bd.g(new Bd.a(e.f6855e), d.b(((p038ce.b) abstractC0230b).f14199b));
        }
        if (abstractC0230b instanceof org.bouncycastle.pqc.crypto.lms.i) {
            org.bouncycastle.pqc.crypto.lms.i iVar = (org.bouncycastle.pqc.crypto.lms.i) abstractC0230b;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write((byte) 0);
            byteArrayOutputStream.write((byte) 0);
            byteArrayOutputStream.write((byte) 0);
            byteArrayOutputStream.write((byte) 1);
            try {
                byteArrayOutputStream.write(iVar.b());
                return new Bd.g(new Bd.a(ud.b.f37865F1), new Y(byteArrayOutputStream.toByteArray()));
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage(), e10);
            }
        }
        if (abstractC0230b instanceof org.bouncycastle.pqc.crypto.lms.c) {
            org.bouncycastle.pqc.crypto.lms.c cVar = (org.bouncycastle.pqc.crypto.lms.c) abstractC0230b;
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            int i3 = cVar.f36585b;
            byteArrayOutputStream2.write((byte) (i3 >>> 24));
            byteArrayOutputStream2.write((byte) (i3 >>> 16));
            byteArrayOutputStream2.write((byte) (i3 >>> 8));
            byteArrayOutputStream2.write((byte) i3);
            try {
                byteArrayOutputStream2.write(cVar.c.b());
                return new Bd.g(new Bd.a(ud.b.f37865F1), new Y(byteArrayOutputStream2.toByteArray()));
            } catch (Exception e11) {
                throw new RuntimeException(e11.getMessage(), e11);
            }
        }
        if (abstractC0230b instanceof r) {
            r rVar = (r) abstractC0230b;
            byte[] bArrN = com.bumptech.glide.d.n(rVar.f36682f);
            byte[] bArrN2 = com.bumptech.glide.d.n(rVar.f36681e);
            byte[] encoded = rVar.getEncoded();
            return encoded.length > bArrN.length + bArrN2.length ? new Bd.g(new Bd.a(p215qd.a.f37483a), new Y(encoded)) : new Bd.g(new Bd.a(e.f6856f, new Zd.i(rVar.c.f36669b, p106he.c.g(rVar.f13929b))), new n(bArrN, bArrN2));
        }
        if (!(abstractC0230b instanceof org.bouncycastle.pqc.crypto.xmss.o)) {
            if (!(abstractC0230b instanceof p025be.c)) {
                throw new IOException("key parameters not recognized");
            }
            p025be.c cVar2 = (p025be.c) abstractC0230b;
            return new Bd.g(new Bd.a(e.c), new Zd.b(cVar2.c, cVar2.f13936d, cVar2.f13937e, p106he.c.a(cVar2.f13929b)));
        }
        org.bouncycastle.pqc.crypto.xmss.o oVar = (org.bouncycastle.pqc.crypto.xmss.o) abstractC0230b;
        byte[] bArr = oVar.f36665e;
        byte[] bArr2 = oVar.f36666f;
        byte[] bArrN3 = com.bumptech.glide.d.n(bArr2);
        byte[] bArrN4 = com.bumptech.glide.d.n(bArr);
        byte[] bArrA = oVar.a();
        if (bArrA.length > bArrN3.length + bArrN4.length) {
            return new Bd.g(new Bd.a(p215qd.a.f37484b), new Y(bArrA));
        }
        C1922q c1922q = e.f6857g;
        org.bouncycastle.pqc.crypto.xmss.l lVar = oVar.c;
        return new Bd.g(new Bd.a(c1922q, new j(lVar.c, lVar.f36650d, p106he.c.g(oVar.f13929b))), new Zd.l(com.bumptech.glide.d.n(bArr2), com.bumptech.glide.d.n(bArr)));
    }

    public static void t(int i3, int[] iArr, int[] iArr2) {
        int i10 = 0;
        long j = 0;
        int i11 = 0;
        int i12 = 0;
        while (i3 > 0) {
            while (i12 < Math.min(32, i3)) {
                j |= ((long) iArr[i10]) << i12;
                i12 += 30;
                i10++;
            }
            iArr2[i11] = (int) j;
            j >>>= 32;
            i12 -= 32;
            i3 -= 32;
            i11++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b8  */
    public static final int u(T2.e eVar, T2.d dVar, Z2.g encodedImage, int i3) {
        float f10;
        double d10;
        int i10;
        int i11;
        int i12;
        h.g(encodedImage, "encodedImage");
        int i13 = 1;
        if (!Z2.g.v(encodedImage)) {
            return 1;
        }
        if (!Z2.g.v(encodedImage)) {
            throw new IllegalStateException("Check failed.");
        }
        int i14 = 2;
        if (dVar != null) {
            int i15 = dVar.f4814a;
            int i16 = dVar.f4815b;
            if (i16 <= 0 || i15 <= 0) {
                f10 = 1.0f;
            } else {
                encodedImage.C();
                if (encodedImage.f6490e != 0) {
                    encodedImage.C();
                    if (encodedImage.f6491f == 0) {
                        f10 = 1.0f;
                    } else {
                        if (eVar.a()) {
                            encodedImage.C();
                            i10 = encodedImage.c;
                            if (i10 != 0 && i10 != 90 && i10 != 180 && i10 != 270) {
                                throw new IllegalStateException("Check failed.");
                            }
                        } else {
                            i10 = 0;
                        }
                        boolean z10 = i10 == 90 || i10 == 270;
                        if (z10) {
                            encodedImage.C();
                            i11 = encodedImage.f6491f;
                        } else {
                            encodedImage.C();
                            i11 = encodedImage.f6490e;
                        }
                        if (z10) {
                            encodedImage.C();
                            i12 = encodedImage.f6490e;
                        } else {
                            encodedImage.C();
                            i12 = encodedImage.f6491f;
                        }
                        float f11 = i15 / i11;
                        float f12 = i16 / i12;
                        f10 = f11 < f12 ? f12 : f11;
                        Object[] objArr = {Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i11), Integer.valueOf(i12), Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f10)};
                        if (p252u2.a.f37781a.a(2)) {
                            p252u2.b.b(2, "DownsampleUtil", String.format(null, "Downsample - Specified size: %dx%d, image size: %dx%d ratio: %.1f x %.1f, ratio: %.3f", objArr));
                        }
                    }
                } else {
                    f10 = 1.0f;
                }
            }
        } else {
            f10 = 1.0f;
        }
        encodedImage.C();
        if (encodedImage.f6488b == Q2.b.f4175a) {
            if (f10 <= 0.6666667f) {
                do {
                    i13 = i14;
                    i14 = i13 * 2;
                    d10 = 1.0d / ((double) i14);
                } while ((((double) 0.33333334f) * d10) + d10 > f10);
            }
        } else if (f10 <= 0.6666667f) {
            while (true) {
                double d11 = i14;
                if (((1.0d / (Math.pow(d11, 2.0d) - d11)) * ((double) 0.33333334f)) + (1.0d / d11) <= f10) {
                    break;
                }
                i14++;
            }
            i13 = i14 - 1;
        }
        encodedImage.C();
        int i17 = encodedImage.f6491f;
        encodedImage.C();
        int iMax = Math.max(i17, encodedImage.f6490e);
        float f13 = dVar != null ? 2048.0f : i3;
        while (iMax / i13 > f13) {
            encodedImage.C();
            i13 = encodedImage.f6488b == Q2.b.f4175a ? i13 * 2 : i13 + 1;
        }
        return i13;
    }

    public static int v(char c) {
        int iDigit = Character.digit((int) c, 10);
        if (iDigit >= 0) {
            return iDigit;
        }
        throw new IllegalArgumentException("Char " + c + " is not a decimal digit");
    }

    public static boolean w(BluetoothProfile bluetoothProfile, BluetoothDevice bluetoothDevice) {
        if (bluetoothProfile == null) {
            return false;
        }
        String name = "";
        try {
            name = bluetoothProfile.getClass().getName();
            b.i("disconnect : " + name + " : " + p058e3.a.j(bluetoothDevice.getAddress()));
            Method method = bluetoothProfile.getClass().getMethod("disconnect", BluetoothDevice.class);
            method.setAccessible(true);
            return ((Boolean) method.invoke(bluetoothProfile, bluetoothDevice)).booleanValue();
        } catch (IllegalAccessException e10) {
            e = e10;
            StringBuilder sbS = c.s("Could not execute method 'disconnect' in profile ", name, ", ignoring request.");
            sbS.append(e.toString());
            b.k(sbS.toString());
            return false;
        } catch (NoSuchMethodException unused) {
            b.k("No disconnect method in the " + name + " class, ignoring request.");
            return false;
        } catch (InvocationTargetException e11) {
            e = e11;
            StringBuilder sbS2 = c.s("Could not execute method 'disconnect' in profile ", name, ", ignoring request.");
            sbS2.append(e.toString());
            b.k(sbS2.toString());
            return false;
        }
    }

    public static boolean x(InterfaceC1961b superDescriptor, InterfaceC1961b subDescriptor) {
        h.g(superDescriptor, "superDescriptor");
        h.g(subDescriptor, "subDescriptor");
        if (!(subDescriptor instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.e) || !(superDescriptor instanceof InterfaceC1977s)) {
            return false;
        }
        kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVar = (kotlin.reflect.jvm.internal.impl.load.java.descriptors.e) subDescriptor;
        eVar.N().size();
        InterfaceC1977s interfaceC1977s = (InterfaceC1977s) superDescriptor;
        interfaceC1977s.N().size();
        List listN = ((p201pc.t) eVar.a()).N();
        h.f(listN, "getValueParameters(...)");
        List listN2 = interfaceC1977s.a().N();
        h.f(listN2, "getValueParameters(...)");
        for (Pair pair : s.l1(listN, listN2)) {
            U u3 = (U) pair.component1();
            U u5 = (U) pair.component2();
            h.d(u3);
            boolean z10 = N((InterfaceC1977s) subDescriptor, u3) instanceof kotlin.reflect.jvm.internal.impl.load.kotlin.n;
            h.d(u5);
            if (z10 != (N(interfaceC1977s, u5) instanceof kotlin.reflect.jvm.internal.impl.load.kotlin.n)) {
                return true;
            }
        }
        return false;
    }

    public static void y(int i3, int[] iArr, int[] iArr2) {
        int i10 = 0;
        long j = 0;
        int i11 = 0;
        int i12 = 0;
        while (i3 > 0) {
            if (i10 < Math.min(30, i3)) {
                j |= (((long) iArr[i11]) & 4294967295L) << i10;
                i10 += 32;
                i11++;
            }
            iArr2[i12] = ((int) j) & 1073741823;
            j >>>= 30;
            i10 -= 30;
            i3 -= 30;
            i12++;
        }
    }

    public static final boolean z(char c, char c10, boolean z10) {
        if (c == c10) {
            return true;
        }
        if (!z10) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c10);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public abstract void c0(M m2, M m3, Window window, View view, boolean z10, boolean z11);

    public void i(Window window) {
    }
}
