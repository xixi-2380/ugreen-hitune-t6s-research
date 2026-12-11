package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import p092h.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AlertController$RecycleListView extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7513b;

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f30707t);
        this.f7513b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.f7512a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }
}
