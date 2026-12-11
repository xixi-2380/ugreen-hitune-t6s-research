package p001a0;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7072b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f7073d;

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f7096h);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == 1) {
                this.c = typedArrayObtainStyledAttributes.getFloat(index, this.c);
            } else if (index == 0) {
                int i10 = typedArrayObtainStyledAttributes.getInt(index, this.f7071a);
                this.f7071a = i10;
                this.f7071a = n.f7085d[i10];
            } else if (index == 4) {
                this.f7072b = typedArrayObtainStyledAttributes.getInt(index, this.f7072b);
            } else if (index == 3) {
                this.f7073d = typedArrayObtainStyledAttributes.getFloat(index, this.f7073d);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
