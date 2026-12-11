package com.ugreen.unisdk.h6magic.utlis;

import android.content.Context;
import android.os.Handler;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.webview.refactor.k;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements p257ua.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f29940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Serializable f29941b;

    public /* synthetic */ c(byte b10, Object obj) {
        this.f29940a = b10;
        this.f29941b = (Serializable) obj;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public static c a(byte[] bArr) {
        p149l8.c cVar;
        if (bArr.length < 2) {
            return null;
        }
        byte b10 = bArr[0];
        byte b11 = bArr[1];
        ArrayList arrayList = new ArrayList();
        int length = bArr.length - 2;
        do {
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, bArr.length - length, bArr2, 0, length);
            if (length < 3) {
                cVar = null;
            } else {
                byte b12 = bArr2[0];
                int i3 = (bArr2[1] << 8) | (bArr2[2] & 255);
                if (length < i3 + 3) {
                    cVar = null;
                } else {
                    byte[] bArr3 = new byte[i3];
                    System.arraycopy(bArr2, 3, bArr3, 0, i3);
                    cVar = new p149l8.c(b12, bArr3);
                }
            }
            if (cVar == null) {
                break;
            }
            arrayList.add(cVar);
            length -= cVar.f35649b.length + 3;
        } while (length > 0);
        return new c(b10, arrayList);
    }

    @Override // p257ua.a
    public void onError(int i3) {
        String log = "发送预览图 onError: " + i3;
        kotlin.jvm.internal.h.g(log, "log");
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", log);
    }

    @Override // p257ua.a
    public void onProgress(float f10) {
        String log = "发送预览图 onProgress: " + f10;
        kotlin.jvm.internal.h.g(log, "log");
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", log);
        k kVar = a.f29932b;
        if (kVar != null) {
            kVar.invoke(Integer.valueOf((int) (((double) f10) * 0.3d)));
        }
    }

    @Override // p257ua.a
    public void onStart(String str) {
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", "发送预览图 onStart");
    }

    @Override // p257ua.a
    public void onSuccess() {
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", "发送预览图 onSuccess");
        String picturePath = (String) this.f29941b;
        String log = "上传GIF壁纸... imagePath: " + picturePath;
        kotlin.jvm.internal.h.g(log, "log");
        Log.e("FatFileHelper", log);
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
        byte b10 = this.f29940a;
        h hVar = new h(b10);
        kotlin.jvm.internal.h.g(picturePath, "picturePath");
        a aVar = p212qa.b.f37472a;
        if (-128 > b10 || b10 >= 128) {
            throw new IllegalArgumentException("表盘序号需在0-255范围内");
        }
        byte[] bArrArray = ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).put((byte) 32).put((byte) 2).put((byte) 2).put(b10).array();
        kotlin.jvm.internal.h.f(bArrArray, "array(...)");
        p212qa.b.a(new D1.e(context, cVar, bVar, picturePath, hVar), false, bArrArray);
    }

    public c(String str, byte b10) {
        this.f29941b = str;
        this.f29940a = b10;
    }
}
