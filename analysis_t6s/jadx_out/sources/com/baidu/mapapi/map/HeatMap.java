package com.baidu.mapapi.map;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.os.Bundle;
import android.support.v4.util.LongSparseArray;
import android.util.SparseIntArray;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class HeatMap {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static int f17454A = 0;
    public static final Gradient DEFAULT_GRADIENT;
    public static final int DEFAULT_MAX_HIGH = 0;
    public static final double DEFAULT_OPACITY = 0.6d;
    public static final int DEFAULT_RADIUS = 12;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f17455b = "HeatMap";
    private static final SparseIntArray c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f17456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float[] f17457e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    BaiduMap f17458a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private v<WeightedLatLng> f17460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Collection<WeightedLatLng> f17461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<List<WeightedLatLng>> f17462i;
    private float j;
    private float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private HeatMapAnimation f17463l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private HeatMapAnimation f17464m;
    protected boolean mIsSetMaxIntensity;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f17465n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Gradient f17466o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private double f17467p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private m f17468q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int[] f17469r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float[] f17470s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private double[] f17471t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private double[] f17472u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<double[]> f17473v;
    private HashMap<String, Tile> w;
    private ExecutorService x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private HashSet<String> f17474y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f17475z;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Collection<WeightedLatLng> f17476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<List<WeightedLatLng>> f17477b;
        private int c = 12;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Gradient f17478d = HeatMap.DEFAULT_GRADIENT;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private double f17479e = 0.6d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f17480f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f17481g = 1.0f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f17482h = CropImageView.DEFAULT_ASPECT_RATIO;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f17483i = false;
        private HeatMapAnimation j;
        private HeatMapAnimation k;

        public Builder() {
            HeatMapAnimation.AnimationType animationType = HeatMapAnimation.AnimationType.Linear;
            this.j = new HeatMapAnimation(false, 100, animationType);
            this.k = new HeatMapAnimation(false, 100, animationType);
        }

        public HeatMap build() {
            if (this.f17476a == null && this.f17477b == null) {
                throw new IllegalStateException("BDMapSDKException: No input data: you must use either .data or .weightedData before building");
            }
            return new HeatMap(this, null);
        }

        public Builder data(Collection<LatLng> collection) {
            if (collection == null || collection.isEmpty()) {
                throw new IllegalArgumentException("BDMapSDKException: No input points.");
            }
            if (collection.contains(null)) {
                throw new IllegalArgumentException("BDMapSDKException: input points can not contain null.");
            }
            return weightedData(HeatMap.c(collection));
        }

        public Builder datas(List<List<LatLng>> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("BDMapSDKException: No input datas.");
            }
            if (list.contains(null)) {
                throw new IllegalArgumentException("BDMapSDKException: input points can not contain null.");
            }
            return weightedDatas(HeatMap.b(list));
        }

        public Builder frameAnimation(HeatMapAnimation heatMapAnimation) {
            this.k = heatMapAnimation;
            return this;
        }

        public Builder gradient(Gradient gradient) {
            if (gradient == null) {
                throw new IllegalArgumentException("BDMapSDKException: gradient can not be null");
            }
            this.f17478d = gradient;
            return this;
        }

        public Builder initAnimation(HeatMapAnimation heatMapAnimation) {
            this.j = heatMapAnimation;
            return this;
        }

        public Builder maxHigh(int i3) {
            if (i3 < 0 || i3 > 200) {
                throw new IllegalArgumentException("BDMapSDKException: max_high not within bounds.");
            }
            this.f17480f = i3;
            return this;
        }

        public Builder maxIntensity(float f10) {
            this.f17481g = f10;
            this.f17483i = true;
            return this;
        }

        public Builder minIntensity(float f10) {
            this.f17482h = f10;
            return this;
        }

        public Builder opacity(double d10) {
            if (d10 < 0.0d || d10 > 1.0d) {
                throw new IllegalArgumentException("BDMapSDKException: Opacity must be in range [0, 1]");
            }
            this.f17479e = d10;
            return this;
        }

        public Builder radius(int i3) {
            if (i3 < 10 || i3 > 50) {
                throw new IllegalArgumentException("BDMapSDKException: Radius not within bounds.");
            }
            this.c = i3;
            return this;
        }

        public Builder weightedData(Collection<WeightedLatLng> collection) {
            if (collection == null || collection.isEmpty()) {
                throw new IllegalArgumentException("BDMapSDKException: No input points.");
            }
            if (collection.contains(null)) {
                throw new IllegalArgumentException("BDMapSDKException: input points can not contain null.");
            }
            this.f17476a = collection;
            return this;
        }

        public Builder weightedDatas(List<List<WeightedLatLng>> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("BDMapSDKException: No input points.");
            }
            if (list.contains(null)) {
                throw new IllegalArgumentException("BDMapSDKException: input points can not contain null.");
            }
            this.f17477b = list;
            return this;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        c = sparseIntArray;
        sparseIntArray.put(3, 8388608);
        sparseIntArray.put(4, 4194304);
        sparseIntArray.put(5, 2097152);
        sparseIntArray.put(6, 1048576);
        sparseIntArray.put(7, 524288);
        sparseIntArray.put(8, 262144);
        sparseIntArray.put(9, 131072);
        sparseIntArray.put(10, DataUtil.SIZE_64K);
        sparseIntArray.put(11, 32768);
        sparseIntArray.put(12, 16384);
        sparseIntArray.put(13, 8192);
        sparseIntArray.put(14, 4096);
        sparseIntArray.put(15, 2048);
        sparseIntArray.put(16, 1024);
        sparseIntArray.put(17, 512);
        sparseIntArray.put(18, 256);
        sparseIntArray.put(19, 128);
        sparseIntArray.put(20, 64);
        int[] iArr = {Color.rgb(0, 0, 200), Color.rgb(0, 225, 0), Color.rgb(255, 0, 0)};
        f17456d = iArr;
        float[] fArr = {0.08f, 0.4f, 1.0f};
        f17457e = fArr;
        DEFAULT_GRADIENT = new Gradient(iArr, fArr);
        f17454A = 0;
    }

    public /* synthetic */ HeatMap(Builder builder, o oVar) {
        this(builder);
    }

    private void b(Collection<WeightedLatLng> collection) {
        this.f17461h = collection;
        if (collection.isEmpty()) {
            throw new IllegalArgumentException("BDMapSDKException: No input points.");
        }
        m mVarD = d(this.f17461h);
        this.f17468q = mVarD;
        this.f17460g = new v<>(mVarD);
        Iterator<WeightedLatLng> it = this.f17461h.iterator();
        while (it.hasNext()) {
            this.f17460g.a(it.next());
        }
        this.f17472u = a(this.f17465n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Collection<WeightedLatLng> c(Collection<LatLng> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<LatLng> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(new WeightedLatLng(it.next()));
        }
        return arrayList;
    }

    private synchronized void d() {
        this.w.clear();
    }

    public HeatMapData getData(int i3, int i10) {
        List<List<WeightedLatLng>> list;
        if (i10 > 22 || i10 < 4 || ((list = this.f17462i) == null && this.f17461h == null)) {
            return null;
        }
        if (list != null) {
            return b(i3, i10);
        }
        if (this.f17461h != null) {
            return a(i3, i10);
        }
        return null;
    }

    public int getMaxHigh() {
        return this.f17459f;
    }

    public boolean isFrameAnimation() {
        HeatMapAnimation heatMapAnimation = this.f17463l;
        if (heatMapAnimation == null) {
            return false;
        }
        return heatMapAnimation.getIsAnimation();
    }

    public boolean isInitAnimation() {
        HeatMapAnimation heatMapAnimation = this.f17464m;
        if (heatMapAnimation == null) {
            return false;
        }
        return heatMapAnimation.getIsAnimation();
    }

    public void removeHeatMap() {
        BaiduMap baiduMap = this.f17458a;
        if (baiduMap != null) {
            baiduMap.a(this);
        }
        List<List<WeightedLatLng>> list = this.f17462i;
        if (list != null) {
            list.clear();
        }
        Collection<WeightedLatLng> collection = this.f17461h;
        if (collection != null) {
            collection.clear();
        }
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("grid_size", this.f17475z);
        bundle.putFloat("point_size", this.f17465n * 2);
        bundle.putFloat("max_hight", this.f17459f);
        bundle.putFloat("alpha", (float) this.f17467p);
        List<List<WeightedLatLng>> list = this.f17462i;
        if (list != null) {
            bundle.putInt("frame_count", list.size());
        } else if (this.f17461h != null) {
            bundle.putInt("frame_count", 1);
        }
        bundle.putIntArray("color_array", this.f17469r);
        bundle.putFloatArray("color_start_points", this.f17470s);
        bundle.putBoolean("is_need_init_animation", this.f17464m.getIsAnimation());
        bundle.putBoolean("is_need_frame_animation", this.f17463l.getIsAnimation());
        bundle.putInt("init_animation_duration", this.f17464m.getDuration());
        bundle.putInt("init_animation_type", this.f17464m.getAnimationType());
        bundle.putInt("frame_animation_duration", this.f17463l.getDuration());
        bundle.putInt("frame_animation_type", this.f17463l.getAnimationType());
        bundle.putFloat("max_intentity", this.j);
        bundle.putFloat("min_intentity", this.k);
        return bundle;
    }

    private HeatMap(Builder builder) {
        this.f17459f = 200;
        this.f17475z = SysOSUtil.getInstance().getScreenWidth() / 2;
        this.w = new HashMap<>();
        this.x = Executors.newFixedThreadPool(1);
        this.f17474y = new HashSet<>();
        this.f17462i = builder.f17477b;
        this.f17465n = builder.c;
        boolean z10 = builder.f17483i;
        this.mIsSetMaxIntensity = z10;
        if (!z10 && this.f17462i != null) {
            this.f17473v = new ArrayList();
            for (int i3 = 0; i3 < this.f17462i.size(); i3++) {
                List<WeightedLatLng> list = this.f17462i.get(i3);
                this.f17461h = list;
                this.f17468q = d(list);
                this.f17473v.add(a(this.f17465n));
            }
        }
        Collection<WeightedLatLng> collection = builder.f17476a;
        this.f17461h = collection;
        if (!this.mIsSetMaxIntensity && collection != null) {
            b(collection);
        }
        this.f17464m = builder.j;
        this.f17463l = builder.k;
        this.f17459f = builder.f17480f;
        this.j = builder.f17481g;
        this.k = builder.f17482h;
        this.f17466o = builder.f17478d;
        this.f17467p = builder.f17479e;
        int i10 = this.f17465n;
        this.f17471t = a(i10, ((double) i10) / 3.0d);
        a(this.f17466o);
    }

    private static m d(Collection<WeightedLatLng> collection) {
        Iterator<WeightedLatLng> it = collection.iterator();
        WeightedLatLng next = it.next();
        double d10 = next.getPoint().x;
        double d11 = d10;
        double d12 = next.getPoint().x;
        double d13 = next.getPoint().y;
        double d14 = next.getPoint().y;
        while (it.hasNext()) {
            WeightedLatLng next2 = it.next();
            double d15 = next2.getPoint().x;
            double d16 = next2.getPoint().y;
            if (d15 < d11) {
                d11 = d15;
            }
            if (d15 > d12) {
                d12 = d15;
            }
            if (d16 < d13) {
                d13 = d16;
            }
            if (d16 > d14) {
                d14 = d16;
            }
        }
        return new m(d11, d12, d13, d14);
    }

    private HeatMapData a(int i3, int i10) {
        Collection<WeightedLatLng> collection = this.f17461h;
        if (collection == null) {
            return null;
        }
        double[] dArr = this.f17472u;
        return new HeatMapData(collection, dArr != null ? (float) dArr[i10] : CropImageView.DEFAULT_ASPECT_RATIO);
    }

    public void c() {
        this.x.shutdownNow();
    }

    public synchronized void a() {
        this.f17474y.clear();
        this.w.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<List<WeightedLatLng>> b(List<List<LatLng>> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<List<LatLng>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((List) c(it.next()));
        }
        return arrayList;
    }

    private synchronized void a(String str, Tile tile) {
        this.w.put(str, tile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i3, int i10, int i11) {
        double d10 = c.get(i11);
        int i12 = this.f17465n;
        double d11 = (((double) i12) * d10) / 256.0d;
        double d12 = ((2.0d * d11) + d10) / ((double) ((i12 * 2) + 256));
        if (i3 < 0 || i10 < 0) {
            return;
        }
        double d13 = (((double) i3) * d10) - d11;
        double d14 = (((double) (i10 + 1)) * d10) + d11;
        m mVar = new m(d13, (((double) (i3 + 1)) * d10) + d11, (((double) i10) * d10) - d11, d14);
        m mVar2 = this.f17468q;
        if (mVar.a(new m(mVar2.f17861a - d11, mVar2.c + d11, mVar2.f17862b - d11, mVar2.f17863d + d11))) {
            Collection<T> collectionA = this.f17460g.a(mVar);
            if (collectionA.isEmpty()) {
                return;
            }
            int i13 = this.f17465n;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, (i13 * 2) + 256, (i13 * 2) + 256);
            for (T t3 : collectionA) {
                Point point = t3.getPoint();
                int i14 = (int) ((((double) point.x) - d13) / d12);
                int i15 = (int) ((d14 - ((double) point.y)) / d12);
                int i16 = this.f17465n;
                if (i14 >= (i16 * 2) + 256) {
                    i14 = (i16 * 2) + 255;
                }
                if (i15 >= (i16 * 2) + 256) {
                    i15 = (i16 * 2) + 255;
                }
                double[] dArr2 = dArr[i14];
                dArr2[i15] = dArr2[i15] + t3.intensity;
            }
            Bitmap bitmapA = a(a(dArr, this.f17471t), this.f17469r, this.f17472u[i11 - 1]);
            Tile tileA = a(bitmapA);
            bitmapA.recycle();
            a(i3 + "_" + i10 + "_" + i11, tileA);
            if (this.w.size() > f17454A) {
                a();
            }
            BaiduMap baiduMap = this.f17458a;
            if (baiduMap != null) {
                baiduMap.a();
            }
        }
    }

    private HeatMapData b(int i3, int i10) {
        List<List<WeightedLatLng>> list = this.f17462i;
        if (list == null || i3 >= list.size()) {
            return null;
        }
        List<WeightedLatLng> list2 = this.f17462i.get(i3);
        List<double[]> list3 = this.f17473v;
        return new HeatMapData(list2, (list3 == null || list3.size() <= i3) ? CropImageView.DEFAULT_ASPECT_RATIO : (float) this.f17473v.get(i3)[i10]);
    }

    public void b() {
        d();
    }

    private void a(Gradient gradient) {
        this.f17466o = gradient;
        this.f17469r = gradient.a(this.f17467p);
        this.f17470s = gradient.a();
    }

    private double[] a(int i3) {
        int i10;
        double[] dArr = new double[22];
        int i11 = 4;
        while (true) {
            if (i11 >= 11) {
                break;
            }
            dArr[i11] = a(this.f17461h, this.f17468q, i3, (int) (Math.pow(2.0d, i11 - 3) * 1280.0d));
            if (i11 == 4) {
                for (int i12 = 0; i12 < i11; i12++) {
                    dArr[i12] = dArr[i11];
                }
            }
            i11++;
        }
        for (i10 = 11; i10 < 22; i10++) {
            dArr[i10] = dArr[10];
        }
        return dArr;
    }

    private static Tile a(Bitmap bitmap) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getHeight() * bitmap.getWidth() * 4);
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        return new Tile(256, 256, byteBufferAllocate.array());
    }

    private static double[] a(int i3, double d10) {
        double[] dArr = new double[(i3 * 2) + 1];
        for (int i10 = -i3; i10 <= i3; i10++) {
            dArr[i10 + i3] = Math.exp(((double) ((-i10) * i10)) / ((2.0d * d10) * d10));
        }
        return dArr;
    }

    private static double[][] a(double[][] dArr, double[] dArr2) {
        int iFloor = (int) Math.floor(((double) dArr2.length) / 2.0d);
        int length = dArr.length;
        int i3 = length - (iFloor * 2);
        int i10 = iFloor + i3;
        int i11 = i10 - 1;
        boolean z10 = true;
        int i12 = 0;
        Class cls = Double.TYPE;
        double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) cls, length, length);
        int i13 = 0;
        while (true) {
            double d10 = 0.0d;
            if (i13 >= length) {
                break;
            }
            int i14 = i12;
            while (i14 < length) {
                double d11 = dArr[i13][i14];
                if (d11 != d10) {
                    int i15 = i13 + iFloor;
                    if (i11 < i15) {
                        i15 = i11;
                    }
                    int i16 = i15 + 1;
                    int i17 = i13 - iFloor;
                    for (int i18 = iFloor > i17 ? iFloor : i17; i18 < i16; i18++) {
                        double[] dArr4 = dArr3[i18];
                        dArr4[i14] = (dArr2[i18 - i17] * d11) + dArr4[i14];
                    }
                }
                i14++;
                z10 = z10;
                i12 = i12;
                d10 = d10;
            }
            i13++;
        }
        int i19 = i12;
        int[] iArr = new int[2];
        iArr[z10 ? 1 : 0] = i3;
        iArr[i19] = i3;
        double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) cls, iArr);
        for (int i20 = iFloor; i20 < i10; i20++) {
            for (int i21 = i19; i21 < length; i21++) {
                double d12 = dArr3[i20][i21];
                if (d12 != 0.0d) {
                    int i22 = i21 + iFloor;
                    if (i11 < i22) {
                        i22 = i11;
                    }
                    int i23 = i22 + 1;
                    int i24 = i21 - iFloor;
                    for (int i25 = iFloor > i24 ? iFloor : i24; i25 < i23; i25++) {
                        double[] dArr6 = dArr5[i20 - iFloor];
                        int i26 = i25 - iFloor;
                        dArr6[i26] = (dArr2[i25 - i24] * d12) + dArr6[i26];
                    }
                }
            }
        }
        return dArr5;
    }

    private static Bitmap a(double[][] dArr, int[] iArr, double d10) {
        int i3 = iArr[iArr.length - 1];
        double length = ((double) (iArr.length - 1)) / d10;
        int length2 = dArr.length;
        int[] iArr2 = new int[length2 * length2];
        for (int i10 = 0; i10 < length2; i10++) {
            for (int i11 = 0; i11 < length2; i11++) {
                double d11 = dArr[i11][i10];
                int i12 = (i10 * length2) + i11;
                int i13 = (int) (d11 * length);
                if (d11 != 0.0d) {
                    if (i13 < iArr.length) {
                        iArr2[i12] = iArr[i13];
                    } else {
                        iArr2[i12] = i3;
                    }
                } else {
                    iArr2[i12] = 0;
                }
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(length2, length2, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr2, 0, length2, 0, 0, length2, length2);
        return bitmapCreateBitmap;
    }

    private static double a(Collection<WeightedLatLng> collection, m mVar, int i3, int i10) {
        double d10 = mVar.f17861a;
        double d11 = mVar.c;
        double d12 = mVar.f17862b;
        double d13 = d11 - d10;
        double d14 = mVar.f17863d - d12;
        if (d13 <= d14) {
            d13 = d14;
        }
        double d15 = ((double) ((int) (((double) (i10 / (i3 * 2))) + 0.5d))) / d13;
        LongSparseArray longSparseArray = new LongSparseArray();
        double d16 = 0.0d;
        for (WeightedLatLng weightedLatLng : collection) {
            double d17 = weightedLatLng.getPoint().x;
            int i11 = (int) ((((double) weightedLatLng.getPoint().y) - d12) * d15);
            long j = (int) ((d17 - d10) * d15);
            LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j);
            if (longSparseArray2 == null) {
                longSparseArray2 = new LongSparseArray();
                longSparseArray.put(j, longSparseArray2);
            }
            long j2 = i11;
            Double dValueOf = (Double) longSparseArray2.get(j2);
            if (dValueOf == null) {
                dValueOf = Double.valueOf(0.0d);
            }
            LongSparseArray longSparseArray3 = longSparseArray;
            double d18 = d10;
            double dDoubleValue = dValueOf.doubleValue() + weightedLatLng.intensity;
            longSparseArray2.put(j2, Double.valueOf(dDoubleValue));
            if (dDoubleValue > d16) {
                d16 = dDoubleValue;
            }
            longSparseArray = longSparseArray3;
            d10 = d18;
        }
        return d16;
    }
}
