package G7;

import B4.RunnableC0163c;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.PixelUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p095h3.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2141e;

    public /* synthetic */ a(int i3) {
        this.f2141e = i3;
    }

    @Override // p095h3.d
    public final Class E() {
        switch (this.f2141e) {
            case 0:
                return b.class;
            case 1:
                return h.class;
            case 2:
                return i.class;
            case 3:
                return j.class;
            case 4:
                return o.class;
            case 5:
                return q.class;
            case 6:
                return r.class;
            case 7:
                return t.class;
            default:
                return x.class;
        }
    }

    @Override // p095h3.d
    public void P(e eVar, ReadableMap readableMap) {
        boolean z10;
        switch (this.f2141e) {
            case 0:
                b bVar = (b) eVar;
                super.P(bVar, readableMap);
                if (readableMap.hasKey("numberOfPointers")) {
                    bVar.f2143M = readableMap.getInt("numberOfPointers");
                }
                if (readableMap.hasKey("direction")) {
                    bVar.f2144N = readableMap.getInt("direction");
                }
                break;
            case 1:
            case 3:
            case 6:
            case 7:
            default:
                super.P(eVar, readableMap);
                break;
            case 2:
                i iVar = (i) eVar;
                super.P(iVar, readableMap);
                if (readableMap.hasKey("minDurationMs")) {
                    iVar.f2207M = readableMap.getInt("minDurationMs");
                }
                if (readableMap.hasKey("maxDist")) {
                    iVar.f2209O = PixelUtil.toPixelFromDIP(readableMap.getDouble("maxDist"));
                }
                if (readableMap.hasKey("numberOfPointers")) {
                    iVar.f2188y = readableMap.getInt("numberOfPointers");
                }
                break;
            case 4:
                o oVar = (o) eVar;
                super.P(oVar, readableMap);
                if (readableMap.hasKey("shouldActivateOnStart")) {
                    oVar.f2224M = readableMap.getBoolean("shouldActivateOnStart");
                }
                if (readableMap.hasKey("disallowInterruption")) {
                    oVar.f2225N = readableMap.getBoolean("disallowInterruption");
                }
                break;
            case 5:
                q qVar = (q) eVar;
                super.P(qVar, readableMap);
                boolean z11 = true;
                if (readableMap.hasKey("activeOffsetXStart")) {
                    qVar.f2231Q = PixelUtil.toPixelFromDIP(readableMap.getDouble("activeOffsetXStart"));
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (readableMap.hasKey("activeOffsetXEnd")) {
                    qVar.f2232R = PixelUtil.toPixelFromDIP(readableMap.getDouble("activeOffsetXEnd"));
                    z10 = true;
                }
                if (readableMap.hasKey("failOffsetXStart")) {
                    qVar.f2233S = PixelUtil.toPixelFromDIP(readableMap.getDouble("failOffsetXStart"));
                    z10 = true;
                }
                if (readableMap.hasKey("failOffsetXEnd")) {
                    qVar.f2234T = PixelUtil.toPixelFromDIP(readableMap.getDouble("failOffsetXEnd"));
                    z10 = true;
                }
                if (readableMap.hasKey("activeOffsetYStart")) {
                    qVar.f2235U = PixelUtil.toPixelFromDIP(readableMap.getDouble("activeOffsetYStart"));
                    z10 = true;
                }
                if (readableMap.hasKey("activeOffsetYEnd")) {
                    qVar.V = PixelUtil.toPixelFromDIP(readableMap.getDouble("activeOffsetYEnd"));
                    z10 = true;
                }
                if (readableMap.hasKey("failOffsetYStart")) {
                    qVar.f2236W = PixelUtil.toPixelFromDIP(readableMap.getDouble("failOffsetYStart"));
                    z10 = true;
                }
                if (readableMap.hasKey("failOffsetYEnd")) {
                    qVar.f2237X = PixelUtil.toPixelFromDIP(readableMap.getDouble("failOffsetYEnd"));
                    z10 = true;
                }
                if (readableMap.hasKey("minVelocity")) {
                    qVar.f2240a0 = PixelUtil.toPixelFromDIP(readableMap.getDouble("minVelocity"));
                    z10 = true;
                }
                if (readableMap.hasKey("minVelocityX")) {
                    qVar.f2238Y = PixelUtil.toPixelFromDIP(readableMap.getDouble("minVelocityX"));
                    z10 = true;
                }
                if (readableMap.hasKey("minVelocityY")) {
                    qVar.f2239Z = PixelUtil.toPixelFromDIP(readableMap.getDouble("minVelocityY"));
                } else {
                    z11 = z10;
                }
                if (readableMap.hasKey("minDist")) {
                    qVar.f2230P = PixelUtil.toPixelFromDIP(readableMap.getDouble("minDist"));
                } else if (z11) {
                    qVar.f2230P = Float.MAX_VALUE;
                }
                if (readableMap.hasKey("minPointers")) {
                    qVar.f2241b0 = readableMap.getInt("minPointers");
                }
                if (readableMap.hasKey("maxPointers")) {
                    qVar.f2242c0 = readableMap.getInt("maxPointers");
                }
                if (readableMap.hasKey("avgTouches")) {
                    qVar.k0 = readableMap.getBoolean("avgTouches");
                }
                if (readableMap.hasKey("activateAfterLongPress")) {
                    qVar.f2250l0 = readableMap.getInt("activateAfterLongPress");
                }
                break;
            case 8:
                x xVar = (x) eVar;
                super.P(xVar, readableMap);
                if (readableMap.hasKey("numberOfTaps")) {
                    xVar.f2301R = readableMap.getInt("numberOfTaps");
                }
                if (readableMap.hasKey("maxDurationMs")) {
                    xVar.f2299P = readableMap.getInt("maxDurationMs");
                }
                if (readableMap.hasKey("maxDelayMs")) {
                    xVar.f2300Q = readableMap.getInt("maxDelayMs");
                }
                if (readableMap.hasKey("maxDeltaX")) {
                    xVar.f2296M = PixelUtil.toPixelFromDIP(readableMap.getDouble("maxDeltaX"));
                }
                if (readableMap.hasKey("maxDeltaY")) {
                    xVar.f2297N = PixelUtil.toPixelFromDIP(readableMap.getDouble("maxDeltaY"));
                }
                if (readableMap.hasKey("maxDist")) {
                    xVar.f2298O = PixelUtil.toPixelFromDIP(readableMap.getDouble("maxDist"));
                }
                if (readableMap.hasKey("minPointers")) {
                    xVar.f2302S = readableMap.getInt("minPointers");
                }
                break;
        }
    }

    @Override // p095h3.d
    public final e p(ReactApplicationContext reactApplicationContext) {
        switch (this.f2141e) {
            case 0:
                return new b();
            case 1:
                h hVar = new h();
                hVar.f2205N = new RunnableC0163c(hVar, 4);
                hVar.f2206O = new w();
                return hVar;
            case 2:
                kotlin.jvm.internal.h.d(reactApplicationContext);
                return new i(reactApplicationContext);
            case 3:
                return new j();
            case 4:
                o oVar = new o();
                oVar.f2226O = o.f2223P;
                oVar.f2189z = true;
                return oVar;
            case 5:
                return new q(reactApplicationContext);
            case 6:
                return new r();
            case 7:
                return new t();
            default:
                return new x();
        }
    }

    @Override // p095h3.d
    public final I7.b q(e eVar) {
        switch (this.f2141e) {
            case 0:
                return new I7.a((b) eVar);
            case 1:
                return new I7.c((h) eVar);
            case 2:
                return new I7.d((i) eVar);
            case 3:
                return new I7.e((j) eVar);
            case 4:
                return new I7.f((o) eVar);
            case 5:
                return new I7.g((q) eVar);
            case 6:
                return new I7.h((r) eVar);
            case 7:
                return new I7.h((t) eVar);
            default:
                return new I7.a((x) eVar);
        }
    }

    @Override // p095h3.d
    public final String x() {
        switch (this.f2141e) {
            case 0:
                return "FlingGestureHandler";
            case 1:
                return "HoverGestureHandler";
            case 2:
                return "LongPressGestureHandler";
            case 3:
                return "ManualGestureHandler";
            case 4:
                return "NativeViewGestureHandler";
            case 5:
                return "PanGestureHandler";
            case 6:
                return "PinchGestureHandler";
            case 7:
                return "RotationGestureHandler";
            default:
                return "TapGestureHandler";
        }
    }
}
