package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.DashedCircularProgressView;
import com.lolaspeak.lolaspeak.components.GradientBorderView;
import com.lolaspeak.lolaspeak.components.NestedScrollableHost;

/* loaded from: classes3.dex */
public final class SpeakHeaderSearchContainerBinding implements ViewBinding {
    public final ImageView clearTextButton;
    public final ConstraintLayout generatedAiContentClickableArea;
    public final ConstraintLayout generatedAiContentContainer;
    public final ImageView generatedAiContentGoalsStar;
    public final ImageView generatedAiContentLogo;
    public final CardView generatedAiContentLogoContainer;
    public final DashedCircularProgressView generatedAiContentProgress;
    public final TextView generatedAiContentTitle;
    public final ImageView generatedAiContentTypeIcon;
    public final TextView generatedAiContentTypeText;
    public final NestedScrollableHost promptsContainer;
    public final RecyclerView promptsRecyclerView;
    private final ConstraintLayout rootView;
    public final GradientBorderView searchBorder;
    public final ImageView searchGlow;
    public final ConstraintLayout searchTextContainer;
    public final TextView searchTextView;
    public final ImageView searchTypeIcon;
    public final SpeakHeaderAiContentSkeletonBinding skeletonView;
    public final LinearLayout startGeneratedAiContentButton;
    public final ImageView startGeneratedAiContentButtonLockIcon;
    public final TextView startGeneratedAiContentButtonText;
    public final View textGradientView;
    public final View topLine;

    private SpeakHeaderSearchContainerBinding(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ImageView imageView2, ImageView imageView3, CardView cardView, DashedCircularProgressView dashedCircularProgressView, TextView textView, ImageView imageView4, TextView textView2, NestedScrollableHost nestedScrollableHost, RecyclerView recyclerView, GradientBorderView gradientBorderView, ImageView imageView5, ConstraintLayout constraintLayout4, TextView textView3, ImageView imageView6, SpeakHeaderAiContentSkeletonBinding speakHeaderAiContentSkeletonBinding, LinearLayout linearLayout, ImageView imageView7, TextView textView4, View view, View view2) {
        this.rootView = constraintLayout;
        this.clearTextButton = imageView;
        this.generatedAiContentClickableArea = constraintLayout2;
        this.generatedAiContentContainer = constraintLayout3;
        this.generatedAiContentGoalsStar = imageView2;
        this.generatedAiContentLogo = imageView3;
        this.generatedAiContentLogoContainer = cardView;
        this.generatedAiContentProgress = dashedCircularProgressView;
        this.generatedAiContentTitle = textView;
        this.generatedAiContentTypeIcon = imageView4;
        this.generatedAiContentTypeText = textView2;
        this.promptsContainer = nestedScrollableHost;
        this.promptsRecyclerView = recyclerView;
        this.searchBorder = gradientBorderView;
        this.searchGlow = imageView5;
        this.searchTextContainer = constraintLayout4;
        this.searchTextView = textView3;
        this.searchTypeIcon = imageView6;
        this.skeletonView = speakHeaderAiContentSkeletonBinding;
        this.startGeneratedAiContentButton = linearLayout;
        this.startGeneratedAiContentButtonLockIcon = imageView7;
        this.startGeneratedAiContentButtonText = textView4;
        this.textGradientView = view;
        this.topLine = view2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static SpeakHeaderSearchContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SpeakHeaderSearchContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.speak_header_search_container, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static SpeakHeaderSearchContainerBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        int i = R.id.clearTextButton;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.generatedAiContentClickableArea;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.generatedAiContentContainer;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout2 != null) {
                    i = R.id.generatedAiContentGoalsStar;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.generatedAiContentLogo;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView3 != null) {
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
                                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView4 != null) {
                                            i = R.id.generatedAiContentTypeText;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView2 != null) {
                                                i = R.id.promptsContainer;
                                                NestedScrollableHost nestedScrollableHost = (NestedScrollableHost) ViewBindings.findChildViewById(view, i);
                                                if (nestedScrollableHost != null) {
                                                    i = R.id.promptsRecyclerView;
                                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                    if (recyclerView != null) {
                                                        i = R.id.searchBorder;
                                                        GradientBorderView gradientBorderView = (GradientBorderView) ViewBindings.findChildViewById(view, i);
                                                        if (gradientBorderView != null) {
                                                            i = R.id.searchGlow;
                                                            ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                            if (imageView5 != null) {
                                                                i = R.id.searchTextContainer;
                                                                ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                if (constraintLayout3 != null) {
                                                                    i = R.id.searchTextView;
                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView3 != null) {
                                                                        i = R.id.searchTypeIcon;
                                                                        ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                        if (imageView6 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.skeletonView))) != null) {
                                                                            SpeakHeaderAiContentSkeletonBinding bind = SpeakHeaderAiContentSkeletonBinding.bind(findChildViewById);
                                                                            i = R.id.startGeneratedAiContentButton;
                                                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                            if (linearLayout != null) {
                                                                                i = R.id.startGeneratedAiContentButtonLockIcon;
                                                                                ImageView imageView7 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                if (imageView7 != null) {
                                                                                    i = R.id.startGeneratedAiContentButtonText;
                                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (textView4 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.textGradientView))) != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.topLine))) != null) {
                                                                                        return new SpeakHeaderSearchContainerBinding((ConstraintLayout) view, imageView, constraintLayout, constraintLayout2, imageView2, imageView3, cardView, dashedCircularProgressView, textView, imageView4, textView2, nestedScrollableHost, recyclerView, gradientBorderView, imageView5, constraintLayout3, textView3, imageView6, bind, linearLayout, imageView7, textView4, findChildViewById2, findChildViewById3);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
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
