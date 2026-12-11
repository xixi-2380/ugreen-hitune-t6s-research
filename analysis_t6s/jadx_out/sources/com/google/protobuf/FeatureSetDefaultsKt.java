package com.google.protobuf;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.DslProxy;
import com.google.protobuf.kotlin.ProtoDslMarker;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/google/protobuf/FeatureSetDefaultsKt;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/google/protobuf/FeatureSetDefaultsKt$FeatureSetEditionDefaultKt$Dsl;", "Lkotlin/m;", "block", "Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$FeatureSetEditionDefault;", "-initializefeatureSetEditionDefault", "(Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$FeatureSetEditionDefault;", "featureSetEditionDefault", "Dsl", "FeatureSetEditionDefaultKt", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FeatureSetDefaultsKt {
    public static final FeatureSetDefaultsKt INSTANCE = new FeatureSetDefaultsKt();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 52\u00020\u0001:\u000256B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u0011\u0010\u000fJ-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\nH\u0087\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020\r¢\u0006\u0004\b!\u0010\"J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\r¢\u0006\u0004\b&\u0010\"J\r\u0010'\u001a\u00020#¢\u0006\u0004\b'\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u001d\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8F¢\u0006\u0006\u001a\u0004\b)\u0010*R$\u00101\u001a\u00020,2\u0006\u0010\f\u001a\u00020,8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00104\u001a\u00020,2\u0006\u0010\f\u001a\u00020,8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u0010.\"\u0004\b3\u00100¨\u00067"}, d2 = {"Lcom/google/protobuf/FeatureSetDefaultsKt$Dsl;", "", "Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$Builder;", "_builder", "<init>", "(Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$Builder;)V", "Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults;", "_build", "()Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults;", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$FeatureSetEditionDefault;", "Lcom/google/protobuf/FeatureSetDefaultsKt$Dsl$DefaultsProxy;", TmpConstant.PROPERTY_VALUE, "Lkotlin/m;", "addDefaults", "(Lcom/google/protobuf/kotlin/DslList;Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$FeatureSetEditionDefault;)V", TmpConstant.GROUP_OP_ADD, "plusAssignDefaults", "plusAssign", "", "values", "addAllDefaults", "(Lcom/google/protobuf/kotlin/DslList;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllDefaults", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "setDefaults", "(Lcom/google/protobuf/kotlin/DslList;ILcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$FeatureSetEditionDefault;)V", TmpConstant.PROPERTY_IDENTIFIER_SET, "clearDefaults", "(Lcom/google/protobuf/kotlin/DslList;)V", "clear", "clearMinimumEdition", "()V", "", "hasMinimumEdition", "()Z", "clearMaximumEdition", "hasMaximumEdition", "Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$Builder;", "getDefaults", "()Lcom/google/protobuf/kotlin/DslList;", "defaults", "Lcom/google/protobuf/DescriptorProtos$Edition;", "getMinimumEdition", "()Lcom/google/protobuf/DescriptorProtos$Edition;", "setMinimumEdition", "(Lcom/google/protobuf/DescriptorProtos$Edition;)V", "minimumEdition", "getMaximumEdition", "setMaximumEdition", "maximumEdition", "Companion", "DefaultsProxy", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final DescriptorProtos.FeatureSetDefaults.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/google/protobuf/FeatureSetDefaultsKt$Dsl$Companion;", "", "()V", "_create", "Lcom/google/protobuf/FeatureSetDefaultsKt$Dsl;", "builder", "Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$Builder;", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(DescriptorProtos.FeatureSetDefaults.Builder builder) {
                h.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/google/protobuf/FeatureSetDefaultsKt$Dsl$DefaultsProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultsProxy extends DslProxy {
            private DefaultsProxy() {
            }
        }

        public /* synthetic */ Dsl(DescriptorProtos.FeatureSetDefaults.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        public final /* synthetic */ DescriptorProtos.FeatureSetDefaults _build() {
            DescriptorProtos.FeatureSetDefaults featureSetDefaultsBuild = this._builder.build();
            h.f(featureSetDefaultsBuild, "build(...)");
            return featureSetDefaultsBuild;
        }

        public final /* synthetic */ void addAllDefaults(DslList dslList, Iterable values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            this._builder.addAllDefaults(values);
        }

        public final /* synthetic */ void addDefaults(DslList dslList, DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefault value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            this._builder.addDefaults(value);
        }

        public final /* synthetic */ void clearDefaults(DslList dslList) {
            h.g(dslList, "<this>");
            this._builder.clearDefaults();
        }

        public final void clearMaximumEdition() {
            this._builder.clearMaximumEdition();
        }

        public final void clearMinimumEdition() {
            this._builder.clearMinimumEdition();
        }

        public final /* synthetic */ DslList getDefaults() {
            List<DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefault> defaultsList = this._builder.getDefaultsList();
            h.f(defaultsList, "getDefaultsList(...)");
            return new DslList(defaultsList);
        }

        public final DescriptorProtos.Edition getMaximumEdition() {
            DescriptorProtos.Edition maximumEdition = this._builder.getMaximumEdition();
            h.f(maximumEdition, "getMaximumEdition(...)");
            return maximumEdition;
        }

        public final DescriptorProtos.Edition getMinimumEdition() {
            DescriptorProtos.Edition minimumEdition = this._builder.getMinimumEdition();
            h.f(minimumEdition, "getMinimumEdition(...)");
            return minimumEdition;
        }

        public final boolean hasMaximumEdition() {
            return this._builder.hasMaximumEdition();
        }

        public final boolean hasMinimumEdition() {
            return this._builder.hasMinimumEdition();
        }

        public final /* synthetic */ void plusAssignAllDefaults(DslList<DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefault, DefaultsProxy> dslList, Iterable<DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefault> values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            addAllDefaults(dslList, values);
        }

        public final /* synthetic */ void plusAssignDefaults(DslList<DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefault, DefaultsProxy> dslList, DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefault value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            addDefaults(dslList, value);
        }

        public final /* synthetic */ void setDefaults(DslList dslList, int i3, DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefault value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            this._builder.setDefaults(i3, value);
        }

        public final void setMaximumEdition(DescriptorProtos.Edition value) {
            h.g(value, "value");
            this._builder.setMaximumEdition(value);
        }

        public final void setMinimumEdition(DescriptorProtos.Edition value) {
            h.g(value, "value");
            this._builder.setMinimumEdition(value);
        }

        private Dsl(DescriptorProtos.FeatureSetDefaults.Builder builder) {
            this._builder = builder;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/google/protobuf/FeatureSetDefaultsKt$FeatureSetEditionDefaultKt;", "", "()V", "Dsl", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class FeatureSetEditionDefaultKt {
        public static final FeatureSetEditionDefaultKt INSTANCE = new FeatureSetEditionDefaultKt();

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R$\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010 \u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u001b8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0017\u0010#\u001a\u0004\u0018\u00010\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b!\u0010\"R$\u0010&\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u001b8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\u0017\u0010(\u001a\u0004\u0018\u00010\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b'\u0010\"¨\u0006*"}, d2 = {"Lcom/google/protobuf/FeatureSetDefaultsKt$FeatureSetEditionDefaultKt$Dsl;", "", "Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$FeatureSetEditionDefault$Builder;", "_builder", "<init>", "(Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$FeatureSetEditionDefault$Builder;)V", "Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$FeatureSetEditionDefault;", "_build", "()Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$FeatureSetEditionDefault;", "Lkotlin/m;", "clearEdition", "()V", "", "hasEdition", "()Z", "clearOverridableFeatures", "hasOverridableFeatures", "clearFixedFeatures", "hasFixedFeatures", "Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$FeatureSetEditionDefault$Builder;", "Lcom/google/protobuf/DescriptorProtos$Edition;", TmpConstant.PROPERTY_VALUE, "getEdition", "()Lcom/google/protobuf/DescriptorProtos$Edition;", "setEdition", "(Lcom/google/protobuf/DescriptorProtos$Edition;)V", "edition", "Lcom/google/protobuf/DescriptorProtos$FeatureSet;", "getOverridableFeatures", "()Lcom/google/protobuf/DescriptorProtos$FeatureSet;", "setOverridableFeatures", "(Lcom/google/protobuf/DescriptorProtos$FeatureSet;)V", "overridableFeatures", "getOverridableFeaturesOrNull", "(Lcom/google/protobuf/FeatureSetDefaultsKt$FeatureSetEditionDefaultKt$Dsl;)Lcom/google/protobuf/DescriptorProtos$FeatureSet;", "overridableFeaturesOrNull", "getFixedFeatures", "setFixedFeatures", "fixedFeatures", "getFixedFeaturesOrNull", "fixedFeaturesOrNull", "Companion", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
        @ProtoDslMarker
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefault.Builder _builder;

            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/google/protobuf/FeatureSetDefaultsKt$FeatureSetEditionDefaultKt$Dsl$Companion;", "", "()V", "_create", "Lcom/google/protobuf/FeatureSetDefaultsKt$FeatureSetEditionDefaultKt$Dsl;", "builder", "Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$FeatureSetEditionDefault$Builder;", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final /* synthetic */ Dsl _create(DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefault.Builder builder) {
                    h.g(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefault.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            public final /* synthetic */ DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefault _build() {
                DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefault featureSetEditionDefaultBuild = this._builder.build();
                h.f(featureSetEditionDefaultBuild, "build(...)");
                return featureSetEditionDefaultBuild;
            }

            public final void clearEdition() {
                this._builder.clearEdition();
            }

            public final void clearFixedFeatures() {
                this._builder.clearFixedFeatures();
            }

            public final void clearOverridableFeatures() {
                this._builder.clearOverridableFeatures();
            }

            public final DescriptorProtos.Edition getEdition() {
                DescriptorProtos.Edition edition = this._builder.getEdition();
                h.f(edition, "getEdition(...)");
                return edition;
            }

            public final DescriptorProtos.FeatureSet getFixedFeatures() {
                DescriptorProtos.FeatureSet fixedFeatures = this._builder.getFixedFeatures();
                h.f(fixedFeatures, "getFixedFeatures(...)");
                return fixedFeatures;
            }

            public final DescriptorProtos.FeatureSet getFixedFeaturesOrNull(Dsl dsl) {
                h.g(dsl, "<this>");
                return FeatureSetDefaultsKtKt.getFixedFeaturesOrNull(dsl._builder);
            }

            public final DescriptorProtos.FeatureSet getOverridableFeatures() {
                DescriptorProtos.FeatureSet overridableFeatures = this._builder.getOverridableFeatures();
                h.f(overridableFeatures, "getOverridableFeatures(...)");
                return overridableFeatures;
            }

            public final DescriptorProtos.FeatureSet getOverridableFeaturesOrNull(Dsl dsl) {
                h.g(dsl, "<this>");
                return FeatureSetDefaultsKtKt.getOverridableFeaturesOrNull(dsl._builder);
            }

            public final boolean hasEdition() {
                return this._builder.hasEdition();
            }

            public final boolean hasFixedFeatures() {
                return this._builder.hasFixedFeatures();
            }

            public final boolean hasOverridableFeatures() {
                return this._builder.hasOverridableFeatures();
            }

            public final void setEdition(DescriptorProtos.Edition value) {
                h.g(value, "value");
                this._builder.setEdition(value);
            }

            public final void setFixedFeatures(DescriptorProtos.FeatureSet value) {
                h.g(value, "value");
                this._builder.setFixedFeatures(value);
            }

            public final void setOverridableFeatures(DescriptorProtos.FeatureSet value) {
                h.g(value, "value");
                this._builder.setOverridableFeatures(value);
            }

            private Dsl(DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefault.Builder builder) {
                this._builder = builder;
            }
        }

        private FeatureSetEditionDefaultKt() {
        }
    }

    private FeatureSetDefaultsKt() {
    }

    /* JADX INFO: renamed from: -initializefeatureSetEditionDefault, reason: not valid java name */
    public final DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefault m433initializefeatureSetEditionDefault(Function1 block) {
        h.g(block, "block");
        FeatureSetEditionDefaultKt.Dsl.Companion companion = FeatureSetEditionDefaultKt.Dsl.INSTANCE;
        DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefault.Builder builderNewBuilder = DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefault.newBuilder();
        h.f(builderNewBuilder, "newBuilder(...)");
        FeatureSetEditionDefaultKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
