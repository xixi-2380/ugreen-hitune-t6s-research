package V2;

import com.facebook.imagepipeline.producers.AbstractC1079c;
import com.facebook.imagepipeline.producers.B;
import com.facebook.imagepipeline.producers.C1081e;
import com.facebook.imagepipeline.producers.U;
import com.facebook.imagepipeline.producers.V;
import com.facebook.imagepipeline.producers.a0;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends com.facebook.datasource.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a0 f5285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final B f5286i;
    public final /* synthetic */ int j;

    public b(U producer, a0 a0Var, B b10, int i3) {
        this.j = i3;
        h.g(producer, "producer");
        this.f5285h = a0Var;
        this.f5286i = b10;
        p058e3.a.s();
        this.f19920a = a0Var.f20155f;
        p058e3.a.s();
        b10.j(a0Var);
        p058e3.a.s();
        producer.b(new a(this, 0), a0Var);
    }

    @Override // com.facebook.datasource.b
    public void b(Object obj) {
        switch (this.j) {
            case 0:
                p276x2.b.m((p276x2.b) obj);
                break;
        }
    }

    @Override // com.facebook.datasource.b, com.facebook.datasource.d
    public final boolean close() {
        if (!super.close()) {
            return false;
        }
        if (f()) {
            return true;
        }
        B b10 = this.f5286i;
        a0 a0Var = this.f5285h;
        b10.f(a0Var);
        a0Var.e();
        return true;
    }

    @Override // com.facebook.datasource.b, com.facebook.datasource.d
    public Object getResult() {
        switch (this.j) {
            case 0:
                return p276x2.b.l((p276x2.b) super.getResult());
            default:
                return super.getResult();
        }
    }

    public final void m(Object obj, int i3, V producerContext) {
        h.g(producerContext, "producerContext");
        boolean zA = AbstractC1079c.a(i3);
        if (j(obj, zA, ((C1081e) producerContext).f20155f) && zA) {
            this.f5286i.d(this.f5285h);
        }
    }
}
