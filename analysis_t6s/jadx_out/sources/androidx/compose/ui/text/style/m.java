package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.U;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface m {
    float a();

    long b();

    default m c(m mVar) {
        boolean z10 = mVar instanceof b;
        if (z10 && (this instanceof b)) {
            b bVar = (b) mVar;
            U u3 = bVar.f12403a;
            float fFloatValue = bVar.f12404b;
            p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.ui.text.style.TextForegroundStyle$merge$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public final Float invoke() {
                    return Float.valueOf(this.this$0.a());
                }
            };
            if (Float.isNaN(fFloatValue)) {
                fFloatValue = ((Number) aVar.invoke()).floatValue();
            }
            return new b(u3, fFloatValue);
        }
        if (z10 && !(this instanceof b)) {
            return mVar;
        }
        if (z10 || !(this instanceof b)) {
            return !mVar.equals(l.f12418a) ? mVar : (m) new p051dc.a() { // from class: androidx.compose.ui.text.style.TextForegroundStyle$merge$2
                {
                    super(0);
                }

                @Override // p051dc.a
                public final m invoke() {
                    return this.this$0;
                }
            }.invoke();
        }
        return this;
    }

    AbstractC0734q d();
}
