package p001a0;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6985b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f6986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6987e;

    public g(Context context, XmlResourceParser xmlResourceParser) {
        this.f6984a = Float.NaN;
        this.f6985b = Float.NaN;
        this.c = Float.NaN;
        this.f6986d = Float.NaN;
        this.f6987e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), q.k);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == 0) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f6987e);
                this.f6987e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new n().b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == 1) {
                this.f6986d = typedArrayObtainStyledAttributes.getDimension(index, this.f6986d);
            } else if (index == 2) {
                this.f6985b = typedArrayObtainStyledAttributes.getDimension(index, this.f6985b);
            } else if (index == 3) {
                this.c = typedArrayObtainStyledAttributes.getDimension(index, this.c);
            } else if (index == 4) {
                this.f6984a = typedArrayObtainStyledAttributes.getDimension(index, this.f6984a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
