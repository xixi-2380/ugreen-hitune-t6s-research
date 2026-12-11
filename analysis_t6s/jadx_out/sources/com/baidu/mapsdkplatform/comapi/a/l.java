package com.baidu.mapsdkplatform.comapi.a;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.graphics.Point;
import android.view.animation.Interpolator;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.map.Marker;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class l extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Animator f18056a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f18057b = 0;
    private Interpolator c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TypeEvaluator f18058d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Animation.AnimationListener f18059e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f18060f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f18061g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object[] f18062h;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @TargetApi(11)
    public class a implements TypeEvaluator {
        public a() {
        }

        @Override // android.animation.TypeEvaluator
        public Object evaluate(float f10, Object obj, Object obj2) {
            LatLng latLng = (LatLng) obj;
            LatLng latLng2 = (LatLng) obj2;
            double d10 = latLng.longitude;
            double d11 = f10;
            double d12 = ((latLng2.longitude - d10) * d11) + d10;
            double d13 = latLng.latitude;
            return new LatLng(((latLng2.latitude - d13) * d11) + d13, d12);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @TargetApi(11)
    public class b implements TypeEvaluator {
        public b() {
        }

        @Override // android.animation.TypeEvaluator
        public Object evaluate(float f10, Object obj, Object obj2) {
            Point point = (Point) obj;
            Point point2 = (Point) obj2;
            int i3 = point.x;
            float f11 = ((point2.x - i3) * f10) + i3;
            int i10 = point.y;
            return new Point((int) f11, (int) ((f10 * (point2.y - i10)) + i10));
        }
    }

    public l(LatLng... latLngArr) {
        this.f18062h = latLngArr;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void b(int i3) {
        if (i3 > 0 || i3 == -1) {
            this.f18061g = i3;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void c(int i3) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void a(long j) {
        if (j < 0) {
            j = 0;
        }
        this.f18057b = j;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    @TargetApi(11)
    public void b() {
        Animator animator = this.f18056a;
        if (animator != null) {
            animator.cancel();
            this.f18056a = null;
        }
    }

    public int c() {
        return this.f18060f;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void a(Interpolator interpolator) {
        this.c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void a(TypeEvaluator typeEvaluator) {
        this.f18058d = typeEvaluator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void a(int i3) {
        this.f18060f = i3;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void a(Animation.AnimationListener animationListener) {
        this.f18059e = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    @TargetApi(11)
    public void a(Marker marker, Animation animation) {
        ObjectAnimator objectAnimatorA = a(marker);
        this.f18056a = objectAnimatorA;
        a(objectAnimatorA);
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    @TargetApi(11)
    public void a() {
        Animator animator = this.f18056a;
        if (animator == null) {
            return;
        }
        animator.start();
    }

    public l(Point... pointArr) {
        this.f18062h = pointArr;
    }

    @TargetApi(11)
    public ObjectAnimator a(Marker marker) {
        ObjectAnimator objectAnimatorOfObject;
        if (marker.isFixed()) {
            if (this.f18062h[0] instanceof Point) {
                objectAnimatorOfObject = ObjectAnimator.ofObject(marker, "fixedScreenPosition", new b(), this.f18062h);
            } else {
                throw new ClassCastException("BDMapSDKException: if the marker is fixed on screen, the parameters of Transformation must be android.graphics.Point");
            }
        } else {
            Object[] objArr = this.f18062h;
            if (objArr[0] instanceof LatLng) {
                TypeEvaluator typeEvaluator = this.f18058d;
                if (typeEvaluator != null) {
                    objectAnimatorOfObject = ObjectAnimator.ofObject(marker, "position", typeEvaluator, objArr);
                } else {
                    objectAnimatorOfObject = ObjectAnimator.ofObject(marker, "position", new a(), this.f18062h);
                }
            } else {
                throw new ClassCastException("BDMapSDKException: if the marker isn't fixed on screen, the parameters of Transformation must be Latlng");
            }
        }
        if (objectAnimatorOfObject != null) {
            objectAnimatorOfObject.setRepeatCount(this.f18061g);
            objectAnimatorOfObject.setRepeatMode(c());
            objectAnimatorOfObject.setDuration(this.f18057b);
            Interpolator interpolator = this.c;
            if (interpolator != null) {
                objectAnimatorOfObject.setInterpolator(interpolator);
            }
        }
        return objectAnimatorOfObject;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    @TargetApi(11)
    public void a(Animator animator) {
        if (animator == null) {
            return;
        }
        animator.addListener(new m(this));
    }
}
