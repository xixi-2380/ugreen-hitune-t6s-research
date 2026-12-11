package io.mimi.sdk.ux.flow.view;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C0896t;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/mimi/sdk/ux/flow/view/ContentSection;", "Lio/mimi/sdk/ux/flow/view/a;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libux_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class ContentSection extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentSection(View view) {
        super(view);
        h.g(view, "view");
    }

    public final View b() {
        C0896t c0896t = new C0896t((ViewGroup) this.f32602a, 1);
        if (c0896t.hasNext()) {
            return (View) c0896t.next();
        }
        throw new NoSuchElementException("Sequence is empty.");
    }
}
