package com.baidu.mapsdkplatform.comapi.map;

import android.os.Bundle;
import com.baidu.mapapi.map.WinRound;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.react.uimanager.ViewProps;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class x {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f18273t = "x";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public double f18283m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public double f18284n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f18285o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f18286p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f18287q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f18288r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f18289s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f18274a = 12.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18275b = 0;
    public int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f18276d = 1.2958162E7d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f18277e = 4825907.0d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f18280h = CropImageView.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f18281i = CropImageView.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18278f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18279g = -1;
    public WinRound j = new WinRound();
    public a k = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f18282l = false;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f18290a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f18291b = 0;
        public long c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f18292d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Point f18293e = new Point(0, 0);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Point f18294f = new Point(0, 0);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Point f18295g = new Point(0, 0);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Point f18296h = new Point(0, 0);

        public a() {
        }
    }

    public void a(Bundle bundle) {
        int i3;
        if (bundle == null) {
            return;
        }
        this.f18274a = (float) bundle.getDouble(MapBundleKey.MapObjKey.OBJ_LEVEL);
        this.f18275b = (int) bundle.getDouble("rotation");
        this.c = (int) bundle.getDouble("overlooking");
        this.f18276d = bundle.getDouble("centerptx");
        this.f18277e = bundle.getDouble("centerpty");
        this.j.left = bundle.getInt(ViewProps.LEFT);
        this.j.right = bundle.getInt(ViewProps.RIGHT);
        this.j.top = bundle.getInt(ViewProps.TOP);
        this.j.bottom = bundle.getInt(ViewProps.BOTTOM);
        this.f18280h = bundle.getFloat("xoffset");
        float f10 = bundle.getFloat("yoffset");
        this.f18281i = f10;
        WinRound winRound = this.j;
        int i10 = winRound.right;
        if (i10 != 0 && (i3 = winRound.bottom) != 0) {
            int i11 = (i10 - winRound.left) / 2;
            int i12 = (i3 - winRound.top) / 2;
            this.f18278f = ((int) this.f18280h) + i11;
            this.f18279g = ((int) (-f10)) + i12;
        }
        this.k.f18290a = bundle.getLong("gleft");
        this.k.f18291b = bundle.getLong("gright");
        this.k.c = bundle.getLong("gtop");
        this.k.f18292d = bundle.getLong("gbottom");
        a aVar = this.k;
        if (aVar.f18290a <= -20037508) {
            aVar.f18290a = -20037508L;
        }
        if (aVar.f18291b >= 20037508) {
            aVar.f18291b = 20037508L;
        }
        if (aVar.c >= 20037508) {
            aVar.c = 20037508L;
        }
        if (aVar.f18292d <= -20037508) {
            aVar.f18292d = -20037508L;
        }
        Point point = aVar.f18293e;
        long j = aVar.f18290a;
        point.doubleX = j;
        long j2 = aVar.f18292d;
        point.doubleY = j2;
        Point point2 = aVar.f18294f;
        point2.doubleX = j;
        long j3 = aVar.c;
        point2.doubleY = j3;
        Point point3 = aVar.f18295g;
        long j9 = aVar.f18291b;
        point3.doubleX = j9;
        point3.doubleY = j3;
        Point point4 = aVar.f18296h;
        point4.doubleX = j9;
        point4.doubleY = j2;
        this.f18282l = bundle.getInt("bfpp") == 1;
        this.f18283m = bundle.getFloat("adapterZoomUnits");
        this.f18284n = bundle.getDouble("zoomunit");
        this.f18286p = bundle.getString("panoid");
        this.f18287q = bundle.getFloat("siangle");
        this.f18288r = bundle.getInt("isbirdeye") != 0;
        this.f18289s = bundle.getInt("ssext");
    }

    public Bundle a(d dVar) {
        int i3;
        int i10;
        WinRound winRound;
        int i11;
        int i12;
        float f10 = this.f18274a;
        float f11 = dVar.f18194b;
        if (f10 < f11) {
            this.f18274a = f11;
        }
        float f12 = this.f18274a;
        float f13 = dVar.f18193a;
        if (f12 > f13) {
            if (f12 != 1096.0f && d.f18174d != 26.0f) {
                this.f18274a = f13;
            } else {
                this.f18274a = 26.0f;
                d.f18174d = 26.0f;
            }
        }
        while (true) {
            i3 = this.f18275b;
            if (i3 >= 0) {
                break;
            }
            this.f18275b = i3 + 360;
        }
        this.f18275b = i3 % 360;
        if (this.c > 0) {
            this.c = 0;
        }
        if (this.c < -45) {
            this.c = -45;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, this.f18274a);
        bundle.putDouble("rotation", this.f18275b);
        bundle.putDouble("overlooking", this.c);
        bundle.putDouble("centerptx", this.f18276d);
        bundle.putDouble("centerpty", this.f18277e);
        bundle.putInt(ViewProps.LEFT, this.j.left);
        bundle.putInt(ViewProps.RIGHT, this.j.right);
        bundle.putInt(ViewProps.TOP, this.j.top);
        bundle.putInt(ViewProps.BOTTOM, this.j.bottom);
        int i13 = this.f18278f;
        if (i13 >= 0 && (i10 = this.f18279g) >= 0 && i13 <= (i11 = (winRound = this.j).right) && i10 <= (i12 = winRound.bottom) && i11 > 0 && i12 > 0) {
            int i14 = (i11 - winRound.left) / 2;
            int i15 = i10 - ((i12 - winRound.top) / 2);
            float f14 = i13 - i14;
            this.f18280h = f14;
            this.f18281i = -i15;
            bundle.putFloat("xoffset", f14);
            bundle.putFloat("yoffset", this.f18281i);
        }
        bundle.putInt("lbx", this.k.f18293e.getIntX());
        bundle.putInt("lby", this.k.f18293e.getIntY());
        bundle.putInt("ltx", this.k.f18294f.getIntX());
        bundle.putInt("lty", this.k.f18294f.getIntY());
        bundle.putInt("rtx", this.k.f18295g.getIntX());
        bundle.putInt("rty", this.k.f18295g.getIntY());
        bundle.putInt("rbx", this.k.f18296h.getIntX());
        bundle.putInt("rby", this.k.f18296h.getIntY());
        bundle.putLong("gleft", this.k.f18290a);
        bundle.putLong("gbottom", this.k.f18292d);
        bundle.putLong("gtop", this.k.c);
        bundle.putLong("gright", this.k.f18291b);
        bundle.putInt("bfpp", this.f18282l ? 1 : 0);
        bundle.putInt("animation", 1);
        bundle.putInt("animatime", this.f18285o);
        bundle.putString("panoid", this.f18286p);
        bundle.putInt("autolink", 0);
        bundle.putFloat("siangle", this.f18287q);
        bundle.putInt("isbirdeye", this.f18288r ? 1 : 0);
        bundle.putInt("ssext", this.f18289s);
        return bundle;
    }
}
