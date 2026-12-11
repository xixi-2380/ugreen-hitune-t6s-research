package com.ugreen.qrcode;

import A4.m;
import C4.D;
import N9.d;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.hardware.Camera;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.Message;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.f;
import com.google.zxing.g;
import com.quick.qt.analytics.pro.az;
import com.ugreen.iot.R;
import com.ugreen.qrcode.camera.FrontLightMode;
import com.ugreen.qrcode.decoding.IntentSource;
import com.ugreen.qrcode.decoding.a;
import com.ugreen.qrcode.decoding.b;
import com.ugreen.qrcode.decoding.c;
import com.ugreen.qrcode.decoding.h;
import com.ugreen.qrcode.view.ViewfinderView;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class CaptureActivity extends Activity implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String[] f29387o = {"http://zxing.appspot.com/scan", "zxing://scan/"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f29388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f29389b;
    public ViewfinderView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f29390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IntentSource f29392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f29393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Set f29394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EnumMap f29395i;
    public String j;
    public E4.c k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f29396l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a f29397m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f29398n = false;

    static {
        EnumSet.of(ResultMetadataType.ISSUE_NUMBER, ResultMetadataType.SUGGESTED_PRICE, ResultMetadataType.ERROR_CORRECTION_LEVEL, ResultMetadataType.POSSIBLE_COUNTRY);
    }

    public static void b(Canvas canvas, Paint paint, g gVar, g gVar2, float f10) {
        if (gVar == null || gVar2 == null) {
            return;
        }
        canvas.drawLine(f10 * gVar.f22156a, f10 * gVar.f22157b, f10 * gVar2.f22156a, f10 * gVar2.f22157b, paint);
    }

    public final void a() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.app_name));
        builder.setMessage(getString(R.string.msg_camera_framework_bug));
        builder.setPositiveButton(R.string.button_ok, new h(this));
        builder.setOnCancelListener(new h(this));
        builder.show();
    }

    public final void c(f fVar, G1.b bVar, Bitmap bitmap) {
        if (bitmap != null) {
            ViewfinderView viewfinderView = this.c;
            viewfinderView.c = bitmap;
            viewfinderView.invalidate();
        }
        long longExtra = getIntent() != null ? getIntent().getLongExtra("RESULT_DISPLAY_DURATION_MS", 1500L) : 1500L;
        int i3 = 0;
        if (longExtra > 0) {
            String strValueOf = String.valueOf(fVar);
            if (strValueOf.length() > 32) {
                strValueOf.substring(0, 32);
            }
        }
        int i10 = M9.c.f3462a[this.f29392f.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            String str = this.f29393g.substring(0, this.f29393g.lastIndexOf("/scan")) + "?q=" + ((Object) ((Ac.c) bVar.f2102b).j1().replace("\r", "")) + "&source=zxing";
            c cVar = this.f29389b;
            if (cVar != null) {
                Message messageObtain = Message.obtain(cVar, R.id.launch_product_query, str);
                if (longExtra > 0) {
                    this.f29389b.sendMessageDelayed(messageObtain, longExtra);
                    return;
                } else {
                    this.f29389b.sendMessage(messageObtain);
                    return;
                }
            }
            return;
        }
        Intent intent = new Intent(getIntent().getAction());
        intent.addFlags(524288);
        intent.putExtra("SCAN_RESULT", fVar.f22152a);
        intent.putExtra("SCAN_RESULT_FORMAT", fVar.f22154d.toString());
        byte[] bArr = fVar.f22153b;
        if (bArr != null && bArr.length > 0) {
            intent.putExtra("SCAN_RESULT_BYTES", bArr);
        }
        Map map = fVar.f22155e;
        if (map != null) {
            ResultMetadataType resultMetadataType = ResultMetadataType.UPC_EAN_EXTENSION;
            if (map.containsKey(resultMetadataType)) {
                intent.putExtra("SCAN_RESULT_UPC_EAN_EXTENSION", map.get(resultMetadataType).toString());
            }
            Number number = (Number) map.get(ResultMetadataType.ORIENTATION);
            if (number != null) {
                intent.putExtra("SCAN_RESULT_ORIENTATION", number.intValue());
            }
            String str2 = (String) map.get(ResultMetadataType.ERROR_CORRECTION_LEVEL);
            if (str2 != null) {
                intent.putExtra("SCAN_RESULT_ERROR_CORRECTION_LEVEL", str2);
            }
            Iterable iterable = (Iterable) map.get(ResultMetadataType.BYTE_SEGMENTS);
            if (iterable != null) {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    intent.putExtra("SCAN_RESULT_BYTE_SEGMENTS_" + i3, (byte[]) it.next());
                    i3++;
                }
            }
        }
        c cVar2 = this.f29389b;
        if (cVar2 != null) {
            Message messageObtain2 = Message.obtain(cVar2, R.id.return_scan_result, intent);
            if (longExtra > 0) {
                this.f29389b.sendMessageDelayed(messageObtain2, longExtra);
            } else {
                this.f29389b.sendMessage(messageObtain2);
            }
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x005f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(android.view.SurfaceHolder r7) throws java.lang.Throwable {
        /*
            r6 = this;
            if (r7 == 0) goto L61
            N9.d r1 = r6.f29388a
            monitor-enter(r1)
            C4.D r0 = r1.c     // Catch: java.lang.Throwable -> L5b
            if (r0 == 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            monitor-exit(r1)
            if (r0 == 0) goto L17
            java.lang.String r7 = "CaptureActivity"
            java.lang.String r0 = "initCamera() while already open -- late SurfaceView callback?"
            android.util.Log.w(r7, r0)
            return
        L17:
            N9.d r0 = r6.f29388a     // Catch: java.lang.RuntimeException -> L3f java.io.IOException -> L42
            r0.c(r7)     // Catch: java.lang.RuntimeException -> L3f java.io.IOException -> L42
            com.ugreen.qrcode.decoding.c r7 = r6.f29389b     // Catch: java.lang.RuntimeException -> L3f java.io.IOException -> L42
            if (r7 != 0) goto L45
            com.ugreen.qrcode.decoding.c r0 = new com.ugreen.qrcode.decoding.c     // Catch: java.lang.RuntimeException -> L3f java.io.IOException -> L42
            java.util.Set r7 = r6.f29394h     // Catch: java.lang.RuntimeException -> L3f java.io.IOException -> L42
            java.util.EnumMap r3 = r6.f29395i     // Catch: java.lang.RuntimeException -> L3f java.io.IOException -> L42
            java.lang.String r4 = r6.j     // Catch: java.lang.RuntimeException -> L3f java.io.IOException -> L42
            N9.d r5 = r6.f29388a     // Catch: java.lang.RuntimeException -> L3f java.io.IOException -> L42
            r2 = r7
            java.util.Set r2 = (java.util.Set) r2     // Catch: java.lang.RuntimeException -> L3f java.io.IOException -> L42
            r1 = r6
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.RuntimeException -> L39 java.io.IOException -> L3c
            r7 = r1
            r7.f29389b = r0     // Catch: java.lang.RuntimeException -> L35 java.io.IOException -> L37
            return
        L35:
            r0 = move-exception
            goto L47
        L37:
            r0 = move-exception
            goto L52
        L39:
            r0 = move-exception
            r7 = r1
            goto L47
        L3c:
            r0 = move-exception
            r7 = r1
            goto L52
        L3f:
            r0 = move-exception
            r7 = r6
            goto L47
        L42:
            r0 = move-exception
            r7 = r6
            goto L52
        L45:
            r7 = r6
            goto L5a
        L47:
            java.lang.String r1 = "CaptureActivity"
            java.lang.String r2 = "Unexpected error initializing camera"
            android.util.Log.w(r1, r2, r0)
            r6.a()
            goto L5a
        L52:
            java.lang.String r1 = "CaptureActivity"
            android.util.Log.w(r1, r0)
            r6.a()
        L5a:
            return
        L5b:
            r0 = move-exception
            r7 = r6
        L5d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5f
            throw r0
        L5f:
            r0 = move-exception
            goto L5d
        L61:
            r7 = r6
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No SurfaceHolder provided"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.qrcode.CaptureActivity.d(android.view.SurfaceHolder):void");
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(128);
        setContentView(R.layout.activity_capture);
        this.f29391e = false;
        this.k = new E4.c(this);
        this.f29396l = new b(this);
        this.f29397m = new a(this);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        this.k.b();
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i3, KeyEvent keyEvent) {
        if (i3 != 4) {
            if (i3 != 27 && i3 != 80) {
                if (i3 == 24) {
                    this.f29388a.f(true);
                } else if (i3 == 25) {
                    this.f29388a.f(false);
                    return true;
                }
            }
            return true;
        }
        IntentSource intentSource = this.f29392f;
        if (intentSource == IntentSource.NATIVE_APP_INTENT) {
            setResult(0);
            finish();
            return true;
        }
        if ((intentSource == IntentSource.NONE || intentSource == IntentSource.ZXING_LINK) && this.f29390d != null) {
            c cVar = this.f29389b;
            if (cVar != null) {
                cVar.sendEmptyMessageDelayed(R.id.restart_preview, 0L);
            }
            this.c.setVisibility(0);
            this.f29390d = null;
            return true;
        }
        return super.onKeyDown(i3, keyEvent);
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        return true;
    }

    @Override // android.app.Activity
    public final void onPause() {
        c cVar = this.f29389b;
        if (cVar != null) {
            cVar.a();
            this.f29389b = null;
        }
        E4.c cVar2 = this.k;
        synchronized (cVar2) {
            try {
                cVar2.b();
                if (cVar2.f1245a) {
                    ((CaptureActivity) cVar2.f1246b).unregisterReceiver((B6.a) cVar2.c);
                    cVar2.f1245a = false;
                } else {
                    Log.w(az.aF, "PowerStatusReceiver was never registered?");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        a aVar = this.f29397m;
        if (aVar.c != null) {
            ((SensorManager) aVar.f29399a.getSystemService(az.ac)).unregisterListener(aVar);
            aVar.f29400b = null;
            aVar.c = null;
        }
        this.f29396l.close();
        d dVar = this.f29388a;
        synchronized (dVar) {
            D d10 = dVar.c;
            if (d10 != null) {
                ((Camera) d10.f568d).release();
                dVar.c = null;
                dVar.f3814e = null;
                dVar.f3815f = null;
            }
        }
        if (!this.f29391e) {
            ((SurfaceView) findViewById(R.id.preview_view)).getHolder().removeCallback(this);
        }
        super.onPause();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0176  */
    /* JADX WARN: Code duplicated, block: B:53:0x0180  */
    @Override // android.app.Activity
    public final void onResume() throws Throwable {
        Set setNoneOf;
        int intExtra;
        super.onResume();
        this.f29388a = new d(getApplication());
        ViewfinderView viewfinderView = (ViewfinderView) findViewById(R.id.viewfinder_view);
        this.c = viewfinderView;
        viewfinderView.setCameraManager(this.f29388a);
        ((AppCompatImageView) findViewById(R.id.iv_back)).setOnClickListener(new m(this, 2));
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(R.id.iv_light);
        appCompatImageView.setOnClickListener(new M9.a(this, appCompatImageView));
        ((AppCompatImageView) findViewById(R.id.iv_gallery)).setOnClickListener(new M9.b());
        int i3 = 8;
        ((AppCompatTextView) findViewById(R.id.tv_tip_add)).getPaint().setFlags(8);
        EnumMap enumMap = null;
        this.f29389b = null;
        this.f29390d = null;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this);
        if (defaultSharedPreferences.getBoolean("preferences_orientation", true)) {
            int rotation = getWindowManager().getDefaultDisplay().getRotation();
            if (getResources().getConfiguration().orientation != 2) {
                i3 = (rotation == 0 || rotation == 3) ? 1 : 9;
            } else if (rotation == 0 || rotation == 1) {
                i3 = 0;
            }
            setRequestedOrientation(i3);
        } else {
            setRequestedOrientation(6);
        }
        this.c.setVisibility(0);
        this.f29390d = null;
        this.f29396l.c();
        a aVar = this.f29397m;
        aVar.f29400b = this.f29388a;
        CaptureActivity captureActivity = aVar.f29399a;
        if (FrontLightMode.readPref(PreferenceManager.getDefaultSharedPreferences(captureActivity)) == FrontLightMode.AUTO) {
            SensorManager sensorManager = (SensorManager) captureActivity.getSystemService(az.ac);
            Sensor defaultSensor = sensorManager.getDefaultSensor(5);
            aVar.c = defaultSensor;
            if (defaultSensor != null) {
                sensorManager.registerListener(aVar, defaultSensor, 3);
            }
        }
        E4.c cVar = this.k;
        synchronized (cVar) {
            try {
                if (cVar.f1245a) {
                    Log.w(az.aF, "PowerStatusReceiver was already registered?");
                } else {
                    ((CaptureActivity) cVar.f1246b).registerReceiver((B6.a) cVar.c, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                    cVar.f1245a = true;
                }
                cVar.h();
            } catch (Throwable th) {
                throw th;
            }
        }
        Intent intent = getIntent();
        if (defaultSharedPreferences.getBoolean("preferences_copy_to_clipboard", true) && intent != null) {
            intent.getBooleanExtra("SAVE_HISTORY", true);
        }
        this.f29392f = IntentSource.NONE;
        this.f29393g = null;
        this.f29394h = null;
        this.j = null;
        if (intent != null) {
            String action = intent.getAction();
            String dataString = intent.getDataString();
            if ("com.google.zxing.client.android.SCAN".equals(action)) {
                this.f29392f = IntentSource.NATIVE_APP_INTENT;
                Pattern pattern = com.ugreen.qrcode.decoding.d.f29407a;
                String stringExtra = intent.getStringExtra("SCAN_FORMATS");
                List listAsList = stringExtra != null ? Arrays.asList(com.ugreen.qrcode.decoding.d.f29407a.split(stringExtra)) : null;
                String stringExtra2 = intent.getStringExtra("SCAN_MODE");
                if (listAsList != null) {
                    setNoneOf = EnumSet.noneOf(BarcodeFormat.class);
                    try {
                        Iterator it = listAsList.iterator();
                        while (it.hasNext()) {
                            setNoneOf.add(BarcodeFormat.valueOf((String) it.next()));
                        }
                    } catch (IllegalArgumentException unused) {
                        if (stringExtra2 != null) {
                            setNoneOf = (Set) com.ugreen.qrcode.decoding.d.f29409d.get(stringExtra2);
                        } else {
                            setNoneOf = null;
                        }
                    }
                } else if (stringExtra2 != null) {
                    setNoneOf = (Set) com.ugreen.qrcode.decoding.d.f29409d.get(stringExtra2);
                } else {
                    setNoneOf = null;
                }
                this.f29394h = setNoneOf;
                int i10 = com.ugreen.qrcode.decoding.f.f29412a;
                Bundle extras = intent.getExtras();
                if (extras != null && !extras.isEmpty()) {
                    enumMap = new EnumMap(DecodeHintType.class);
                    for (DecodeHintType decodeHintType : DecodeHintType.values()) {
                        if (decodeHintType != DecodeHintType.CHARACTER_SET && decodeHintType != DecodeHintType.NEED_RESULT_POINT_CALLBACK && decodeHintType != DecodeHintType.POSSIBLE_FORMATS) {
                            String strName = decodeHintType.name();
                            if (extras.containsKey(strName)) {
                                if (decodeHintType.getValueType().equals(Void.class)) {
                                    enumMap.put(decodeHintType, Boolean.TRUE);
                                } else {
                                    Object obj = extras.get(strName);
                                    if (decodeHintType.getValueType().isInstance(obj)) {
                                        enumMap.put(decodeHintType, obj);
                                    } else {
                                        Log.w("f", "Ignoring hint " + decodeHintType + " because it is not a " + decodeHintType.getValueType());
                                    }
                                }
                            }
                        }
                    }
                }
                this.f29395i = enumMap;
                if (intent.hasExtra("SCAN_WIDTH") && intent.hasExtra("SCAN_HEIGHT")) {
                    int intExtra2 = intent.getIntExtra("SCAN_WIDTH", 0);
                    int intExtra3 = intent.getIntExtra("SCAN_HEIGHT", 0);
                    if (intExtra2 > 0 && intExtra3 > 0) {
                        this.f29388a.e(intExtra2, intExtra3);
                    }
                }
                if (intent.hasExtra("SCAN_CAMERA_ID") && (intExtra = intent.getIntExtra("SCAN_CAMERA_ID", -1)) >= 0) {
                    d dVar = this.f29388a;
                    synchronized (dVar) {
                        dVar.f3818i = intExtra;
                    }
                }
                intent.getStringExtra("PROMPT_MESSAGE");
            } else if (dataString != null && dataString.contains("http://www.google") && dataString.contains("/m/products/scan")) {
                this.f29392f = IntentSource.PRODUCT_SEARCH_LINK;
                this.f29393g = dataString;
                this.f29394h = com.ugreen.qrcode.decoding.d.f29408b;
            } else if (dataString != null) {
                String[] strArr = f29387o;
                for (int i11 = 0; i11 < 2 && !dataString.startsWith(strArr[i11]); i11++) {
                }
            }
            this.j = intent.getStringExtra("CHARACTER_SET");
        }
        SurfaceHolder holder = ((SurfaceView) findViewById(R.id.preview_view)).getHolder();
        if (this.f29391e) {
            d(holder);
        } else {
            holder.addCallback(this);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) throws Throwable {
        if (surfaceHolder == null) {
            Log.e("CaptureActivity", "*** WARNING *** surfaceCreated() gave us a null surface!");
        }
        if (this.f29391e) {
            return;
        }
        this.f29391e = true;
        d(surfaceHolder);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f29391e = false;
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i3, int i10, Intent intent) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i10, int i11) {
    }
}
