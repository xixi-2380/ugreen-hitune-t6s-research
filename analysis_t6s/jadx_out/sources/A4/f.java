package A4;

import C4.x;
import androidx.compose.runtime.M;
import androidx.compose.ui.node.B;
import com.facebook.react.uimanager.ViewAtIndex;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.EventDispatcherImpl;
import com.google.android.exoplayer2.C1155y;
import com.jieli.jl_filebrowse.bean.File;
import com.jieli.jl_filebrowse.bean.Folder;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.utils.SortUtils;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import java.util.Comparator;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69a;

    public /* synthetic */ f(int i3) {
        this.f69a = i3;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        boolean z10;
        switch (this.f69a) {
            case 0:
                g gVar = (g) obj;
                g gVar2 = (g) obj2;
                int iCompare = Integer.compare(gVar2.f73b, gVar.f73b);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompareTo = gVar.c.compareTo(gVar2.c);
                return iCompareTo != 0 ? iCompareTo : gVar.f74d.compareTo(gVar2.f74d);
            case 1:
                g gVar3 = (g) obj;
                g gVar4 = (g) obj2;
                int iCompare2 = Integer.compare(gVar4.f72a, gVar3.f72a);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompareTo2 = gVar4.c.compareTo(gVar3.c);
                return iCompareTo2 != 0 ? iCompareTo2 : gVar4.f74d.compareTo(gVar3.f74d);
            case 2:
                return ((x) obj).f648a - ((x) obj2).f648a;
            case 3:
                return Float.compare(((x) obj).c, ((x) obj2).c);
            case 4:
                G7.e eVar = (G7.e) obj;
                G7.e eVar2 = (G7.e) obj2;
                boolean z11 = eVar.f2166G;
                if ((z11 && eVar2.f2166G) || ((z10 = eVar.f2167H) && eVar2.f2167H)) {
                    return Integer.signum(eVar2.f2165F - eVar.f2165F);
                }
                if (z11) {
                    return -1;
                }
                if (!eVar2.f2166G) {
                    if (z10) {
                        return -1;
                    }
                    if (!eVar2.f2167H) {
                        return 0;
                    }
                }
                return 1;
            case 5:
                return kotlin.jvm.internal.h.i(((M) obj).f10647b, ((M) obj2).f10647b);
            case 6:
                B b10 = (B) obj;
                B b11 = (B) obj2;
                float f10 = b10.f11548A.f11634o.f11621y;
                float f11 = b11.f11548A.f11634o.f11621y;
                return f10 == f11 ? kotlin.jvm.internal.h.i(b10.q(), b11.q()) : Float.compare(f10, f11);
            case 7:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                return (((Number) pair.getSecond()).intValue() - ((Number) pair.getFirst()).intValue()) - (((Number) pair2.getSecond()).intValue() - ((Number) pair2.getFirst()).intValue());
            case 8:
                return ViewAtIndex.COMPARATOR$lambda$0((ViewAtIndex) obj, (ViewAtIndex) obj2);
            case 9:
                return EventDispatcherImpl.EVENT_COMPARATOR$lambda$5((Event) obj, (Event) obj2);
            case 10:
                return Folder.lambda$addChild$0((File) obj, (File) obj2);
            case 11:
                return SortUtils.lambda$sortLocalMediaAddedTime$1((LocalMedia) obj, (LocalMedia) obj2);
            case 12:
                return SortUtils.lambda$sortFolder$0((LocalMediaFolder) obj, (LocalMediaFolder) obj2);
            case 13:
                return Long.compare(((com.ugreen.unisdk.h6magic.customdial.a) obj2).f29900f, ((com.ugreen.unisdk.h6magic.customdial.a) obj).f29900f);
            case 14:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i3 = 0; i3 < bArr.length; i3++) {
                    byte b12 = bArr[i3];
                    byte b13 = bArr2[i3];
                    if (b12 != b13) {
                        return b12 - b13;
                    }
                }
                return 0;
            case 15:
                return Integer.compare(((p193p4.d) obj2).f37006b, ((p193p4.d) obj).f37006b);
            case 16:
                return kotlin.jvm.internal.h.i(((MimiTestResults.PTTDataPoint) obj).getFrequency(), ((MimiTestResults.PTTDataPoint) obj2).getFrequency());
            case 17:
                return Integer.compare(((p290y4.d) obj).f39332a.f39335b, ((p290y4.d) obj2).f39332a.f39335b);
            case 18:
                return Long.compare(((p290y4.c) obj).f39331b, ((p290y4.c) obj2).f39331b);
            case 19:
                return ((C1155y) obj2).f20967h - ((C1155y) obj).f20967h;
            case 20:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            default:
                int[] iArr = p301z4.j.f39555e;
                return 0;
        }
    }
}
