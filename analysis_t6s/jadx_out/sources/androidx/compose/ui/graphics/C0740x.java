package androidx.compose.ui.graphics;

import android.graphics.ImageDecoder;
import android.telephony.CellIdentityNr;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoTdscdma;
import android.telephony.CellSignalStrengthNr;
import com.topstep.fitcloud.sdk.exception.FcAuthException;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0740x implements androidx.compose.ui.graphics.colorspace.h, androidx.compose.ui.text.input.G, Ob.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11357a;

    public /* synthetic */ C0740x(int i3) {
        this.f11357a = i3;
    }

    public static /* bridge */ /* synthetic */ ImageDecoder h(Object obj) {
        return (ImageDecoder) obj;
    }

    public static /* bridge */ /* synthetic */ CellIdentityNr j(Object obj) {
        return (CellIdentityNr) obj;
    }

    public static /* bridge */ /* synthetic */ CellInfoNr k(Object obj) {
        return (CellInfoNr) obj;
    }

    public static /* bridge */ /* synthetic */ CellInfoTdscdma l(Object obj) {
        return (CellInfoTdscdma) obj;
    }

    public static /* bridge */ /* synthetic */ CellSignalStrengthNr m(Object obj) {
        return (CellSignalStrengthNr) obj;
    }

    public static /* bridge */ /* synthetic */ boolean p(Object obj) {
        return obj instanceof CellInfoTdscdma;
    }

    public static /* bridge */ /* synthetic */ boolean r(Object obj) {
        return obj instanceof CellInfoNr;
    }

    @Override // androidx.compose.ui.text.input.G
    public androidx.compose.ui.text.input.E a(androidx.compose.ui.text.f fVar) {
        return new androidx.compose.ui.text.input.E(fVar, androidx.compose.ui.text.input.p.f12329a);
    }

    @Override // androidx.compose.ui.graphics.colorspace.h
    public double b(double d10) {
        double d11;
        switch (this.f11357a) {
            case 8:
                double dPow = d10 < 0.0d ? -d10 : d10;
                if (dPow >= 0.0031308049535603718d) {
                    dPow = Math.pow(dPow, 0.4166666666666667d) - 0.05213270142180095d;
                    d11 = 0.9478672985781991d;
                } else {
                    d11 = 0.07739938080495357d;
                }
                return Math.copySign(dPow / d11, d10);
            case 9:
                double d12 = d10 < 0.0d ? -d10 : d10;
                return Math.copySign(d12 >= 0.04045d ? Math.pow((0.9478672985781991d * d12) + 0.05213270142180095d, 2.4d) : d12 * 0.07739938080495357d, d10);
            default:
                return d10;
        }
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        Throwable it = (Throwable) obj;
        kotlin.jvm.internal.h.g(it, "it");
        return !(it instanceof FcAuthException);
    }
}
