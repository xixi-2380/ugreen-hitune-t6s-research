package com.baidu.mapapi.map;

import android.graphics.Point;
import android.view.ViewGroup;
import com.baidu.mapapi.model.LatLng;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class MapViewLayoutParams extends ViewGroup.LayoutParams {
    public static final int ALIGN_BOTTOM = 16;
    public static final int ALIGN_CENTER_HORIZONTAL = 4;
    public static final int ALIGN_CENTER_VERTICAL = 32;
    public static final int ALIGN_LEFT = 1;
    public static final int ALIGN_RIGHT = 2;
    public static final int ALIGN_TOP = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LatLng f17560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Point f17561b;
    ELayoutMode c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f17562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f17563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f17564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f17565g;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f17566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f17567b;
        private LatLng c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Point f17568d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ELayoutMode f17569e = ELayoutMode.absoluteMode;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f17570f = 4;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f17571g = 16;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f17572h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f17573i;

        public Builder align(int i3, int i10) {
            if (i3 == 1 || i3 == 2 || i3 == 4) {
                this.f17570f = i3;
            }
            if (i10 != 8 && i10 != 16 && i10 != 32) {
                return this;
            }
            this.f17571g = i10;
            return this;
        }

        public MapViewLayoutParams build() {
            ELayoutMode eLayoutMode = this.f17569e;
            if (eLayoutMode != ELayoutMode.mapMode ? !(eLayoutMode == ELayoutMode.absoluteMode && this.f17568d == null) : this.c != null) {
                return new MapViewLayoutParams(this.f17566a, this.f17567b, this.c, this.f17568d, this.f17569e, this.f17570f, this.f17571g, this.f17572h, this.f17573i);
            }
            throw new IllegalStateException("BDMapSDKException: if it is map mode, you must supply position info; else if it is absolute mode, you must supply the point info");
        }

        public Builder height(int i3) {
            this.f17567b = i3;
            return this;
        }

        public Builder layoutMode(ELayoutMode eLayoutMode) {
            this.f17569e = eLayoutMode;
            return this;
        }

        public Builder point(Point point) {
            this.f17568d = point;
            return this;
        }

        public Builder position(LatLng latLng) {
            this.c = latLng;
            return this;
        }

        public Builder width(int i3) {
            this.f17566a = i3;
            return this;
        }

        public Builder xOffset(int i3) {
            this.f17573i = i3;
            return this;
        }

        public Builder yOffset(int i3) {
            this.f17572h = i3;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum ELayoutMode {
        mapMode,
        absoluteMode
    }

    public MapViewLayoutParams(int i3, int i10, LatLng latLng, Point point, ELayoutMode eLayoutMode, int i11, int i12, int i13, int i14) {
        super(i3, i10);
        this.f17560a = latLng;
        this.f17561b = point;
        this.c = eLayoutMode;
        if (i11 == 1) {
            this.f17562d = CropImageView.DEFAULT_ASPECT_RATIO;
        } else if (i11 == 2) {
            this.f17562d = 1.0f;
        } else if (i11 != 4) {
            this.f17562d = 0.5f;
        } else {
            this.f17562d = 0.5f;
        }
        if (i12 == 8) {
            this.f17563e = CropImageView.DEFAULT_ASPECT_RATIO;
        } else if (i12 == 16 || i12 != 32) {
            this.f17563e = 1.0f;
        } else {
            this.f17563e = 0.5f;
        }
        this.f17564f = i13;
        this.f17565g = i14;
    }
}
