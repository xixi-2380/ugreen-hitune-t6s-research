package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements k {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ y[] f34577Y;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final N7.a f34578A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final N7.a f34579B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final N7.a f34580C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final N7.a f34581D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final N7.a f34582E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final N7.a f34583F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final N7.a f34584G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final N7.a f34585H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final N7.a f34586I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final N7.a f34587J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final N7.a f34588K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final N7.a f34589L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final N7.a f34590M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final N7.a f34591N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final N7.a f34592O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final N7.a f34593P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final N7.a f34594Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final N7.a f34595R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final N7.a f34596S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final N7.a f34597T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final N7.a f34598U;
    public final N7.a V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final N7.a f34599W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final N7.a f34600X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f34601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N7.a f34602b = new N7.a(a.f34551d, this);
    public final N7.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N7.a f34603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final N7.a f34604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N7.a f34605f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final N7.a f34606g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final N7.a f34607h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final N7.a f34608i;
    public final N7.a j;
    public final N7.a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final N7.a f34609l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final N7.a f34610m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final N7.a f34611n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final N7.a f34612o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final N7.a f34613p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final N7.a f34614q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final N7.a f34615r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final N7.a f34616s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final N7.a f34617t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final N7.a f34618u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final N7.a f34619v;
    public final N7.a w;
    public final N7.a x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final N7.a f34620y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final N7.a f34621z;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f34577Y = new y[]{lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "withDefinedIn", "getWithDefinedIn()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "modifiers", "getModifiers()Ljava/util/Set;")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "startFromName", "getStartFromName()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "debugMode", "getDebugMode()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "verbose", "getVerbose()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "unitReturnType", "getUnitReturnType()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "withoutReturnType", "getWithoutReturnType()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "enhancedTypes", "getEnhancedTypes()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "normalizedVisibilities", "getNormalizedVisibilities()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "renderDefaultVisibility", "getRenderDefaultVisibility()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "renderDefaultModality", "getRenderDefaultModality()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "renderConstructorDelegation", "getRenderConstructorDelegation()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "includePropertyConstant", "getIncludePropertyConstant()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "propertyConstantRenderer", "getPropertyConstantRenderer()Lkotlin/jvm/functions/Function1;")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "withoutTypeParameters", "getWithoutTypeParameters()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "withoutSuperTypes", "getWithoutSuperTypes()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "receiverAfterName", "getReceiverAfterName()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "renderCompanionObjectName", "getRenderCompanionObjectName()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "renderConstructorKeyword", "getRenderConstructorKeyword()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "renderTypeExpansions", "getRenderTypeExpansions()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "renderAbbreviatedTypeComments", "getRenderAbbreviatedTypeComments()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "renderFunctionContracts", "getRenderFunctionContracts()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z")), lVar.e(new MutablePropertyReference1Impl(lVar.b(l.class), "informativeErrorType", "getInformativeErrorType()Z"))};
    }

    public l() {
        Boolean bool = Boolean.TRUE;
        this.c = new N7.a(bool, this);
        this.f34603d = new N7.a(bool, this);
        this.f34604e = new N7.a(DescriptorRendererModifier.ALL_EXCEPT_ANNOTATIONS, this);
        Boolean bool2 = Boolean.FALSE;
        this.f34605f = new N7.a(bool2, this);
        this.f34606g = new N7.a(bool2, this);
        this.f34607h = new N7.a(bool2, this);
        this.f34608i = new N7.a(bool2, this);
        this.j = new N7.a(bool2, this);
        this.k = new N7.a(bool, this);
        this.f34609l = new N7.a(bool2, this);
        this.f34610m = new N7.a(bool2, this);
        this.f34611n = new N7.a(bool2, this);
        this.f34612o = new N7.a(bool, this);
        this.f34613p = new N7.a(bool, this);
        this.f34614q = new N7.a(bool2, this);
        this.f34615r = new N7.a(bool2, this);
        this.f34616s = new N7.a(bool2, this);
        this.f34617t = new N7.a(bool2, this);
        this.f34618u = new N7.a(bool2, this);
        this.f34619v = new N7.a((Object) null, this);
        this.w = new N7.a(bool2, this);
        this.x = new N7.a(bool2, this);
        this.f34620y = new N7.a(c.f34563o, this);
        this.f34621z = new N7.a(c.f34564p, this);
        this.f34578A = new N7.a(bool, this);
        this.f34579B = new N7.a(OverrideRenderingPolicy.RENDER_OPEN, this);
        this.f34580C = new N7.a(e.f34567a, this);
        this.f34581D = new N7.a(RenderingFormat.PLAIN, this);
        this.f34582E = new N7.a(ParameterNameRenderingPolicy.ALL, this);
        this.f34583F = new N7.a(bool2, this);
        this.f34584G = new N7.a(bool2, this);
        this.f34585H = new N7.a(PropertyAccessorRenderingPolicy.DEBUG, this);
        this.f34586I = new N7.a(bool2, this);
        this.f34587J = new N7.a(bool2, this);
        this.f34588K = new N7.a(EmptySet.INSTANCE, this);
        this.f34589L = new N7.a(m.f34622a, this);
        this.f34590M = new N7.a((Object) null, this);
        this.f34591N = new N7.a(AnnotationArgumentsRenderingPolicy.NO_ARGUMENTS, this);
        this.f34592O = new N7.a(bool2, this);
        this.f34593P = new N7.a(bool, this);
        this.f34594Q = new N7.a(bool, this);
        this.f34595R = new N7.a(bool2, this);
        this.f34596S = new N7.a(bool2, this);
        this.f34597T = new N7.a(bool, this);
        this.f34598U = new N7.a(bool, this);
        this.V = new N7.a(bool2, this);
        this.f34599W = new N7.a(bool2, this);
        this.f34600X = new N7.a(bool, this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void a() {
        this.f34583F.setValue(this, f34577Y[30], Boolean.TRUE);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void b() {
        this.f34584G.setValue(this, f34577Y[31], Boolean.TRUE);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void c(ParameterNameRenderingPolicy parameterNameRenderingPolicy) {
        kotlin.jvm.internal.h.g(parameterNameRenderingPolicy, "<set-?>");
        this.f34582E.setValue(this, f34577Y[29], parameterNameRenderingPolicy);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void d() {
        this.w.setValue(this, f34577Y[21], Boolean.TRUE);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void e(RenderingFormat renderingFormat) {
        kotlin.jvm.internal.h.g(renderingFormat, "<set-?>");
        this.f34581D.setValue(this, f34577Y[28], renderingFormat);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void f() {
        this.f34605f.setValue(this, f34577Y[4], Boolean.TRUE);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final Set g() {
        return (Set) this.f34589L.getValue(this, f34577Y[36]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void h() {
        this.x.setValue(this, f34577Y[22], Boolean.TRUE);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void i() {
        this.f34607h.setValue(this, f34577Y[6], Boolean.TRUE);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void j(Set set) {
        kotlin.jvm.internal.h.g(set, "<set-?>");
        this.f34604e.setValue(this, f34577Y[3], set);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void k(LinkedHashSet linkedHashSet) {
        this.f34589L.setValue(this, f34577Y[36], linkedHashSet);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void l(b bVar) {
        this.f34602b.setValue(this, f34577Y[0], bVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void m() {
        this.c.setValue(this, f34577Y[1], Boolean.FALSE);
    }

    public final boolean n() {
        return ((Boolean) this.f34607h.getValue(this, f34577Y[6])).booleanValue();
    }
}
