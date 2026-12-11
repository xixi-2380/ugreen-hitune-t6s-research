package androidx.appcompat.widget;

import android.R;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f7842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f7843b;
    public final ImageView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f7844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f7845e;

    public e1(View view) {
        this.f7842a = (TextView) view.findViewById(R.id.text1);
        this.f7843b = (TextView) view.findViewById(R.id.text2);
        this.c = (ImageView) view.findViewById(R.id.icon1);
        this.f7844d = (ImageView) view.findViewById(R.id.icon2);
        this.f7845e = (ImageView) view.findViewById(com.ugreen.iot.R.id.edit_query);
    }
}
