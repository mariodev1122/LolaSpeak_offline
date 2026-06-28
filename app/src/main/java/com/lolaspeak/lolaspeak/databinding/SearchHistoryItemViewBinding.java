package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.DashedCircularProgressView;

/* loaded from: classes3.dex */
public final class SearchHistoryItemViewBinding implements ViewBinding {
    public final ImageView generatedAiContentGoalsStar;
    public final View generatedAiContentLockIcon;
    public final ImageView generatedAiContentLogo;
    public final CardView generatedAiContentLogoContainer;
    public final DashedCircularProgressView generatedAiContentProgress;
    public final TextView generatedAiContentTitle;
    public final ImageView generatedAiContentTypeIcon;
    public final TextView generatedAiContentTypeText;
    private final ConstraintLayout rootView;

    private SearchHistoryItemViewBinding(ConstraintLayout constraintLayout, ImageView imageView, View view, ImageView imageView2, CardView cardView, DashedCircularProgressView dashedCircularProgressView, TextView textView, ImageView imageView3, TextView textView2) {
        this.rootView = constraintLayout;
        this.generatedAiContentGoalsStar = imageView;
        this.generatedAiContentLockIcon = view;
        this.generatedAiContentLogo = imageView2;
        this.generatedAiContentLogoContainer = cardView;
        this.generatedAiContentProgress = dashedCircularProgressView;
        this.generatedAiContentTitle = textView;
        this.generatedAiContentTypeIcon = imageView3;
        this.generatedAiContentTypeText = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static SearchHistoryItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SearchHistoryItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.search_history_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static SearchHistoryItemViewBinding bind(View view) {
        View findChildViewById;
        int i = R.id.generatedAiContentGoalsStar;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.generatedAiContentLockIcon))) != null) {
            i = R.id.generatedAiContentLogo;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null) {
                i = R.id.generatedAiContentLogoContainer;
                CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                if (cardView != null) {
                    i = R.id.generatedAiContentProgress;
                    DashedCircularProgressView dashedCircularProgressView = (DashedCircularProgressView) ViewBindings.findChildViewById(view, i);
                    if (dashedCircularProgressView != null) {
                        i = R.id.generatedAiContentTitle;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.generatedAiContentTypeIcon;
                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView3 != null) {
                                i = R.id.generatedAiContentTypeText;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    return new SearchHistoryItemViewBinding((ConstraintLayout) view, imageView, findChildViewById, imageView2, cardView, dashedCircularProgressView, textView, imageView3, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
