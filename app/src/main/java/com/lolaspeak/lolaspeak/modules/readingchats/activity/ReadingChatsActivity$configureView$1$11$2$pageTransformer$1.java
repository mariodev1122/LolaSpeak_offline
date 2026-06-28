package com.lolaspeak.lolaspeak.modules.readingchats.activity;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.databinding.ActivityReadingChatsBinding;
import com.lolaspeak.lolaspeak.databinding.ChatPreviewItemBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: ReadingChatsActivity.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
final class ReadingChatsActivity$configureView$1$11$2$pageTransformer$1 implements ViewPager2.PageTransformer {
    final /* synthetic */ int $screenWidth;
    final /* synthetic */ ActivityReadingChatsBinding $this_with;
    final /* synthetic */ ReadingChatsActivity this$0;

    ReadingChatsActivity$configureView$1$11$2$pageTransformer$1(ActivityReadingChatsBinding activityReadingChatsBinding, int i, ReadingChatsActivity readingChatsActivity) {
        this.$this_with = activityReadingChatsBinding;
        this.$screenWidth = i;
        this.this$0 = readingChatsActivity;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public final void transformPage(View page, float f) {
        Intrinsics.checkNotNullParameter(page, "page");
        page.setPivotX(page.getWidth() / 2.0f);
        page.setPivotY(page.getWidth() / 2.0f);
        float coerceIn = RangesKt.coerceIn(f, -1.0f, 1.0f);
        float abs = 1 - Math.abs(coerceIn);
        float f2 = (0.7f * abs) + 0.3f;
        page.setScaleX(f2);
        page.setScaleY(f2);
        float width = ((-coerceIn) * ((page.getWidth() - (page.getWidth() * page.getScaleX())) / 2.0f)) + (coerceIn * (((this.$screenWidth - this.$this_with.chatPreviewPager.getWidth()) / 2) - (this.$this_with.chatPreviewPager.getWidth() * 0.25f)));
        Intrinsics.checkNotNullExpressionValue(this.this$0.getResources(), "getResources(...)");
        page.setTranslationX(width * ResourcesExtKt.getLayoutDirectionSign(r6));
        ChatPreviewItemBinding bind = ChatPreviewItemBinding.bind(page);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        bind.chatPreviewProgressContainer.setAlpha(abs);
    }
}
