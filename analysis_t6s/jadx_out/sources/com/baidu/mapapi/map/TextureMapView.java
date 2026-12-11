package com.baidu.mapapi.map;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.location.LocationClientOption;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.platform.comapi.map.MapTextureView;
import com.facebook.react.uimanager.ViewProps;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.jieli.jl_bt_ota.constant.BluetoothConstant;
import com.tencent.bugly.BuglyStrategy;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class TextureMapView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f17758a = "TextureMapView";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f17759i;
    private static int j;
    private static int k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final SparseArray<Integer> f17760q;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f17761A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f17762B;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MapTextureView f17763b;
    private BaiduMap c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f17764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Bitmap f17765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.baidu.mapsdkplatform.comapi.map.ad f17766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Point f17767g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Point f17768h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private RelativeLayout f17769l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextView f17770m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private TextView f17771n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f17772o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Context f17773p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f17774r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f17775s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f17776t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f17777u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f17778v;
    private int w;
    private int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f17779y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f17780z;

    static {
        SparseArray<Integer> sparseArray = new SparseArray<>();
        f17760q = sparseArray;
        androidx.media3.common.d.u(2000000, sparseArray, 3, 1000000, 4);
        androidx.media3.common.d.u(500000, sparseArray, 5, 200000, 6);
        androidx.media3.common.d.u(BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH, sparseArray, 7, 50000, 8);
        androidx.media3.common.d.u(ErrorCode.ERROR_IVW_ENGINE_UNINI, sparseArray, 9, BluetoothConstant.RECEIVE_OTA_CMD_TIMEOUT, 10);
        androidx.media3.common.d.u(LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL, sparseArray, 11, 5000, 12);
        androidx.media3.common.d.u(2000, sparseArray, 13, 1000, 14);
        androidx.media3.common.d.u(500, sparseArray, 15, 200, 16);
        androidx.media3.common.d.u(100, sparseArray, 17, 50, 18);
        androidx.media3.common.d.u(20, sparseArray, 19, 10, 20);
        androidx.media3.common.d.u(5, sparseArray, 21, 2, 22);
    }

    public TextureMapView(Context context) {
        super(context);
        this.f17775s = LogoPosition.logoPostionleftBottom.ordinal();
        this.f17776t = true;
        this.f17777u = true;
        this.f17762B = false;
        a(context, (BaiduMapOptions) null);
    }

    @Deprecated
    public static void setCustomMapStylePath(String str) {
        if (str == null || str.length() == 0) {
            throw new RuntimeException("BDMapSDKException: customMapStylePath String is illegal");
        }
        if (!new File(str).exists()) {
            throw new RuntimeException("BDMapSDKException: please check whether the customMapStylePath file exits");
        }
        f17759i = str;
    }

    @Deprecated
    public static void setIconCustom(int i3) {
        k = i3;
    }

    @Deprecated
    public static void setLoadCustomMapStyleFileMode(int i3) {
        j = i3;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof MapViewLayoutParams) {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            super.addView(view, layoutParams);
        }
    }

    public final LogoPosition getLogoPosition() {
        int i3 = this.f17775s;
        if (i3 == 1) {
            return LogoPosition.logoPostionleftTop;
        }
        if (i3 == 2) {
            return LogoPosition.logoPostionCenterBottom;
        }
        if (i3 == 3) {
            return LogoPosition.logoPostionCenterTop;
        }
        if (i3 != 4) {
            return i3 != 5 ? LogoPosition.logoPostionleftBottom : LogoPosition.logoPostionRightTop;
        }
        return LogoPosition.logoPostionRightBottom;
    }

    public final BaiduMap getMap() {
        BaiduMap baiduMap = this.c;
        baiduMap.f17355b = this;
        return baiduMap;
    }

    public final int getMapLevel() {
        return f17760q.get((int) this.f17763b.getBaseMap().D().f18274a).intValue();
    }

    public Point getScaleControlPosition() {
        return this.f17767g;
    }

    public int getScaleControlViewHeight() {
        return this.f17761A;
    }

    public int getScaleControlViewWidth() {
        return this.f17761A;
    }

    public void onCreate(Context context, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        MapStatus mapStatus = (MapStatus) bundle.getParcelable("mapstatus");
        if (this.f17767g != null) {
            this.f17767g = (Point) bundle.getParcelable("scalePosition");
        }
        if (this.f17768h != null) {
            this.f17768h = (Point) bundle.getParcelable("zoomPosition");
        }
        this.f17776t = bundle.getBoolean("mZoomControlEnabled");
        this.f17777u = bundle.getBoolean("mScaleControlEnabled");
        this.f17775s = bundle.getInt("logoPosition");
        setPadding(bundle.getInt(ViewProps.PADDING_LEFT), bundle.getInt(ViewProps.PADDING_TOP), bundle.getInt(ViewProps.PADDING_RIGHT), bundle.getInt(ViewProps.PADDING_BOTTOM));
        a(context, new BaiduMapOptions().mapStatus(mapStatus));
    }

    public final void onDestroy() {
        if (this.f17773p != null) {
            this.f17763b.onDestroy();
        }
        Bitmap bitmap = this.f17765e;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f17765e.recycle();
        }
        this.f17766f.b();
        BMapManager.destroy();
        com.baidu.mapsdkplatform.comapi.map.j.b();
        this.f17773p = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    @SuppressLint({"NewApi"})
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        float width;
        float height;
        int measuredHeight;
        int measuredWidth;
        int measuredWidth2;
        int childCount = getChildCount();
        a(this.f17764d);
        if (((getWidth() - this.f17778v) - this.w) - this.f17764d.getMeasuredWidth() <= 0 || ((getHeight() - this.x) - this.f17779y) - this.f17764d.getMeasuredHeight() <= 0) {
            this.f17778v = 0;
            this.w = 0;
            this.f17779y = 0;
            this.x = 0;
            width = 1.0f;
            height = 1.0f;
        } else {
            width = ((getWidth() - this.f17778v) - this.w) / getWidth();
            height = ((getHeight() - this.x) - this.f17779y) / getHeight();
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt != null) {
                MapTextureView mapTextureView = this.f17763b;
                if (childAt == mapTextureView) {
                    mapTextureView.layout(0, 0, getWidth(), getHeight());
                } else {
                    ImageView imageView = this.f17764d;
                    if (childAt == imageView) {
                        float f10 = width * 5.0f;
                        int width2 = (int) (this.f17778v + f10);
                        int i14 = (int) (this.w + f10);
                        float f11 = 5.0f * height;
                        int measuredHeight2 = (int) (this.x + f11);
                        int i15 = (int) (this.f17779y + f11);
                        int i16 = this.f17775s;
                        if (i16 == 1) {
                            measuredHeight = imageView.getMeasuredHeight() + measuredHeight2;
                            measuredWidth = this.f17764d.getMeasuredWidth() + width2;
                        } else if (i16 == 2) {
                            measuredHeight = getHeight() - i15;
                            measuredHeight2 = measuredHeight - this.f17764d.getMeasuredHeight();
                            width2 = (((getWidth() - this.f17764d.getMeasuredWidth()) + this.f17778v) - this.w) / 2;
                            measuredWidth = (((this.f17764d.getMeasuredWidth() + getWidth()) + this.f17778v) - this.w) / 2;
                        } else if (i16 != 3) {
                            if (i16 == 4) {
                                measuredHeight = getHeight() - i15;
                                measuredHeight2 = measuredHeight - this.f17764d.getMeasuredHeight();
                                measuredWidth = getWidth() - i14;
                                measuredWidth2 = this.f17764d.getMeasuredWidth();
                            } else if (i16 != 5) {
                                measuredHeight = getHeight() - i15;
                                measuredWidth = this.f17764d.getMeasuredWidth() + width2;
                                measuredHeight2 = measuredHeight - this.f17764d.getMeasuredHeight();
                            } else {
                                measuredHeight = imageView.getMeasuredHeight() + measuredHeight2;
                                measuredWidth = getWidth() - i14;
                                measuredWidth2 = this.f17764d.getMeasuredWidth();
                            }
                            width2 = measuredWidth - measuredWidth2;
                        } else {
                            measuredHeight = imageView.getMeasuredHeight() + measuredHeight2;
                            width2 = (((getWidth() - this.f17764d.getMeasuredWidth()) + this.f17778v) - this.w) / 2;
                            measuredWidth = (((this.f17764d.getMeasuredWidth() + getWidth()) + this.f17778v) - this.w) / 2;
                        }
                        this.f17764d.layout(width2, measuredHeight2, measuredWidth, measuredHeight);
                    } else {
                        com.baidu.mapsdkplatform.comapi.map.ad adVar = this.f17766f;
                        if (childAt != adVar) {
                            RelativeLayout relativeLayout = this.f17769l;
                            if (childAt == relativeLayout) {
                                a(relativeLayout);
                                Point point = this.f17767g;
                                if (point == null) {
                                    int i17 = (int) ((height * 5.0f) + this.f17779y + 56.0f);
                                    this.f17761A = this.f17769l.getMeasuredWidth();
                                    this.f17780z = this.f17769l.getMeasuredHeight();
                                    int i18 = (int) ((5.0f * width) + this.f17778v);
                                    int height2 = (getHeight() - i17) - this.f17764d.getMeasuredHeight();
                                    this.f17769l.layout(i18, height2, this.f17761A + i18, this.f17780z + height2);
                                } else {
                                    RelativeLayout relativeLayout2 = this.f17769l;
                                    int i19 = point.x;
                                    relativeLayout2.layout(i19, point.y, relativeLayout2.getMeasuredWidth() + i19, this.f17769l.getMeasuredHeight() + this.f17767g.y);
                                }
                            } else {
                                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                if (layoutParams instanceof MapViewLayoutParams) {
                                    MapViewLayoutParams mapViewLayoutParams = (MapViewLayoutParams) layoutParams;
                                    Point pointA = mapViewLayoutParams.c == MapViewLayoutParams.ELayoutMode.absoluteMode ? mapViewLayoutParams.f17561b : this.f17763b.getBaseMap() != null ? this.f17763b.getBaseMap().a(CoordUtil.ll2mc(mapViewLayoutParams.f17560a)) : new Point();
                                    a(childAt);
                                    int measuredWidth3 = childAt.getMeasuredWidth();
                                    int measuredHeight3 = childAt.getMeasuredHeight();
                                    float f12 = mapViewLayoutParams.f17562d;
                                    float f13 = mapViewLayoutParams.f17563e;
                                    int i20 = ((int) (pointA.x - (f12 * measuredWidth3))) + mapViewLayoutParams.f17565g;
                                    int i21 = ((int) (pointA.y - (f13 * measuredHeight3))) + mapViewLayoutParams.f17564f;
                                    childAt.layout(i20, i21, measuredWidth3 + i20, measuredHeight3 + i21);
                                }
                            }
                        } else if (adVar.a()) {
                            a(this.f17766f);
                            Point point2 = this.f17768h;
                            if (point2 == null) {
                                int height3 = (int) (((getHeight() - 15) * height) + this.x);
                                int width3 = (int) (((getWidth() - 15) * width) + this.f17778v);
                                int measuredWidth4 = width3 - this.f17766f.getMeasuredWidth();
                                int measuredHeight4 = height3 - this.f17766f.getMeasuredHeight();
                                if (this.f17775s == 4) {
                                    height3 -= this.f17764d.getMeasuredHeight();
                                    measuredHeight4 -= this.f17764d.getMeasuredHeight();
                                }
                                this.f17766f.layout(measuredWidth4, measuredHeight4, width3, height3);
                            } else {
                                com.baidu.mapsdkplatform.comapi.map.ad adVar2 = this.f17766f;
                                int i22 = point2.x;
                                adVar2.layout(i22, point2.y, adVar2.getMeasuredWidth() + i22, this.f17766f.getMeasuredHeight() + this.f17768h.y);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void onPause() {
        this.f17763b.onPause();
    }

    public final void onResume() {
        this.f17763b.onResume();
    }

    public void onSaveInstanceState(Bundle bundle) {
        BaiduMap baiduMap;
        if (bundle == null || (baiduMap = this.c) == null) {
            return;
        }
        bundle.putParcelable("mapstatus", baiduMap.getMapStatus());
        Point point = this.f17767g;
        if (point != null) {
            bundle.putParcelable("scalePosition", point);
        }
        Point point2 = this.f17768h;
        if (point2 != null) {
            bundle.putParcelable("zoomPosition", point2);
        }
        bundle.putBoolean("mZoomControlEnabled", this.f17776t);
        bundle.putBoolean("mScaleControlEnabled", this.f17777u);
        bundle.putInt("logoPosition", this.f17775s);
        bundle.putInt(ViewProps.PADDING_LEFT, this.f17778v);
        bundle.putInt(ViewProps.PADDING_TOP, this.x);
        bundle.putInt(ViewProps.PADDING_RIGHT, this.w);
        bundle.putInt(ViewProps.PADDING_BOTTOM, this.f17779y);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view == this.f17764d) {
            return;
        }
        if (e()) {
            super.removeView(view);
        } else {
            com.baidu.platform.comapi.util.k.a(new ae(this, view), 0L);
        }
    }

    public final void setLogoPosition(LogoPosition logoPosition) {
        if (logoPosition == null) {
            this.f17775s = LogoPosition.logoPostionleftBottom.ordinal();
        } else {
            this.f17775s = logoPosition.ordinal();
        }
        requestLayout();
    }

    public void setMapCustomStyle(MapCustomStyleOptions mapCustomStyleOptions, CustomMapStyleCallBack customMapStyleCallBack) {
        if (mapCustomStyleOptions == null) {
            return;
        }
        String customMapStyleId = mapCustomStyleOptions.getCustomMapStyleId();
        if (customMapStyleId != null && !customMapStyleId.isEmpty()) {
            com.baidu.mapsdkplatform.comapi.map.f.a().a(this.f17773p, customMapStyleId, new aa(this, customMapStyleCallBack, mapCustomStyleOptions));
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (localCustomStyleFilePath == null || localCustomStyleFilePath.isEmpty()) {
            return;
        }
        a(localCustomStyleFilePath, "");
    }

    public void setMapCustomStyleEnable(boolean z10) {
        MapTextureView mapTextureView = this.f17763b;
        if (mapTextureView == null) {
            return;
        }
        mapTextureView.getBaseMap().p(z10);
    }

    public void setMapCustomStylePath(String str) {
        a(str, "");
    }

    @Override // android.view.View
    public void setPadding(int i3, int i10, int i11, int i12) {
        this.f17778v = i3;
        this.x = i10;
        this.w = i11;
        this.f17779y = i12;
    }

    public void setScaleControlPosition(Point point) {
        int i3;
        if (point != null && (i3 = point.x) >= 0 && point.y >= 0 && i3 <= getWidth() && point.y <= getHeight()) {
            this.f17767g = point;
            requestLayout();
        }
    }

    public void setZoomControlsPosition(Point point) {
        int i3;
        if (point != null && (i3 = point.x) >= 0 && point.y >= 0 && i3 <= getWidth() && point.y <= getHeight()) {
            this.f17768h = point;
            requestLayout();
        }
    }

    public void showScaleControl(boolean z10) {
        this.f17769l.setVisibility(z10 ? 0 : 8);
        this.f17777u = z10;
    }

    public void showZoomControls(boolean z10) {
        if (this.f17766f.a()) {
            this.f17766f.setVisibility(z10 ? 0 : 8);
            this.f17776t = z10;
        }
    }

    private void b() {
        HashMap map = new HashMap();
        if (c()) {
            map.put("T", "1");
        } else {
            map.put("T", "0");
        }
        com.baidu.platform.comapi.a.h.a().a("B", "M", "0.1", map);
    }

    private boolean c() {
        try {
            Class.forName("com.baidu.bmfmap.map.FlutterTextureMapView");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        com.baidu.mapsdkplatform.comapi.map.ad adVar = this.f17766f;
        if (adVar == null || !adVar.a()) {
            return;
        }
        float f10 = this.f17763b.getBaseMap().D().f18274a;
        this.f17766f.b(f10 > this.f17763b.getBaseMap().f18194b);
        this.f17766f.a(f10 < this.f17763b.getBaseMap().f18193a);
    }

    private boolean e() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    private void c(Context context) {
        this.f17769l = new RelativeLayout(context);
        this.f17769l.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f17770m = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        this.f17770m.setTextColor(Color.parseColor("#FFFFFF"));
        this.f17770m.setTextSize(2, 11.0f);
        TextView textView = this.f17770m;
        textView.setTypeface(textView.getTypeface(), 1);
        this.f17770m.setLayoutParams(layoutParams);
        this.f17770m.setId(Integer.MAX_VALUE);
        this.f17769l.addView(this.f17770m);
        this.f17771n = new TextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.width = -2;
        layoutParams2.height = -2;
        layoutParams2.addRule(14);
        this.f17771n.setTextColor(Color.parseColor("#000000"));
        this.f17771n.setTextSize(2, 11.0f);
        this.f17771n.setLayoutParams(layoutParams2);
        this.f17769l.addView(this.f17771n);
        this.f17772o = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.width = -2;
        layoutParams3.height = -2;
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, this.f17770m.getId());
        this.f17772o.setLayoutParams(layoutParams3);
        Bitmap bitmapA = com.baidu.mapsdkplatform.comapi.commonutils.a.a("icon_scale.9.png", context);
        byte[] ninePatchChunk = bitmapA.getNinePatchChunk();
        NinePatch.isNinePatchChunk(ninePatchChunk);
        this.f17772o.setBackgroundDrawable(new NinePatchDrawable(bitmapA, ninePatchChunk, new Rect(), null));
        this.f17769l.addView(this.f17772o);
        addView(this.f17769l);
    }

    public TextureMapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17775s = LogoPosition.logoPostionleftBottom.ordinal();
        this.f17776t = true;
        this.f17777u = true;
        this.f17762B = false;
        a(context, (BaiduMapOptions) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, MapCustomStyleOptions mapCustomStyleOptions) {
        if (!TextUtils.isEmpty(str)) {
            a(str, "");
            setMapCustomStyleEnable(true);
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (TextUtils.isEmpty(localCustomStyleFilePath)) {
            return;
        }
        a(localCustomStyleFilePath, "");
        setMapCustomStyleEnable(true);
    }

    private void b(Context context) {
        com.baidu.mapsdkplatform.comapi.map.ad adVar = new com.baidu.mapsdkplatform.comapi.map.ad(context);
        this.f17766f = adVar;
        if (adVar.a()) {
            this.f17766f.b(new ac(this));
            this.f17766f.a(new ad(this));
            addView(this.f17766f);
        }
    }

    public TextureMapView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f17775s = LogoPosition.logoPostionleftBottom.ordinal();
        this.f17776t = true;
        this.f17777u = true;
        this.f17762B = false;
        a(context, (BaiduMapOptions) null);
    }

    private void a(Context context, BaiduMapOptions baiduMapOptions) {
        Point point;
        Point point2;
        LogoPosition logoPosition;
        setBackgroundColor(-1);
        this.f17773p = context;
        com.baidu.mapsdkplatform.comapi.map.j.a();
        BMapManager.init();
        a(context, baiduMapOptions, f17759i, k);
        a(context);
        b(context);
        if (baiduMapOptions != null && !baiduMapOptions.f17380h) {
            this.f17766f.setVisibility(4);
        }
        c(context);
        if (baiduMapOptions != null && !baiduMapOptions.f17381i) {
            this.f17769l.setVisibility(4);
        }
        if (baiduMapOptions != null && (logoPosition = baiduMapOptions.j) != null) {
            this.f17775s = logoPosition.ordinal();
        }
        if (baiduMapOptions != null && (point2 = baiduMapOptions.f17382l) != null) {
            this.f17768h = point2;
        }
        if (baiduMapOptions != null && (point = baiduMapOptions.k) != null) {
            this.f17767g = point;
        }
        b();
    }

    public TextureMapView(Context context, BaiduMapOptions baiduMapOptions) {
        super(context);
        this.f17775s = LogoPosition.logoPostionleftBottom.ordinal();
        this.f17776t = true;
        this.f17777u = true;
        this.f17762B = false;
        a(context, baiduMapOptions);
    }

    @Deprecated
    public static void setMapCustomEnable(boolean z10) {
    }

    private void a(Context context, BaiduMapOptions baiduMapOptions, String str, int i3) {
        MapTextureView mapTextureView = new MapTextureView(context);
        this.f17763b = mapTextureView;
        addView(mapTextureView);
        if (baiduMapOptions != null) {
            this.c = new BaiduMap(context, this.f17763b, baiduMapOptions.a());
        } else {
            this.c = new BaiduMap(context, this.f17763b, (com.baidu.mapsdkplatform.comapi.map.v) null);
        }
        this.f17763b.getBaseMap().a(new ab(this));
    }

    private void a(Context context) {
        String str;
        int densityDpi = SysOSUtil.getDensityDpi();
        if (densityDpi < 180) {
            str = "logo_l.png";
        } else {
            str = "logo_h.png";
        }
        Bitmap bitmapA = com.baidu.mapsdkplatform.comapi.commonutils.a.a(str, context);
        if (densityDpi > 480) {
            Matrix matrix = new Matrix();
            matrix.postScale(2.0f, 2.0f);
            this.f17765e = Bitmap.createBitmap(bitmapA, 0, 0, bitmapA.getWidth(), bitmapA.getHeight(), matrix, true);
        } else if (densityDpi > 320 && densityDpi <= 480) {
            Matrix matrix2 = new Matrix();
            matrix2.postScale(1.5f, 1.5f);
            this.f17765e = Bitmap.createBitmap(bitmapA, 0, 0, bitmapA.getWidth(), bitmapA.getHeight(), matrix2, true);
        } else {
            this.f17765e = bitmapA;
        }
        if (this.f17765e != null) {
            ImageView imageView = new ImageView(context);
            this.f17764d = imageView;
            imageView.setImageBitmap(this.f17765e);
            addView(this.f17764d);
        }
    }

    public void setCustomStyleFilePathAndMode(String str, int i3) {
    }

    private void a(View view) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        int i3 = layoutParams.width;
        if (i3 > 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, Pow2.MAX_POW2);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        int i10 = layoutParams.height;
        if (i10 > 0) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i10, Pow2.MAX_POW2);
        } else {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        MapTextureView mapTextureView = this.f17763b;
        if (mapTextureView == null || mapTextureView.getBaseMap() == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.e(f17758a, "customStyleFilePath is empty or null, please check!");
            return;
        }
        if (!str.endsWith(".sty")) {
            Log.e(f17758a, "customStyleFile format is incorrect , please check!");
        } else if (!new File(str).exists()) {
            Log.e(f17758a, "customStyleFile does not exist , please check!");
        } else {
            this.f17763b.getBaseMap().b(str, str2);
        }
    }
}
