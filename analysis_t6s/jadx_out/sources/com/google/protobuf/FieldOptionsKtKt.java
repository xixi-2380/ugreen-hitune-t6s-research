package com.google.protobuf;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\b\u001a\u00020\n*\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\f\u001a+\u0010\b\u001a\u00020\r*\u00020\r2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\u000f\"\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u0011*\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u0017\u0010\u0017\u001a\u0004\u0018\u00010\r*\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0018"}, d2 = {"Lkotlin/Function1;", "Lcom/google/protobuf/FieldOptionsKt$Dsl;", "Lkotlin/m;", "block", "Lcom/google/protobuf/DescriptorProtos$FieldOptions;", "-initializefieldOptions", "(Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$FieldOptions;", "fieldOptions", "copy", "(Lcom/google/protobuf/DescriptorProtos$FieldOptions;Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$FieldOptions;", "Lcom/google/protobuf/DescriptorProtos$FieldOptions$EditionDefault;", "Lcom/google/protobuf/FieldOptionsKt$EditionDefaultKt$Dsl;", "(Lcom/google/protobuf/DescriptorProtos$FieldOptions$EditionDefault;Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$FieldOptions$EditionDefault;", "Lcom/google/protobuf/DescriptorProtos$FieldOptions$FeatureSupport;", "Lcom/google/protobuf/FieldOptionsKt$FeatureSupportKt$Dsl;", "(Lcom/google/protobuf/DescriptorProtos$FieldOptions$FeatureSupport;Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$FieldOptions$FeatureSupport;", "Lcom/google/protobuf/DescriptorProtos$FieldOptionsOrBuilder;", "Lcom/google/protobuf/DescriptorProtos$FeatureSet;", "getFeaturesOrNull", "(Lcom/google/protobuf/DescriptorProtos$FieldOptionsOrBuilder;)Lcom/google/protobuf/DescriptorProtos$FeatureSet;", "featuresOrNull", "getFeatureSupportOrNull", "(Lcom/google/protobuf/DescriptorProtos$FieldOptionsOrBuilder;)Lcom/google/protobuf/DescriptorProtos$FieldOptions$FeatureSupport;", "featureSupportOrNull", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class FieldOptionsKtKt {
    /* JADX INFO: renamed from: -initializefieldOptions, reason: not valid java name */
    public static final DescriptorProtos.FieldOptions m443initializefieldOptions(Function1 block) {
        h.g(block, "block");
        FieldOptionsKt.Dsl.Companion companion = FieldOptionsKt.Dsl.INSTANCE;
        DescriptorProtos.FieldOptions.Builder builderNewBuilder = DescriptorProtos.FieldOptions.newBuilder();
        h.f(builderNewBuilder, "newBuilder(...)");
        FieldOptionsKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final DescriptorProtos.FieldOptions copy(DescriptorProtos.FieldOptions fieldOptions, Function1 block) {
        h.g(fieldOptions, "<this>");
        h.g(block, "block");
        FieldOptionsKt.Dsl.Companion companion = FieldOptionsKt.Dsl.INSTANCE;
        BuilderType builder = fieldOptions.toBuilder();
        h.f(builder, "toBuilder(...)");
        FieldOptionsKt.Dsl dsl_create = companion._create((DescriptorProtos.FieldOptions.Builder) builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final DescriptorProtos.FieldOptions.FeatureSupport getFeatureSupportOrNull(DescriptorProtos.FieldOptionsOrBuilder fieldOptionsOrBuilder) {
        h.g(fieldOptionsOrBuilder, "<this>");
        if (fieldOptionsOrBuilder.hasFeatureSupport()) {
            return fieldOptionsOrBuilder.getFeatureSupport();
        }
        return null;
    }

    public static final DescriptorProtos.FeatureSet getFeaturesOrNull(DescriptorProtos.FieldOptionsOrBuilder fieldOptionsOrBuilder) {
        h.g(fieldOptionsOrBuilder, "<this>");
        if (fieldOptionsOrBuilder.hasFeatures()) {
            return fieldOptionsOrBuilder.getFeatures();
        }
        return null;
    }

    public static final DescriptorProtos.FieldOptions.EditionDefault copy(DescriptorProtos.FieldOptions.EditionDefault editionDefault, Function1 block) {
        h.g(editionDefault, "<this>");
        h.g(block, "block");
        FieldOptionsKt.EditionDefaultKt.Dsl.Companion companion = FieldOptionsKt.EditionDefaultKt.Dsl.INSTANCE;
        DescriptorProtos.FieldOptions.EditionDefault.Builder builder = editionDefault.toBuilder();
        h.f(builder, "toBuilder(...)");
        FieldOptionsKt.EditionDefaultKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final DescriptorProtos.FieldOptions.FeatureSupport copy(DescriptorProtos.FieldOptions.FeatureSupport featureSupport, Function1 block) {
        h.g(featureSupport, "<this>");
        h.g(block, "block");
        FieldOptionsKt.FeatureSupportKt.Dsl.Companion companion = FieldOptionsKt.FeatureSupportKt.Dsl.INSTANCE;
        DescriptorProtos.FieldOptions.FeatureSupport.Builder builder = featureSupport.toBuilder();
        h.f(builder, "toBuilder(...)");
        FieldOptionsKt.FeatureSupportKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
