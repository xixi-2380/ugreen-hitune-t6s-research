package com.baidu.mapapi.map;

import com.baidu.mapapi.model.LatLng;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class GradientLineOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<LatLng> f17432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Integer> f17433b;
    private List<Integer> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17434d = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f17435e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LineDirectionCross180 f17436f = LineDirectionCross180.NONE;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum LineDirectionCross180 {
        NONE,
        FROM_EAST_TO_WEST,
        FROM_WEST_TO_EAST
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay a() {
        GradientLine gradientLine = new GradientLine();
        gradientLine.f17430d = this.f17434d;
        gradientLine.f17648I = this.f17435e;
        gradientLine.f17431e = this.f17436f;
        List<LatLng> list = this.f17432a;
        if (list == null || list.size() < 2) {
            throw new IllegalStateException("BDMapSDKException: when you add GradientLine, you must at least supply 2 points");
        }
        gradientLine.f17428a = this.f17432a;
        List<Integer> list2 = this.c;
        if (list2 == null) {
            throw new IllegalStateException("BDMapSDKException: colors list can not be null");
        }
        if (list2.size() == 0) {
            throw new IllegalStateException("BDMapSDKException: colors list size can not be Equal to zero");
        }
        int[] iArr = new int[this.c.size()];
        Iterator<Integer> it = this.c.iterator();
        int i3 = 0;
        int i10 = 0;
        while (it.hasNext()) {
            iArr[i10] = it.next().intValue();
            i10++;
        }
        gradientLine.c = iArr;
        List<Integer> list3 = this.f17433b;
        if (list3 == null) {
            throw new IllegalStateException("BDMapSDKException: Indexs list can not be null");
        }
        if (list3.size() == 0) {
            throw new IllegalStateException("BDMapSDKException: Indexs list size can not be Equal to zero");
        }
        int[] iArr2 = new int[this.f17433b.size()];
        Iterator<Integer> it2 = this.f17433b.iterator();
        while (it2.hasNext()) {
            iArr2[i3] = it2.next().intValue();
            i3++;
        }
        gradientLine.f17429b = iArr2;
        return gradientLine;
    }

    public List<Integer> getColors() {
        return this.c;
    }

    public List<Integer> getIndexs() {
        return this.f17433b;
    }

    public LineDirectionCross180 getLineDirectionCross180() {
        return this.f17436f;
    }

    public List<LatLng> getPoints() {
        return this.f17432a;
    }

    public int getWidth() {
        return this.f17434d;
    }

    public boolean isVisible() {
        return this.f17435e;
    }

    public GradientLineOptions setColorIndex(List<Integer> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: indexs list can not be null");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: indexs list can not contains null");
        }
        if (list.size() == 0) {
            throw new IllegalStateException("BDMapSDKException: indexs list size can not be Equal to zero");
        }
        this.f17433b = list;
        return this;
    }

    public GradientLineOptions setColorsValues(List<Integer> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: colors list can not be null");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: colors list can not contains null");
        }
        if (list.size() == 0) {
            throw new IllegalStateException("BDMapSDKException: colors list list size can not be Equal to zero");
        }
        this.c = list;
        return this;
    }

    public GradientLineOptions setLineDirectionCross180(LineDirectionCross180 lineDirectionCross180) {
        this.f17436f = lineDirectionCross180;
        return this;
    }

    public GradientLineOptions setPoints(List<LatLng> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not be null");
        }
        if (list.size() < 2) {
            throw new IllegalArgumentException("BDMapSDKException: points count can not less than 2");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not contains null");
        }
        this.f17432a = list;
        return this;
    }

    public GradientLineOptions setWidth(int i3) {
        if (i3 > 0) {
            this.f17434d = i3;
        }
        return this;
    }

    public GradientLineOptions visible(boolean z10) {
        this.f17435e = z10;
        return this;
    }
}
