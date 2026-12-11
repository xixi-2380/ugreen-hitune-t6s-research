package com.google.protobuf;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\b\u001a\u00020\n*\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"Lkotlin/Function1;", "Lcom/google/protobuf/UninterpretedOptionKt$Dsl;", "Lkotlin/m;", "block", "Lcom/google/protobuf/DescriptorProtos$UninterpretedOption;", "-initializeuninterpretedOption", "(Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$UninterpretedOption;", "uninterpretedOption", "copy", "(Lcom/google/protobuf/DescriptorProtos$UninterpretedOption;Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$UninterpretedOption;", "Lcom/google/protobuf/DescriptorProtos$UninterpretedOption$NamePart;", "Lcom/google/protobuf/UninterpretedOptionKt$NamePartKt$Dsl;", "(Lcom/google/protobuf/DescriptorProtos$UninterpretedOption$NamePart;Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$UninterpretedOption$NamePart;", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class UninterpretedOptionKtKt {
    /* JADX INFO: renamed from: -initializeuninterpretedOption, reason: not valid java name */
    public static final DescriptorProtos.UninterpretedOption m482initializeuninterpretedOption(Function1 block) {
        h.g(block, "block");
        UninterpretedOptionKt.Dsl.Companion companion = UninterpretedOptionKt.Dsl.INSTANCE;
        DescriptorProtos.UninterpretedOption.Builder builderNewBuilder = DescriptorProtos.UninterpretedOption.newBuilder();
        h.f(builderNewBuilder, "newBuilder(...)");
        UninterpretedOptionKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final DescriptorProtos.UninterpretedOption copy(DescriptorProtos.UninterpretedOption uninterpretedOption, Function1 block) {
        h.g(uninterpretedOption, "<this>");
        h.g(block, "block");
        UninterpretedOptionKt.Dsl.Companion companion = UninterpretedOptionKt.Dsl.INSTANCE;
        DescriptorProtos.UninterpretedOption.Builder builder = uninterpretedOption.toBuilder();
        h.f(builder, "toBuilder(...)");
        UninterpretedOptionKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final DescriptorProtos.UninterpretedOption.NamePart copy(DescriptorProtos.UninterpretedOption.NamePart namePart, Function1 block) {
        h.g(namePart, "<this>");
        h.g(block, "block");
        UninterpretedOptionKt.NamePartKt.Dsl.Companion companion = UninterpretedOptionKt.NamePartKt.Dsl.INSTANCE;
        DescriptorProtos.UninterpretedOption.NamePart.Builder builder = namePart.toBuilder();
        h.f(builder, "toBuilder(...)");
        UninterpretedOptionKt.NamePartKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
