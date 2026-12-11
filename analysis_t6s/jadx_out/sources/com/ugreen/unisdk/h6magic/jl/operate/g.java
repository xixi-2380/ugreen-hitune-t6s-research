package com.ugreen.unisdk.h6magic.jl.operate;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.bumptech.glide.load.resource.bitmap.y;
import com.google.common.reflect.x;
import com.jieli.jl_bt_ota.util.FileUtil;
import com.jieli.jl_fatfs.utils.FatUtil;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.ugreen.common.l;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.h;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Handler f29931a = new Handler(Looper.getMainLooper());

    public static void a(Context context, c jlFileConvertOperate, p185oa.b jlSdkPlugin, byte b10, byte b11, String picturePath, int i3, int i10, p257ua.a aVar) {
        h.g(context, "context");
        h.g(jlFileConvertOperate, "jlFileConvertOperate");
        h.g(jlSdkPlugin, "jlSdkPlugin");
        h.g(picturePath, "picturePath");
        d dVar = new d(b10, i3, i10, context, jlFileConvertOperate, picturePath, jlSdkPlugin, aVar);
        if (com.ugreen.unisdk.h6magic.utlis.a.f29937h != null) {
            com.ugreen.unisdk.h6magic.utlis.a.f29937h = null;
        }
        com.ugreen.unisdk.h6magic.utlis.a.f29937h = dVar;
        com.ugreen.unisdk.h6magic.utlis.a aVar2 = p212qa.b.f37472a;
        if (-128 > b11 || b11 >= 128) {
            throw new IllegalArgumentException("表盘序号需在0-255范围内");
        }
        byte[] bArrArray = ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).put((byte) 32).put((byte) 2).put(b10).put(b11).array();
        h.f(bArrArray, "array(...)");
        p212qa.b.a(new f(b10, i3, i10, context, jlFileConvertOperate, picturePath, jlSdkPlugin, aVar), false, bArrArray);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00ca  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v13, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, java.lang.String] */
    public static void b(c cVar, p185oa.b bVar, byte b10, String str, int i3, int i10, p257ua.a aVar) {
        Bitmap bitmapCreateBitmap;
        String str2;
        String strSubstring = str.substring(0, q.P0(str, '/', 0, 6));
        h.f(strSubstring, "substring(...)");
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = strSubstring.concat("/ANI3.RES");
        if (b10 == 0) {
            ref$ObjectRef.element = strSubstring.concat("/TANI3.RES");
        }
        c("sendPictureToDeviceTask mode: " + ((int) b10) + ", targetFilePath: " + ref$ObjectRef.element);
        String targetFilePath = (String) ref$ObjectRef.element;
        x xVar = new x(25, bVar, ref$ObjectRef, aVar);
        cVar.getClass();
        h.g(targetFilePath, "targetFilePath");
        if (((p185oa.b) cVar.f29910b).f36302b != null) {
            x xVar2 = new x(cVar, xVar, targetFilePath);
            com.ugreen.unisdk.h6magic.customdial.e eVar = com.ugreen.unisdk.h6magic.customdial.e.f29903g;
            eVar.getClass();
            if (i3 == 0 || i10 == 0) {
                new BaseError(4097, FatUtil.getFatFsErrorCodeMsg(4097));
                xVar2.w();
                return;
            }
            StringBuilder sbQ = D0.c.q("saveScaleBitmap 设置壁纸 path: ", i3, str, ", targetWidth: ", ", targetHeight: ");
            sbQ.append(i10);
            String string = sbQ.toString();
            h.d(string);
            Log.d("JingJia_log", string);
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
            if (bitmapDecodeFile == null) {
                bitmapCreateBitmap = null;
            } else {
                float width = bitmapDecodeFile.getWidth();
                float height = bitmapDecodeFile.getHeight();
                float fMax = Math.max(i3 / width, i10 / height);
                int iRound = Math.round(width * fMax);
                int iRound2 = Math.round(height * fMax);
                bitmapCreateBitmap = Bitmap.createBitmap(Bitmap.createScaledBitmap(bitmapDecodeFile, iRound, iRound2, true), (iRound - i3) / 2, (iRound2 - i10) / 2, i3, i10);
            }
            if (bitmapCreateBitmap == null) {
                str2 = null;
            } else {
                StringBuilder sbQ2 = D0.c.q("temp saveScaleBitmap 设置壁纸 path: ", i3, str, ", targetWidth: ", ", targetHeight: ");
                sbQ2.append(i10);
                String string2 = sbQ2.toString();
                h.d(string2);
                Log.d("JingJia_log", string2);
                String str3 = str.substring(0, str.lastIndexOf("/") + 1) + "temp" + str.substring(str.lastIndexOf("."));
                if (FileUtil.bitmapToFile(bitmapCreateBitmap, str3, 100)) {
                    str2 = str3;
                } else {
                    str2 = null;
                }
            }
            if (str2 == null) {
                new BaseError(5, FatUtil.getFatFsErrorCodeMsg(5));
                xVar2.w();
            } else if (p265va.c.e().getDeviceInfo(p265va.c.e().f37967i) != null) {
                eVar.f29908f.bitmapConvert(1, str2, targetFilePath, new y(eVar, xVar2, targetFilePath));
            } else {
                new BaseError(3, "can not read device sdk type");
                xVar2.w();
            }
        }
    }

    public static void c(String str) {
        h.d(str);
        Log.e("JLPictureOperate", str);
        boolean z10 = l.f27667a;
        com.tencent.mars.xlog.Log.e("JLPictureOperate", str);
    }
}
