package com.lolaspeak.lolaspeak.modules.shortonboarding.activity;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.databinding.ActivityShortOnboardingBinding;
import com.lolaspeak.lolaspeak.extensions.ViewPager2ExtKt;
import com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShortOnboardingActivity.kt */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/lolaspeak/lolaspeak/modules/shortonboarding/activity/ShortOnboardingActivity$configureView$1$2", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "onPageSelected", "", "position", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ShortOnboardingActivity$configureView$1$2 extends ViewPager2.OnPageChangeCallback {
    final /* synthetic */ ShortOnboardingActivity this$0;

    ShortOnboardingActivity$configureView$1$2(ShortOnboardingActivity shortOnboardingActivity) {
        this.this$0 = shortOnboardingActivity;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int position) {
        ActivityShortOnboardingBinding activityShortOnboardingBinding;
        ActivityShortOnboardingBinding activityShortOnboardingBinding2;
        super.onPageSelected(position);
        activityShortOnboardingBinding = this.this$0.binding;
        ActivityShortOnboardingBinding activityShortOnboardingBinding3 = null;
        if (activityShortOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityShortOnboardingBinding = null;
        }
        ViewPager2 contentPager = activityShortOnboardingBinding.contentPager;
        Intrinsics.checkNotNullExpressionValue(contentPager, "contentPager");
        RecyclerView.ViewHolder viewHolderAt = ViewPager2ExtKt.getViewHolderAt(contentPager, position);
        final ShortOnboardingPageAdapter.VideoItemViewHolder videoItemViewHolder = viewHolderAt instanceof ShortOnboardingPageAdapter.VideoItemViewHolder ? (ShortOnboardingPageAdapter.VideoItemViewHolder) viewHolderAt : null;
        activityShortOnboardingBinding2 = this.this$0.binding;
        if (activityShortOnboardingBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityShortOnboardingBinding3 = activityShortOnboardingBinding2;
        }
        ViewPager2 viewPager2 = activityShortOnboardingBinding3.contentPager;
        final ShortOnboardingActivity shortOnboardingActivity = this.this$0;
        viewPager2.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivity$configureView$1$2$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ShortOnboardingActivity$configureView$1$2.onPageSelected$lambda$0(ShortOnboardingPageAdapter.VideoItemViewHolder.this, shortOnboardingActivity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPageSelected$lambda$0(final ShortOnboardingPageAdapter.VideoItemViewHolder videoItemViewHolder, ShortOnboardingActivity shortOnboardingActivity) {
        ActivityShortOnboardingBinding activityShortOnboardingBinding;
        if (videoItemViewHolder != null) {
            videoItemViewHolder.seekToStart();
        }
        activityShortOnboardingBinding = shortOnboardingActivity.binding;
        if (activityShortOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityShortOnboardingBinding = null;
        }
        activityShortOnboardingBinding.contentPager.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivity$configureView$1$2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ShortOnboardingActivity$configureView$1$2.onPageSelected$lambda$0$0(ShortOnboardingPageAdapter.VideoItemViewHolder.this);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPageSelected$lambda$0$0(ShortOnboardingPageAdapter.VideoItemViewHolder videoItemViewHolder) {
        if (videoItemViewHolder != null) {
            videoItemViewHolder.startPlayback();
        }
    }
}
