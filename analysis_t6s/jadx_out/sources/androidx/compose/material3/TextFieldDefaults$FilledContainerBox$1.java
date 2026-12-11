package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class TextFieldDefaults$FilledContainerBox$1 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0624r3 $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.l $interactionSource;
    final /* synthetic */ boolean $isError;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;
    final /* synthetic */ C0629s3 $tmp0_rcvr;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldDefaults$FilledContainerBox$1(C0629s3 c0629s3, boolean z10, boolean z11, androidx.compose.foundation.interaction.l lVar, C0624r3 c0624r3, androidx.compose.ui.graphics.W w, int i3, int i10) {
        super(2);
        this.$tmp0_rcvr = c0629s3;
        this.$enabled = z10;
        this.$isError = z11;
        this.$interactionSource = lVar;
        this.$colors = c0624r3;
        this.$shape = w;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        C0629s3 c0629s3 = this.$tmp0_rcvr;
        boolean z10 = this.$enabled;
        boolean z11 = this.$isError;
        androidx.compose.foundation.interaction.l lVar = this.$interactionSource;
        C0624r3 c0624r3 = this.$colors;
        androidx.compose.ui.graphics.W wG = this.$shape;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        c0629s3.getClass();
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1358797526);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.g(z10) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i11 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.g(z11) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.f(lVar) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.f(c0624r3) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i11 & 16) == 0 && c0691n.f(wG)) ? 16384 : 8192;
        }
        if ((i11 & 32) != 0) {
            i10 |= 196608;
        } else if ((iV & 196608) == 0) {
            i10 |= c0691n.f(c0629s3) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((74899 & i10) == 74898 && c0691n.z()) {
            c0691n.N();
        } else {
            c0691n.P();
            if ((iV & 1) != 0 && !c0691n.y()) {
                c0691n.N();
                if ((i11 & 16) != 0) {
                    i10 &= -57345;
                }
            } else if ((i11 & 16) != 0) {
                C0629s3 c0629s4 = C0629s3.f10489a;
                wG = C0629s3.g(c0691n);
                i10 &= -57345;
            }
            androidx.compose.ui.graphics.W w = wG;
            c0691n.r();
            c0629s3.a(z10, z11, lVar, c0624r3, w, c0691n, i10 & 524286, 0);
            wG = w;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new TextFieldDefaults$FilledContainerBox$1(c0629s3, z10, z11, lVar, c0624r3, wG, iV, i11);
        }
    }
}
