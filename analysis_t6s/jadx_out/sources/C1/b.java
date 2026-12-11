package C1;

import android.graphics.PointF;
import androidx.compose.foundation.text.o;
import com.airbnb.lottie.model.DocumentData$Justification;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f530b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public DocumentData$Justification f531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f534g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f535h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f536i;
    public float j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PointF f537l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PointF f538m;

    public final int hashCode() {
        int iOrdinal = ((this.f531d.ordinal() + (((int) (o.d(this.f529a.hashCode() * 31, 31, this.f530b) + this.c)) * 31)) * 31) + this.f532e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f533f);
        return (((iOrdinal * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f535h;
    }
}
