package p058e3;

import D0.c;
import Lc.f;
import Lc.n;
import Z6.k;
import android.app.Activity;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.graphics.Typeface;
import android.hardware.Camera;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelUuid;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.foundation.text.o;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.changelist.E;
import androidx.core.content.FileProvider;
import com.facebook.react.bridge.ReadableMap;
import com.tencent.mmkv.MMKV;
import com.th3rdwave.safeareacontext.g;
import com.ugreen.aiaudio.platform.android.AiAudioForegroundService;
import com.ugreen.filemanager.share.ShareContentType;
import com.ugreen.iot.viewModel.C1627k0;
import com.ugreen.net.ApiException;
import io.reactivex.rxjava3.disposables.b;
import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.operators.observable.J;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.p;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.C1951b;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d;
import kotlin.reflect.jvm.internal.impl.renderer.i;
import kotlin.reflect.jvm.internal.impl.renderer.l;
import kotlin.text.q;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import p031c5.e;
import p130jd.C1922q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements androidx.media3.exoplayer.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static e f30198a;

    public static final String A(String str, Map map) {
        Object obj = map.get(str);
        String str2 = obj instanceof String ? (String) obj : null;
        if (str2 == null) {
            throw new IllegalArgumentException(str.concat(" must be a string"));
        }
        String string = q.l1(str2).toString();
        String str3 = string.length() > 0 ? string : null;
        if (str3 != null) {
            return str3;
        }
        throw new IllegalArgumentException(str.concat(" must not be empty"));
    }

    public static final void B(E e10, int i3, int i10) {
        int i11 = 1 << i3;
        int i12 = e10.f10696g;
        if ((i12 & i11) == 0) {
            e10.f10696g = i11 | i12;
            e10.c[(e10.f10693d - e10.h().f10686a) + i3] = i10;
        } else {
            C0663c.U("Already pushed argument " + e10.h().b(i3));
            throw null;
        }
    }

    public static final void C(E e10, int i3, Object obj) {
        int i10 = 1 << i3;
        int i11 = e10.f10697h;
        if ((i11 & i10) == 0) {
            e10.f10697h = i10 | i11;
            e10.f10694e[(e10.f10695f - e10.h().f10687b) + i3] = obj;
        } else {
            C0663c.U("Already pushed argument " + e10.h().c(i3));
            throw null;
        }
    }

    public static void D(AtomicReference atomicReference, b bVar, Class cls) {
        Objects.requireNonNull(bVar, "next is null");
        while (!atomicReference.compareAndSet(null, bVar)) {
            if (atomicReference.get() != null) {
                bVar.dispose();
                if (atomicReference.get() != DisposableHelper.DISPOSED) {
                    x(cls);
                    return;
                }
                return;
            }
        }
    }

    public static void E(Activity activity, Context context, String str, String str2, String shareTitle, String filePath, int i3) {
        ShareContentType shareContentType;
        h.g(activity, "activity");
        h.g(context, "context");
        h.g(shareTitle, "shareTitle");
        h.g(filePath, "filePath");
        ShareContentType[] shareContentTypeArrValues = ShareContentType.values();
        int length = shareContentTypeArrValues.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                shareContentType = null;
                break;
            }
            shareContentType = shareContentTypeArrValues[i10];
            if (h.b(shareContentType.getType(), str)) {
                break;
            } else {
                i10++;
            }
        }
        Log.i("ShareUtil", "shareBySystem: " + shareContentType + ", filePath: " + filePath + ",shareTitle:" + shareTitle);
        File file = new File(filePath);
        if (!file.exists()) {
            ShareContentType shareContentType2 = ShareContentType.TEXT;
            if (shareContentType == shareContentType2) {
                B9.b bVar = new B9.b(activity);
                h.g(shareContentType2, "<set-?>");
                bVar.f362d = shareContentType2;
                bVar.f363e = shareTitle;
                bVar.f364f = str2;
                bVar.a();
            }
            Log.e("ShareUtil", "shareBySystem: file not exist");
            return;
        }
        B9.b bVar2 = new B9.b(activity);
        if (shareContentType == null) {
            shareContentType = ShareContentType.FILE;
        }
        h.g(shareContentType, "<set-?>");
        bVar2.f362d = shareContentType;
        String authorites = context.getPackageName() + ".provider";
        h.g(authorites, "authorites");
        Uri uriForFile = FileProvider.getUriForFile(context, authorites, file);
        h.d(uriForFile);
        bVar2.f365g = uriForFile;
        bVar2.f363e = shareTitle;
        bVar2.f364f = str2;
        bVar2.f360a = i3;
        bVar2.a();
    }

    public static final C1627k0 F(Throwable th) {
        if (th instanceof ApiException) {
            return new C1627k0(((ApiException) th).getMessage());
        }
        if (th instanceof SocketTimeoutException) {
            return new C1627k0("请求超时");
        }
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        return new C1627k0(message);
    }

    public static final U9.e G(ReadableMap readableMap) {
        Map mapY = g.Y(readableMap);
        if (mapY == null) {
            mapY = kotlin.collections.E.J();
        }
        String strA = A("requestId", mapY);
        boolean zY = y("success", mapY);
        Object obj = mapY.get("statusCode");
        Integer numValueOf = null;
        if (obj != null) {
            Number number = obj instanceof Number ? (Number) obj : null;
            if (number == null) {
                throw new IllegalArgumentException("statusCode must be a number");
            }
            double dDoubleValue = number.doubleValue();
            if (Math.abs(dDoubleValue) > Double.MAX_VALUE || dDoubleValue % 1.0d != 0.0d || -2.147483648E9d > dDoubleValue || dDoubleValue > 2.147483647E9d) {
                throw new IllegalArgumentException("statusCode must be an integer");
            }
            numValueOf = Integer.valueOf((int) dDoubleValue);
        }
        return new U9.e(strA, zY, numValueOf, w("message", mapY));
    }

    public static final U9.g H(ReadableMap readableMap) {
        String lowerCase;
        Map mapY = g.Y(readableMap);
        if (mapY == null) {
            mapY = kotlin.collections.E.J();
        }
        double dZ = z("intensity", mapY);
        if (Math.abs(dZ) > Double.MAX_VALUE || 0.0d > dZ || dZ > 1.0d) {
            throw new IllegalArgumentException("intensity must be between 0.0 and 1.0");
        }
        String strW = w("presetHash", mapY);
        if (strW != null) {
            if (strW.length() == 64) {
                for (int i3 = 0; i3 < strW.length(); i3++) {
                    char cCharAt = strW.charAt(i3);
                    if (('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < 'g') || ('A' <= cCharAt && cCharAt < 'G'))) {
                    }
                }
            }
            throw new IllegalArgumentException("presetHash must be empty or contain exactly 64 hexadecimal characters");
        }
        String strA = A("deviceUniqueCode", mapY);
        String strA2 = A("headphoneModel", mapY);
        double dZ2 = z("techLevel", mapY);
        if (Math.abs(dZ2) > Double.MAX_VALUE || dZ2 % 1.0d != 0.0d || -2.147483648E9d > dZ2 || dZ2 > 2.147483647E9d) {
            throw new IllegalArgumentException("techLevel must be an integer");
        }
        int i10 = (int) dZ2;
        boolean zY = y("isEnabled", mapY);
        if (strW != null) {
            lowerCase = strW.toLowerCase(Locale.ROOT);
            h.f(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        return new U9.g(strA, strA2, i10, zY, dZ, lowerCase);
    }

    public static i I(Function1 changeOptions) {
        h.g(changeOptions, "changeOptions");
        l lVar = new l();
        changeOptions.invoke(lVar);
        lVar.f34601a = true;
        return new i(lVar);
    }

    public static int a(k kVar, Z6.b bVar) {
        if (kVar == null) {
            return 4096;
        }
        int i3 = kVar.f6776f;
        if (i3 != 5 && i3 != 9 && i3 != 12) {
            return 4096;
        }
        if (kVar.f6756O) {
            if (!bVar.f6655e) {
                return 4108;
            }
            int i10 = kVar.f6757P;
            ArrayList arrayList = (i10 != 1 && i10 == 2) ? bVar.f6662n : bVar.f6660l;
            if (arrayList == null || arrayList.size() <= 0) {
                return 4110;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((S6.a) it.next()).f4672i == 2048) {
                    return 4096;
                }
            }
            return 4111;
        }
        if (bVar.f6655e) {
            int i11 = kVar.f6757P;
            ArrayList arrayList2 = (i11 != 1 && i11 == 2) ? bVar.f6662n : bVar.f6660l;
            if (arrayList2 == null || arrayList2.size() <= 0) {
                return 4110;
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (((S6.a) it2.next()).f4672i == 2048) {
                    return 4112;
                }
            }
            return 4096;
        }
        ArrayList arrayList3 = bVar.f6661m;
        P6.a aVar = null;
        if (arrayList3 != null && arrayList3.size() > 0) {
            for (P6.a aVar2 : bVar.f6661m) {
                if (aVar2.f4093o == 2048) {
                    aVar = aVar2;
                    break;
                }
            }
        }
        return aVar != null ? 4112 : 4096;
    }

    public static J b(byte b10, byte b11, byte[] bArr, p034c8.e eVar) {
        return R5.a.b(eVar, new p149l8.a(b10, b11, bArr));
    }

    public static void c(StringBuilder sb2, int i3, String str) {
        sb2.append(i3);
        p169n2.a.b(str, sb2.toString());
    }

    public static final String d(Method method) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        h.f(parameterTypes, "getParameterTypes(...)");
        sb2.append(p.E0(parameterTypes, "", "(", ")", C1951b.j, 24));
        Class<?> returnType = method.getReturnType();
        h.f(returnType, "getReturnType(...)");
        sb2.append(d.b(returnType));
        return sb2.toString();
    }

    public static void e(SpannableStringBuilder spannableStringBuilder, Object obj, int i3, int i10) {
        for (Object obj2 : spannableStringBuilder.getSpans(i3, i10, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i3 && spannableStringBuilder.getSpanEnd(obj2) == i10 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i3, i10, 33);
    }

    public static String f(byte[] bArr) {
        String str;
        String string;
        String string2;
        String string3;
        String string4;
        if (bArr == null || bArr.length < 6) {
            return "";
        }
        if ((bArr[5] & 255) <= 15) {
            str = "0" + Integer.toHexString(bArr[5] & 255).toUpperCase() + ":";
        } else {
            str = Integer.toHexString(bArr[5] & 255).toUpperCase() + ":";
        }
        if ((bArr[4] & 255) <= 15) {
            StringBuilder sbR = c.r(str, "0");
            sbR.append(Integer.toHexString(bArr[4] & 255).toUpperCase());
            sbR.append(":");
            string = sbR.toString();
        } else {
            StringBuilder sbW = o.w(str);
            sbW.append(Integer.toHexString(bArr[4] & 255).toUpperCase());
            sbW.append(":");
            string = sbW.toString();
        }
        if ((bArr[3] & 255) <= 15) {
            StringBuilder sbR2 = c.r(string, "0");
            sbR2.append(Integer.toHexString(bArr[3] & 255).toUpperCase());
            sbR2.append(":");
            string2 = sbR2.toString();
        } else {
            StringBuilder sbW2 = o.w(string);
            sbW2.append(Integer.toHexString(bArr[3] & 255).toUpperCase());
            sbW2.append(":");
            string2 = sbW2.toString();
        }
        if ((bArr[2] & 255) <= 15) {
            StringBuilder sbR3 = c.r(string2, "0");
            sbR3.append(Integer.toHexString(bArr[2] & 255).toUpperCase());
            sbR3.append(":");
            string3 = sbR3.toString();
        } else {
            StringBuilder sbW3 = o.w(string2);
            sbW3.append(Integer.toHexString(bArr[2] & 255).toUpperCase());
            sbW3.append(":");
            string3 = sbW3.toString();
        }
        if ((bArr[1] & 255) <= 15) {
            StringBuilder sbR4 = c.r(string3, "0");
            sbR4.append(Integer.toHexString(bArr[1] & 255).toUpperCase());
            sbR4.append(":");
            string4 = sbR4.toString();
        } else {
            StringBuilder sbW4 = o.w(string3);
            sbW4.append(Integer.toHexString(bArr[1] & 255).toUpperCase());
            sbW4.append(":");
            string4 = sbW4.toString();
        }
        if ((bArr[0] & 255) <= 15) {
            StringBuilder sbR5 = c.r(string4, "0");
            sbR5.append(Integer.toHexString(bArr[0] & 255).toUpperCase());
            return sbR5.toString();
        }
        StringBuilder sbW5 = o.w(string4);
        sbW5.append(Integer.toHexString(bArr[0] & 255).toUpperCase());
        return sbW5.toString();
    }

    public static p268w0.p g(Context context) {
        ProviderInfo providerInfo;
        p143l0.c cVar;
        ApplicationInfo applicationInfo;
        p183o6.a bVar = Build.VERSION.SDK_INT >= 28 ? new p268w0.b(26) : new p183o6.a(26);
        PackageManager packageManager = context.getPackageManager();
        com.bumptech.glide.e.g(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            cVar = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrF = bVar.f(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrF) {
                    arrayList.add(signature.toByteArray());
                }
                cVar = new p143l0.c(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e10) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e10);
                cVar = null;
            }
        }
        if (cVar == null) {
            return null;
        }
        return new p268w0.p(new p268w0.o(context, cVar));
    }

    public static String h(BluetoothDevice bluetoothDevice) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("BluetoothDevice { " + j(bluetoothDevice.getAddress()) + "/" + bluetoothDevice.getName());
        Locale locale = Locale.US;
        sb2.append(String.format(locale, "\n\tbondState=%d, type=0x%02X", Integer.valueOf(bluetoothDevice.getBondState()), Integer.valueOf(bluetoothDevice.getType())));
        BluetoothClass bluetoothClass = bluetoothDevice.getBluetoothClass();
        if (bluetoothClass != null) {
            sb2.append(String.format(locale, ", majorDeviceClass=0x%04X", Integer.valueOf(bluetoothClass.getMajorDeviceClass())));
            sb2.append(String.format(locale, ", deviceClass=0x%04X", Integer.valueOf(bluetoothClass.getDeviceClass())));
        }
        ParcelUuid[] uuids = bluetoothDevice.getUuids();
        if (uuids != null && uuids.length > 0) {
            sb2.append("\n\tsupportedFeaturesUuids");
            for (ParcelUuid parcelUuid : uuids) {
                sb2.append("\n\t\t" + parcelUuid.toString());
            }
        }
        sb2.append("\n}");
        return sb2.toString();
    }

    public static String i(BluetoothGatt bluetoothGatt) {
        List<BluetoothGattService> services = bluetoothGatt.getServices();
        StringBuilder sb2 = new StringBuilder();
        for (BluetoothGattService bluetoothGattService : services) {
            sb2.append(String.format(Locale.US, "\nservice: type=%d, %02X/%s", Integer.valueOf(bluetoothGattService.getType()), Integer.valueOf(bluetoothGattService.getInstanceId()), bluetoothGattService.getUuid().toString()));
            for (BluetoothGattCharacteristic bluetoothGattCharacteristic : bluetoothGattService.getCharacteristics()) {
                sb2.append(String.format(Locale.US, "\n\tcharacteristic: %02X/%s", Integer.valueOf(bluetoothGattCharacteristic.getInstanceId()), bluetoothGattCharacteristic.getUuid().toString()));
                Integer numValueOf = Integer.valueOf(bluetoothGattCharacteristic.getProperties());
                int properties = bluetoothGattCharacteristic.getProperties();
                HashMap map = p254u6.a.f37807a;
                StringBuilder sb3 = new StringBuilder();
                ArrayList<String> arrayList = new ArrayList();
                if ((properties & 1) == 1) {
                    arrayList.add("BROADCAST");
                }
                if ((properties & 2) == 2) {
                    arrayList.add("READ");
                }
                if ((properties & 4) == 4) {
                    arrayList.add("WRITE_NO_RESPONSE");
                }
                if ((properties & 8) == 8) {
                    arrayList.add("WRITE");
                }
                if ((properties & 16) == 16) {
                    arrayList.add("NOTIFY");
                }
                if ((properties & 32) == 32) {
                    arrayList.add("INDICATE");
                }
                if (arrayList.size() > 0) {
                    for (String str : arrayList) {
                        if (sb3.length() > 0) {
                            sb3.append("|");
                        }
                        sb3.append(str);
                    }
                }
                sb2.append(String.format("\t\tprop= 0x%02X (%s)", numValueOf, sb3.toString()));
                sb2.append(String.format("\tperms= 0x%02X (%s)", Integer.valueOf(bluetoothGattCharacteristic.getPermissions()), p254u6.a.a(bluetoothGattCharacteristic.getPermissions())));
                List<BluetoothGattDescriptor> descriptors = bluetoothGattCharacteristic.getDescriptors();
                if (descriptors != null && !descriptors.isEmpty()) {
                    for (BluetoothGattDescriptor bluetoothGattDescriptor : descriptors) {
                        Locale locale = Locale.US;
                        sb2.append("\n\t\tdescriptor: UUID: " + bluetoothGattDescriptor.getUuid().toString());
                        sb2.append(String.format("\t\t\tperms= 0x%02X (%s)", Integer.valueOf(bluetoothGattDescriptor.getPermissions()), p254u6.a.a(bluetoothGattDescriptor.getPermissions())));
                    }
                }
            }
        }
        return sb2.toString();
    }

    public static String j(String str) {
        if (str == null || str.length() != 17) {
            return "";
        }
        byte[] bArr = new byte[6];
        if (str.length() >= 17) {
            bArr[0] = (byte) (Character.digit(str.charAt(16), 16) + (Character.digit(str.charAt(15), 16) * 16));
            bArr[1] = (byte) (Character.digit(str.charAt(13), 16) + (Character.digit(str.charAt(12), 16) * 16));
            bArr[2] = (byte) (Character.digit(str.charAt(10), 16) + (Character.digit(str.charAt(9), 16) * 16));
            bArr[3] = (byte) (Character.digit(str.charAt(7), 16) + (Character.digit(str.charAt(6), 16) * 16));
            bArr[4] = (byte) (Character.digit(str.charAt(4), 16) + (Character.digit(str.charAt(3), 16) * 16));
            bArr[5] = (byte) (Character.digit(str.charAt(1), 16) + (Character.digit(str.charAt(0), 16) * 16));
        } else {
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            bArr[3] = 0;
            bArr[4] = 0;
            bArr[5] = 0;
        }
        return String.format("%02X:%02X:**:**:**:%02X", Byte.valueOf(bArr[5]), Byte.valueOf(bArr[4]), Byte.valueOf(bArr[0]));
    }

    public static String k(byte[] bArr, boolean z10) {
        if (bArr == null || bArr.length < 6) {
            return "";
        }
        return z10 ? String.format("%02X:%02X:**:**:**:%02X", Byte.valueOf(bArr[0]), Byte.valueOf(bArr[1]), Byte.valueOf(bArr[5])) : String.format("%02X:%02X:%02X:%02X:%02X:%02X", Byte.valueOf(bArr[0]), Byte.valueOf(bArr[1]), Byte.valueOf(bArr[2]), Byte.valueOf(bArr[3]), Byte.valueOf(bArr[4]), Byte.valueOf(bArr[5]));
    }

    public static int l(int i3) {
        int numberOfCameras = Camera.getNumberOfCameras();
        if (numberOfCameras == 0) {
            Log.w("e3.a", "No cameras!");
            return -1;
        }
        boolean z10 = i3 >= 0;
        if (!z10) {
            i3 = 0;
            while (i3 < numberOfCameras) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i3, cameraInfo);
                if (cameraInfo.facing == 0) {
                    break;
                }
                i3++;
            }
        }
        if (i3 < numberOfCameras) {
            return i3;
        }
        return z10 ? -1 : 0;
    }

    public static /* synthetic */ Collection m(Lc.p pVar, f fVar, int i3) {
        if ((i3 & 1) != 0) {
            fVar = f.f3243m;
        }
        n.f3263a.getClass();
        return pVar.a(fVar, Lc.k.f3257b);
    }

    public static C1922q n(String str) {
        if (str.equals(MessageDigestAlgorithms.SHA_256)) {
            return p238sd.b.f37700a;
        }
        if (str.equals(MessageDigestAlgorithms.SHA_512)) {
            return p238sd.b.c;
        }
        if (str.equals("SHAKE128")) {
            return p238sd.b.f37705g;
        }
        if (str.equals("SHAKE256")) {
            return p238sd.b.f37706h;
        }
        throw new IllegalArgumentException("unrecognized digest: ".concat(str));
    }

    /* JADX WARN: Code duplicated, block: B:138:0x01b8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:139:0x01b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:91:0x013c  */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    public static Q2.c o(InputStream is) throws IOException {
        int i3;
        boolean zC;
        boolean z10;
        Q2.c cVar;
        Q2.c cVar2;
        h.g(is, "is");
        Q2.d dVar = (Q2.d) Q2.d.f4189d.getValue();
        dVar.getClass();
        int i10 = dVar.f4190a;
        byte[] bArr = new byte[i10];
        if (is.markSupported()) {
            try {
                is.mark(i10);
                i3 = p242t2.g.i(is, bArr, i10);
                is.reset();
            } catch (Throwable th) {
                is.reset();
                throw th;
            }
        } else {
            i3 = p242t2.g.i(is, bArr, i10);
        }
        dVar.f4191b.getClass();
        boolean z11 = true;
        if (i3 >= 20) {
            byte[] bArr2 = C2.a.f555b;
            if (C2.a.b(0, bArr, bArr2)) {
                byte[] bArr3 = C2.a.c;
                if (C2.a.b(8, bArr, bArr3)) {
                    if (i3 < 20 || !C2.a.b(0, bArr, bArr2) || !C2.a.b(8, bArr, bArr3)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (C2.a.b(12, bArr, C2.a.f556d)) {
                        cVar = Q2.b.f4179f;
                    } else if (C2.a.b(12, bArr, C2.a.f557e)) {
                        cVar = Q2.b.f4180g;
                    } else if (i3 >= 21) {
                        byte[] bArr4 = C2.a.f558f;
                        if (C2.a.b(12, bArr, bArr4)) {
                            boolean zB = C2.a.b(12, bArr, bArr4);
                            boolean z12 = (bArr[20] & 2) == 2;
                            if (zB && z12) {
                                cVar = Q2.b.j;
                            } else {
                                cVar = (C2.a.b(12, bArr, bArr4) && ((bArr[20] & 16) == 16)) ? Q2.b.f4182i : Q2.b.f4181h;
                            }
                        } else {
                            cVar = Q2.c.c;
                        }
                    } else {
                        cVar = Q2.c.c;
                    }
                }
            }
            if (h.b(cVar, Q2.b.f4184m) && !dVar.c) {
                cVar = Q2.c.c;
            }
            cVar2 = Q2.c.c;
            if (cVar != cVar2) {
                return cVar;
            }
            return cVar2;
        }
        boolean z13 = C2.a.f554a;
        byte[] bArr5 = Q2.a.f4159b;
        if (i3 < 3 || !p078fc.b.Y(bArr, bArr5)) {
            byte[] bArr6 = Q2.a.f4160d;
            if (i3 >= 8 && p078fc.b.Y(bArr, bArr6)) {
                cVar = Q2.b.f4176b;
            } else if (i3 >= 6 && (p078fc.b.Y(bArr, Q2.a.f4162f) || p078fc.b.Y(bArr, Q2.a.f4163g))) {
                cVar = Q2.b.c;
            } else {
                byte[] bArr7 = Q2.a.f4164h;
                if (i3 < bArr7.length ? false : p078fc.b.Y(bArr, bArr7)) {
                    cVar = Q2.b.f4177d;
                } else {
                    byte[] bArr8 = Q2.a.j;
                    if (i3 < bArr8.length ? false : p078fc.b.Y(bArr, bArr8)) {
                        cVar = Q2.b.f4178e;
                    } else {
                        if (i3 >= 12) {
                            if ((bArr.length < 4 ? -1 : ((bArr[1] & 255) << 16) | ((bArr[0] & 255) << 24) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) >= 8 && p078fc.b.C(4, bArr, Q2.a.f4172r)) {
                                zC = p078fc.b.C(8, bArr, Q2.a.f4173s);
                            } else {
                                zC = false;
                            }
                        } else {
                            zC = false;
                        }
                        if (zC) {
                            cVar = Q2.b.f4185n;
                        } else {
                            if (i3 < 12 || bArr[3] < 8 || !p078fc.b.C(4, bArr, Q2.a.f4166l)) {
                                z10 = false;
                                break;
                            }
                            byte[][] bArr9 = Q2.a.f4167m;
                            int length = bArr9.length;
                            int i11 = 0;
                            while (true) {
                                if (i11 >= length) {
                                    z10 = false;
                                    break;
                                }
                                if (p078fc.b.C(8, bArr, bArr9[i11])) {
                                    z10 = true;
                                    break;
                                }
                                i11++;
                            }
                            if (z10) {
                                cVar = Q2.b.k;
                            } else {
                                if (i3 >= 4 && p078fc.b.Y(bArr, Q2.a.f4171q)) {
                                    cVar = Q2.b.f4184m;
                                } else {
                                    if (i3 < Q2.a.f4170p || (!p078fc.b.Y(bArr, Q2.a.f4168n) && !p078fc.b.Y(bArr, Q2.a.f4169o))) {
                                        z11 = false;
                                    }
                                    cVar = z11 ? Q2.b.f4183l : Q2.c.c;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            cVar = Q2.b.f4175a;
        }
        if (h.b(cVar, Q2.b.f4184m)) {
            cVar = Q2.c.c;
        }
        cVar2 = Q2.c.c;
        if (cVar != cVar2) {
            return cVar;
        }
        return cVar2;
    }

    public static MMKV p() {
        return com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "uniSDK");
    }

    public static String q(String str) {
        if (TextUtils.isEmpty(str) || str.endsWith(".")) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf(".");
        return iLastIndexOf != -1 ? str.substring(iLastIndexOf + 1).toLowerCase(Locale.US) : "";
    }

    public static String r(C1922q c1922q) {
        if (c1922q.o(p238sd.b.f37700a)) {
            return "SHA256";
        }
        if (c1922q.o(p238sd.b.c)) {
            return "SHA512";
        }
        if (c1922q.o(p238sd.b.f37705g)) {
            return "SHAKE128";
        }
        if (c1922q.o(p238sd.b.f37706h)) {
            return "SHAKE256";
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + c1922q);
    }

    public static final void s() {
        if (f30198a == null) {
            synchronized (a.class) {
                f30198a = new e();
            }
        }
    }

    public static boolean t() {
        synchronized (AiAudioForegroundService.f27205a) {
            if (!AiAudioForegroundService.c && !AiAudioForegroundService.f27207d) {
                AiAudioForegroundService.c = true;
                return true;
            }
            return false;
        }
    }

    public static final String w(String str, Map map) {
        Object obj = map.get(str);
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof String)) {
            throw new IllegalArgumentException(str.concat(" must be a string").toString());
        }
        String string = q.l1((String) obj).toString();
        if (string.length() > 0) {
            return string;
        }
        return null;
    }

    public static void x(Class cls) {
        String name = cls.getName();
        com.ugreen.unisdk.h6magic.custom.ota.a.V(new ProtocolViolationException(androidx.media3.common.d.i("It is not allowed to subscribe with a(n) ", name, " multiple times. Please create a fresh instance of ", name, " and subscribe that to the target source instead.")));
    }

    public static final boolean y(String str, Map map) {
        Object obj = map.get(str);
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw new IllegalArgumentException(str.concat(" must be a boolean"));
    }

    public static final double z(String str, Map map) {
        Object obj = map.get(str);
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            return number.doubleValue();
        }
        throw new IllegalArgumentException(str.concat(" must be a number"));
    }

    public abstract void u(int i3);

    public abstract void v(Typeface typeface, boolean z10);
}
