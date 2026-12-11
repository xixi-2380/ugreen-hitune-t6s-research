package com.baidu.mapapi.map;

import android.os.Bundle;
import android.util.Log;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Polyline extends Overlay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f17669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    List<LatLng> f17670b;
    int[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f17671d;
    BitmapDescriptor j;
    List<BitmapDescriptor> k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f17672e = 5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f17673f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f17674g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f17675h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f17676i = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f17677l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f17678m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f17679n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f17680o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    PolylineOptions.LineCapType f17681p = PolylineOptions.LineCapType.LineCapButt;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    PolylineOptions.LineJoinType f17682q = PolylineOptions.LineJoinType.LineJoinRound;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    PolylineOptions.LineDirectionCross180 f17683r = PolylineOptions.LineDirectionCross180.NONE;

    public Polyline() {
        this.type = com.baidu.mapsdkplatform.comapi.map.i.polyline;
    }

    private static void a(int[] iArr, Bundle bundle) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        bundle.putIntArray("traffic_array", iArr);
    }

    private static void b(int[] iArr, Bundle bundle) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        bundle.putIntArray("color_array", iArr);
        bundle.putInt("total", 1);
    }

    private static void c(int[] iArr, Bundle bundle) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        bundle.putIntArray("color_indexs", iArr);
    }

    private static void d(int[] iArr, Bundle bundle) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        bundle.putIntArray("color_array", iArr);
    }

    public int getColor() {
        return this.f17669a;
    }

    public int[] getColorList() {
        return this.f17671d;
    }

    public int getDottedLineType() {
        return this.f17677l;
    }

    public PolylineOptions.LineCapType getLineCapType() {
        return this.f17681p;
    }

    public PolylineOptions.LineDirectionCross180 getLineDirectionCross180() {
        return this.f17683r;
    }

    public PolylineOptions.LineJoinType getLineJoinType() {
        return this.f17682q;
    }

    public List<LatLng> getPoints() {
        return this.f17670b;
    }

    public BitmapDescriptor getTexture() {
        return this.j;
    }

    public int getWidth() {
        return this.f17672e;
    }

    public boolean isClickable() {
        return this.f17676i;
    }

    public boolean isDottedLine() {
        return this.f17673f;
    }

    public boolean isFocus() {
        return this.f17674g;
    }

    public boolean isGeodesic() {
        return this.f17679n;
    }

    public boolean isGradient() {
        return this.f17680o;
    }

    public boolean isIsKeepScale() {
        return this.f17675h;
    }

    public boolean isThined() {
        return this.f17678m;
    }

    public void setClickable(boolean z10) {
        this.f17676i = z10;
        this.listener.c(this);
    }

    public void setColor(int i3) {
        this.f17669a = i3;
        this.listener.c(this);
    }

    public void setColorList(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("BDMapSDKException: colorList can not empty");
        }
        this.f17671d = iArr;
    }

    public void setDottedLine(boolean z10) {
        this.f17673f = z10;
        this.listener.c(this);
    }

    public void setDottedLineType(PolylineDottedLineType polylineDottedLineType) {
        this.f17677l = polylineDottedLineType.ordinal();
        this.listener.c(this);
    }

    public void setFocus(boolean z10) {
        this.f17674g = z10;
        this.listener.c(this);
    }

    public void setGeodesic(boolean z10) {
        this.f17679n = z10;
        this.listener.c(this);
    }

    public void setGradient(boolean z10) {
        this.f17680o = z10;
        this.listener.c(this);
    }

    public void setIndexs(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("BDMapSDKException: indexList can not empty");
        }
        this.c = iArr;
    }

    public void setIsKeepScale(boolean z10) {
        this.f17675h = z10;
    }

    public void setLineCapType(PolylineOptions.LineCapType lineCapType) {
        this.f17681p = lineCapType;
        this.listener.c(this);
    }

    public void setLineDirectionCross180(PolylineOptions.LineDirectionCross180 lineDirectionCross180) {
        this.f17683r = lineDirectionCross180;
    }

    public void setLineJoinType(PolylineOptions.LineJoinType lineJoinType) {
        this.f17682q = lineJoinType;
        this.listener.c(this);
    }

    public void setPoints(List<LatLng> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not be null");
        }
        if (list.size() < 2) {
            throw new IllegalArgumentException("BDMapSDKException: points count can not less than 2 or more than 10000");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not contains null");
        }
        this.f17670b = list;
        this.listener.c(this);
    }

    public void setTexture(BitmapDescriptor bitmapDescriptor) {
        this.j = bitmapDescriptor;
        this.listener.c(this);
    }

    public void setTextureList(List<BitmapDescriptor> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("BDMapSDKException: textureList can not empty");
        }
        this.k = list;
    }

    public void setThined(boolean z10) {
        this.f17678m = z10;
        this.listener.c(this);
    }

    public void setWidth(int i3) {
        if (i3 > 0) {
            this.f17672e = i3;
            this.listener.c(this);
        }
    }

    @Override // com.baidu.mapapi.map.Overlay
    public Bundle a(Bundle bundle) {
        super.a(bundle);
        List<LatLng> list = this.f17670b;
        if (list != null && list.size() >= 2) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f17670b.get(0));
            bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
            bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
            bundle.putInt("width", this.f17672e);
            if (this.f17680o) {
                return b(bundle);
            }
            if (this.f17679n && this.f17670b.size() == 2) {
                this.f17670b = com.baidu.mapsdkplatform.comapi.map.k.b(this.f17670b.get(0), this.f17670b.get(1));
            }
            a(this.f17670b, this.f17683r, bundle);
            Overlay.a(this.f17669a, bundle);
            a(this.c, bundle);
            b(this.f17671d, bundle);
            int[] iArr = this.c;
            if (iArr != null && iArr.length > 0 && iArr.length > this.f17670b.size() - 1) {
                Log.e("baidumapsdk", "the size of textureIndexs is larger than the size of points");
            }
            bundle.putInt("dotline", this.f17673f ? 1 : 0);
            bundle.putInt("focus", this.f17674g ? 1 : 0);
            bundle.putInt("isClickable", this.f17676i ? 1 : 0);
            if (this.f17679n) {
                this.f17678m = false;
                this.f17680o = false;
            }
            bundle.putInt("isThined", this.f17678m ? 1 : 0);
            bundle.putInt("isGradient", this.f17680o ? 1 : 0);
            bundle.putInt("lineJoinType", this.f17682q.ordinal());
            bundle.putInt("lineCapType", this.f17681p.ordinal());
            bundle.putInt("lineDirectionCross180", this.f17683r.ordinal());
            try {
                String str = "line_texture.png";
                if (this.j != null) {
                    bundle.putInt("custom", 1);
                    bundle.putBundle("image_info", a(false, (String) null));
                } else {
                    if (this.f17673f) {
                        bundle.putBundle("image_info", a(true, (String) null));
                        bundle.putInt("dotted_line_type", this.f17677l);
                    } else {
                        bundle.putBundle("image_info", a(true, "line_texture.png"));
                    }
                    bundle.putInt("custom", 0);
                }
                if (this.k != null) {
                    bundle.putInt("customlist", 1);
                    bundle.putBundle("image_info_list", b(false, (String) null));
                } else {
                    if (this.f17673f) {
                        str = null;
                    }
                    int[] iArr2 = this.f17671d;
                    if (iArr2 != null && iArr2.length > 0) {
                        bundle.putBundle("image_info_list", b(true, str));
                    } else {
                        BitmapDescriptor bitmapDescriptor = this.j;
                        if (bitmapDescriptor != null) {
                            bundle.putBundle("image_info", bitmapDescriptor.b());
                            bundle.putInt("dotline", 0);
                        } else {
                            bundle.putBundle("image_info", a(true, str));
                        }
                    }
                    bundle.putInt("customlist", 0);
                }
                bundle.putInt("keep", this.f17675h ? 1 : 0);
                return bundle;
            } catch (Exception unused) {
                Log.e("baidumapsdk", "load texture resource failed!");
                bundle.putInt("dotline", 0);
                return bundle;
            }
        }
        throw new IllegalStateException("BDMapSDKException: when you add Polyline, you must at least supply 2 points");
    }

    private Bundle b(boolean z10, String str) {
        String str2;
        if (z10) {
            Bundle bundle = new Bundle();
            bundle.putInt("total", 1);
            if (this.f17677l == 1) {
                str2 = "CircleDashTexture.png";
            } else {
                str2 = "lineDashTexture.png";
            }
            if (str == null) {
                str = str2;
            }
            BitmapDescriptor bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset(str);
            if (bitmapDescriptorFromAsset != null) {
                bundle.putBundle("texture_0", bitmapDescriptorFromAsset.b());
            }
            return bundle;
        }
        Bundle bundle2 = new Bundle();
        int i3 = 0;
        for (int i10 = 0; i10 < this.k.size(); i10++) {
            if (this.k.get(i10) != null) {
                bundle2.putBundle("texture_" + String.valueOf(i3), this.k.get(i10).b());
                i3++;
            }
        }
        bundle2.putInt("total", i3);
        return bundle2;
    }

    private Bundle b(Bundle bundle) {
        int[] iArr = this.f17671d;
        if (iArr != null) {
            if (iArr.length != 0) {
                d(iArr, bundle);
                a(this.f17670b, this.f17683r, bundle);
                int length = this.f17671d.length;
                int[] iArr2 = new int[length];
                for (int i3 = 0; i3 < length; i3++) {
                    iArr2[i3] = i3;
                }
                int size = this.f17670b.size();
                int[] iArr3 = this.f17671d;
                if (size == iArr3.length) {
                    iArr2[iArr3.length - 1] = iArr3.length - 2;
                }
                c(iArr2, bundle);
                return bundle;
            }
            throw new IllegalStateException("BDMapSDKException: colors array size can not be Equal to zero");
        }
        throw new IllegalStateException("BDMapSDKException: colors array can not be null");
    }

    private Bundle a(boolean z10, String str) {
        String str2;
        if (z10) {
            if (this.f17677l == 1) {
                str2 = "CircleDashTexture.png";
            } else {
                str2 = "lineDashTexture.png";
            }
            if (str == null) {
                str = str2;
            }
            BitmapDescriptor bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset(str);
            if (bitmapDescriptorFromAsset != null) {
                return bitmapDescriptorFromAsset.b();
            }
        }
        return this.j.b();
    }

    private static void a(List<LatLng> list, PolylineOptions.LineDirectionCross180 lineDirectionCross180, Bundle bundle) {
        LatLng latLng;
        int size = list.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i3 = 0; i3 < size; i3++) {
            LatLng latLng2 = list.get(i3);
            if (lineDirectionCross180 == PolylineOptions.LineDirectionCross180.FROM_EAST_TO_WEST && latLng2.longitude < 0.0d) {
                latLng = new LatLng(latLng2.latitude, latLng2.longitude + 360.0d);
            } else {
                if (lineDirectionCross180 == PolylineOptions.LineDirectionCross180.FROM_WEST_TO_EAST && latLng2.longitude > 0.0d) {
                    latLng = new LatLng(latLng2.latitude, latLng2.longitude - 360.0d);
                }
                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng2);
                dArr[i3] = geoPointLl2mc.getLongitudeE6();
                dArr2[i3] = geoPointLl2mc.getLatitudeE6();
            }
            latLng2 = latLng;
            GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(latLng2);
            dArr[i3] = geoPointLl2mc2.getLongitudeE6();
            dArr2[i3] = geoPointLl2mc2.getLatitudeE6();
        }
        bundle.putDoubleArray("x_array", dArr);
        bundle.putDoubleArray("y_array", dArr2);
    }
}
