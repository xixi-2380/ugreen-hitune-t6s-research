package p301z4;

import C4.G;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.WindowManager;
import android.view.accessibility.CaptioningManager;
import com.facebook.react.uimanager.ViewProps;
import com.google.common.collect.ImmutableList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f39524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f39525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f39526g;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ImmutableList f39530m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f39531n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f39532o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f39533p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f39534q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f39535r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f39536s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final SparseArray f39537t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final SparseBooleanArray f39538u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39521a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39522b = Integer.MAX_VALUE;
    public final int c = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f39523d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImmutableList f39527h = ImmutableList.of();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImmutableList f39528i = ImmutableList.of();
    public final int j = Integer.MAX_VALUE;
    public final int k = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ImmutableList f39529l = ImmutableList.of();

    /* JADX WARN: Code duplicated, block: B:59:0x012d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0134  */
    /* JADX WARN: Code duplicated, block: B:62:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0147  */
    /* JADX WARN: Code duplicated, block: B:64:0x014b  */
    public f(Context context) {
        Point point;
        DisplayManager displayManager;
        CaptioningManager captioningManager;
        this.f39524e = Integer.MAX_VALUE;
        this.f39525f = Integer.MAX_VALUE;
        this.f39526g = true;
        this.f39530m = ImmutableList.of();
        this.f39531n = 0;
        int i3 = G.f575a;
        if (i3 >= 19 && ((i3 >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled())) {
            this.f39531n = 1088;
            Locale locale = captioningManager.getLocale();
            if (locale != null) {
                this.f39530m = ImmutableList.of(i3 >= 21 ? locale.toLanguageTag() : locale.toString());
            }
        }
        Display display = (i3 < 17 || (displayManager = (DisplayManager) context.getSystemService(ViewProps.DISPLAY)) == null) ? null : displayManager.getDisplay(0);
        if (display == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            windowManager.getClass();
            display = windowManager.getDefaultDisplay();
        }
        if (i3 > 29 || display.getDisplayId() != 0 || !G.q(context)) {
            point = new Point();
            if (i3 >= 23) {
                Display.Mode mode = display.getMode();
                point.x = mode.getPhysicalWidth();
                point.y = mode.getPhysicalHeight();
            } else if (i3 >= 17) {
                display.getRealSize(point);
            } else {
                display.getSize(point);
            }
        } else if ("Sony".equals(G.c) && G.f577d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
            point = new Point(3840, 2160);
        } else {
            String strN = i3 < 28 ? G.n("sys.display-size") : G.n("vendor.display-size");
            if (TextUtils.isEmpty(strN)) {
                point = new Point();
                if (i3 >= 23) {
                    Display.Mode mode2 = display.getMode();
                    point.x = mode2.getPhysicalWidth();
                    point.y = mode2.getPhysicalHeight();
                } else if (i3 >= 17) {
                    display.getRealSize(point);
                } else {
                    display.getSize(point);
                }
            } else {
                try {
                    String[] strArrSplit = strN.trim().split("x", -1);
                    if (strArrSplit.length == 2) {
                        int i10 = Integer.parseInt(strArrSplit[0]);
                        int i11 = Integer.parseInt(strArrSplit[1]);
                        if (i10 > 0 && i11 > 0) {
                            point = new Point(i10, i11);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                String strValueOf = String.valueOf(strN);
                Log.e("Util", strValueOf.length() != 0 ? "Invalid display size: ".concat(strValueOf) : new String("Invalid display size: "));
                point = new Point();
                if (i3 >= 23) {
                    Display.Mode mode3 = display.getMode();
                    point.x = mode3.getPhysicalWidth();
                    point.y = mode3.getPhysicalHeight();
                } else if (i3 >= 17) {
                    display.getRealSize(point);
                } else {
                    display.getSize(point);
                }
            }
        }
        int i12 = point.x;
        int i13 = point.y;
        this.f39524e = i12;
        this.f39525f = i13;
        this.f39526g = true;
        this.f39537t = new SparseArray();
        this.f39538u = new SparseBooleanArray();
        this.f39532o = true;
        this.f39533p = true;
        this.f39534q = true;
        this.f39535r = true;
        this.f39536s = true;
    }
}
