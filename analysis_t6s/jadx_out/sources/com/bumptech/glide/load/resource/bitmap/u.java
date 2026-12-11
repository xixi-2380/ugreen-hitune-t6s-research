package com.bumptech.glide.load.resource.bitmap;

import android.os.Build;
import android.util.Log;
import com.facebook.react.common.assets.ReactFontManager;
import com.jieli.jl_bt_ota.constant.BluetoothConstant;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f19553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f19554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final File f19555i;
    public static volatile u j;
    public static volatile int k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19557b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19559e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f19560f = new AtomicBoolean(false);

    static {
        int i3 = Build.VERSION.SDK_INT;
        f19553g = i3 < 29;
        f19554h = i3 >= 26;
        f19555i = new File("/proc/self/fd");
        k = -1;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0060  */
    /* JADX WARN: Code duplicated, block: B:14:0x0062  */
    public u() {
        boolean zContains;
        boolean z10;
        if (Build.VERSION.SDK_INT != 26) {
            if (Build.VERSION.SDK_INT != 27) {
                zContains = false;
            } else {
                zContains = Arrays.asList("LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM").contains(Build.MODEL);
            }
            z10 = zContains ? false : true;
        } else {
            Iterator it = Arrays.asList("SC-04J", "SM-N935", "SM-J720", "SM-G570F", "SM-G570M", "SM-G960", "SM-G965", "SM-G935", "SM-G930", "SM-A520", "SM-A720F", "moto e5", "moto e5 play", "moto e5 plus", "moto e5 cruise", "moto g(6) forge", "moto g(6) play").iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Build.MODEL.startsWith((String) it.next())) {
                    }
                } else {
                    if (Build.VERSION.SDK_INT != 27) {
                        zContains = false;
                    } else {
                        zContains = Arrays.asList("LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM").contains(Build.MODEL);
                    }
                    if (zContains) {
                    }
                }
            }
        }
        this.f19556a = z10;
        if (Build.VERSION.SDK_INT >= 28) {
            this.f19557b = BluetoothConstant.RECEIVE_OTA_CMD_TIMEOUT;
            this.c = 0;
        } else {
            this.f19557b = ReactFontManager.TypefaceStyle.BOLD;
            this.c = 128;
        }
    }

    public static u a() {
        if (j == null) {
            synchronized (u.class) {
                try {
                    if (j == null) {
                        j = new u();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return j;
    }

    public final boolean b(int i3, int i10, boolean z10, boolean z11) {
        boolean z12;
        if (z10) {
            if (this.f19556a) {
                if (f19554h) {
                    if (!f19553g || this.f19560f.get()) {
                        if (!z11) {
                            int i11 = this.c;
                            if (i3 < i11) {
                                if (Log.isLoggable("HardwareConfig", 2)) {
                                    Log.v("HardwareConfig", "Hardware config disallowed because width is too small");
                                    return false;
                                }
                            } else if (i10 >= i11) {
                                synchronized (this) {
                                    try {
                                        int i12 = this.f19558d + 1;
                                        this.f19558d = i12;
                                        if (i12 >= 50) {
                                            this.f19558d = 0;
                                            int length = f19555i.list().length;
                                            long j2 = k != -1 ? k : this.f19557b;
                                            boolean z13 = ((long) length) < j2;
                                            this.f19559e = z13;
                                            if (!z13 && Log.isLoggable("Downsampler", 5)) {
                                                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + j2);
                                            }
                                        }
                                        z12 = this.f19559e;
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (z12) {
                                    return true;
                                }
                                if (Log.isLoggable("HardwareConfig", 2)) {
                                    Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
                                }
                            } else if (Log.isLoggable("HardwareConfig", 2)) {
                                Log.v("HardwareConfig", "Hardware config disallowed because height is too small");
                                return false;
                            }
                        } else if (Log.isLoggable("HardwareConfig", 2)) {
                            Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
                            return false;
                        }
                    } else if (Log.isLoggable("HardwareConfig", 2)) {
                        Log.v("HardwareConfig", "Hardware config disallowed by app state");
                        return false;
                    }
                } else if (Log.isLoggable("HardwareConfig", 2)) {
                    Log.v("HardwareConfig", "Hardware config disallowed by sdk");
                    return false;
                }
            } else if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by device model");
                return false;
            }
        } else if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed by caller");
            return false;
        }
        return false;
    }
}
