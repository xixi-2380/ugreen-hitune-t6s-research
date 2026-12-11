package Q5;

import android.graphics.drawable.Drawable;
import com.linecorp.apng.decoder.Apng;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Apng f4266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4267b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p051dc.a f4269e;

    public a(Apng apng, int i3, int i10, int i11, p051dc.a currentTimeProvider) {
        h.g(apng, "apng");
        h.g(currentTimeProvider, "currentTimeProvider");
        this.f4266a = apng;
        this.f4267b = i3;
        this.c = i10;
        this.f4268d = i11;
        this.f4269e = currentTimeProvider;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new b(new a(this));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(a apngState) {
        this(apngState.f4266a.copy(), apngState.f4267b, apngState.c, apngState.f4268d, apngState.f4269e);
        h.g(apngState, "apngState");
    }
}
