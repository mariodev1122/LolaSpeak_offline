package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;
import com.lolaspeak.lolaspeak.components.StaticViewPager;

/* loaded from: classes3.dex */
public final class ActivityLeaderboardUserBinding implements ViewBinding {
    public final ImageView avatarImage;
    public final ConstraintLayout avatarUpdateButton;
    public final ImageButton editBackButton;
    public final ImageButton editCloseButton;
    public final Button editContinueButton;
    public final TextView editTitleLabel;
    public final TextView generateAvatarText;
    public final TextView generateUsernameText;
    public final ImageButton invitationCloseButton;
    public final Button invitationNextButton;
    public final TextView invitationNoThanks;
    public final BitmapShaderTextView invitationTitle;
    public final StaticViewPager mainPager;
    private final StaticViewPager rootView;
    public final TextView usernameTextView;
    public final ConstraintLayout usernameUpdateButton;

    private ActivityLeaderboardUserBinding(StaticViewPager staticViewPager, ImageView imageView, ConstraintLayout constraintLayout, ImageButton imageButton, ImageButton imageButton2, Button button, TextView textView, TextView textView2, TextView textView3, ImageButton imageButton3, Button button2, TextView textView4, BitmapShaderTextView bitmapShaderTextView, StaticViewPager staticViewPager2, TextView textView5, ConstraintLayout constraintLayout2) {
        this.rootView = staticViewPager;
        this.avatarImage = imageView;
        this.avatarUpdateButton = constraintLayout;
        this.editBackButton = imageButton;
        this.editCloseButton = imageButton2;
        this.editContinueButton = button;
        this.editTitleLabel = textView;
        this.generateAvatarText = textView2;
        this.generateUsernameText = textView3;
        this.invitationCloseButton = imageButton3;
        this.invitationNextButton = button2;
        this.invitationNoThanks = textView4;
        this.invitationTitle = bitmapShaderTextView;
        this.mainPager = staticViewPager2;
        this.usernameTextView = textView5;
        this.usernameUpdateButton = constraintLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public StaticViewPager getRoot() {
        return this.rootView;
    }

    public static ActivityLeaderboardUserBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityLeaderboardUserBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_leaderboard_user, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityLeaderboardUserBinding bind(View view) {
        int i = R.id.avatarImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.avatarUpdateButton;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.editBackButton;
                ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton != null) {
                    i = R.id.editCloseButton;
                    ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                    if (imageButton2 != null) {
                        i = R.id.editContinueButton;
                        Button button = (Button) ViewBindings.findChildViewById(view, i);
                        if (button != null) {
                            i = R.id.editTitleLabel;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.generateAvatarText;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    i = R.id.generateUsernameText;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.invitationCloseButton;
                                        ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                        if (imageButton3 != null) {
                                            i = R.id.invitationNextButton;
                                            Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                                            if (button2 != null) {
                                                i = R.id.invitationNoThanks;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView4 != null) {
                                                    i = R.id.invitationTitle;
                                                    BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                                                    if (bitmapShaderTextView != null) {
                                                        StaticViewPager staticViewPager = (StaticViewPager) view;
                                                        i = R.id.usernameTextView;
                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView5 != null) {
                                                            i = R.id.usernameUpdateButton;
                                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                            if (constraintLayout2 != null) {
                                                                return new ActivityLeaderboardUserBinding(staticViewPager, imageView, constraintLayout, imageButton, imageButton2, button, textView, textView2, textView3, imageButton3, button2, textView4, bitmapShaderTextView, staticViewPager, textView5, constraintLayout2);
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
