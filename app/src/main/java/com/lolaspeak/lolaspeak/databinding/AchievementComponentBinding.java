package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;

/* loaded from: classes3.dex */
public final class AchievementComponentBinding implements ViewBinding {
    public final TextView achievementKindText;
    public final BitmapShaderTextView achievementLevelText;
    public final ImageView achievementLogo;
    public final TextView achievementResultText;
    public final TextView awardEarnedText;
    public final TextView congratulationsSubtitle;
    public final BitmapShaderTextView congratulationsText;
    public final ImageView courseLogo;
    public final ConstraintLayout palmContainer;
    public final LinearLayout palmContentContainer;
    public final ImageView palmLeft;
    public final ImageView palmRight;
    private final View rootView;
    public final LinearLayout shareAchievementButton;
    public final ImageView starImage;
    public final LinearLayout titleContainer;

    private AchievementComponentBinding(View view, TextView textView, BitmapShaderTextView bitmapShaderTextView, ImageView imageView, TextView textView2, TextView textView3, TextView textView4, BitmapShaderTextView bitmapShaderTextView2, ImageView imageView2, ConstraintLayout constraintLayout, LinearLayout linearLayout, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout2, ImageView imageView5, LinearLayout linearLayout3) {
        this.rootView = view;
        this.achievementKindText = textView;
        this.achievementLevelText = bitmapShaderTextView;
        this.achievementLogo = imageView;
        this.achievementResultText = textView2;
        this.awardEarnedText = textView3;
        this.congratulationsSubtitle = textView4;
        this.congratulationsText = bitmapShaderTextView2;
        this.courseLogo = imageView2;
        this.palmContainer = constraintLayout;
        this.palmContentContainer = linearLayout;
        this.palmLeft = imageView3;
        this.palmRight = imageView4;
        this.shareAchievementButton = linearLayout2;
        this.starImage = imageView5;
        this.titleContainer = linearLayout3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static AchievementComponentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.achievement_component, viewGroup);
        return bind(viewGroup);
    }

    public static AchievementComponentBinding bind(View view) {
        int i = R.id.achievementKindText;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.achievementLevelText;
            BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
            if (bitmapShaderTextView != null) {
                i = R.id.achievementLogo;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.achievementResultText;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.awardEarnedText;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            i = R.id.congratulationsSubtitle;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView4 != null) {
                                i = R.id.congratulationsText;
                                BitmapShaderTextView bitmapShaderTextView2 = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                                if (bitmapShaderTextView2 != null) {
                                    i = R.id.courseLogo;
                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView2 != null) {
                                        i = R.id.palmContainer;
                                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                        if (constraintLayout != null) {
                                            i = R.id.palmContentContainer;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout != null) {
                                                i = R.id.palmLeft;
                                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                if (imageView3 != null) {
                                                    i = R.id.palmRight;
                                                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                    if (imageView4 != null) {
                                                        i = R.id.shareAchievementButton;
                                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                        if (linearLayout2 != null) {
                                                            i = R.id.starImage;
                                                            ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                            if (imageView5 != null) {
                                                                i = R.id.titleContainer;
                                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                if (linearLayout3 != null) {
                                                                    return new AchievementComponentBinding(view, textView, bitmapShaderTextView, imageView, textView2, textView3, textView4, bitmapShaderTextView2, imageView2, constraintLayout, linearLayout, imageView3, imageView4, linearLayout2, imageView5, linearLayout3);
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
