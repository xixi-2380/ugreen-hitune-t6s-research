package com.ugreen.qrcode.decoding;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.zxing.ReaderException;
import com.ugreen.iot.R;
import com.ugreen.qrcode.CaptureActivity;
import java.io.ByteArrayOutputStream;
import java.util.EnumMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CaptureActivity f29410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.zxing.c f29411b;
    public boolean c = true;

    public e(CaptureActivity captureActivity, EnumMap enumMap) {
        com.google.zxing.c cVar = new com.google.zxing.c();
        this.f29411b = cVar;
        cVar.c(enumMap);
        this.f29410a = captureActivity;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message == null || !this.c) {
            return;
        }
        int i3 = message.what;
        if (i3 != R.id.decode) {
            if (i3 == R.id.quit) {
                this.c = false;
                Looper.myLooper().quit();
                return;
            }
            return;
        }
        byte[] bArr = (byte[]) message.obj;
        int i10 = message.arg1;
        int i11 = message.arg2;
        com.google.zxing.c cVar = this.f29411b;
        byte[] bArr2 = new byte[bArr.length];
        for (int i12 = 0; i12 < i11; i12++) {
            for (int i13 = 0; i13 < i10; i13++) {
                bArr2[(((i13 * i11) + i11) - i12) - 1] = bArr[(i12 * i10) + i13];
            }
        }
        CaptureActivity captureActivity = this.f29410a;
        Rect rectB = captureActivity.f29388a.b();
        com.google.zxing.f fVarB = null;
        com.google.zxing.d dVar = rectB == null ? null : new com.google.zxing.d(bArr2, i11, i10, rectB.left, rectB.top, rectB.width(), rectB.height());
        if (dVar != null) {
            com.google.zxing.a aVar = new com.google.zxing.a(new p208q5.d(dVar));
            try {
                if (cVar.f22131b == null) {
                    cVar.c(null);
                }
                fVarB = cVar.b(aVar);
            } catch (ReaderException unused) {
            } finally {
                cVar.reset();
            }
        }
        c cVar2 = captureActivity.f29389b;
        if (fVarB == null) {
            if (cVar2 != null) {
                Message.obtain(cVar2, R.id.decode_failed).sendToTarget();
                return;
            }
            return;
        }
        if (cVar2 != null) {
            Message messageObtain = Message.obtain(cVar2, R.id.decode_succeeded, fVarB);
            Bundle bundle = new Bundle();
            int i14 = dVar.f1058b;
            int i15 = i14 / 2;
            int i16 = dVar.c / 2;
            int[] iArr = new int[i15 * i16];
            byte[] bArr3 = dVar.f22132d;
            int i17 = dVar.f22136h;
            int i18 = dVar.f22133e;
            int i19 = (i17 * i18) + dVar.f22135g;
            for (int i20 = 0; i20 < i16; i20++) {
                int i21 = i20 * i15;
                for (int i22 = 0; i22 < i15; i22++) {
                    iArr[i21 + i22] = ((bArr3[(i22 * 2) + i19] & 255) * 65793) | (-16777216);
                }
                i19 += i18 * 2;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, 0, i15, i15, i16, Bitmap.Config.ARGB_8888);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 50, byteArrayOutputStream);
            bundle.putByteArray("barcode_bitmap", byteArrayOutputStream.toByteArray());
            bundle.putFloat("barcode_scaled_factor", i15 / i14);
            messageObtain.setData(bundle);
            messageObtain.sendToTarget();
        }
    }
}
