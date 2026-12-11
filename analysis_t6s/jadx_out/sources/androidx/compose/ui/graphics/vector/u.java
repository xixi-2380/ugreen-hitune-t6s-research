package androidx.compose.ui.graphics.vector;

import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class u extends w implements Iterable, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f11347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f11348b;

    public u(ArrayList arrayList, List list) {
        this.f11347a = list;
        this.f11348b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return kotlin.jvm.internal.h.b(this.f11347a, uVar.f11347a) && this.f11348b.equals(uVar.f11348b);
    }

    public final int hashCode() {
        return this.f11348b.hashCode() + androidx.compose.foundation.text.o.e(this.f11347a, d1.b(d1.b(d1.b(d1.b(d1.b(d1.b(Float.hashCode(CropImageView.DEFAULT_ASPECT_RATIO) * 31, CropImageView.DEFAULT_ASPECT_RATIO, 31), CropImageView.DEFAULT_ASPECT_RATIO, 31), 1.0f, 31), 1.0f, 31), CropImageView.DEFAULT_ASPECT_RATIO, 31), CropImageView.DEFAULT_ASPECT_RATIO, 31), 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new t(this);
    }
}
