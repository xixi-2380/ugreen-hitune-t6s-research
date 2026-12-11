package J6;

import com.iflytek.sparkchain.utils.constants.ErrorCode;
import okio.Utf8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends kotlin.reflect.full.a {
    public static final R6.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final R6.a f2922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final R6.a f2923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final R6.a f2924f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final R6.a f2925g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final R6.a f2926h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final R6.a f2927i;
    public static final R6.a j;
    public static final R6.a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final R6.a f2928l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final R6.a f2929m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final R6.a f2930n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final R6.a f2931o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final R6.a f2932p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final R6.a f2933q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final R6.a f2934r;

    static {
        R6.a aVar = new R6.a();
        aVar.f4495a = 1;
        aVar.f4496b = "System Config";
        aVar.c = -1;
        aVar.f4497d = 256;
        aVar.f4498e = true;
        aVar.f4499f = 1;
        aVar.f4500g = false;
        aVar.f4501h = true;
        aVar.f4502i = false;
        c = aVar;
        R6.a aVar2 = new R6.a();
        aVar2.f4495a = 14;
        aVar2.f4496b = "Boot Patch";
        aVar2.c = ErrorCode.MSP_ERROR_INVALID_MEDIA_TYPE;
        aVar2.f4497d = 2561;
        aVar2.f4498e = true;
        aVar2.f4499f = 3;
        aVar2.f4500g = false;
        aVar2.f4501h = true;
        aVar2.f4502i = true;
        f2922d = aVar2;
        R6.a aVar3 = new R6.a();
        aVar3.f4495a = 17;
        aVar3.f4496b = "Platform Ext";
        aVar3.c = 10145;
        aVar3.f4497d = 517;
        aVar3.f4498e = false;
        aVar3.f4499f = 3;
        aVar3.f4500g = false;
        aVar3.f4501h = true;
        aVar3.f4502i = false;
        f2923e = aVar3;
        R6.a aVar4 = new R6.a();
        aVar4.f4495a = 18;
        aVar4.f4496b = "Low Stack Ext";
        aVar4.c = 10146;
        aVar4.f4497d = 518;
        aVar4.f4498e = false;
        aVar4.f4499f = 1;
        aVar4.f4500g = false;
        aVar4.f4501h = true;
        aVar4.f4502i = false;
        f2924f = aVar4;
        R6.a aVar5 = new R6.a();
        aVar5.f4495a = 19;
        aVar5.f4496b = "Upper stack";
        aVar5.c = 10147;
        aVar5.f4497d = 519;
        aVar5.f4498e = false;
        aVar5.f4499f = 3;
        aVar5.f4500g = false;
        aVar5.f4501h = true;
        aVar5.f4502i = false;
        f2925g = aVar5;
        R6.a aVar6 = new R6.a();
        aVar6.f4495a = 24;
        aVar6.f4496b = "Voice Prompt Data";
        aVar6.c = 10148;
        aVar6.f4497d = 520;
        aVar6.f4498e = false;
        aVar6.f4499f = 2;
        aVar6.f4500g = false;
        aVar6.f4501h = true;
        aVar6.f4502i = false;
        f2926h = aVar6;
        R6.a aVar7 = new R6.a();
        aVar7.f4495a = 15;
        aVar7.f4496b = "Backup Data 1";
        aVar7.c = -1;
        aVar7.f4497d = 2816;
        aVar7.f4498e = false;
        aVar7.f4499f = 1;
        aVar7.f4500g = false;
        aVar7.f4501h = false;
        aVar7.f4502i = true;
        f2927i = aVar7;
        R6.a aVar8 = new R6.a();
        aVar8.f4495a = 16;
        aVar8.f4496b = "Backup Data 2";
        aVar8.c = -1;
        aVar8.f4497d = 2817;
        aVar8.f4498e = false;
        aVar8.f4499f = 1;
        aVar8.f4500g = false;
        aVar8.f4501h = false;
        aVar8.f4502i = true;
        j = aVar8;
        R6.a aVar9 = new R6.a();
        aVar9.f4495a = 25;
        aVar9.f4496b = "User Data 1";
        aVar9.c = 65534;
        aVar9.f4497d = 61441;
        aVar9.f4498e = false;
        aVar9.f4499f = 1;
        aVar9.f4500g = false;
        aVar9.f4501h = true;
        aVar9.f4502i = false;
        k = aVar9;
        R6.a aVar10 = new R6.a();
        aVar10.f4495a = 26;
        aVar10.f4496b = "User Data 2";
        aVar10.c = Utf8.REPLACEMENT_CODE_POINT;
        aVar10.f4497d = 61442;
        aVar10.f4498e = false;
        aVar10.f4499f = 1;
        aVar10.f4500g = false;
        aVar10.f4501h = true;
        aVar10.f4502i = false;
        f2928l = aVar10;
        R6.a aVar11 = new R6.a();
        aVar11.f4495a = 27;
        aVar11.f4496b = "User Data 3";
        aVar11.c = 65532;
        aVar11.f4497d = 61443;
        aVar11.f4498e = false;
        aVar11.f4499f = 1;
        aVar11.f4500g = false;
        aVar11.f4501h = true;
        aVar11.f4502i = false;
        f2929m = aVar11;
        R6.a aVar12 = new R6.a();
        aVar12.f4495a = 28;
        aVar12.f4496b = "User Data 4";
        aVar12.c = 65531;
        aVar12.f4497d = 61444;
        aVar12.f4498e = false;
        aVar12.f4499f = 1;
        aVar12.f4500g = false;
        aVar12.f4501h = true;
        aVar12.f4502i = false;
        f2930n = aVar12;
        R6.a aVar13 = new R6.a();
        aVar13.f4495a = 29;
        aVar13.f4496b = "User Data 5";
        aVar13.c = 65530;
        aVar13.f4497d = 61445;
        aVar13.f4498e = false;
        aVar13.f4499f = 1;
        aVar13.f4500g = false;
        aVar13.f4501h = true;
        aVar13.f4502i = false;
        f2931o = aVar13;
        R6.a aVar14 = new R6.a();
        aVar14.f4495a = 30;
        aVar14.f4496b = "User Data 6";
        aVar14.c = 65529;
        aVar14.f4497d = 61446;
        aVar14.f4498e = false;
        aVar14.f4499f = 1;
        aVar14.f4500g = false;
        aVar14.f4501h = true;
        aVar14.f4502i = false;
        f2932p = aVar14;
        R6.a aVar15 = new R6.a();
        aVar15.f4495a = 31;
        aVar15.f4496b = "User Data 7";
        aVar15.c = 65528;
        aVar15.f4497d = 61447;
        aVar15.f4498e = false;
        aVar15.f4499f = 1;
        aVar15.f4500g = false;
        aVar15.f4501h = true;
        aVar15.f4502i = false;
        f2933q = aVar15;
        R6.a aVar16 = new R6.a();
        aVar16.f4495a = 32;
        aVar16.f4496b = "User Data 8";
        aVar16.c = 65527;
        aVar16.f4497d = 61448;
        aVar16.f4498e = false;
        aVar16.f4499f = 1;
        aVar16.f4500g = false;
        aVar16.f4501h = true;
        aVar16.f4502i = false;
        f2934r = aVar16;
    }

    public static boolean X(int i3) {
        return i3 == 5 || i3 == 4 || i3 == 3 || i3 == 2 || i3 == 7 || i3 == 6;
    }

    public static boolean Y(int i3) {
        return i3 == 10148 || i3 == 65534 || i3 == 65533 || i3 == 65532 || i3 == 65531 || i3 == 65530 || i3 == 65529 || i3 == 65528 || i3 == 65527;
    }
}
