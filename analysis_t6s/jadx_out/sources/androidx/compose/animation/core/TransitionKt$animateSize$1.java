package androidx.compose.animation.core;

import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = Opcodes.ARETURN)
public final class TransitionKt$animateSize$1 extends Lambda implements p051dc.o {
    public static final TransitionKt$animateSize$1 INSTANCE = new TransitionKt$animateSize$1();

    public TransitionKt$animateSize$1() {
        super(3);
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((T) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
    }

    public final O invoke(T t3, InterfaceC0683j interfaceC0683j, int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-1607152761);
        int i10 = F.f.f1566d;
        F.d dVar = h0.f8250a;
        O oW = AbstractC0374b.w(3, new F.f(com.bumptech.glide.d.a(0.5f, 0.5f)));
        c0691n.q(false);
        return oW;
    }
}
