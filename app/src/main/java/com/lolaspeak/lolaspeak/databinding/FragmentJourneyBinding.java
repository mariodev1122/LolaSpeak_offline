package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.GradientBorderView;
import com.lolaspeak.lolaspeak.modules.main.components.GiftBadge;
import com.lolaspeak.lolaspeak.modules.main.components.PaywallBadge;

/* loaded from: classes3.dex */
public final class FragmentJourneyBinding implements ViewBinding {
    public final FrameLayout badgesContainer;
    public final GiftBadge giftBadge;
    public final LinearLayout headerContainer;
    public final RecyclerView journeyItemsRecyclerView;
    public final LinearLayout leaderboardButton;
    public final GradientBorderView leaderboardButtonBorder;
    public final ImageView leaderboardButtonIcon;
    public final View leaderboardButtonIndicator;
    public final TextView leaderboardButtonTitle;
    public final TextView leaderboardButtonXpLabel;
    public final EdgeToEdgeConstraintLayout loader;
    public final CircularProgressIndicator loaderProgress;
    public final PaywallBadge paywallBadge;
    public final ImageButton profileButton;
    private final ConstraintLayout rootView;
    public final ImageView sectionGlowViewBack;
    public final ImageView sectionGlowViewFront;
    public final TextView sectionNameTextNew;
    public final TextView sectionNameTextOld;
    public final TextView sectionNumberTextOld;
    public final TextView sectionsButton;
    public final LinearLayout streakButton;
    public final ImageView streakButtonIcon;
    public final TextView streakButtonText;

    private FragmentJourneyBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, GiftBadge giftBadge, LinearLayout linearLayout, RecyclerView recyclerView, LinearLayout linearLayout2, GradientBorderView gradientBorderView, ImageView imageView, View view, TextView textView, TextView textView2, EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, CircularProgressIndicator circularProgressIndicator, PaywallBadge paywallBadge, ImageButton imageButton, ImageView imageView2, ImageView imageView3, TextView textView3, TextView textView4, TextView textView5, TextView textView6, LinearLayout linearLayout3, ImageView imageView4, TextView textView7) {
        this.rootView = constraintLayout;
        this.badgesContainer = frameLayout;
        this.giftBadge = giftBadge;
        this.headerContainer = linearLayout;
        this.journeyItemsRecyclerView = recyclerView;
        this.leaderboardButton = linearLayout2;
        this.leaderboardButtonBorder = gradientBorderView;
        this.leaderboardButtonIcon = imageView;
        this.leaderboardButtonIndicator = view;
        this.leaderboardButtonTitle = textView;
        this.leaderboardButtonXpLabel = textView2;
        this.loader = edgeToEdgeConstraintLayout;
        this.loaderProgress = circularProgressIndicator;
        this.paywallBadge = paywallBadge;
        this.profileButton = imageButton;
        this.sectionGlowViewBack = imageView2;
        this.sectionGlowViewFront = imageView3;
        this.sectionNameTextNew = textView3;
        this.sectionNameTextOld = textView4;
        this.sectionNumberTextOld = textView5;
        this.sectionsButton = textView6;
        this.streakButton = linearLayout3;
        this.streakButtonIcon = imageView4;
        this.streakButtonText = textView7;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentJourneyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentJourneyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_journey, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentJourneyBinding bind(View view) {
        View findChildViewById;
        int i = R.id.badgesContainer;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R.id.giftBadge;
            GiftBadge giftBadge = (GiftBadge) ViewBindings.findChildViewById(view, i);
            if (giftBadge != null) {
                i = R.id.headerContainer;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.journeyItemsRecyclerView;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                    if (recyclerView != null) {
                        i = R.id.leaderboardButton;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout2 != null) {
                            i = R.id.leaderboardButtonBorder;
                            GradientBorderView gradientBorderView = (GradientBorderView) ViewBindings.findChildViewById(view, i);
                            if (gradientBorderView != null) {
                                i = R.id.leaderboardButtonIcon;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.leaderboardButtonIndicator))) != null) {
                                    i = R.id.leaderboardButtonTitle;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView != null) {
                                        i = R.id.leaderboardButtonXpLabel;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView2 != null) {
                                            i = R.id.loader;
                                            EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout = (EdgeToEdgeConstraintLayout) ViewBindings.findChildViewById(view, i);
                                            if (edgeToEdgeConstraintLayout != null) {
                                                i = R.id.loaderProgress;
                                                CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) ViewBindings.findChildViewById(view, i);
                                                if (circularProgressIndicator != null) {
                                                    i = R.id.paywallBadge;
                                                    PaywallBadge paywallBadge = (PaywallBadge) ViewBindings.findChildViewById(view, i);
                                                    if (paywallBadge != null) {
                                                        i = R.id.profileButton;
                                                        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                        if (imageButton != null) {
                                                            i = R.id.sectionGlowViewBack;
                                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                            if (imageView2 != null) {
                                                                i = R.id.sectionGlowViewFront;
                                                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                if (imageView3 != null) {
                                                                    i = R.id.sectionNameTextNew;
                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView3 != null) {
                                                                        i = R.id.sectionNameTextOld;
                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView4 != null) {
                                                                            i = R.id.sectionNumberTextOld;
                                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView5 != null) {
                                                                                i = R.id.sectionsButton;
                                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView6 != null) {
                                                                                    i = R.id.streakButton;
                                                                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                    if (linearLayout3 != null) {
                                                                                        i = R.id.streakButtonIcon;
                                                                                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                        if (imageView4 != null) {
                                                                                            i = R.id.streakButtonText;
                                                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                            if (textView7 != null) {
                                                                                                return new FragmentJourneyBinding((ConstraintLayout) view, frameLayout, giftBadge, linearLayout, recyclerView, linearLayout2, gradientBorderView, imageView, findChildViewById, textView, textView2, edgeToEdgeConstraintLayout, circularProgressIndicator, paywallBadge, imageButton, imageView2, imageView3, textView3, textView4, textView5, textView6, linearLayout3, imageView4, textView7);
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
