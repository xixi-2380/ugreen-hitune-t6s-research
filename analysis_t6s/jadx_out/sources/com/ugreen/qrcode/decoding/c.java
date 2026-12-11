package com.ugreen.qrcode.decoding;

import C4.D;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.hardware.Camera;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Vibrator;
import android.preference.PreferenceManager;
import android.util.Log;
import android.widget.Toast;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.result.ParsedResultType;
import com.iflytek.sparkchain.utils.DataUtil;
import com.quick.qt.analytics.pro.az;
import com.ugreen.iot.R;
import com.ugreen.qrcode.CaptureActivity;
import com.ugreen.qrcode.view.ViewfinderView;
import java.util.EnumMap;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;
import p194p5.l;
import p194p5.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CaptureActivity f29404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f29405b;
    public CaptureActivityHandler$State c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N9.d f29406d;

    public c(CaptureActivity captureActivity, Set set, EnumMap enumMap, String str, N9.d dVar) {
        this.f29404a = captureActivity;
        g gVar = new g(captureActivity, set, enumMap, str, new Q9.a(captureActivity.c));
        this.f29405b = gVar;
        gVar.start();
        this.c = CaptureActivityHandler$State.SUCCESS;
        this.f29406d = dVar;
        synchronized (dVar) {
            D d10 = dVar.c;
            if (d10 != null && !dVar.f3817h) {
                ((Camera) d10.f568d).startPreview();
                dVar.f3817h = true;
                dVar.f3813d = new N9.b(dVar.f3811a, (Camera) d10.f568d);
            }
        }
        b();
    }

    public final void a() {
        this.c = CaptureActivityHandler$State.DONE;
        N9.d dVar = this.f29406d;
        synchronized (dVar) {
            try {
                N9.b bVar = dVar.f3813d;
                if (bVar != null) {
                    bVar.c();
                    dVar.f3813d = null;
                }
                D d10 = dVar.c;
                if (d10 != null && dVar.f3817h) {
                    ((Camera) d10.f568d).stopPreview();
                    N9.e eVar = dVar.f3819l;
                    eVar.f3821b = null;
                    eVar.c = 0;
                    dVar.f3817h = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g gVar = this.f29405b;
        gVar.getClass();
        try {
            ((CountDownLatch) gVar.f29416e).await();
        } catch (InterruptedException unused) {
        }
        Message.obtain((e) gVar.f29415d, R.id.quit).sendToTarget();
        try {
            this.f29405b.join(500L);
        } catch (InterruptedException unused2) {
        }
        removeMessages(R.id.decode_succeeded);
        removeMessages(R.id.decode_failed);
    }

    public final void b() {
        if (this.c == CaptureActivityHandler$State.SUCCESS) {
            this.c = CaptureActivityHandler$State.PREVIEW;
            g gVar = this.f29405b;
            gVar.getClass();
            try {
                ((CountDownLatch) gVar.f29416e).await();
            } catch (InterruptedException unused) {
            }
            this.f29406d.d((e) gVar.f29415d);
            ViewfinderView viewfinderView = this.f29404a.c;
            Bitmap bitmap = viewfinderView.c;
            viewfinderView.c = null;
            if (bitmap != null) {
                bitmap.recycle();
            }
            viewfinderView.invalidate();
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        ActivityInfo activityInfo;
        float f10;
        Bitmap bitmapCopy;
        Ac.c lVar;
        BarcodeFormat barcodeFormat;
        MediaPlayer mediaPlayer;
        int i3 = message.what;
        if (i3 == R.id.restart_preview) {
            b();
            return;
        }
        if (i3 != R.id.decode_succeeded) {
            if (i3 == R.id.decode_failed) {
                this.c = CaptureActivityHandler$State.PREVIEW;
                N9.d dVar = this.f29406d;
                g gVar = this.f29405b;
                gVar.getClass();
                try {
                    ((CountDownLatch) gVar.f29416e).await();
                } catch (InterruptedException unused) {
                }
                dVar.d((e) gVar.f29415d);
                return;
            }
            if (i3 == R.id.return_scan_result) {
                this.f29404a.setResult(-1, (Intent) message.obj);
                this.f29404a.finish();
                return;
            }
            if (i3 == R.id.launch_product_query) {
                String str = (String) message.obj;
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.addFlags(524288);
                intent.setData(Uri.parse(str));
                ResolveInfo resolveInfoResolveActivity = this.f29404a.getPackageManager().resolveActivity(intent, DataUtil.SIZE_64K);
                String str2 = (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) ? null : activityInfo.packageName;
                if (str2 != null && (str2.equals("com.android.browser") || str2.equals("com.android.chrome"))) {
                    intent.setPackage(str2);
                    intent.addFlags(ClientDefaults.MAX_MSG_SIZE);
                    intent.putExtra("com.android.browser.application_id", str2);
                }
                try {
                    this.f29404a.startActivity(intent);
                    return;
                } catch (ActivityNotFoundException unused2) {
                    Log.w(az.aF, "Can't find anything to handle VIEW of URI");
                    return;
                }
            }
            return;
        }
        this.c = CaptureActivityHandler$State.SUCCESS;
        Bundle data = message.getData();
        int i10 = 1;
        if (data != null) {
            byte[] byteArray = data.getByteArray("barcode_bitmap");
            bitmapCopy = byteArray != null ? BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, null).copy(Bitmap.Config.ARGB_8888, true) : null;
            f10 = data.getFloat("barcode_scaled_factor");
        } else {
            f10 = 1.0f;
            bitmapCopy = null;
        }
        CaptureActivity captureActivity = this.f29404a;
        com.google.zxing.f fVar = (com.google.zxing.f) message.obj;
        captureActivity.getClass();
        Log.e("TAG", "handleDecode:" + fVar);
        Toast.makeText(captureActivity, "handleDecode:" + fVar, 0).show();
        captureActivity.k.h();
        captureActivity.f29390d = fVar;
        m[] mVarArr = m.f37093a;
        int length = mVarArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                lVar = new l(fVar.f22152a, 3);
                break;
            }
            lVar = mVarArr[i11].d(fVar);
            if (lVar != null) {
                break;
            } else {
                i11++;
            }
        }
        int i12 = P9.a.f4107a[((ParsedResultType) lVar.f158b).ordinal()];
        G1.b bVar = new G1.b(captureActivity, lVar, fVar);
        boolean z10 = bitmapCopy != null;
        if (z10) {
            b bVar2 = captureActivity.f29396l;
            synchronized (bVar2) {
                try {
                    if (bVar2.c && (mediaPlayer = bVar2.f29402b) != null) {
                        mediaPlayer.start();
                    }
                    if (bVar2.f29403d) {
                        ((Vibrator) bVar2.f29401a.getSystemService("vibrator")).vibrate(200L);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            com.google.zxing.g[] gVarArr = fVar.c;
            if (gVarArr != null && gVarArr.length > 0) {
                Canvas canvas = new Canvas(bitmapCopy);
                Paint paint = new Paint();
                paint.setColor(captureActivity.getResources().getColor(R.color.result_points));
                if (gVarArr.length == 2) {
                    paint.setStrokeWidth(4.0f);
                    CaptureActivity.b(canvas, paint, gVarArr[0], gVarArr[i10], f10);
                } else if (gVarArr.length == 4 && ((barcodeFormat = fVar.f22154d) == BarcodeFormat.UPC_A || barcodeFormat == BarcodeFormat.EAN_13)) {
                    CaptureActivity.b(canvas, paint, gVarArr[0], gVarArr[i10], f10);
                    CaptureActivity.b(canvas, paint, gVarArr[2], gVarArr[3], f10);
                } else {
                    paint.setStrokeWidth(10.0f);
                    for (com.google.zxing.g gVar2 : gVarArr) {
                        if (gVar2 != null) {
                            canvas.drawPoint(gVar2.f22156a * f10, gVar2.f22157b * f10, paint);
                        }
                    }
                }
            }
        } else {
            i10 = 1;
        }
        int i13 = M9.c.f3462a[captureActivity.f29392f.ordinal()];
        if (i13 == i10 || i13 == 2) {
            captureActivity.c(fVar, bVar, bitmapCopy);
            return;
        }
        if (i13 == 3) {
            captureActivity.c(fVar, bVar, bitmapCopy);
            return;
        }
        if (i13 != 4) {
            return;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(captureActivity);
        if (!z10 || !defaultSharedPreferences.getBoolean("preferences_bulk_mode", false)) {
            PreferenceManager.getDefaultSharedPreferences(captureActivity);
            captureActivity.c.setVisibility(8);
            ((Ac.c) bVar.f2102b).j1().replace("\r", "");
            return;
        }
        Toast.makeText(captureActivity.getApplicationContext(), captureActivity.getResources().getString(R.string.msg_bulk_mode_scanned) + " (" + fVar.f22152a + ')', 0).show();
        c cVar = captureActivity.f29389b;
        if (cVar != null) {
            cVar.sendEmptyMessageDelayed(R.id.restart_preview, 1000L);
        }
        captureActivity.c.setVisibility(0);
        captureActivity.f29390d = null;
    }
}
