package kotlin.reflect.jvm.internal.impl.resolve.constants;

import io.netty.util.internal.StringUtil;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class y extends g {
    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public final AbstractC2037w a(InterfaceC1982x module) {
        kotlin.jvm.internal.h.g(module, "module");
        return module.f().t();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public final String toString() {
        return androidx.compose.foundation.text.o.t(new StringBuilder("\""), (String) this.f34629a, StringUtil.DOUBLE_QUOTE);
    }
}
