package com.baidu.location.developerextra;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.baidu.platform.comapi.map.MapBundleKey;

/* JADX INFO: loaded from: classes.dex */
public class Battery {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Battery f16727d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f16728a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16729b = null;
    private ScanBroadCast c = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16730e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f16731f;

    public class ScanBroadCast extends BroadcastReceiver {
        public ScanBroadCast() {
        }

        /* JADX WARN: Code duplicated, block: B:22:0x005d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:23:0x005f  */
        /* JADX WARN: Code duplicated, block: B:24:0x0060 A[Catch: Exception -> 0x008d, TryCatch #0 {Exception -> 0x008d, blocks: (B:3:0x0005, B:5:0x000d, B:8:0x0030, B:16:0x0047, B:27:0x0075, B:29:0x007d, B:24:0x0060, B:25:0x0067, B:26:0x006d, B:17:0x004d, B:18:0x0051, B:19:0x0055, B:9:0x0039), top: B:33:0x0005 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x006d A[Catch: Exception -> 0x008d, TryCatch #0 {Exception -> 0x008d, blocks: (B:3:0x0005, B:5:0x000d, B:8:0x0030, B:16:0x0047, B:27:0x0075, B:29:0x007d, B:24:0x0060, B:25:0x0067, B:26:0x006d, B:17:0x004d, B:18:0x0051, B:19:0x0055, B:9:0x0039), top: B:33:0x0005 }] */
        /* JADX WARN: Code duplicated, block: B:29:0x007d A[Catch: Exception -> 0x008d, TRY_LEAVE, TryCatch #0 {Exception -> 0x008d, blocks: (B:3:0x0005, B:5:0x000d, B:8:0x0030, B:16:0x0047, B:27:0x0075, B:29:0x007d, B:24:0x0060, B:25:0x0067, B:26:0x006d, B:17:0x004d, B:18:0x0051, B:19:0x0055, B:9:0x0039), top: B:33:0x0005 }] */
        /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Battery battery;
            String str;
            try {
                if (intent.getAction().equals("android.intent.action.BATTERY_CHANGED")) {
                    Battery.this.f16728a = false;
                    int intExtra = intent.getIntExtra("status", 0);
                    int intExtra2 = intent.getIntExtra("plugged", 0);
                    int intExtra3 = intent.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, -1);
                    int intExtra4 = intent.getIntExtra("scale", -1);
                    if (intExtra3 <= 0 || intExtra4 <= 0) {
                        Battery.this.f16730e = -1;
                    } else {
                        Battery.this.f16730e = (intExtra3 * 100) / intExtra4;
                    }
                    if (intExtra != 2) {
                        if (intExtra == 3 || intExtra == 4) {
                            battery = Battery.this;
                            str = "3";
                        } else {
                            Battery.this.f16729b = null;
                        }
                        if (intExtra2 != 1) {
                            if (intExtra2 != 2) {
                                Battery.this.f16729b = "5";
                            }
                            if (Battery.this.f16731f != null) {
                                Battery.this.f16731f.a(Battery.this.f16728a);
                            }
                        }
                        Battery.this.f16729b = "6";
                        Battery.this.f16728a = true;
                        if (Battery.this.f16731f != null) {
                            Battery.this.f16731f.a(Battery.this.f16728a);
                        }
                    }
                    battery = Battery.this;
                    str = "4";
                    battery.f16729b = str;
                    if (intExtra2 != 1) {
                        if (intExtra2 != 2) {
                            Battery.this.f16729b = "5";
                        }
                        if (Battery.this.f16731f != null) {
                            Battery.this.f16731f.a(Battery.this.f16728a);
                        }
                    }
                    Battery.this.f16729b = "6";
                    Battery.this.f16728a = true;
                    if (Battery.this.f16731f != null) {
                        Battery.this.f16731f.a(Battery.this.f16728a);
                    }
                }
            } catch (Exception unused) {
                Battery.this.f16729b = null;
            }
        }
    }

    public interface a {
        void a(boolean z10);
    }

    private Battery() {
    }

    public void b() {
        this.c = new ScanBroadCast();
        try {
            com.baidu.location.f.getServiceContext().registerReceiver(this.c, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Exception unused) {
        }
    }

    public void c() {
        if (this.c != null) {
            try {
                com.baidu.location.f.getServiceContext().unregisterReceiver(this.c);
            } catch (Exception unused) {
            }
        }
        this.c = null;
        this.f16731f = null;
    }

    public String d() {
        return this.f16729b;
    }

    public boolean e() {
        return this.f16728a;
    }

    public int f() {
        return this.f16730e;
    }

    public static synchronized Battery a() {
        try {
            if (f16727d == null) {
                f16727d = new Battery();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f16727d;
    }
}
