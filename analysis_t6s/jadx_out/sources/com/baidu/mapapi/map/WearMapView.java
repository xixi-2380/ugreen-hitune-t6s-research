package com.baidu.mapapi.map;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.location.LocationClientOption;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.facebook.react.uimanager.ViewProps;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.jieli.jl_bt_ota.constant.BluetoothConstant;
import com.tencent.bugly.BuglyStrategy;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(20)
public class WearMapView extends ViewGroup implements View.OnApplyWindowInsetsListener {
    public static final int BT_INVIEW = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f17796b = "MapView";
    private static String c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f17797d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f17798e = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static int f17799s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static int f17800t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static int f17801u = 10;
    private static final SparseArray<Integer> x;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private float f17802A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f17803B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f17804C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f17805D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f17806E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f17807F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f17808G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f17809H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ScreenShape f17810a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MapSurfaceView f17811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BaiduMap f17812g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f17813h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Bitmap f17814i;
    private com.baidu.mapsdkplatform.comapi.map.ad j;
    private boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Point f17815l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Point f17816m;
    public AnimationTask mTask;
    public Timer mTimer;
    public a mTimerHandler;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private RelativeLayout f17817n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private SwipeDismissView f17818o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f17819p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f17820q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView f17821r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f17822v;
    private Context w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f17823y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f17824z;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class AnimationTask extends TimerTask {
        public AnimationTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Message message = new Message();
            message.what = 1;
            WearMapView.this.mTimerHandler.sendMessage(message);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnDismissCallback {
        void onDismiss();

        void onNotify();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum ScreenShape {
        ROUND,
        RECTANGLE,
        UNDETECTED
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a extends Handler {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WeakReference<Context> f17828b;

        public a(Context context) {
            this.f17828b = new WeakReference<>(context);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f17828b.get() == null) {
                return;
            }
            super.handleMessage(message);
            if (message.what == 1 && WearMapView.this.j != null) {
                WearMapView.this.a(true);
            }
        }
    }

    static {
        SparseArray<Integer> sparseArray = new SparseArray<>();
        x = sparseArray;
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

    public WearMapView(Context context) {
        super(context);
        this.k = true;
        this.f17822v = true;
        this.f17810a = ScreenShape.ROUND;
        this.f17823y = true;
        this.f17824z = true;
        this.f17809H = false;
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
        c = str;
    }

    @Deprecated
    public static void setIconCustom(int i3) {
        f17798e = i3;
    }

    @Deprecated
    public static void setLoadCustomMapStyleFileMode(int i3) {
        f17797d = i3;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof MapViewLayoutParams) {
            super.addView(view, layoutParams);
        }
    }

    public final BaiduMap getMap() {
        BaiduMap baiduMap = this.f17812g;
        baiduMap.c = this;
        return baiduMap;
    }

    public final int getMapLevel() {
        return x.get((int) this.f17811f.getZoomLevel()).intValue();
    }

    public int getScaleControlViewHeight() {
        return this.f17807F;
    }

    public int getScaleControlViewWidth() {
        return this.f17808G;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        if (windowInsets.isRound()) {
            this.f17810a = ScreenShape.ROUND;
            return windowInsets;
        }
        this.f17810a = ScreenShape.RECTANGLE;
        return windowInsets;
    }

    public void onCreate(Context context, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        MapStatus mapStatus = (MapStatus) bundle.getParcelable("mapstatus");
        if (this.f17815l != null) {
            this.f17815l = (Point) bundle.getParcelable("scalePosition");
        }
        if (this.f17816m != null) {
            this.f17816m = (Point) bundle.getParcelable("zoomPosition");
        }
        this.f17823y = bundle.getBoolean("mZoomControlEnabled");
        this.f17824z = bundle.getBoolean("mScaleControlEnabled");
        setPadding(bundle.getInt(ViewProps.PADDING_LEFT), bundle.getInt(ViewProps.PADDING_TOP), bundle.getInt(ViewProps.PADDING_RIGHT), bundle.getInt(ViewProps.PADDING_BOTTOM));
        a(context, new BaiduMapOptions().mapStatus(mapStatus));
    }

    public final void onDestroy() {
        if (this.w != null) {
            this.f17811f.unInit();
        }
        Bitmap bitmap = this.f17814i;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f17814i.recycle();
            this.f17814i = null;
        }
        this.j.b();
        BMapManager.destroy();
        com.baidu.mapsdkplatform.comapi.map.j.b();
        AnimationTask animationTask = this.mTask;
        if (animationTask != null) {
            animationTask.cancel();
        }
        this.w = null;
    }

    public final void onDismiss() {
        removeAllViews();
    }

    public final void onEnterAmbient(Bundle bundle) {
        a(0);
    }

    public void onExitAmbient() {
        a(1);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                this.mTimer = new Timer();
                AnimationTask animationTask = this.mTask;
                if (animationTask != null) {
                    animationTask.cancel();
                }
                AnimationTask animationTask2 = new AnimationTask();
                this.mTask = animationTask2;
                this.mTimer.schedule(animationTask2, 5000L);
            }
        } else if (this.j.getVisibility() == 0) {
            Timer timer = this.mTimer;
            if (timer != null) {
                if (this.mTask != null) {
                    timer.cancel();
                    this.mTask.cancel();
                }
                this.mTimer = null;
                this.mTask = null;
            }
        } else if (this.j.getVisibility() == 4) {
            if (this.mTimer != null) {
                AnimationTask animationTask3 = this.mTask;
                if (animationTask3 != null) {
                    animationTask3.cancel();
                }
                this.mTimer.cancel();
                this.mTask = null;
                this.mTimer = null;
            }
            a(false);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(20)
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        float width;
        float height;
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int childCount = getChildCount();
        a(this.f17813h);
        if (((getWidth() - this.f17803B) - this.f17804C) - this.f17813h.getMeasuredWidth() <= 0 || ((getHeight() - this.f17805D) - this.f17806E) - this.f17813h.getMeasuredHeight() <= 0) {
            this.f17803B = 0;
            this.f17804C = 0;
            this.f17806E = 0;
            this.f17805D = 0;
            width = 1.0f;
            height = 1.0f;
        } else {
            width = ((getWidth() - this.f17803B) - this.f17804C) / getWidth();
            height = ((getHeight() - this.f17805D) - this.f17806E) / getHeight();
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            View view = this.f17811f;
            if (childAt == view) {
                view.layout(0, 0, getWidth(), getHeight());
            } else if (childAt == this.f17813h) {
                int i14 = (int) ((12.0f * height) + this.f17806E);
                if (this.f17810a == ScreenShape.ROUND) {
                    a(this.j);
                    int i15 = f17799s / 2;
                    iA3 = a(i15, this.j.getMeasuredWidth() / 2);
                    iA4 = ((f17799s / 2) - a(i15, i15 - iA3)) + f17801u;
                } else {
                    iA3 = 0;
                    iA4 = 0;
                }
                int i16 = (f17800t - iA3) - i14;
                int measuredHeight = i16 - this.f17813h.getMeasuredHeight();
                int i17 = f17799s - iA4;
                this.f17813h.layout(i17 - this.f17813h.getMeasuredWidth(), measuredHeight, i17, i16);
            } else {
                com.baidu.mapsdkplatform.comapi.map.ad adVar = this.j;
                if (childAt == adVar) {
                    if (adVar.a()) {
                        a(this.j);
                        Point point = this.f17816m;
                        if (point == null) {
                            int iA5 = (int) ((12.0f * height) + this.f17805D + (this.f17810a == ScreenShape.ROUND ? a(f17800t / 2, this.j.getMeasuredWidth() / 2) : 0));
                            int measuredWidth = (f17799s - this.j.getMeasuredWidth()) / 2;
                            this.j.layout(measuredWidth, iA5, this.j.getMeasuredWidth() + measuredWidth, this.j.getMeasuredHeight() + iA5);
                        } else {
                            com.baidu.mapsdkplatform.comapi.map.ad adVar2 = this.j;
                            int i18 = point.x;
                            adVar2.layout(i18, point.y, adVar2.getMeasuredWidth() + i18, this.j.getMeasuredHeight() + this.f17816m.y);
                        }
                    }
                } else if (childAt == this.f17817n) {
                    if (this.f17810a == ScreenShape.ROUND) {
                        a(adVar);
                        int i19 = f17799s / 2;
                        iA = a(i19, this.j.getMeasuredWidth() / 2);
                        iA2 = ((f17799s / 2) - a(i19, i19 - iA)) + f17801u;
                    } else {
                        iA = 0;
                        iA2 = 0;
                    }
                    a(this.f17817n);
                    Point point2 = this.f17815l;
                    if (point2 == null) {
                        int i20 = (int) ((12.0f * height) + this.f17806E);
                        this.f17808G = this.f17817n.getMeasuredWidth();
                        this.f17807F = this.f17817n.getMeasuredHeight();
                        int i21 = (int) ((5.0f * width) + this.f17803B + iA2);
                        int i22 = (f17800t - i20) - iA;
                        this.f17817n.layout(i21, i22 - this.f17817n.getMeasuredHeight(), this.f17808G + i21, i22);
                    } else {
                        RelativeLayout relativeLayout = this.f17817n;
                        int i23 = point2.x;
                        relativeLayout.layout(i23, point2.y, relativeLayout.getMeasuredWidth() + i23, this.f17817n.getMeasuredHeight() + this.f17815l.y);
                    }
                } else {
                    View view2 = this.f17818o;
                    if (childAt == view2) {
                        a(view2);
                        this.f17818o.layout(0, 0, this.f17818o.getMeasuredWidth(), f17800t);
                    } else {
                        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                        if (layoutParams instanceof MapViewLayoutParams) {
                            MapViewLayoutParams mapViewLayoutParams = (MapViewLayoutParams) layoutParams;
                            Point pointA = mapViewLayoutParams.c == MapViewLayoutParams.ELayoutMode.absoluteMode ? mapViewLayoutParams.f17561b : this.f17811f.getBaseMap() != null ? this.f17811f.getBaseMap().a(CoordUtil.ll2mc(mapViewLayoutParams.f17560a)) : new Point();
                            a(childAt);
                            int measuredWidth2 = childAt.getMeasuredWidth();
                            int measuredHeight2 = childAt.getMeasuredHeight();
                            float f10 = mapViewLayoutParams.f17562d;
                            float f11 = mapViewLayoutParams.f17563e;
                            int i24 = (int) (pointA.x - (f10 * measuredWidth2));
                            int i25 = ((int) (pointA.y - (f11 * measuredHeight2))) + mapViewLayoutParams.f17564f;
                            childAt.layout(i24, i25, measuredWidth2 + i24, measuredHeight2 + i25);
                        }
                    }
                }
            }
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        BaiduMap baiduMap;
        if (bundle == null || (baiduMap = this.f17812g) == null) {
            return;
        }
        bundle.putParcelable("mapstatus", baiduMap.getMapStatus());
        Point point = this.f17815l;
        if (point != null) {
            bundle.putParcelable("scalePosition", point);
        }
        Point point2 = this.f17816m;
        if (point2 != null) {
            bundle.putParcelable("zoomPosition", point2);
        }
        bundle.putBoolean("mZoomControlEnabled", this.f17823y);
        bundle.putBoolean("mScaleControlEnabled", this.f17824z);
        bundle.putInt(ViewProps.PADDING_LEFT, this.f17803B);
        bundle.putInt(ViewProps.PADDING_TOP, this.f17805D);
        bundle.putInt(ViewProps.PADDING_RIGHT, this.f17804C);
        bundle.putInt(ViewProps.PADDING_BOTTOM, this.f17806E);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view == this.f17813h) {
            return;
        }
        super.removeView(view);
    }

    public void setMapCustomStyle(MapCustomStyleOptions mapCustomStyleOptions, CustomMapStyleCallBack customMapStyleCallBack) {
        if (mapCustomStyleOptions == null) {
            return;
        }
        String customMapStyleId = mapCustomStyleOptions.getCustomMapStyleId();
        if (customMapStyleId != null && !customMapStyleId.isEmpty()) {
            com.baidu.mapsdkplatform.comapi.map.f.a().a(this.w, customMapStyleId, new ag(this, customMapStyleCallBack, mapCustomStyleOptions));
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (localCustomStyleFilePath == null || localCustomStyleFilePath.isEmpty()) {
            return;
        }
        a(localCustomStyleFilePath, "");
    }

    public void setMapCustomStylePath(String str) {
        a(str, "");
    }

    public void setOnDismissCallbackListener(OnDismissCallback onDismissCallback) {
        SwipeDismissView swipeDismissView = this.f17818o;
        if (swipeDismissView == null) {
            return;
        }
        swipeDismissView.setCallback(onDismissCallback);
    }

    @Override // android.view.View
    public void setPadding(int i3, int i10, int i11, int i12) {
        this.f17803B = i3;
        this.f17805D = i10;
        this.f17804C = i11;
        this.f17806E = i12;
    }

    public void setScaleControlPosition(Point point) {
        int i3;
        if (point != null && (i3 = point.x) >= 0 && point.y >= 0 && i3 <= getWidth() && point.y <= getHeight()) {
            this.f17815l = point;
            requestLayout();
        }
    }

    public void setShape(ScreenShape screenShape) {
        this.f17810a = screenShape;
    }

    public void setViewAnimitionEnable(boolean z10) {
        this.k = z10;
    }

    public void setZoomControlsPosition(Point point) {
        int i3;
        if (point != null && (i3 = point.x) >= 0 && point.y >= 0 && i3 <= getWidth() && point.y <= getHeight()) {
            this.f17816m = point;
            requestLayout();
        }
    }

    public void showScaleControl(boolean z10) {
        this.f17817n.setVisibility(z10 ? 0 : 8);
        this.f17824z = z10;
    }

    public void showZoomControls(boolean z10) {
        if (this.j.a()) {
            this.j.setVisibility(z10 ? 0 : 8);
            this.f17823y = z10;
        }
    }

    private void c(Context context) {
        int densityDpi = SysOSUtil.getDensityDpi();
        Bitmap bitmapA = com.baidu.mapsdkplatform.comapi.commonutils.a.a(densityDpi < 180 ? "logo_l.png" : "logo_h.png", context);
        if (densityDpi > 480) {
            Matrix matrix = new Matrix();
            matrix.postScale(2.0f, 2.0f);
            this.f17814i = Bitmap.createBitmap(bitmapA, 0, 0, bitmapA.getWidth(), bitmapA.getHeight(), matrix, true);
        } else if (densityDpi <= 320 || densityDpi > 480) {
            this.f17814i = bitmapA;
        } else {
            Matrix matrix2 = new Matrix();
            matrix2.postScale(1.5f, 1.5f);
            this.f17814i = Bitmap.createBitmap(bitmapA, 0, 0, bitmapA.getWidth(), bitmapA.getHeight(), matrix2, true);
        }
        if (this.f17814i != null) {
            ImageView imageView = new ImageView(context);
            this.f17813h = imageView;
            imageView.setImageBitmap(this.f17814i);
            addView(this.f17813h);
        }
    }

    private void d(Context context) {
        com.baidu.mapsdkplatform.comapi.map.ad adVar = new com.baidu.mapsdkplatform.comapi.map.ad(context, true);
        this.j = adVar;
        if (adVar.a()) {
            this.j.b(new ai(this));
            this.j.a(new aj(this));
            addView(this.j);
        }
    }

    private void e(Context context) {
        this.f17817n = new RelativeLayout(context);
        this.f17817n.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f17819p = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        this.f17819p.setTextColor(Color.parseColor("#FFFFFF"));
        this.f17819p.setTextSize(2, 11.0f);
        TextView textView = this.f17819p;
        textView.setTypeface(textView.getTypeface(), 1);
        this.f17819p.setLayoutParams(layoutParams);
        this.f17819p.setId(Integer.MAX_VALUE);
        this.f17817n.addView(this.f17819p);
        this.f17820q = new TextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.width = -2;
        layoutParams2.height = -2;
        layoutParams2.addRule(14);
        this.f17820q.setTextColor(Color.parseColor("#000000"));
        this.f17820q.setTextSize(2, 11.0f);
        this.f17820q.setLayoutParams(layoutParams2);
        this.f17817n.addView(this.f17820q);
        this.f17821r = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.width = -2;
        layoutParams3.height = -2;
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, this.f17819p.getId());
        this.f17821r.setLayoutParams(layoutParams3);
        Bitmap bitmapA = com.baidu.mapsdkplatform.comapi.commonutils.a.a("icon_scale.9.png", context);
        byte[] ninePatchChunk = bitmapA.getNinePatchChunk();
        NinePatch.isNinePatchChunk(ninePatchChunk);
        this.f17821r.setBackgroundDrawable(new NinePatchDrawable(bitmapA, ninePatchChunk, new Rect(), null));
        this.f17817n.addView(this.f17821r);
        addView(this.f17817n);
    }

    private void b(Context context) {
        this.f17818o = new SwipeDismissView(context, this);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams((int) ((context.getResources().getDisplayMetrics().density * 34.0f) + 0.5f), f17800t);
        this.f17818o.setBackgroundColor(Color.argb(0, 0, 0, 0));
        this.f17818o.setLayoutParams(layoutParams);
        addView(this.f17818o);
    }

    private static void a(Context context) {
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    private void d() {
        MapSurfaceView mapSurfaceView = this.f17811f;
        if (mapSurfaceView == null) {
            return;
        }
        mapSurfaceView.onBackground();
    }

    public WearMapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = true;
        this.f17822v = true;
        this.f17810a = ScreenShape.ROUND;
        this.f17823y = true;
        this.f17824z = true;
        this.f17809H = false;
        a(context, (BaiduMapOptions) null);
    }

    private int a(int i3, int i10) {
        return i3 - ((int) Math.sqrt(Math.pow(i3, 2.0d) - Math.pow(i10, 2.0d)));
    }

    private void b() {
        if (this.f17811f == null || this.f17822v) {
            return;
        }
        d();
        this.f17822v = true;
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

    public WearMapView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.k = true;
        this.f17822v = true;
        this.f17810a = ScreenShape.ROUND;
        this.f17823y = true;
        this.f17824z = true;
        this.f17809H = false;
        a(context, (BaiduMapOptions) null);
    }

    private void a(Context context, BaiduMapOptions baiduMapOptions) {
        Point point;
        Point point2;
        a(context);
        setOnApplyWindowInsetsListener(this);
        this.w = context;
        this.mTimerHandler = new a(context);
        this.mTimer = new Timer();
        AnimationTask animationTask = this.mTask;
        if (animationTask != null) {
            animationTask.cancel();
        }
        AnimationTask animationTask2 = new AnimationTask();
        this.mTask = animationTask2;
        this.mTimer.schedule(animationTask2, 5000L);
        com.baidu.mapsdkplatform.comapi.map.j.a();
        BMapManager.init();
        a(context, baiduMapOptions, c);
        this.f17811f.getController().set3DGestureEnable(false);
        this.f17811f.getController().setOverlookGestureEnable(false);
        c(context);
        d(context);
        b(context);
        if (baiduMapOptions != null && !baiduMapOptions.f17380h) {
            this.j.setVisibility(4);
        }
        e(context);
        if (baiduMapOptions != null && !baiduMapOptions.f17381i) {
            this.f17817n.setVisibility(4);
        }
        if (baiduMapOptions != null && (point2 = baiduMapOptions.f17382l) != null) {
            this.f17816m = point2;
        }
        if (baiduMapOptions == null || (point = baiduMapOptions.k) == null) {
            return;
        }
        this.f17815l = point;
    }

    private void c() {
        if (this.f17811f != null && this.f17822v) {
            e();
            this.f17822v = false;
        }
    }

    public WearMapView(Context context, BaiduMapOptions baiduMapOptions) {
        super(context);
        this.k = true;
        this.f17822v = true;
        this.f17810a = ScreenShape.ROUND;
        this.f17823y = true;
        this.f17824z = true;
        this.f17809H = false;
        a(context, baiduMapOptions);
    }

    @Deprecated
    public static void setMapCustomEnable(boolean z10) {
    }

    public void setMapCustomStyleEnable(boolean z10) {
    }

    private void e() {
        MapSurfaceView mapSurfaceView = this.f17811f;
        if (mapSurfaceView == null) {
            return;
        }
        mapSurfaceView.onForeground();
    }

    private void a(Context context, BaiduMapOptions baiduMapOptions, String str) {
        MapSurfaceView mapSurfaceView = new MapSurfaceView(context);
        this.f17811f = mapSurfaceView;
        if (baiduMapOptions != null) {
            this.f17812g = new BaiduMap(context, mapSurfaceView, baiduMapOptions.a());
        } else {
            this.f17812g = new BaiduMap(context, mapSurfaceView, (com.baidu.mapsdkplatform.comapi.map.v) null);
        }
        addView(this.f17811f);
        this.f17811f.getBaseMap().a(new ah(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z10) {
        if (this.k) {
            a(this.j, z10);
        }
    }

    public void setCustomStyleFilePathAndMode(String str, int i3) {
    }

    private void a(int i3) {
        MapSurfaceView mapSurfaceView = this.f17811f;
        if (mapSurfaceView == null) {
            return;
        }
        if (i3 == 0) {
            mapSurfaceView.onPause();
            b();
        } else {
            if (i3 != 1) {
                return;
            }
            mapSurfaceView.onResume();
            c();
        }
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

    private void a(View view, boolean z10) {
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, "TranslationY", CropImageView.DEFAULT_ASPECT_RATIO, -50.0f), ObjectAnimator.ofFloat(view, "alpha", 1.0f, CropImageView.DEFAULT_ASPECT_RATIO));
            animatorSet.addListener(new ak(this, view));
            animatorSet.setDuration(1200L);
            animatorSet.start();
            return;
        }
        view.setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, "TranslationY", -50.0f, CropImageView.DEFAULT_ASPECT_RATIO), ObjectAnimator.ofFloat(view, "alpha", CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
        animatorSet2.setDuration(1200L);
        animatorSet2.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        MapSurfaceView mapSurfaceView = this.f17811f;
        if (mapSurfaceView == null || mapSurfaceView.getBaseMap() == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.e(f17796b, "customStyleFilePath is empty or null, please check!");
            return;
        }
        if (!str.endsWith(".sty")) {
            Log.e(f17796b, "customStyleFile format is incorrect , please check!");
        } else if (!new File(str).exists()) {
            Log.e(f17796b, "customStyleFile does not exist , please check!");
        } else {
            this.f17811f.getBaseMap().b(str, "");
        }
    }
}
