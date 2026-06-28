package com.lolaspeak.lolaspeak.modules.words.fragment;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.lolaspeak.lolaspeak.databinding.WordsHeaderViewBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
final /* synthetic */ class WordsFragment$configureView$1$2 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, WordsHeaderViewBinding> {
    public static final WordsFragment$configureView$1$2 INSTANCE = new WordsFragment$configureView$1$2();

    WordsFragment$configureView$1$2() {
        super(3, WordsHeaderViewBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/lolaspeak/lolaspeak/databinding/WordsHeaderViewBinding;", 0);
    }

    public final WordsHeaderViewBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return WordsHeaderViewBinding.inflate(p0, viewGroup, z);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ WordsHeaderViewBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
        return invoke(layoutInflater, viewGroup, bool.booleanValue());
    }
}
