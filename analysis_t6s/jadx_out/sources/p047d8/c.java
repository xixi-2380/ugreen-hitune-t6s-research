package p047d8;

import A8.a;
import Ob.i;
import com.topstep.wearkit.base.connector.ConnectorState;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f30107b = new c(0);
    public static final c c = new c(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f30108d = new c(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30109a;

    public /* synthetic */ c(int i3) {
        this.f30109a = i3;
    }

    @Override // Ob.i
    public final boolean test(Object obj) {
        switch (this.f30109a) {
            case 0:
                a it = (a) obj;
                h.g(it, "it");
                return it.f135a == 91 && (it.f136b instanceof B8.c);
            case 1:
                ConnectorState it2 = (ConnectorState) obj;
                h.g(it2, "it");
                return it2 == ConnectorState.CONNECTED;
            default:
                ConnectorState it3 = (ConnectorState) obj;
                h.g(it3, "it");
                return it3 == ConnectorState.CONNECTED;
        }
    }
}
