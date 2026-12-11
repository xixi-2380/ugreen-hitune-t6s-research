package androidx.core.view;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.core.view.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0877i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0879j f12754b;
    public VelocityTracker c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f12755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12756e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12757f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12758g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f12759h = {Integer.MAX_VALUE, 0};

    public C0877i(Context context, InterfaceC0879j interfaceC0879j) {
        this.f12753a = context;
        this.f12754b = interfaceC0879j;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:83:0x016a  */
    public final void a(MotionEvent motionEvent, int i3) {
        int i10;
        int i11;
        int scaledMinimumFlingVelocity;
        int scaledMaximumFlingVelocity;
        boolean z10;
        float f10;
        float yVelocity;
        long j;
        float fSqrt;
        float f11;
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        int i12 = this.f12757f;
        int[] iArr = this.f12759h;
        if (i12 == source && this.f12758g == deviceId && this.f12756e == i3) {
            z10 = false;
            i10 = 1;
            i11 = 0;
        } else {
            Context context = this.f12753a;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int deviceId2 = motionEvent.getDeviceId();
            int source2 = motionEvent.getSource();
            i10 = 1;
            int i13 = Build.VERSION.SDK_INT;
            i11 = 0;
            if (i13 >= 34) {
                Method method = AbstractC0874g0.f12750a;
                scaledMinimumFlingVelocity = M.c(viewConfiguration, deviceId2, i3, source2);
            } else {
                Method method2 = AbstractC0874g0.f12750a;
                InputDevice device = InputDevice.getDevice(deviceId2);
                if (device == null || device.getMotionRange(i3, source2) == null) {
                    scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                } else {
                    Resources resources = context.getResources();
                    int identifier = (source2 == 4194304 && i3 == 26) ? resources.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                    Objects.requireNonNull(viewConfiguration);
                    if (identifier == -1) {
                        scaledMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
                    } else if (identifier == 0 || (scaledMinimumFlingVelocity = resources.getDimensionPixelSize(identifier)) < 0) {
                        scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                    }
                }
            }
            iArr[0] = scaledMinimumFlingVelocity;
            int deviceId3 = motionEvent.getDeviceId();
            int source3 = motionEvent.getSource();
            if (i13 >= 34) {
                scaledMaximumFlingVelocity = M.b(viewConfiguration, deviceId3, i3, source3);
            } else {
                InputDevice device2 = InputDevice.getDevice(deviceId3);
                if (device2 == null || device2.getMotionRange(i3, source3) == null) {
                    scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                } else {
                    Resources resources2 = context.getResources();
                    int identifier2 = (source3 == 4194304 && i3 == 26) ? resources2.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                    Objects.requireNonNull(viewConfiguration);
                    if (identifier2 == -1) {
                        scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
                    } else if (identifier2 == 0 || (scaledMaximumFlingVelocity = resources2.getDimensionPixelSize(identifier2)) < 0) {
                        scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                    }
                }
            }
            iArr[1] = scaledMaximumFlingVelocity;
            this.f12757f = source;
            this.f12758g = deviceId;
            this.f12756e = i3;
            z10 = true;
        }
        if (iArr[i11] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.c;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.c = null;
                return;
            }
            return;
        }
        if (this.c == null) {
            this.c = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker2 = this.c;
        Map map = N.f12718a;
        velocityTracker2.addMovement(motionEvent);
        int i14 = Build.VERSION.SDK_INT;
        float f12 = CropImageView.DEFAULT_ASPECT_RATIO;
        int i15 = 20;
        if (i14 < 34 && motionEvent.getSource() == 4194304) {
            Map map2 = N.f12718a;
            if (!map2.containsKey(velocityTracker2)) {
                map2.put(velocityTracker2, new O());
            }
            O o3 = (O) map2.get(velocityTracker2);
            long[] jArr = o3.f12720b;
            long eventTime = motionEvent.getEventTime();
            if (o3.f12721d != 0 && eventTime - jArr[o3.f12722e] > 40) {
                o3.f12721d = i11;
                o3.c = CropImageView.DEFAULT_ASPECT_RATIO;
            }
            int i16 = (o3.f12722e + 1) % 20;
            o3.f12722e = i16;
            int i17 = o3.f12721d;
            if (i17 != 20) {
                o3.f12721d = i17 + 1;
            }
            o3.f12719a[i16] = motionEvent.getAxisValue(26);
            jArr[o3.f12722e] = eventTime;
        }
        velocityTracker2.computeCurrentVelocity(1000, Float.MAX_VALUE);
        O o5 = (O) N.f12718a.get(velocityTracker2);
        if (o5 != null) {
            float[] fArr = o5.f12719a;
            long[] jArr2 = o5.f12720b;
            int i18 = o5.f12721d;
            if (i18 < 2) {
                fSqrt = 0.0f;
                f10 = 0.0f;
            } else {
                int i19 = o5.f12722e;
                int i20 = ((i19 + 20) - (i18 - 1)) % 20;
                long j2 = jArr2[i19];
                while (true) {
                    j = jArr2[i20];
                    if (j2 - j <= 100) {
                        break;
                    }
                    o5.f12721d--;
                    i20 = (i20 + 1) % 20;
                }
                int i21 = o5.f12721d;
                if (i21 < 2) {
                    fSqrt = 0.0f;
                    f10 = 0.0f;
                } else if (i21 == 2) {
                    int i22 = (i20 + 1) % 20;
                    long j3 = jArr2[i22];
                    if (j == j3) {
                        fSqrt = 0.0f;
                        f10 = 0.0f;
                    } else {
                        fSqrt = fArr[i22] / (j3 - j);
                        f10 = 0.0f;
                    }
                } else {
                    float fAbs = 0.0f;
                    int i23 = 0;
                    int i24 = 0;
                    while (true) {
                        if (i23 >= o5.f12721d - 1) {
                            break;
                        }
                        int i25 = i23 + i20;
                        long j9 = jArr2[i25 % 20];
                        int i26 = (i25 + 1) % i15;
                        if (jArr2[i26] == j9) {
                            f11 = f12;
                        } else {
                            i24++;
                            f11 = f12;
                            float fSqrt2 = (fAbs < f12 ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(fAbs) * 2.0f));
                            float f13 = fArr[i26] / (jArr2[i26] - j9);
                            fAbs += Math.abs(f13) * (f13 - fSqrt2);
                            if (i24 == i10) {
                                fAbs *= 0.5f;
                            }
                        }
                        i23++;
                        f12 = f11;
                        i15 = 20;
                        i10 = 1;
                    }
                    f10 = f12;
                    fSqrt = (fAbs < f10 ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(fAbs) * 2.0f));
                }
            }
            float f14 = fSqrt * 1000;
            o5.c = f14;
            if (f14 < (-Math.abs((float) r4))) {
                o5.c = -Math.abs(Float.MAX_VALUE);
            } else if (o5.c > Math.abs((float) r4)) {
                o5.c = Math.abs((float) r4);
            }
        } else {
            f10 = 0.0f;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            yVelocity = M.a(velocityTracker2, i3);
        } else if (i3 == 0) {
            yVelocity = velocityTracker2.getXVelocity();
        } else if (i3 == 1) {
            yVelocity = velocityTracker2.getYVelocity();
        } else {
            O o8 = (O) N.f12718a.get(velocityTracker2);
            yVelocity = (o8 == null || i3 != 26) ? f10 : o8.c;
        }
        InterfaceC0879j interfaceC0879j = this.f12754b;
        float fD = interfaceC0879j.d() * yVelocity;
        float fSignum = Math.signum(fD);
        if (z10 || (fSignum != Math.signum(this.f12755d) && fSignum != f10)) {
            interfaceC0879j.f();
        }
        if (Math.abs(fD) < iArr[0]) {
            return;
        }
        int i27 = iArr[1];
        float fMax = Math.max(-i27, Math.min(fD, i27));
        this.f12755d = interfaceC0879j.c(fMax) ? fMax : f10;
    }
}
