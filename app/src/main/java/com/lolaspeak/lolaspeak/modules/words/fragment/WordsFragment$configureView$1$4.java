package com.lolaspeak.lolaspeak.modules.words.fragment;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.lolaspeak.lolaspeak.databinding.WordsUserCollectionsViewBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
final /* synthetic */ class WordsFragment$configureView$1$4 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, WordsUserCollectionsViewBinding> {
    public static final WordsFragment$configureView$1$4 INSTANCE = new WordsFragment$configureView$1$4();

    WordsFragment$configureView$1$4() {
        super(3, WordsUserCollectionsViewBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/lolaspeak/lolaspeak/databinding/WordsUserCollectionsViewBinding;", 0);
    }

    public final WordsUserCollectionsViewBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return WordsUserCollectionsViewBinding.inflate(p0, viewGroup, z);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ WordsUserCollectionsViewBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
        return invoke(layoutInflater, viewGroup, bool.booleanValue());
    }
}
