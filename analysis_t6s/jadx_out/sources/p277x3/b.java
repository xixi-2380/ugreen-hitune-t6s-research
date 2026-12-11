package p277x3;

import Ac.c;
import android.content.res.TypedArray;
import io.netty.handler.codec.http2.Http2CodecUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends c {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i3) {
        super(16);
        this.c = i3;
        switch (i3) {
            case 1:
                super(16);
                break;
            default:
                ((c) this.f158b).f38382p = true;
                break;
        }
    }

    @Override // Ac.c
    public c X0(TypedArray typedArray) {
        switch (this.c) {
            case 1:
                c cVar = (c) this.f158b;
                super.X0(typedArray);
                if (typedArray.hasValue(2)) {
                    int color = typedArray.getColor(2, cVar.f38373e);
                    cVar.f38373e = (color & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND) | (cVar.f38373e & (-16777216));
                }
                if (typedArray.hasValue(12)) {
                    cVar.f38372d = typedArray.getColor(12, cVar.f38372d);
                }
                return this;
            default:
                return super.X0(typedArray);
        }
    }

    @Override // Ac.c
    public final c m1() {
        int i3 = this.c;
        return this;
    }
}
