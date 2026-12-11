package com.ugreen.iot.utils;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import com.tencent.mmkv.MMKV;
import com.ugreen.iot.R;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f29075a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f29076b;
    public static volatile boolean c;

    public static LayerDrawable a(Context context) {
        float f10 = (int) ((16.0f * context.getResources().getDisplayMetrics().density) + 0.5f);
        float[] fArr = {f10, f10, f10, f10, f10, f10, f10, f10};
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{-1, Color.argb(51, 255, 255, 255)});
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(fArr);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(context.getColor(R.color.color_card_bg_opacity));
        gradientDrawable2.setCornerRadii(fArr);
        LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2});
        int i3 = (int) ((context.getResources().getDisplayMetrics().density * 0.5f) + 0.5f);
        layerDrawable.setLayerInset(1, i3, i3, i3, i3);
        return layerDrawable;
    }

    public static GradientDrawable b(Context context, boolean z10, boolean z11) {
        float f10 = (int) ((16.0f * context.getResources().getDisplayMetrics().density) + 0.5f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(context.getColor(R.color.color_card_bg_opacity));
        float f11 = z10 ? f10 : 0.0f;
        float f12 = z10 ? f10 : 0.0f;
        float f13 = z10 ? f10 : 0.0f;
        float f14 = z10 ? f10 : 0.0f;
        float f15 = z11 ? f10 : 0.0f;
        float f16 = z11 ? f10 : 0.0f;
        float f17 = z11 ? f10 : 0.0f;
        if (!z11) {
            f10 = 0.0f;
        }
        gradientDrawable.setCornerRadii(new float[]{f11, f12, f13, f14, f15, f16, f17, f10});
        return gradientDrawable;
    }

    public static int c(int i3) {
        if (i3 == 100009) {
            return R.string.error_code_100009;
        }
        switch (i3) {
            case 100002:
                return R.string.error_code_100002;
            case 100003:
                return R.string.error_code_100003;
            case 100004:
                return R.string.error_code_100004;
            default:
                switch (i3) {
                    case 200002:
                        return R.string.error_code_200002;
                    case 200003:
                        return R.string.error_code_200003;
                    default:
                        switch (i3) {
                            case 200005:
                                return R.string.error_code_200005;
                            case 200006:
                                return R.string.error_code_200006;
                            case 200007:
                                return R.string.error_code_200007;
                            case 200008:
                                return R.string.error_code_200008;
                            case 200009:
                                return R.string.error_code_200009;
                            case 200010:
                                return R.string.error_code_200010;
                            case 200011:
                                return R.string.error_code_200011;
                            default:
                                switch (i3) {
                                    case 200015:
                                        return R.string.error_code_200015;
                                    case 200016:
                                        return R.string.error_code_200016;
                                    case 200017:
                                        return R.string.error_code_200017;
                                    case 200018:
                                        return R.string.error_code_200018;
                                    case 200019:
                                        return R.string.login_error_invalid_email;
                                    case 200020:
                                        return R.string.error_code_200020;
                                    case 200021:
                                        return R.string.error_code_200021;
                                    case 200022:
                                        return R.string.error_code_200022_tip;
                                    case 200023:
                                        return R.string.error_code_200023;
                                    case 200024:
                                        return R.string.error_code_200024;
                                    case 200025:
                                        return R.string.error_code_200025;
                                    case 200026:
                                        return R.string.error_code_200026;
                                    case 200027:
                                        return R.string.error_code_200027;
                                    case 200028:
                                        return R.string.error_code_200028;
                                    case 200029:
                                        return R.string.error_code_200029;
                                    case 200030:
                                        return R.string.error_code_200030;
                                    default:
                                        switch (i3) {
                                            case 200032:
                                                return R.string.error_code_200032;
                                            case 200033:
                                                return R.string.error_code_200033;
                                            case 200034:
                                                return R.string.error_code_200034;
                                            default:
                                                switch (i3) {
                                                    case 200038:
                                                        return R.string.error_code_200038;
                                                    case 200039:
                                                        return R.string.error_code_200039;
                                                    case 200040:
                                                        return R.string.error_code_200040;
                                                    default:
                                                        return 0;
                                                }
                                        }
                                }
                        }
                }
        }
    }

    public static int e(int i3, ResultCodeUtil$PasswordErrorUsage passwordUsage) {
        kotlin.jvm.internal.h.g(passwordUsage, "passwordUsage");
        ResultCodeUtil$InputErrorType resultCodeUtil$InputErrorTypeF = f(i3);
        int i10 = resultCodeUtil$InputErrorTypeF == null ? -1 : q.f29097b[resultCodeUtil$InputErrorTypeF.ordinal()];
        if (i10 == -1) {
            return 0;
        }
        if (i10 != 1) {
            if (i10 == 2) {
                return R.string.login_error_invalid_verification_code;
            }
            throw new NoWhenBranchMatchedException();
        }
        int i11 = q.f29096a[passwordUsage.ordinal()];
        if (i11 == 1) {
            return R.string.login_error_invalid_password;
        }
        if (i11 == 2) {
            return R.string.password_requirements;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static ResultCodeUtil$InputErrorType f(int i3) {
        switch (i3) {
            case 200007:
            case 200020:
            case 200034:
            case 200038:
                return ResultCodeUtil$InputErrorType.VERIFICATION_CODE;
            case 200021:
            case 200040:
                return ResultCodeUtil$InputErrorType.PASSWORD;
            default:
                return null;
        }
    }

    public void d(com.ugreen.iot.base.f fVar) {
        MMKV mmkvB = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
        List list = com.ugreen.common.g.f27641a;
        if (mmkvB.e("isAgreed", false)) {
            g(fVar);
            if (c) {
                return;
            }
            synchronized (this) {
                if (c) {
                    return;
                }
                Y9.d dVar = new Y9.d(22);
                Y9.a aVarA = Y9.c.a();
                Context applicationContext = fVar.getApplicationContext();
                kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
                aVarA.r(applicationContext, dVar);
                c = true;
            }
        }
    }

    public void g(ContextWrapper contextWrapper) {
        MMKV mmkvB = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
        List list = com.ugreen.common.g.f27641a;
        if (mmkvB.e("isAgreed", false) && !f29076b) {
            synchronized (this) {
                if (f29076b) {
                    return;
                }
                p031c5.e eVar = new p031c5.e();
                synchronized (Y9.c.f6367a) {
                    Y9.c.c = new Z9.a(eVar);
                    Y9.c.f6369d = Y9.c.c;
                }
                g gVar = com.ugreen.track.d.f29647a;
                com.ugreen.track.d.f29647a = g.f29078a;
                p000a.a.c = a.f29073a;
                Y9.d dVar = new Y9.d(8);
                Y9.a aVarA = Y9.c.a();
                Context applicationContext = contextWrapper.getApplicationContext();
                kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
                aVarA.i(applicationContext, dVar);
                f29076b = true;
            }
        }
    }
}
