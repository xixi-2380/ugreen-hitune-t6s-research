package com.google.protobuf;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\b\u001a\u00020\n*\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\f\"\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u000e*\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u000e*\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014"}, d2 = {"Lkotlin/Function1;", "Lcom/google/protobuf/FeatureSetDefaultsKt$Dsl;", "Lkotlin/m;", "block", "Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults;", "-initializefeatureSetDefaults", "(Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults;", "featureSetDefaults", "copy", "(Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults;Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults;", "Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$FeatureSetEditionDefault;", "Lcom/google/protobuf/FeatureSetDefaultsKt$FeatureSetEditionDefaultKt$Dsl;", "(Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$FeatureSetEditionDefault;Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$FeatureSetEditionDefault;", "Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$FeatureSetEditionDefaultOrBuilder;", "Lcom/google/protobuf/DescriptorProtos$FeatureSet;", "getOverridableFeaturesOrNull", "(Lcom/google/protobuf/DescriptorProtos$FeatureSetDefaults$FeatureSetEditionDefaultOrBuilder;)Lcom/google/protobuf/DescriptorProtos$FeatureSet;", "overridableFeaturesOrNull", "getFixedFeaturesOrNull", "fixedFeaturesOrNull", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class FeatureSetDefaultsKtKt {
    /* JADX INFO: renamed from: -initializefeatureSetDefaults, reason: not valid java name */
    public static final DescriptorProtos.FeatureSetDefaults m434initializefeatureSetDefaults(Function1 block) {
        h.g(block, "block");
        FeatureSetDefaultsKt.Dsl.Companion companion = FeatureSetDefaultsKt.Dsl.INSTANCE;
        DescriptorProtos.FeatureSetDefaults.Builder builderNewBuilder = DescriptorProtos.FeatureSetDefaults.newBuilder();
        h.f(builderNewBuilder, "newBuilder(...)");
        FeatureSetDefaultsKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final DescriptorProtos.FeatureSetDefaults copy(DescriptorProtos.FeatureSetDefaults featureSetDefaults, Function1 block) {
        h.g(featureSetDefaults, "<this>");
        h.g(block, "block");
        FeatureSetDefaultsKt.Dsl.Companion companion = FeatureSetDefaultsKt.Dsl.INSTANCE;
        DescriptorProtos.FeatureSetDefaults.Builder builder = featureSetDefaults.toBuilder();
        h.f(builder, "toBuilder(...)");
        FeatureSetDefaultsKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final DescriptorProtos.FeatureSet getFixedFeaturesOrNull(DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefaultOrBuilder featureSetEditionDefaultOrBuilder) {
        h.g(featureSetEditionDefaultOrBuilder, "<this>");
        if (featureSetEditionDefaultOrBuilder.hasFixedFeatures()) {
            return featureSetEditionDefaultOrBuilder.getFixedFeatures();
        }
        return null;
    }

    public static final DescriptorProtos.FeatureSet getOverridableFeaturesOrNull(DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefaultOrBuilder featureSetEditionDefaultOrBuilder) {
        h.g(featureSetEditionDefaultOrBuilder, "<this>");
        if (featureSetEditionDefaultOrBuilder.hasOverridableFeatures()) {
            return featureSetEditionDefaultOrBuilder.getOverridableFeatures();
        }
        return null;
    }

    public static final DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefault copy(DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefault featureSetEditionDefault, Function1 block) {
        h.g(featureSetEditionDefault, "<this>");
        h.g(block, "block");
        FeatureSetDefaultsKt.FeatureSetEditionDefaultKt.Dsl.Companion companion = FeatureSetDefaultsKt.FeatureSetEditionDefaultKt.Dsl.INSTANCE;
        DescriptorProtos.FeatureSetDefaults.FeatureSetEditionDefault.Builder builder = featureSetEditionDefault.toBuilder();
        h.f(builder, "toBuilder(...)");
        FeatureSetDefaultsKt.FeatureSetEditionDefaultKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
