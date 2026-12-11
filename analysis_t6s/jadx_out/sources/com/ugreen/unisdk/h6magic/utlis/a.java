package com.ugreen.unisdk.h6magic.utlis;

import A.n;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.util.Base64;
import androidx.compose.foundation.text.o;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.C0963v;
import androidx.p011lifecycle.V;
import com.alibaba.fastjson.asm.Opcodes;
import com.jieli.bluetooth_connect.impl.BluetoothManager;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.luck.picture.lib.config.PictureMimeType;
import com.realsil.sdk.bbpro.params.Mmi;
import com.swmansion.rnscreens.Y;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.webview.refactor.k;
import j$.time.LocalDateTime;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.q;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements p212qa.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static k f29932b;
    public static com.ugreen.webview.refactor.i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static k f29933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static com.ugreen.webview.refactor.g f29934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f29935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static com.ugreen.common.dbmigr.e f29936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static com.ugreen.unisdk.h6magic.jl.operate.d f29937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static com.facebook.react.runtime.j f29938i;
    public static C0963v j;
    public static final b k = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29939a;

    public /* synthetic */ a(int i3) {
        this.f29939a = i3;
    }

    public static final int a(Byte b10) {
        if (b10 == null) {
            return 0;
        }
        if (b10.byteValue() == -1) {
            return 29999;
        }
        if (b10.byteValue() == -2) {
            return 1;
        }
        return b10.byteValue() + 19900;
    }

    public static final void b() {
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        short year = (short) localDateTimeNow.getYear();
        byte monthValue = (byte) localDateTimeNow.getMonthValue();
        byte dayOfMonth = (byte) localDateTimeNow.getDayOfMonth();
        byte hour = (byte) localDateTimeNow.getHour();
        byte minute = (byte) localDateTimeNow.getMinute();
        byte second = (byte) localDateTimeNow.getSecond();
        StringBuilder sbL = androidx.media3.common.d.l(year, monthValue, "sendCurrentTimeToMagic year: ", ", month: ", ",day: ");
        androidx.media3.common.d.B(sbL, dayOfMonth, ",hour: ", hour, ",minute: ");
        sbL.append((int) minute);
        sbL.append(",second: ");
        sbL.append((int) second);
        String log = sbL.toString();
        kotlin.jvm.internal.h.g(log, "log");
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", log);
        byte[] bArrArray = ByteBuffer.allocate(9).order(ByteOrder.BIG_ENDIAN).put(Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE).put((byte) 7).putShort(year).put(monthValue).put(dayOfMonth).put(hour).put(minute).put(second).array();
        kotlin.jvm.internal.h.f(bArrArray, "array(...)");
        String log2 = "sendCurrentTimeToMagic CustomCmdData: " + J.c.e0(bArrArray, true);
        kotlin.jvm.internal.h.g(log2, "log");
        Log.e("FatFileHelper", log2);
    }

    public static final void c(byte b10) {
        a aVar = p212qa.b.f37472a;
        if (-128 > b10 || b10 >= 128) {
            throw new IllegalArgumentException("表盘序号需在0-255范围内");
        }
        byte[] bArrArray = ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).put((byte) 32).put((byte) 2).put((byte) 9).put(b10).array();
        kotlin.jvm.internal.h.f(bArrArray, "array(...)");
        p212qa.b.a(new a(4), false, bArrArray);
    }

    public static void d(Function2 function2, int i3) {
        String log = "获取遥控翻页类型 type: " + i3;
        kotlin.jvm.internal.h.g(log, "log");
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", log);
        a aVar = p212qa.b.f37472a;
        byte b10 = (byte) i3;
        if (b10 < 0 || b10 >= 2) {
            throw new IllegalArgumentException("设置类型需为0或1");
        }
        byte[] bArrArray = ByteBuffer.allocate(3).order(ByteOrder.BIG_ENDIAN).put((byte) 49).put((byte) 1).put(b10).array();
        kotlin.jvm.internal.h.f(bArrArray, "array(...)");
        p212qa.b.a(new n(i3, function2, 15), false, bArrArray);
    }

    public static void f(int i3, int i10, String str) {
        byte b10;
        byte b11 = (byte) i10;
        StringBuilder sbQ = D0.c.q("上传静态壁纸... imagePath: ", i3, str, ", wallPaperIndex:", ", mode: ");
        sbQ.append(i10);
        sbQ.append(", mode.toByte(): ");
        sbQ.append((int) b11);
        String log = sbQ.toString();
        kotlin.jvm.internal.h.g(log, "log");
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", log);
        if (i3 >= 29999) {
            b10 = -1;
        } else {
            b10 = i3 == 1 ? (byte) -2 : (byte) (i3 - 19900);
        }
        byte b12 = b10;
        Handler handler = com.ugreen.unisdk.h6magic.jl.operate.g.f29931a;
        Context context = com.bumptech.glide.e.c;
        if (context == null) {
            kotlin.jvm.internal.h.n("mApplication");
            throw null;
        }
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = com.bumptech.glide.d.j;
        kotlin.jvm.internal.h.d(cVar);
        p185oa.b bVar = com.bumptech.glide.d.f19270i;
        kotlin.jvm.internal.h.d(bVar);
        com.ugreen.unisdk.h6magic.jl.operate.g.a(context, cVar, bVar, b11, b12, str, b11 == 0 ? Opcodes.ARETURN : 320, b11 == 0 ? 90 : 172, new i(i10, str, i3, b12));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.Object, java.lang.String] */
    public static void g(String base64String, int i3, k kVar, com.ugreen.webview.refactor.i iVar) {
        byte b10;
        kotlin.jvm.internal.h.g(base64String, "base64String");
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", "setCustomWallpaper onStart 设置自定义壁纸...");
        if (i3 != 1) {
            ExecutorService executorService = p222ra.a.f37524a;
            byte[] bArrDecode = Base64.decode(q.d1(base64String, ","), 0);
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
            Context context = com.bumptech.glide.e.c;
            if (context == null) {
                kotlin.jvm.internal.h.n("mApplication");
                throw null;
            }
            File file = new File(context.getFilesDir(), "images");
            if (!file.exists()) {
                file.mkdirs();
            }
            p222ra.a.f37524a.execute(new com.facebook.react.devsupport.l(file, bitmapDecodeByteArray, i3, kVar, iVar));
            return;
        }
        Context context2 = com.bumptech.glide.e.c;
        if (context2 == null) {
            kotlin.jvm.internal.h.n("mApplication");
            throw null;
        }
        String str = context2.getExternalFilesDir(null) + "/wallpaper/1.gif";
        int iP0 = q.P0(str, '/', 0, 6);
        String strSubstring = str.substring(0, iP0);
        kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(iP0 + 1);
        kotlin.jvm.internal.h.f(strSubstring2, "substring(...)");
        String strSubstring3 = strSubstring2.substring(0, q.P0(strSubstring2, '.', 0, 6));
        kotlin.jvm.internal.h.f(strSubstring3, "substring(...)");
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ?? O5 = o.o(strSubstring, strSubstring3, PictureMimeType.JPG);
        ref$ObjectRef.element = O5;
        if (i3 >= 29999) {
            b10 = -1;
        } else {
            b10 = i3 == 1 ? (byte) -2 : (byte) (i3 - 19900);
        }
        byte b11 = b10;
        f29932b = kVar;
        c = iVar;
        String log = "createPreviewPicture previewName: " + strSubstring3 + ", targetImgPath: " + ((Object) O5) + ", wallPaperIndex: " + i3 + ", onWallPaperIndex: " + ((int) b11);
        kotlin.jvm.internal.h.g(log, "log");
        Log.e("FatFileHelper", log);
        D.A(A.h(V.f13169i), null, null, new MagicUtils$createPreviewPicture$1(str, ref$ObjectRef, i3, b11, null), 3);
    }

    public static void h(int i3, int i10) {
        String log = "设置遥控翻页类型 type: " + i3 + ", value: " + i10;
        kotlin.jvm.internal.h.g(log, "log");
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", log);
        byte b10 = (byte) i3;
        byte b11 = (byte) i10;
        if (b10 < 0 || b10 >= 2) {
            throw new IllegalArgumentException("设置类型需为0或1");
        }
        if (b10 != 0 ? b11 < 0 || b11 >= 3 : b11 < 0 || b11 >= 2) {
            throw new IllegalArgumentException("参数值超出允许范围");
        }
        byte[] bArrArray = ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).put((byte) 48).put((byte) 2).put(b10).put(b11).array();
        kotlin.jvm.internal.h.f(bArrArray, "array(...)");
        String log2 = "发送命令：" + J.c.e0(bArrArray, true);
        kotlin.jvm.internal.h.g(log2, "log");
        Log.e("FatFileHelper", log2);
        p212qa.b.a(new a(6), false, bArrArray);
    }

    public void e() {
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", "SDK 初始化成功！");
        p212qa.b.f37472a = new a(3);
        com.ugreen.common.dbmigr.e eVar = new com.ugreen.common.dbmigr.e(14);
        Log.e("FatFileHelper", "开启数据上报监听...");
        byte[] bArrArray = ByteBuffer.allocate(3).order(ByteOrder.BIG_ENDIAN).put((byte) 15).put((byte) 1).put((byte) 0).array();
        kotlin.jvm.internal.h.f(bArrArray, "array(...)");
        p212qa.b.a(new Y(eVar, 5), false, bArrArray);
        f29935f = true;
        com.ugreen.common.dbmigr.e eVar2 = f29936g;
        if (eVar2 != null) {
            eVar2.invoke(2);
        }
        boolean z11 = l.f27667a;
        Log.e("FatFileHelper", "SDK 初始化成功！");
        k kVar = f29933d;
        if (kVar != null) {
            kVar.invoke(2);
        }
        b();
        C0963v c0963v = j;
        if (c0963v != null) {
            D.A(c0963v, null, null, new MagicUtils$requestPairMagic$1(null), 3);
            return;
        }
        BluetoothManager bluetoothManager = p199pa.d.e().f37156b;
        if (bluetoothManager.isPaired(bluetoothManager.getConnectedDevice())) {
            return;
        }
        Log.e("FatFileHelper", "connectMagic isPaired..............");
        p199pa.d.e().f37156b.tryToPair(p199pa.d.e().f37156b.getConnectedDevice());
    }

    @Override // p212qa.d
    public void k(BluetoothDevice bluetoothDevice, byte[] bArr) {
        switch (this.f29939a) {
            case 4:
                boolean z10 = l.f27667a;
                Log.e("FatFileHelper", "通知设备壁纸发送完成：成功");
                com.ugreen.webview.refactor.i iVar = c;
                if (iVar != null) {
                    iVar.invoke(1);
                }
                break;
            case 5:
                boolean z11 = l.f27667a;
                Log.e("FatFileHelper", "设置歌词颜色：成功");
                com.ugreen.rnmodule.ear.controller.e eVar = new com.ugreen.rnmodule.ear.controller.e(4);
                Log.e("FatFileHelper", "获取歌词颜色...");
                a aVar = p212qa.b.f37472a;
                byte[] bArrArray = ByteBuffer.allocate(3).order(ByteOrder.BIG_ENDIAN).put((byte) 17).put((byte) 1).put((byte) 0).array();
                kotlin.jvm.internal.h.f(bArrArray, "array(...)");
                p212qa.b.a(new e(eVar), false, bArrArray);
                break;
            default:
                boolean z12 = l.f27667a;
                Log.e("FatFileHelper", "设置遥控翻页类型：成功");
                break;
        }
    }

    @Override // p212qa.d
    public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        switch (this.f29939a) {
            case 4:
                String log = "通知设备壁纸发送完成失败：" + (baseError != null ? baseError.getMessage() : null);
                kotlin.jvm.internal.h.g(log, "log");
                boolean z10 = l.f27667a;
                Log.e("FatFileHelper", log);
                com.ugreen.webview.refactor.i iVar = c;
                if (iVar != null) {
                    iVar.invoke(0);
                }
                break;
            case 5:
                String log2 = "设置歌词颜色：" + (baseError != null ? baseError.getMessage() : null);
                kotlin.jvm.internal.h.g(log2, "log");
                boolean z11 = l.f27667a;
                Log.e("FatFileHelper", log2);
                break;
            default:
                String log3 = "设置遥控翻页类型：失败：" + (baseError != null ? baseError.getMessage() : null);
                kotlin.jvm.internal.h.g(log3, "log");
                boolean z12 = l.f27667a;
                Log.e("FatFileHelper", log3);
                if (baseError != null) {
                    new BaseError(baseError.getCode(), baseError.getSubCode(), baseError.getMessage());
                }
                break;
        }
    }
}
