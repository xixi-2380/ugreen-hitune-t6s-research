package com.baidu.mapapi.map;

import android.os.Bundle;
import android.util.Log;
import com.baidu.mapapi.model.LatLng;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class PolylineOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f17685a;
    Bundle c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<LatLng> f17688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<Integer> f17689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<Integer> f17690g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private BitmapDescriptor f17692i;
    private List<BitmapDescriptor> j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17687d = -16777216;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17691h = 5;
    private boolean k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f17693l = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f17686b = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f17694m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f17695n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f17696o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LineJoinType f17697p = LineJoinType.LineJoinRound;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private LineCapType f17698q = LineCapType.LineCapButt;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f17699r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f17700s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f17701t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private LineDirectionCross180 f17702u = LineDirectionCross180.NONE;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum LineCapType {
        LineCapButt,
        LineCapRound
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum LineDirectionCross180 {
        NONE,
        FROM_EAST_TO_WEST,
        FROM_WEST_TO_EAST
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum LineJoinType {
        LineJoinBevel,
        LineJoinMiter,
        LineJoinRound,
        LineJoinBerzier
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay a() {
        Polyline polyline = new Polyline();
        List<LatLng> list = this.f17688e;
        if (list == null || list.size() < 2) {
            throw new IllegalStateException("BDMapSDKException: when you add polyline, you must at least supply 2 points");
        }
        boolean z10 = this.f17701t;
        if (z10) {
            polyline.type = com.baidu.mapsdkplatform.comapi.map.i.gradientLine;
            return a(polyline);
        }
        polyline.f17648I = this.f17686b;
        polyline.f17673f = this.f17694m;
        polyline.f17647H = this.f17685a;
        polyline.f17649J = this.c;
        polyline.f17670b = this.f17688e;
        polyline.f17669a = this.f17687d;
        polyline.f17672e = this.f17691h;
        polyline.j = this.f17692i;
        polyline.k = this.j;
        polyline.f17674g = this.k;
        polyline.f17675h = this.f17693l;
        polyline.f17676i = this.f17695n;
        polyline.f17678m = this.f17699r;
        polyline.f17679n = this.f17700s;
        polyline.f17680o = z10;
        polyline.f17677l = this.f17696o;
        polyline.f17682q = this.f17697p;
        polyline.f17681p = this.f17698q;
        polyline.f17683r = this.f17702u;
        List<Integer> list2 = this.f17689f;
        if (list2 != null && list2.size() < this.f17688e.size() - 1) {
            ArrayList arrayList = new ArrayList((this.f17688e.size() - 1) - this.f17689f.size());
            List<Integer> list3 = this.f17689f;
            list3.addAll(list3.size(), arrayList);
        }
        List<Integer> list4 = this.f17689f;
        int i3 = 0;
        if (list4 != null && list4.size() > 0) {
            int[] iArr = new int[this.f17689f.size()];
            Iterator<Integer> it = this.f17689f.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                iArr[i10] = it.next().intValue();
                i10++;
            }
            polyline.c = iArr;
        }
        List<Integer> list5 = this.f17690g;
        if (list5 != null && list5.size() < this.f17688e.size() - 1) {
            ArrayList arrayList2 = new ArrayList((this.f17688e.size() - 1) - this.f17690g.size());
            List<Integer> list6 = this.f17690g;
            list6.addAll(list6.size(), arrayList2);
        }
        List<Integer> list7 = this.f17690g;
        if (list7 != null && list7.size() > 0) {
            int[] iArr2 = new int[this.f17690g.size()];
            Iterator<Integer> it2 = this.f17690g.iterator();
            while (it2.hasNext()) {
                iArr2[i3] = it2.next().intValue();
                i3++;
            }
            polyline.f17671d = iArr2;
        }
        return polyline;
    }

    public PolylineOptions clickable(boolean z10) {
        this.f17695n = z10;
        return this;
    }

    public PolylineOptions color(int i3) {
        this.f17687d = i3;
        return this;
    }

    public PolylineOptions colorsValues(List<Integer> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: colors list can not be null");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: colors list can not contains null");
        }
        this.f17690g = list;
        return this;
    }

    public PolylineOptions customTexture(BitmapDescriptor bitmapDescriptor) {
        this.f17692i = bitmapDescriptor;
        return this;
    }

    public PolylineOptions customTextureList(List<BitmapDescriptor> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: customTexture list can not be null");
        }
        if (list.size() == 0) {
            Log.e("baidumapsdk", "custom texture list is empty,the texture will not work");
        }
        Iterator<BitmapDescriptor> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                Log.e("baidumapsdk", "the custom texture item is null,it will be discard");
            }
        }
        this.j = list;
        return this;
    }

    public PolylineOptions dottedLine(boolean z10) {
        this.f17694m = z10;
        return this;
    }

    public PolylineOptions dottedLineType(PolylineDottedLineType polylineDottedLineType) {
        this.f17696o = polylineDottedLineType.ordinal();
        return this;
    }

    public PolylineOptions extraInfo(Bundle bundle) {
        this.c = bundle;
        return this;
    }

    public PolylineOptions focus(boolean z10) {
        this.k = z10;
        return this;
    }

    public int getColor() {
        return this.f17687d;
    }

    public BitmapDescriptor getCustomTexture() {
        return this.f17692i;
    }

    public List<BitmapDescriptor> getCustomTextureList() {
        return this.j;
    }

    public Bundle getExtraInfo() {
        return this.c;
    }

    public List<LatLng> getPoints() {
        return this.f17688e;
    }

    public List<Integer> getTextureIndexs() {
        return this.f17689f;
    }

    public int getWidth() {
        return this.f17691h;
    }

    public int getZIndex() {
        return this.f17685a;
    }

    public boolean isDottedLine() {
        return this.f17694m;
    }

    public boolean isFocus() {
        return this.k;
    }

    public PolylineOptions isGeodesic(boolean z10) {
        this.f17700s = z10;
        return this;
    }

    public PolylineOptions isGradient(boolean z10) {
        this.f17701t = z10;
        return this;
    }

    public PolylineOptions isThined(boolean z10) {
        this.f17699r = z10;
        return this;
    }

    public boolean isVisible() {
        return this.f17686b;
    }

    public PolylineOptions keepScale(boolean z10) {
        this.f17693l = z10;
        return this;
    }

    public PolylineOptions lineCapType(LineCapType lineCapType) {
        this.f17698q = lineCapType;
        return this;
    }

    public PolylineOptions lineDirectionCross180(LineDirectionCross180 lineDirectionCross180) {
        this.f17702u = lineDirectionCross180;
        return this;
    }

    public PolylineOptions lineJoinType(LineJoinType lineJoinType) {
        this.f17697p = lineJoinType;
        return this;
    }

    public PolylineOptions points(List<LatLng> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not be null");
        }
        if (list.size() < 2) {
            throw new IllegalArgumentException("BDMapSDKException: points count can not less than 2");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not contains null");
        }
        this.f17688e = list;
        return this;
    }

    public PolylineOptions textureIndex(List<Integer> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: indexs list can not be null");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: index list can not contains null");
        }
        this.f17689f = list;
        return this;
    }

    public PolylineOptions visible(boolean z10) {
        this.f17686b = z10;
        return this;
    }

    public PolylineOptions width(int i3) {
        if (i3 > 0) {
            this.f17691h = i3;
        }
        return this;
    }

    public PolylineOptions zIndex(int i3) {
        this.f17685a = i3;
        return this;
    }

    private Polyline a(Polyline polyline) {
        polyline.f17648I = this.f17686b;
        polyline.f17683r = this.f17702u;
        polyline.f17670b = this.f17688e;
        polyline.f17680o = this.f17701t;
        List<Integer> list = this.f17690g;
        if (list != null && list.size() != 0) {
            int[] iArr = new int[this.f17690g.size()];
            Iterator<Integer> it = this.f17690g.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                iArr[i3] = it.next().intValue();
                i3++;
            }
            polyline.f17671d = iArr;
            return polyline;
        }
        throw new IllegalStateException("BDMapSDKException: colors array can not be null");
    }
}
