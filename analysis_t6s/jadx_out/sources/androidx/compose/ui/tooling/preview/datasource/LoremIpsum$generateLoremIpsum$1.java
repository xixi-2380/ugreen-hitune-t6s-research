package androidx.compose.ui.tooling.preview.datasource;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class LoremIpsum$generateLoremIpsum$1 extends Lambda implements p051dc.a {
    final /* synthetic */ int $loremIpsumMaxSize;
    final /* synthetic */ Ref$IntRef $wordsUsed;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoremIpsum$generateLoremIpsum$1(Ref$IntRef ref$IntRef, int i3) {
        super(0);
        this.$wordsUsed = ref$IntRef;
        this.$loremIpsumMaxSize = i3;
    }

    @Override // p051dc.a
    public final String invoke() {
        List list = a.f12473a;
        Ref$IntRef ref$IntRef = this.$wordsUsed;
        int i3 = ref$IntRef.element;
        ref$IntRef.element = i3 + 1;
        return (String) list.get(i3 % this.$loremIpsumMaxSize);
    }
}
