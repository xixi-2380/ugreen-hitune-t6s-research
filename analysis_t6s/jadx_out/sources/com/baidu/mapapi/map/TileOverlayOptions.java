package com.baidu.mapapi.map;

import android.os.Bundle;
import android.util.Log;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.platform.comapi.basestruct.GeoPoint;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class TileOverlayOptions {
    private static Bundle c = null;
    private static final String j = "TileOverlayOptions";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TileProvider f17788b;
    public int datasource;
    public String urlString;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17787a = 209715200;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17789d = 20;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17790e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17791f = 15786414;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17792g = -20037726;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17793h = -15786414;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f17794i = 20037726;

    public TileOverlayOptions() {
        Bundle bundle = new Bundle();
        c = bundle;
        bundle.putInt("rectr", this.f17791f);
        c.putInt("rectb", this.f17792g);
        c.putInt("rectl", this.f17793h);
        c.putInt("rectt", this.f17794i);
    }

    private TileOverlayOptions a(int i3, int i10) {
        this.f17789d = i3;
        this.f17790e = i10;
        return this;
    }

    public TileOverlayOptions setMaxTileTmp(int i3) {
        this.f17787a = i3;
        return this;
    }

    public TileOverlayOptions setPositionFromBounds(LatLngBounds latLngBounds) {
        if (latLngBounds == null) {
            throw new IllegalArgumentException("BDMapSDKException: bound can not be null");
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngBounds.northeast);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(latLngBounds.southwest);
        double latitudeE6 = geoPointLl2mc.getLatitudeE6();
        double longitudeE6 = geoPointLl2mc2.getLongitudeE6();
        double latitudeE7 = geoPointLl2mc2.getLatitudeE6();
        double longitudeE7 = geoPointLl2mc.getLongitudeE6();
        if (latitudeE6 <= latitudeE7 || longitudeE7 <= longitudeE6) {
            Log.e(j, "BDMapSDKException: bounds is illegal, use default bounds");
            return this;
        }
        c.putInt("rectr", (int) longitudeE7);
        c.putInt("rectb", (int) latitudeE7);
        c.putInt("rectl", (int) longitudeE6);
        c.putInt("rectt", (int) latitudeE6);
        return this;
    }

    public TileOverlayOptions tileProvider(TileProvider tileProvider) {
        if (tileProvider == null) {
            return null;
        }
        if (tileProvider instanceof UrlTileProvider) {
            this.datasource = 1;
            String tileUrl = ((UrlTileProvider) tileProvider).getTileUrl();
            if (tileUrl == null || "".equals(tileUrl) || !tileUrl.contains("{x}") || !tileUrl.contains("{y}") || !tileUrl.contains("{z}")) {
                Log.e(j, "tile url template is illegal, must contains {x}、{y}、{z}");
                return null;
            }
            this.urlString = tileUrl;
        } else {
            if (!(tileProvider instanceof FileTileProvider)) {
                Log.e(j, "tileProvider must be UrlTileProvider or FileTileProvider");
                return null;
            }
            this.datasource = 0;
        }
        this.f17788b = tileProvider;
        int maxDisLevel = tileProvider.getMaxDisLevel();
        int minDisLevel = tileProvider.getMinDisLevel();
        if (maxDisLevel > 21 || minDisLevel < 3) {
            Log.e(j, "display level is illegal");
            return this;
        }
        a(maxDisLevel, minDisLevel);
        return this;
    }

    public TileOverlay a(BaiduMap baiduMap) {
        return new TileOverlay(baiduMap, this.f17788b);
    }

    public Bundle a() {
        c.putString("url", this.urlString);
        c.putInt("datasource", this.datasource);
        c.putInt("maxDisplay", this.f17789d);
        c.putInt("minDisplay", this.f17790e);
        c.putInt("sdktiletmpmax", this.f17787a);
        return c;
    }
}
