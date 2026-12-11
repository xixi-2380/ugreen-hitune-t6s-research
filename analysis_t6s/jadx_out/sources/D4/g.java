package D4;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f843b;
    public final int c;

    public /* synthetic */ g(int i3, int i10, int i11) {
        this.f842a = i3;
        this.f843b = i10;
        this.c = i11;
    }

    public g(P1.f fVar) {
        Context context = fVar.f4000a;
        float f10 = fVar.f4002d;
        ActivityManager activityManager = fVar.f4001b;
        int i3 = activityManager.isLowRamDevice() ? 2097152 : 4194304;
        this.c = i3;
        int iRound = Math.round(activityManager.getMemoryClass() * 1048576 * (activityManager.isLowRamDevice() ? 0.33f : 0.4f));
        DisplayMetrics displayMetrics = (DisplayMetrics) fVar.c.f234b;
        float f11 = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
        int iRound2 = Math.round(f11 * f10);
        int iRound3 = Math.round(f11 * 2.0f);
        int i10 = iRound - i3;
        int i11 = iRound3 + iRound2;
        if (i11 <= i10) {
            this.f843b = iRound3;
            this.f842a = iRound2;
        } else {
            float f12 = i10 / (f10 + 2.0f);
            this.f843b = Math.round(2.0f * f12);
            this.f842a = Math.round(f12 * f10);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb2 = new StringBuilder("Calculation complete, Calculated memory cache size: ");
            sb2.append(Formatter.formatFileSize(context, this.f843b));
            sb2.append(", pool size: ");
            sb2.append(Formatter.formatFileSize(context, this.f842a));
            sb2.append(", byte array size: ");
            sb2.append(Formatter.formatFileSize(context, i3));
            sb2.append(", memory class limited? ");
            sb2.append(i11 > iRound);
            sb2.append(", max size: ");
            sb2.append(Formatter.formatFileSize(context, iRound));
            sb2.append(", memoryClass: ");
            sb2.append(activityManager.getMemoryClass());
            sb2.append(", isLowMemoryDevice: ");
            sb2.append(activityManager.isLowRamDevice());
            Log.d("MemorySizeCalculator", sb2.toString());
        }
    }
}
