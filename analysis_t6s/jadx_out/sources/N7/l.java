package N7;

import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends p089gc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f3777b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(m mVar, int i3) {
        super(null);
        this.f3776a = i3;
        this.f3777b = mVar;
    }

    @Override // p089gc.a
    public final void afterChange(y yVar, Object obj, Object obj2) {
        switch (this.f3776a) {
            case 0:
                m mVar = this.f3777b;
                m.b(mVar, (Float) obj, (Float) obj2);
                break;
            case 1:
                m mVar2 = this.f3777b;
                m.b(mVar2, (String) obj, (String) obj2);
                break;
            case 2:
                m mVar3 = this.f3777b;
                m.b(mVar3, (String) obj, (String) obj2);
                break;
            case 3:
                m mVar4 = this.f3777b;
                m.b(mVar4, (Integer) obj, (Integer) obj2);
                break;
            case 4:
                m mVar5 = this.f3777b;
                m.b(mVar5, (String) obj, (String) obj2);
                break;
            case 5:
                m mVar6 = this.f3777b;
                m.b(mVar6, (Integer) obj, (Integer) obj2);
                break;
            case 6:
                m mVar7 = this.f3777b;
                m.b(mVar7, (Integer) obj, (Integer) obj2);
                break;
            case 7:
                Boolean bool = (Boolean) obj2;
                bool.getClass();
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                m.b(this.f3777b, bool2, bool);
                break;
            case 8:
                m mVar8 = this.f3777b;
                m.b(mVar8, (Integer) obj, (Integer) obj2);
                break;
            case 9:
                m mVar9 = this.f3777b;
                m.b(mVar9, (String) obj, (String) obj2);
                break;
            case 10:
                m mVar10 = this.f3777b;
                m.b(mVar10, (Integer) obj, (Integer) obj2);
                break;
            case 11:
                m mVar11 = this.f3777b;
                m.b(mVar11, (Integer) obj, (Integer) obj2);
                break;
            case 12:
                m mVar12 = this.f3777b;
                m.b(mVar12, (Integer) obj, (Integer) obj2);
                break;
            default:
                m mVar13 = this.f3777b;
                m.b(mVar13, (Float) obj, (Float) obj2);
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l(m mVar) {
        this.f3776a = 7;
        Boolean bool = Boolean.TRUE;
        this.f3777b = mVar;
        super(bool);
    }
}
