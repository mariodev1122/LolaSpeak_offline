package com.lolaspeak.lolaspeak.helpers;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.helpers.RecyclerViewCollapsingHeaderHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecyclerViewCollapsingHeaderHelper.kt */
@Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"com/lolaspeak/lolaspeak/helpers/RecyclerViewCollapsingHeaderHelper$setup$2", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "movementDirection", "Lcom/lolaspeak/lolaspeak/helpers/RecyclerViewCollapsingHeaderHelper$MovementDirection;", "totalDy", "", "onScrolled", "", "rv", "Landroidx/recyclerview/widget/RecyclerView;", "dx", "", "dy", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RecyclerViewCollapsingHeaderHelper$setup$2 extends RecyclerView.OnScrollListener {
    final /* synthetic */ View $collapsedHeader;
    final /* synthetic */ Integer $collapsedTriggerHeight;
    final /* synthetic */ View $expandedHeader;
    private RecyclerViewCollapsingHeaderHelper.MovementDirection movementDirection = RecyclerViewCollapsingHeaderHelper.MovementDirection.NONE;
    private float totalDy;

    RecyclerViewCollapsingHeaderHelper$setup$2(View view, View view2, Integer num) {
        this.$expandedHeader = view;
        this.$collapsedHeader = view2;
        this.$collapsedTriggerHeight = num;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView rv, int dx, int dy) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        this.totalDy += dy;
        float height = this.$expandedHeader.getHeight();
        float height2 = this.$collapsedHeader.getHeight();
        float intValue = height - (this.$collapsedTriggerHeight != null ? r6.intValue() : height2);
        if (height == 0.0f || height2 == 0.0f) {
            return;
        }
        if (this.totalDy >= intValue) {
            if (this.movementDirection != RecyclerViewCollapsingHeaderHelper.MovementDirection.DOWN) {
                this.movementDirection = RecyclerViewCollapsingHeaderHelper.MovementDirection.DOWN;
                this.$collapsedHeader.animate().cancel();
                this.$collapsedHeader.animate().setDuration(300L).translationY(0.0f).withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.helpers.RecyclerViewCollapsingHeaderHelper$setup$2$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        RecyclerViewCollapsingHeaderHelper$setup$2.onScrolled$lambda$0(RecyclerViewCollapsingHeaderHelper$setup$2.this);
                    }
                }).withLayer().start();
            }
        } else if (this.movementDirection != RecyclerViewCollapsingHeaderHelper.MovementDirection.UP) {
            this.movementDirection = RecyclerViewCollapsingHeaderHelper.MovementDirection.UP;
            this.$collapsedHeader.animate().setDuration(300L).translationY(-height2).withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.helpers.RecyclerViewCollapsingHeaderHelper$setup$2$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerViewCollapsingHeaderHelper$setup$2.onScrolled$lambda$1(RecyclerViewCollapsingHeaderHelper$setup$2.this);
                }
            }).withLayer().start();
        }
        float f = this.totalDy;
        if (f >= height) {
            this.$expandedHeader.setTranslationY(-height);
        } else {
            this.$expandedHeader.setTranslationY(-f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onScrolled$lambda$0(RecyclerViewCollapsingHeaderHelper$setup$2 recyclerViewCollapsingHeaderHelper$setup$2) {
        recyclerViewCollapsingHeaderHelper$setup$2.movementDirection = RecyclerViewCollapsingHeaderHelper.MovementDirection.NONE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onScrolled$lambda$1(RecyclerViewCollapsingHeaderHelper$setup$2 recyclerViewCollapsingHeaderHelper$setup$2) {
        recyclerViewCollapsingHeaderHelper$setup$2.movementDirection = RecyclerViewCollapsingHeaderHelper.MovementDirection.NONE;
    }
}
