package com.baidu.platform.comapi.map;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class OverlayItem {
    public static final int ALIGN_BOTTON = 2;
    public static final int ALIGN_TOP = 3;
    public static final int ALING_CENTER = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected GeoPoint f18754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f18755b;
    protected String c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f18757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f18758f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bundle f18763m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Bundle f18764n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f18765o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private byte[] f18766p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f18767q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f18769s;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CoordType f18761i = CoordType.CoordType_BD09;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f18759g = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f18768r = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18756d = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f18760h = "";
    private float j = 0.5f;
    private float k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ArrayList<Bundle> f18762l = new ArrayList<>();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum AnimEffect {
        NONE,
        GROWTH,
        WAVE,
        SHRINK,
        FADE_OUT,
        FADE_IN,
        GROWTH_FADE_IN,
        SHRINK_FADE_OUT,
        GROWTH_REBOUND,
        ALPHA,
        ANCHOR_GROUTH,
        ROTATE
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum AnimationSubType {
        NONE,
        RADAR
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum CoordType {
        CoordType_BD09LL,
        CoordType_BD09
    }

    public OverlayItem(GeoPoint geoPoint, String str, String str2) {
        this.f18754a = geoPoint;
        this.f18755b = str;
        this.c = str2;
    }

    public void addClickRect(Bundle bundle) {
        if (this.f18762l == null) {
            this.f18762l = new ArrayList<>();
        }
        this.f18762l.add(bundle);
    }

    public float getAnchorX() {
        return this.j;
    }

    public float getAnchorY() {
        return this.k;
    }

    public Bundle getAnimate() {
        return this.f18763m;
    }

    public int getBound() {
        return this.f18756d;
    }

    public ArrayList<Bundle> getClickRect() {
        return this.f18762l;
    }

    public CoordType getCoordType() {
        return this.f18761i;
    }

    public Bundle getDelay() {
        return this.f18764n;
    }

    public float getGeoZ() {
        return this.f18765o;
    }

    public byte[] getGifData() {
        return this.f18766p;
    }

    public String getId() {
        return this.f18760h;
    }

    public int getIndoorPoi() {
        return this.f18769s;
    }

    public int getLevel() {
        return this.f18757e;
    }

    public final Drawable getMarker() {
        return this.f18759g;
    }

    public int getMask() {
        return this.f18758f;
    }

    public float getMultiplyDpi() {
        return this.f18768r;
    }

    public GeoPoint getPoint() {
        return this.f18754a;
    }

    public int getResId() {
        if (getMarker() == null) {
            return -1;
        }
        return getMarker().hashCode();
    }

    public float getScale() {
        return this.f18767q;
    }

    public String getSnippet() {
        return this.c;
    }

    public String getTitle() {
        return this.f18755b;
    }

    public void setAnchor(float f10, float f11) {
        this.j = f10;
        this.k = f11;
    }

    public void setAnimate(Bundle bundle) {
        this.f18763m = bundle;
    }

    public void setAnimateDuration(int i3) {
        if (this.f18763m == null) {
            this.f18763m = new Bundle();
        }
        this.f18763m.putInt("dur", i3);
    }

    public void setAnimateEffect(AnimEffect animEffect) {
        if (this.f18763m == null) {
            this.f18763m = new Bundle();
        }
        switch (ac.f18776a[animEffect.ordinal()]) {
            case 1:
                this.f18763m.putInt("type", 1);
                break;
            case 2:
                this.f18763m.putInt("type", 2);
                break;
            case 3:
                this.f18763m.putInt("type", 3);
                break;
            case 4:
                this.f18763m.putInt("type", 4);
                break;
            case 5:
                this.f18763m.putInt("type", 5);
                break;
            case 6:
                this.f18763m.putInt("type", 6);
                break;
            case 7:
                this.f18763m.putInt("type", 7);
                break;
            case 8:
                this.f18763m.putInt("type", 8);
                break;
            case 9:
                this.f18763m.putInt("type", 9);
                break;
            case 10:
                this.f18763m.putInt("type", 10);
                break;
            case 11:
                this.f18763m.putInt("type", 11);
                break;
            default:
                this.f18763m.putInt("type", 0);
                break;
        }
    }

    public void setAnimateEndSize(int i3, int i10) {
        if (this.f18763m == null) {
            this.f18763m = new Bundle();
        }
        this.f18763m.putInt("en_w", i3);
        this.f18763m.putInt("en_h", i10);
    }

    public void setAnimateStartSize(int i3, int i10) {
        if (this.f18763m == null) {
            this.f18763m = new Bundle();
        }
        this.f18763m.putInt("st_w", i3);
        this.f18763m.putInt("st_h", i10);
    }

    public void setBound(int i3) {
        this.f18756d = i3;
    }

    public void setClickRect(ArrayList<Bundle> arrayList) {
        this.f18762l = arrayList;
    }

    public void setCoordType(CoordType coordType) {
        this.f18761i = coordType;
    }

    public void setDelay(Bundle bundle) {
        this.f18764n = bundle;
    }

    public void setGeoPoint(GeoPoint geoPoint) {
        this.f18754a = geoPoint;
    }

    public void setGeoZ(float f10) {
        this.f18765o = f10;
    }

    public void setGifData(byte[] bArr) {
        this.f18766p = bArr;
    }

    public void setId(String str) {
        this.f18760h = str;
    }

    public void setIndoorPoi(int i3) {
        this.f18769s = i3;
    }

    public void setLevel(int i3) {
        this.f18757e = i3;
    }

    public void setMarker(Drawable drawable) {
        this.f18759g = drawable;
    }

    public void setMask(int i3) {
        this.f18758f = i3;
    }

    public void setMultiplyDpi(int i3) {
        this.f18768r = i3;
    }

    public void setScale(float f10) {
        this.f18767q = f10;
    }

    public void setSnippet(String str) {
        this.c = str;
    }

    public void setSubAnimateEffect(AnimationSubType animationSubType) {
        if (this.f18763m == null) {
            this.f18763m = new Bundle();
        }
        if (ac.f18777b[animationSubType.ordinal()] != 1) {
            this.f18763m.putInt("sub_type", 0);
        } else {
            this.f18763m.putInt("sub_type", 1);
        }
    }

    public void setTitle(String str) {
        this.f18755b = str;
    }

    public void setAnchor(int i3) {
        if (i3 == 1) {
            setAnchor(0.5f, 0.5f);
        } else if (i3 == 2) {
            setAnchor(0.5f, 1.0f);
        } else {
            if (i3 != 3) {
                return;
            }
            setAnchor(0.5f, CropImageView.DEFAULT_ASPECT_RATIO);
        }
    }
}
