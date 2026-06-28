package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.CustomTabLayout;
import com.lolaspeak.lolaspeak.components.DashedCircularProgressView;
import com.lolaspeak.lolaspeak.components.GradientBorderView;

/* loaded from: classes3.dex */
public final class ActivityCustomPracticeBinding implements ViewBinding {
    public final ImageView clearTextButton;
    public final ImageButton closeButton;
    public final ConstraintLayout generatedAiContentClickableArea;
    public final ConstraintLayout generatedAiContentContainer;
    public final ImageView generatedAiContentGoalsStar;
    public final ImageView generatedAiContentLogo;
    public final CardView generatedAiContentLogoContainer;
    public final DashedCircularProgressView generatedAiContentProgress;
    public final TextView generatedAiContentTitle;
    public final ImageView generatedAiContentTypeIcon;
    public final TextView generatedAiContentTypeText;
    public final CardView headerContainer;
    public final ImageButton historyButton;
    public final TextView notFoundTextView;
    public final RecyclerView promptsRecyclerViewBottom;
    public final RecyclerView promptsRecyclerViewTop;
    private final ConstraintLayout rootView;
    public final GradientBorderView searchBorder;
    public final ImageView searchGlow;
    public final RecyclerView searchHistoryRecyclerView;
    public final ConstraintLayout searchTextContainer;
    public final EditText searchTextInput;
    public final ConstraintLayout searchTypeContainer;
    public final ImageView searchTypeIcon;
    public final CustomTabLayout searchTypeTabLayout;
    public final ImageView sendRequestButton;
    public final SpeakHeaderAiContentSkeletonBinding skeletonView;
    public final LinearLayout startGeneratedAiContentButton;
    public final ImageView startGeneratedAiContentButtonLockIcon;
    public final TextView startGeneratedAiContentButtonText;
    public final ConstraintLayout topButtonsContainer;
    public final ConstraintLayout topContentAndPromptsContainer;
    public final View topLine;

    private ActivityCustomPracticeBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageButton imageButton, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ImageView imageView2, ImageView imageView3, CardView cardView, DashedCircularProgressView dashedCircularProgressView, TextView textView, ImageView imageView4, TextView textView2, CardView cardView2, ImageButton imageButton2, TextView textView3, RecyclerView recyclerView, RecyclerView recyclerView2, GradientBorderView gradientBorderView, ImageView imageView5, RecyclerView recyclerView3, ConstraintLayout constraintLayout4, EditText editText, ConstraintLayout constraintLayout5, ImageView imageView6, CustomTabLayout customTabLayout, ImageView imageView7, SpeakHeaderAiContentSkeletonBinding speakHeaderAiContentSkeletonBinding, LinearLayout linearLayout, ImageView imageView8, TextView textView4, ConstraintLayout constraintLayout6, ConstraintLayout constraintLayout7, View view) {
        this.rootView = constraintLayout;
        this.clearTextButton = imageView;
        this.closeButton = imageButton;
        this.generatedAiContentClickableArea = constraintLayout2;
        this.generatedAiContentContainer = constraintLayout3;
        this.generatedAiContentGoalsStar = imageView2;
        this.generatedAiContentLogo = imageView3;
        this.generatedAiContentLogoContainer = cardView;
        this.generatedAiContentProgress = dashedCircularProgressView;
        this.generatedAiContentTitle = textView;
        this.generatedAiContentTypeIcon = imageView4;
        this.generatedAiContentTypeText = textView2;
        this.headerContainer = cardView2;
        this.historyButton = imageButton2;
        this.notFoundTextView = textView3;
        this.promptsRecyclerViewBottom = recyclerView;
        this.promptsRecyclerViewTop = recyclerView2;
        this.searchBorder = gradientBorderView;
        this.searchGlow = imageView5;
        this.searchHistoryRecyclerView = recyclerView3;
        this.searchTextContainer = constraintLayout4;
        this.searchTextInput = editText;
        this.searchTypeContainer = constraintLayout5;
        this.searchTypeIcon = imageView6;
        this.searchTypeTabLayout = customTabLayout;
        this.sendRequestButton = imageView7;
        this.skeletonView = speakHeaderAiContentSkeletonBinding;
        this.startGeneratedAiContentButton = linearLayout;
        this.startGeneratedAiContentButtonLockIcon = imageView8;
        this.startGeneratedAiContentButtonText = textView4;
        this.topButtonsContainer = constraintLayout6;
        this.topContentAndPromptsContainer = constraintLayout7;
        this.topLine = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityCustomPracticeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityCustomPracticeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_custom_practice, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityCustomPracticeBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.clearTextButton;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.closeButton;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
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
                                                    i = R.id.headerContainer;
                                                    CardView cardView2 = (CardView) ViewBindings.findChildViewById(view, i);
                                                    if (cardView2 != null) {
                                                        i = R.id.historyButton;
                                                        ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                        if (imageButton2 != null) {
                                                            i = R.id.notFoundTextView;
                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView3 != null) {
                                                                i = R.id.promptsRecyclerViewBottom;
                                                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                                if (recyclerView != null) {
                                                                    i = R.id.promptsRecyclerViewTop;
                                                                    RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                                    if (recyclerView2 != null) {
                                                                        i = R.id.searchBorder;
                                                                        GradientBorderView gradientBorderView = (GradientBorderView) ViewBindings.findChildViewById(view, i);
                                                                        if (gradientBorderView != null) {
                                                                            i = R.id.searchGlow;
                                                                            ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                            if (imageView5 != null) {
                                                                                i = R.id.searchHistoryRecyclerView;
                                                                                RecyclerView recyclerView3 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                                                if (recyclerView3 != null) {
                                                                                    i = R.id.searchTextContainer;
                                                                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                    if (constraintLayout3 != null) {
                                                                                        i = R.id.searchTextInput;
                                                                                        EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                                                                                        if (editText != null) {
                                                                                            i = R.id.searchTypeContainer;
                                                                                            ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                            if (constraintLayout4 != null) {
                                                                                                i = R.id.searchTypeIcon;
                                                                                                ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                                if (imageView6 != null) {
                                                                                                    i = R.id.searchTypeTabLayout;
                                                                                                    CustomTabLayout customTabLayout = (CustomTabLayout) ViewBindings.findChildViewById(view, i);
                                                                                                    if (customTabLayout != null) {
                                                                                                        i = R.id.sendRequestButton;
                                                                                                        ImageView imageView7 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                                        if (imageView7 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.skeletonView))) != null) {
                                                                                                            SpeakHeaderAiContentSkeletonBinding bind = SpeakHeaderAiContentSkeletonBinding.bind(findChildViewById);
                                                                                                            i = R.id.startGeneratedAiContentButton;
                                                                                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                            if (linearLayout != null) {
                                                                                                                i = R.id.startGeneratedAiContentButtonLockIcon;
                                                                                                                ImageView imageView8 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                                                if (imageView8 != null) {
                                                                                                                    i = R.id.startGeneratedAiContentButtonText;
                                                                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (textView4 != null) {
                                                                                                                        i = R.id.topButtonsContainer;
                                                                                                                        ConstraintLayout constraintLayout5 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (constraintLayout5 != null) {
                                                                                                                            i = R.id.topContentAndPromptsContainer;
                                                                                                                            ConstraintLayout constraintLayout6 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (constraintLayout6 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.topLine))) != null) {
                                                                                                                                return new ActivityCustomPracticeBinding((ConstraintLayout) view, imageView, imageButton, constraintLayout, constraintLayout2, imageView2, imageView3, cardView, dashedCircularProgressView, textView, imageView4, textView2, cardView2, imageButton2, textView3, recyclerView, recyclerView2, gradientBorderView, imageView5, recyclerView3, constraintLayout3, editText, constraintLayout4, imageView6, customTabLayout, imageView7, bind, linearLayout, imageView8, textView4, constraintLayout5, constraintLayout6, findChildViewById2);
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
