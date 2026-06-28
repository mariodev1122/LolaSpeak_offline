package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;
import com.lolaspeak.lolaspeak.components.GradientProgress;

/* loaded from: classes3.dex */
public final class UsersStreakComponentBinding implements ViewBinding {
    public final RecyclerView activityDaysRecyclerView;
    public final BitmapShaderTextView challengeStartedTextView;
    public final FrameLayout challengeStreaksDaysContainerBack;
    public final FrameLayout challengeStreaksDaysContainerFront;
    public final GradientProgress challengeStreaksProgressView;
    public final LinearLayout chooseIconButton;
    public final TextView daysOnStreak;
    public final TextView daysOnStreakTitle;
    public final ImageView flameIcon;
    public final LinearLayout freezeContainer;
    public final TextView freezeTextView;
    public final ImageView iconImageView;
    public final View progressBackgroundView;
    private final LinearLayout rootView;
    public final LinearLayout shareStreakButtonCenter;
    public final ImageView shareStreakButtonTop;
    public final TextView streakDaysChallengeText;

    private UsersStreakComponentBinding(LinearLayout linearLayout, RecyclerView recyclerView, BitmapShaderTextView bitmapShaderTextView, FrameLayout frameLayout, FrameLayout frameLayout2, GradientProgress gradientProgress, LinearLayout linearLayout2, TextView textView, TextView textView2, ImageView imageView, LinearLayout linearLayout3, TextView textView3, ImageView imageView2, View view, LinearLayout linearLayout4, ImageView imageView3, TextView textView4) {
        this.rootView = linearLayout;
        this.activityDaysRecyclerView = recyclerView;
        this.challengeStartedTextView = bitmapShaderTextView;
        this.challengeStreaksDaysContainerBack = frameLayout;
        this.challengeStreaksDaysContainerFront = frameLayout2;
        this.challengeStreaksProgressView = gradientProgress;
        this.chooseIconButton = linearLayout2;
        this.daysOnStreak = textView;
        this.daysOnStreakTitle = textView2;
        this.flameIcon = imageView;
        this.freezeContainer = linearLayout3;
        this.freezeTextView = textView3;
        this.iconImageView = imageView2;
        this.progressBackgroundView = view;
        this.shareStreakButtonCenter = linearLayout4;
        this.shareStreakButtonTop = imageView3;
        this.streakDaysChallengeText = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UsersStreakComponentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UsersStreakComponentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.users_streak_component, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UsersStreakComponentBinding bind(View view) {
        View findChildViewById;
        int i = R.id.activityDaysRecyclerView;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null) {
            i = R.id.challengeStartedTextView;
            BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
            if (bitmapShaderTextView != null) {
                i = R.id.challengeStreaksDaysContainerBack;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.challengeStreaksDaysContainerFront;
                    FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout2 != null) {
                        i = R.id.challengeStreaksProgressView;
                        GradientProgress gradientProgress = (GradientProgress) ViewBindings.findChildViewById(view, i);
                        if (gradientProgress != null) {
                            i = R.id.chooseIconButton;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout != null) {
                                i = R.id.daysOnStreak;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R.id.daysOnStreakTitle;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R.id.flameIcon;
                                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView != null) {
                                            i = R.id.freezeContainer;
                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout2 != null) {
                                                i = R.id.freezeTextView;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView3 != null) {
                                                    i = R.id.iconImageView;
                                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                    if (imageView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.progressBackgroundView))) != null) {
                                                        i = R.id.shareStreakButtonCenter;
                                                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                        if (linearLayout3 != null) {
                                                            i = R.id.shareStreakButtonTop;
                                                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                            if (imageView3 != null) {
                                                                i = R.id.streakDaysChallengeText;
                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView4 != null) {
                                                                    return new UsersStreakComponentBinding((LinearLayout) view, recyclerView, bitmapShaderTextView, frameLayout, frameLayout2, gradientProgress, linearLayout, textView, textView2, imageView, linearLayout2, textView3, imageView2, findChildViewById, linearLayout3, imageView3, textView4);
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
