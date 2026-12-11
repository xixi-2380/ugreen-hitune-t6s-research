package p028c2;

import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Integer f13976d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f13977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f13978b = new ArrayList();
    public b c;

    public f(ImageView imageView) {
        this.f13977a = imageView;
    }

    public final int a(int i3, int i10, int i11) {
        int i12 = i10 - i11;
        if (i12 > 0) {
            return i12;
        }
        int i13 = i3 - i11;
        if (i13 > 0) {
            return i13;
        }
        View view = this.f13977a;
        if (view.isLayoutRequested() || i10 != -2) {
            return 0;
        }
        if (Log.isLoggable("ViewTarget", 4)) {
            Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
        }
        Context context = view.getContext();
        if (f13976d == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            p071f2.f.c(windowManager, "Argument must not be null");
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            f13976d = Integer.valueOf(Math.max(point.x, point.y));
        }
        return f13976d.intValue();
    }
}
