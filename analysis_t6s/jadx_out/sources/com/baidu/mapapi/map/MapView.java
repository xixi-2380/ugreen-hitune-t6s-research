package com.baidu.mapapi.map;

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
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import com.baidu.location.LocationClientOption;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.facebook.react.uimanager.ViewProps;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.jieli.jl_bt_ota.constant.BluetoothConstant;
import com.tencent.bugly.BuglyStrategy;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class MapView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f17537a = "MapView";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f17538b;
    private static int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f17539d;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final SparseIntArray f17540q;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f17541A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f17542B;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MapSurfaceView f17543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BaiduMap f17544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f17545g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Bitmap f17546h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.baidu.mapsdkplatform.comapi.map.ad f17547i;
    private Point j;
    private Point k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private RelativeLayout f17548l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextView f17549m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private TextView f17550n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f17551o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Context f17552p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f17553r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f17554s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f17555t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f17556u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f17557v;
    private int w;
    private int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f17558y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f17559z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f17540q = sparseIntArray;
        sparseIntArray.append(3, 2000000);
        sparseIntArray.append(4, 1000000);
        sparseIntArray.append(5, 500000);
        sparseIntArray.append(6, 200000);
        sparseIntArray.append(7, BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH);
        sparseIntArray.append(8, 50000);
        sparseIntArray.append(9, ErrorCode.ERROR_IVW_ENGINE_UNINI);
        sparseIntArray.append(10, BluetoothConstant.RECEIVE_OTA_CMD_TIMEOUT);
        sparseIntArray.append(11, LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
        sparseIntArray.append(12, 5000);
        sparseIntArray.append(13, 2000);
        sparseIntArray.append(14, 1000);
        sparseIntArray.append(15, 500);
        sparseIntArray.append(16, 200);
        sparseIntArray.append(17, 100);
        sparseIntArray.append(18, 50);
        sparseIntArray.append(19, 20);
        sparseIntArray.append(20, 10);
        sparseIntArray.append(21, 5);
        sparseIntArray.append(22, 2);
        sparseIntArray.append(23, 2);
        sparseIntArray.append(24, 2);
        sparseIntArray.append(25, 2);
        sparseIntArray.append(26, 2);
    }

    public MapView(Context context) {
        super(context);
        this.f17553r = LogoPosition.logoPostionleftBottom.ordinal();
        this.f17554s = true;
        this.f17555t = true;
        this.f17542B = false;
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
        f17538b = str;
    }

    @Deprecated
    public static void setIconCustom(int i3) {
        f17539d = i3;
    }

    @Deprecated
    public static void setLoadCustomMapStyleFileMode(int i3) {
        c = i3;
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
        int i3 = this.f17553r;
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
        BaiduMap baiduMap = this.f17544f;
        baiduMap.f17354a = this;
        return baiduMap;
    }

    public final int getMapLevel() {
        return f17540q.get(Math.round(this.f17543e.getZoomLevel()));
    }

    public Point getScaleControlPosition() {
        return this.j;
    }

    public int getScaleControlViewHeight() {
        return this.f17559z;
    }

    public int getScaleControlViewWidth() {
        return this.f17541A;
    }

    public Point getZoomControlsPosition() {
        return this.k;
    }

    public boolean handleMultiTouch(float f10, float f11, float f12, float f13) {
        return false;
    }

    public boolean handleTouchMove(float f10, float f11) {
        return false;
    }

    public boolean handleTouchUp(float f10, float f11) {
        return false;
    }

    public boolean inRangeOfView(float f10, float f11) {
        MapSurfaceView mapSurfaceView = this.f17543e;
        return mapSurfaceView != null && mapSurfaceView.inRangeOfView(f10, f11);
    }

    public boolean isShowScaleControl() {
        return this.f17555t;
    }

    public void onCreate(Context context, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (this.j != null) {
            this.j = (Point) bundle.getParcelable("scalePosition");
        }
        if (this.k != null) {
            this.k = (Point) bundle.getParcelable("zoomPosition");
        }
        this.f17554s = bundle.getBoolean("mZoomControlEnabled");
        this.f17555t = bundle.getBoolean("mScaleControlEnabled");
        this.f17553r = bundle.getInt("logoPosition");
        setPadding(bundle.getInt(ViewProps.PADDING_LEFT), bundle.getInt(ViewProps.PADDING_TOP), bundle.getInt(ViewProps.PADDING_RIGHT), bundle.getInt(ViewProps.PADDING_BOTTOM));
    }

    public final void onDestroy() {
        BaiduMap baiduMap = this.f17544f;
        if (baiduMap != null) {
            baiduMap.c();
        }
        MapSurfaceView mapSurfaceView = this.f17543e;
        if (mapSurfaceView != null) {
            mapSurfaceView.unInit();
        }
        Bitmap bitmap = this.f17546h;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f17546h.recycle();
            this.f17546h = null;
        }
        if (f17538b != null) {
            f17538b = null;
        }
        this.f17547i.b();
        BMapManager.destroy();
        com.baidu.mapsdkplatform.comapi.map.j.b();
        this.f17552p = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        float width;
        float height;
        int measuredHeight;
        int measuredWidth;
        int measuredWidth2;
        int childCount = getChildCount();
        a(this.f17545g);
        if (((getWidth() - this.f17557v) - this.w) - this.f17545g.getMeasuredWidth() <= 0 || ((getHeight() - this.x) - this.f17558y) - this.f17545g.getMeasuredHeight() <= 0) {
            this.f17557v = 0;
            this.w = 0;
            this.f17558y = 0;
            this.x = 0;
            width = 1.0f;
            height = 1.0f;
        } else {
            width = ((getWidth() - this.f17557v) - this.w) / getWidth();
            height = ((getHeight() - this.x) - this.f17558y) / getHeight();
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt != null) {
                MapSurfaceView mapSurfaceView = this.f17543e;
                if (childAt == mapSurfaceView) {
                    mapSurfaceView.layout(0, 0, getWidth(), getHeight());
                } else {
                    ImageView imageView = this.f17545g;
                    if (childAt == imageView) {
                        float f10 = width * 5.0f;
                        int width2 = (int) (this.f17557v + f10);
                        int i14 = (int) (this.w + f10);
                        float f11 = 5.0f * height;
                        int measuredHeight2 = (int) (this.x + f11);
                        int i15 = (int) (this.f17558y + f11);
                        int i16 = this.f17553r;
                        if (i16 == 1) {
                            measuredHeight = imageView.getMeasuredHeight() + measuredHeight2;
                            measuredWidth = this.f17545g.getMeasuredWidth() + width2;
                        } else if (i16 == 2) {
                            measuredHeight = getHeight() - i15;
                            measuredHeight2 = measuredHeight - this.f17545g.getMeasuredHeight();
                            width2 = (((getWidth() - this.f17545g.getMeasuredWidth()) + this.f17557v) - this.w) / 2;
                            measuredWidth = (((this.f17545g.getMeasuredWidth() + getWidth()) + this.f17557v) - this.w) / 2;
                        } else if (i16 != 3) {
                            if (i16 == 4) {
                                measuredHeight = getHeight() - i15;
                                measuredHeight2 = measuredHeight - this.f17545g.getMeasuredHeight();
                                measuredWidth = getWidth() - i14;
                                measuredWidth2 = this.f17545g.getMeasuredWidth();
                            } else if (i16 != 5) {
                                measuredHeight = getHeight() - i15;
                                measuredWidth = this.f17545g.getMeasuredWidth() + width2;
                                measuredHeight2 = measuredHeight - this.f17545g.getMeasuredHeight();
                            } else {
                                measuredHeight = imageView.getMeasuredHeight() + measuredHeight2;
                                measuredWidth = getWidth() - i14;
                                measuredWidth2 = this.f17545g.getMeasuredWidth();
                            }
                            width2 = measuredWidth - measuredWidth2;
                        } else {
                            measuredHeight = imageView.getMeasuredHeight() + measuredHeight2;
                            width2 = (((getWidth() - this.f17545g.getMeasuredWidth()) + this.f17557v) - this.w) / 2;
                            measuredWidth = (((this.f17545g.getMeasuredWidth() + getWidth()) + this.f17557v) - this.w) / 2;
                        }
                        this.f17545g.layout(width2, measuredHeight2, measuredWidth, measuredHeight);
                    } else {
                        com.baidu.mapsdkplatform.comapi.map.ad adVar = this.f17547i;
                        if (childAt != adVar) {
                            RelativeLayout relativeLayout = this.f17548l;
                            if (childAt == relativeLayout) {
                                a(relativeLayout);
                                Point point = this.j;
                                if (point == null) {
                                    int i17 = (int) ((height * 5.0f) + this.f17558y + 56.0f);
                                    this.f17541A = this.f17548l.getMeasuredWidth();
                                    this.f17559z = this.f17548l.getMeasuredHeight();
                                    int i18 = (int) ((5.0f * width) + this.f17557v);
                                    int height2 = (getHeight() - i17) - this.f17545g.getMeasuredHeight();
                                    this.f17548l.layout(i18, height2, this.f17541A + i18, this.f17559z + height2);
                                } else {
                                    RelativeLayout relativeLayout2 = this.f17548l;
                                    int i19 = point.x;
                                    relativeLayout2.layout(i19, point.y, relativeLayout2.getMeasuredWidth() + i19, this.f17548l.getMeasuredHeight() + this.j.y);
                                }
                            } else {
                                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                if (layoutParams instanceof MapViewLayoutParams) {
                                    MapViewLayoutParams mapViewLayoutParams = (MapViewLayoutParams) layoutParams;
                                    Point pointA = mapViewLayoutParams.c == MapViewLayoutParams.ELayoutMode.absoluteMode ? mapViewLayoutParams.f17561b : this.f17543e.getBaseMap() != null ? this.f17543e.getBaseMap().a(CoordUtil.ll2mc(mapViewLayoutParams.f17560a)) : new Point();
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
                            a(this.f17547i);
                            Point point2 = this.k;
                            if (point2 == null) {
                                int height3 = (int) (((getHeight() - 15) * height) + this.x);
                                int width3 = (int) (((getWidth() - 15) * width) + this.f17557v);
                                int measuredWidth4 = width3 - this.f17547i.getMeasuredWidth();
                                int measuredHeight4 = height3 - this.f17547i.getMeasuredHeight();
                                if (this.f17553r == 4) {
                                    height3 -= this.f17545g.getMeasuredHeight();
                                    measuredHeight4 -= this.f17545g.getMeasuredHeight();
                                }
                                this.f17547i.layout(measuredWidth4, measuredHeight4, width3, height3);
                            } else {
                                com.baidu.mapsdkplatform.comapi.map.ad adVar2 = this.f17547i;
                                int i22 = point2.x;
                                adVar2.layout(i22, point2.y, adVar2.getMeasuredWidth() + i22, this.f17547i.getMeasuredHeight() + this.k.y);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void onPause() {
        this.f17543e.onPause();
    }

    public final void onResume() {
        this.f17543e.onResume();
    }

    public void onSaveInstanceState(Bundle bundle) {
        BaiduMap baiduMap;
        if (bundle == null || (baiduMap = this.f17544f) == null) {
            return;
        }
        bundle.putParcelable("mapstatus", baiduMap.getMapStatus());
        bundle.putBoolean("mZoomControlEnabled", this.f17554s);
        bundle.putBoolean("mScaleControlEnabled", this.f17555t);
        bundle.putInt("logoPosition", this.f17553r);
        bundle.putInt(ViewProps.PADDING_LEFT, this.f17557v);
        bundle.putInt(ViewProps.PADDING_TOP, this.x);
        bundle.putInt(ViewProps.PADDING_RIGHT, this.w);
        bundle.putInt(ViewProps.PADDING_BOTTOM, this.f17558y);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view == this.f17545g) {
            return;
        }
        if (e()) {
            super.removeView(view);
        } else {
            com.baidu.platform.comapi.util.k.a(new u(this, view), 0L);
        }
    }

    public final void setLogoPosition(LogoPosition logoPosition) {
        if (logoPosition == null) {
            this.f17553r = LogoPosition.logoPostionleftBottom.ordinal();
        } else {
            this.f17553r = logoPosition.ordinal();
        }
        requestLayout();
    }

    public void setMapCustomStyle(MapCustomStyleOptions mapCustomStyleOptions, CustomMapStyleCallBack customMapStyleCallBack) {
        if (mapCustomStyleOptions == null) {
            return;
        }
        String customMapStyleId = mapCustomStyleOptions.getCustomMapStyleId();
        if (customMapStyleId != null && !customMapStyleId.isEmpty()) {
            com.baidu.mapsdkplatform.comapi.map.f.a().a(this.f17552p, customMapStyleId, new q(this, customMapStyleCallBack, mapCustomStyleOptions));
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (localCustomStyleFilePath == null || localCustomStyleFilePath.isEmpty()) {
            return;
        }
        a(localCustomStyleFilePath, "");
        setMapCustomStyleEnable(true);
    }

    public void setMapCustomStyleEnable(boolean z10) {
        MapSurfaceView mapSurfaceView = this.f17543e;
        if (mapSurfaceView == null || mapSurfaceView.getBaseMap() == null) {
            return;
        }
        this.f17543e.getBaseMap().p(z10);
    }

    public void setMapCustomStylePath(String str) {
        com.baidu.platform.comapi.a.h.a().a("B", "CS", "0", androidx.media3.common.d.r("O", TmpStorage.FLAG_LOCAL, "E", "1"));
        a(str, "");
    }

    @Override // android.view.View
    public void setPadding(int i3, int i10, int i11, int i12) {
        this.f17557v = i3;
        this.x = i10;
        this.w = i11;
        this.f17558y = i12;
    }

    public void setScaleControlPosition(Point point) {
        int i3;
        if (point != null && (i3 = point.x) >= 0 && point.y >= 0 && i3 <= getWidth() && point.y <= getHeight()) {
            this.j = point;
            requestLayout();
        }
    }

    public void setUpViewEventToMapView(MotionEvent motionEvent) {
        this.f17543e.onTouchEvent(motionEvent);
    }

    public final void setZOrderMediaOverlay(boolean z10) {
        MapSurfaceView mapSurfaceView = this.f17543e;
        if (mapSurfaceView == null) {
            return;
        }
        mapSurfaceView.setZOrderMediaOverlay(z10);
    }

    public void setZoomControlsPosition(Point point) {
        int i3;
        if (point != null && (i3 = point.x) >= 0 && point.y >= 0 && i3 <= getWidth() && point.y <= getHeight()) {
            this.k = point;
            requestLayout();
        }
    }

    public void showScaleControl(boolean z10) {
        this.f17548l.setVisibility(z10 ? 0 : 8);
        this.f17555t = z10;
    }

    public void showZoomControls(boolean z10) {
        if (this.f17547i.a()) {
            this.f17547i.setVisibility(z10 ? 0 : 8);
            this.f17554s = z10;
        }
    }

    private void b() {
        HashMap map = new HashMap();
        if (c()) {
            map.put("T", "1");
        } else {
            map.put("T", "0");
        }
        com.baidu.platform.comapi.a.h.a().a("B", "M", "0", map);
    }

    private boolean c() {
        try {
            Class.forName("com.baidu.bmfmap.map.FlutterMapView");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        com.baidu.mapsdkplatform.comapi.map.ad adVar = this.f17547i;
        if (adVar == null || !adVar.a() || this.f17543e.getBaseMap() == null) {
            return;
        }
        float f10 = this.f17543e.getBaseMap().D().f18274a;
        this.f17547i.b(f10 > this.f17543e.getBaseMap().f18194b);
        this.f17547i.a(f10 < this.f17543e.getBaseMap().f18193a);
    }

    private boolean e() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    private void c(Context context) {
        this.f17548l = new RelativeLayout(context);
        this.f17548l.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f17549m = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        this.f17549m.setTextColor(Color.parseColor("#FFFFFF"));
        this.f17549m.setTextSize(2, 11.0f);
        TextView textView = this.f17549m;
        textView.setTypeface(textView.getTypeface(), 1);
        this.f17549m.setLayoutParams(layoutParams);
        this.f17549m.setId(Integer.MAX_VALUE);
        this.f17548l.addView(this.f17549m);
        this.f17550n = new TextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.width = -2;
        layoutParams2.height = -2;
        layoutParams2.addRule(14);
        this.f17550n.setTextColor(Color.parseColor("#000000"));
        this.f17550n.setTextSize(2, 11.0f);
        this.f17550n.setLayoutParams(layoutParams2);
        this.f17548l.addView(this.f17550n);
        this.f17551o = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.width = -2;
        layoutParams3.height = -2;
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, this.f17549m.getId());
        ImageView imageView = this.f17551o;
        if (imageView != null) {
            imageView.setLayoutParams(layoutParams3);
            Bitmap bitmapA = com.baidu.mapsdkplatform.comapi.commonutils.a.a("icon_scale.9.png", context);
            if (bitmapA != null) {
                byte[] ninePatchChunk = bitmapA.getNinePatchChunk();
                if (NinePatch.isNinePatchChunk(ninePatchChunk)) {
                    this.f17551o.setBackgroundDrawable(new NinePatchDrawable(bitmapA, ninePatchChunk, new Rect(), null));
                }
            }
            this.f17548l.addView(this.f17551o);
        }
        addView(this.f17548l);
    }

    public MapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17553r = LogoPosition.logoPostionleftBottom.ordinal();
        this.f17554s = true;
        this.f17555t = true;
        this.f17542B = false;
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
        com.baidu.mapsdkplatform.comapi.map.ad adVar = new com.baidu.mapsdkplatform.comapi.map.ad(context, false);
        this.f17547i = adVar;
        if (adVar.a()) {
            this.f17547i.b(new s(this));
            this.f17547i.a(new t(this));
            addView(this.f17547i);
        }
    }

    public MapView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f17553r = LogoPosition.logoPostionleftBottom.ordinal();
        this.f17554s = true;
        this.f17555t = true;
        this.f17542B = false;
        a(context, (BaiduMapOptions) null);
    }

    private void a(Context context, BaiduMapOptions baiduMapOptions) {
        Point point;
        Point point2;
        LogoPosition logoPosition;
        this.f17552p = context;
        com.baidu.mapsdkplatform.comapi.map.j.a();
        BMapManager.init();
        a(context, baiduMapOptions, f17538b, c);
        a(context);
        b(context);
        if (baiduMapOptions != null && !baiduMapOptions.f17380h) {
            this.f17547i.setVisibility(4);
        }
        c(context);
        if (baiduMapOptions != null && !baiduMapOptions.f17381i) {
            this.f17548l.setVisibility(4);
        }
        if (baiduMapOptions != null && (logoPosition = baiduMapOptions.j) != null) {
            this.f17553r = logoPosition.ordinal();
        }
        if (baiduMapOptions != null && (point2 = baiduMapOptions.f17382l) != null) {
            this.k = point2;
        }
        if (baiduMapOptions != null && (point = baiduMapOptions.k) != null) {
            this.j = point;
        }
        b();
    }

    public MapView(Context context, BaiduMapOptions baiduMapOptions) {
        super(context);
        this.f17553r = LogoPosition.logoPostionleftBottom.ordinal();
        this.f17554s = true;
        this.f17555t = true;
        this.f17542B = false;
        a(context, baiduMapOptions);
    }

    public void cancelRenderMap() {
    }

    public void renderMap() {
    }

    @Deprecated
    public static void setMapCustomEnable(boolean z10) {
    }

    private void a(Context context, BaiduMapOptions baiduMapOptions, String str, int i3) {
        MapSurfaceView mapSurfaceView = new MapSurfaceView(context);
        this.f17543e = mapSurfaceView;
        if (baiduMapOptions != null) {
            this.f17544f = new BaiduMap(context, mapSurfaceView, baiduMapOptions.a());
        } else {
            this.f17544f = new BaiduMap(context, mapSurfaceView, (com.baidu.mapsdkplatform.comapi.map.v) null);
        }
        addView(this.f17543e);
        r rVar = new r(this);
        if (this.f17543e.getBaseMap() != null) {
            this.f17543e.getBaseMap().a(rVar);
        }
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
        if (bitmapA == null) {
            return;
        }
        if (densityDpi > 480) {
            Matrix matrix = new Matrix();
            matrix.postScale(2.0f, 2.0f);
            this.f17546h = Bitmap.createBitmap(bitmapA, 0, 0, bitmapA.getWidth(), bitmapA.getHeight(), matrix, true);
        } else if (densityDpi > 320) {
            Matrix matrix2 = new Matrix();
            matrix2.postScale(1.5f, 1.5f);
            this.f17546h = Bitmap.createBitmap(bitmapA, 0, 0, bitmapA.getWidth(), bitmapA.getHeight(), matrix2, true);
        } else {
            this.f17546h = bitmapA;
        }
        if (this.f17546h != null) {
            ImageView imageView = new ImageView(context);
            this.f17545g = imageView;
            imageView.setImageBitmap(this.f17546h);
            addView(this.f17545g);
        }
    }

    public void handleTouchDown(float f10, float f11) {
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
        MapSurfaceView mapSurfaceView = this.f17543e;
        if (mapSurfaceView == null || mapSurfaceView.getBaseMap() == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.e(f17537a, "customStyleFilePath is empty or null, please check!");
            return;
        }
        if (!str.endsWith(".sty")) {
            Log.e(f17537a, "customStyleFile format is incorrect , please check!");
        } else if (!new File(str).exists()) {
            Log.e(f17537a, "customStyleFile does not exist , please check!");
        } else {
            this.f17543e.getBaseMap().b(str, str2);
        }
    }
}
