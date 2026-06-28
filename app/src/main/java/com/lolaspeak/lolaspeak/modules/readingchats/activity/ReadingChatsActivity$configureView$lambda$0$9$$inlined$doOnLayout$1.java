package com.lolaspeak.lolaspeak.modules.readingchats.activity;

import android.view.View;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.lolaspeak.lolaspeak.databinding.ActivityReadingChatsBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import kotlin.Metadata;

/* compiled from: View.kt */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JP\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0016¨\u0006\u000f¸\u0006\u0010"}, d2 = {"androidx/core/view/ViewKt$doOnNextLayout$1", "Landroid/view/View$OnLayoutChangeListener;", "onLayoutChange", "", "view", "Landroid/view/View;", "left", "", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "core-ktx_release", "androidx/core/view/ViewKt$doOnLayout$$inlined$doOnNextLayout$1"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ReadingChatsActivity$configureView$lambda$0$9$$inlined$doOnLayout$1 implements View.OnLayoutChangeListener {
    final /* synthetic */ ActivityReadingChatsBinding $this_with$inlined;
    final /* synthetic */ ReadingChatsActivity this$0;

    public ReadingChatsActivity$configureView$lambda$0$9$$inlined$doOnLayout$1(ReadingChatsActivity readingChatsActivity, ActivityReadingChatsBinding activityReadingChatsBinding) {
        this.this$0 = readingChatsActivity;
        this.$this_with$inlined = activityReadingChatsBinding;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        view.removeOnLayoutChangeListener(this);
        this.$this_with$inlined.chatPreviewPager.setPageTransformer(new ReadingChatsActivity$configureView$1$11$2$pageTransformer$1(this.$this_with$inlined, ContextExtKt.getFullScreenSize(this.this$0).getWidth(), this.this$0));
    }
}
