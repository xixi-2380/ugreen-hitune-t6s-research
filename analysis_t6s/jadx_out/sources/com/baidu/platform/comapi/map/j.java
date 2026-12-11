package com.baidu.platform.comapi.map;

import android.text.TextUtils;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.util.JsonBuilder;
import com.facebook.react.uimanager.ViewProps;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ao f18973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18974b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f18976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected double[] f18977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected double[] f18978g;
    protected JsonBuilder k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f18983n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f18984o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f18985p = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected GeoPoint f18979h = new GeoPoint(0, 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected GeoPoint f18980i = new GeoPoint(0, 0);
    protected boolean j = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int f18981l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected int f18982m = 0;

    public j(ao aoVar) {
        this.f18973a = aoVar;
    }

    public abstract String a();

    public String a(int i3) {
        JsonBuilder jsonBuilder = new JsonBuilder();
        this.k = jsonBuilder;
        jsonBuilder.object();
        int i10 = 0;
        if (i3 == 0) {
            this.k.key("path").arrayValue();
            if (this.f18977f != null) {
                int i11 = 0;
                while (true) {
                    double[] dArr = this.f18977f;
                    if (i11 >= dArr.length) {
                        break;
                    }
                    this.k.value(dArr[i11]);
                    i11++;
                }
            }
            this.k.endArrayValue();
        } else if (i3 == 1) {
            this.k.key("sgeo");
            this.k.object();
            this.k.key("bound").arrayValue();
            GeoPoint geoPoint = this.f18979h;
            if (geoPoint != null && this.f18980i != null) {
                this.k.value(geoPoint.getLongitude());
                this.k.value(this.f18979h.getLatitude());
                this.k.value(this.f18980i.getLongitude());
                this.k.value(this.f18980i.getLatitude());
            }
            this.k.endArrayValue();
            if (this.f18982m == 4) {
                this.k.key("type").value(3);
            } else {
                this.k.key("type").value(this.f18982m);
            }
            this.k.key("elements").arrayValue();
            this.k.object();
            this.k.key("points").arrayValue();
            if (this.f18977f != null) {
                int i12 = 0;
                while (true) {
                    double[] dArr2 = this.f18977f;
                    if (i12 >= dArr2.length) {
                        break;
                    }
                    this.k.value(dArr2[i12]);
                    i12++;
                }
            }
            this.k.endArrayValue();
            this.k.endObject();
            this.k.endArrayValue();
            this.k.endObject();
        }
        this.k.key("ud").value(String.valueOf(hashCode()));
        this.k.key(MapBundleKey.MapObjKey.OBJ_DIR).value(0);
        ao aoVar = this.f18973a;
        if (aoVar == null || aoVar.a() == 0) {
            int i13 = this.f18982m;
            if (i13 == 3) {
                this.k.key(MapBundleKey.MapObjKey.OBJ_TYPE).value(3100);
            } else if (i13 == 4) {
                this.k.key(MapBundleKey.MapObjKey.OBJ_TYPE).value(3200);
            } else {
                this.k.key(MapBundleKey.MapObjKey.OBJ_TYPE).value(-1);
            }
        } else {
            this.k.key(MapBundleKey.MapObjKey.OBJ_NORMALSTYTLE).value(this.f18973a.a());
            this.k.key(MapBundleKey.MapObjKey.OBJ_FOCUSSTYTLE).value(this.f18973a.a());
            this.k.key(MapBundleKey.MapObjKey.OBJ_TYPE).value(32);
        }
        this.k.key(MapBundleKey.MapObjKey.OBJ_OFFSET).value(0);
        this.k.key("in").value(0);
        this.k.key(MapBundleKey.MapObjKey.OBJ_TEXT).value("");
        this.k.key(MapBundleKey.MapObjKey.OBJ_DIS).value(0);
        this.k.key("align").value(0);
        if (this.f18974b) {
            this.k.key("dash").value(1);
            this.k.key(MapBundleKey.MapObjKey.OBJ_TYPE).value(this.f18982m);
        }
        if (this.c) {
            this.k.key("trackMove").object();
            this.k.key("pointStyle").value(((aq) this.f18973a).e());
            this.k.endObject();
        }
        if (this.f18975d) {
            this.k.key("pointMove").object();
            if (this.f18983n) {
                this.k.key("duration").value(this.f18984o);
                this.k.key("easingCurve").value(this.f18985p);
                this.f18983n = false;
            } else {
                this.k.key("duration").value(0);
                this.k.key("easingCurve").value(0);
            }
            this.k.key("pointArray").arrayValue();
            if (this.f18978g != null) {
                while (true) {
                    double[] dArr3 = this.f18978g;
                    if (i10 >= dArr3.length) {
                        break;
                    }
                    this.k.value(dArr3[i10]);
                    i10++;
                }
            }
            this.k.endArrayValue();
            if (!TextUtils.isEmpty(this.f18976e)) {
                this.k.key("imagePath").value(this.f18976e);
            }
            this.k.endObject();
        }
        this.k.key("style").object();
        if (this.f18973a != null) {
            this.k.key("width").value(this.f18973a.c());
            this.k.key(ViewProps.COLOR).value(ao.c(this.f18973a.b()));
            int i14 = this.f18982m;
            if (i14 == 3 || i14 == 4) {
                this.k.key("scolor").value(ao.c(this.f18973a.d()));
            }
        }
        this.k.endObject();
        this.k.endObject();
        return this.k.toString();
    }

    public void a(boolean z10, int i3, int i10) {
        this.f18983n = z10;
        this.f18984o = i3;
        this.f18985p = i10;
    }
}
