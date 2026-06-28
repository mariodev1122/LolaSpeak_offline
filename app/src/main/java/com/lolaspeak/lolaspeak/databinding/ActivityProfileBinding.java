package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.UsersStreakComponent;
import com.lolaspeak.lolaspeak.modules.profile.components.ProfilePalmComponent;

/* loaded from: classes3.dex */
public final class ActivityProfileBinding implements ViewBinding {
    public final ProfilePalmComponent activityTime;
    public final ImageButton closeButton;
    public final NestedScrollView contentScrollView;
    public final ProfileHallOfFameContainerBinding hallOfFameContainer;
    public final ConstraintLayout headerContainer;
    public final ProfileLeaderboardButtonContainerBinding leaderboardButtonContainer;
    public final ProfileLeaderboardUserDataContainerBinding leaderboardUserDataContainer;
    public final FrameLayout loader;
    public final CircularProgressIndicator loaderProgress;
    public final ProfileLoginButtonBinding loginButton;
    private final FrameLayout rootView;
    public final ImageButton settingsButton;
    public final ProfileSocialContainerBinding socialContainer;
    public final Button subscriptionButton;
    public final LinearLayout subscriptionContainer;
    public final UsersStreakComponent usersStreak;
    public final ProfilePalmComponent wordsSpoken;

    private ActivityProfileBinding(FrameLayout frameLayout, ProfilePalmComponent profilePalmComponent, ImageButton imageButton, NestedScrollView nestedScrollView, ProfileHallOfFameContainerBinding profileHallOfFameContainerBinding, ConstraintLayout constraintLayout, ProfileLeaderboardButtonContainerBinding profileLeaderboardButtonContainerBinding, ProfileLeaderboardUserDataContainerBinding profileLeaderboardUserDataContainerBinding, FrameLayout frameLayout2, CircularProgressIndicator circularProgressIndicator, ProfileLoginButtonBinding profileLoginButtonBinding, ImageButton imageButton2, ProfileSocialContainerBinding profileSocialContainerBinding, Button button, LinearLayout linearLayout, UsersStreakComponent usersStreakComponent, ProfilePalmComponent profilePalmComponent2) {
        this.rootView = frameLayout;
        this.activityTime = profilePalmComponent;
        this.closeButton = imageButton;
        this.contentScrollView = nestedScrollView;
        this.hallOfFameContainer = profileHallOfFameContainerBinding;
        this.headerContainer = constraintLayout;
        this.leaderboardButtonContainer = profileLeaderboardButtonContainerBinding;
        this.leaderboardUserDataContainer = profileLeaderboardUserDataContainerBinding;
        this.loader = frameLayout2;
        this.loaderProgress = circularProgressIndicator;
        this.loginButton = profileLoginButtonBinding;
        this.settingsButton = imageButton2;
        this.socialContainer = profileSocialContainerBinding;
        this.subscriptionButton = button;
        this.subscriptionContainer = linearLayout;
        this.usersStreak = usersStreakComponent;
        this.wordsSpoken = profilePalmComponent2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ActivityProfileBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityProfileBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_profile, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityProfileBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        int i = R.id.activityTime;
        ProfilePalmComponent profilePalmComponent = (ProfilePalmComponent) ViewBindings.findChildViewById(view, i);
        if (profilePalmComponent != null) {
            i = R.id.closeButton;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.contentScrollView;
                NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                if (nestedScrollView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.hallOfFameContainer))) != null) {
                    ProfileHallOfFameContainerBinding bind = ProfileHallOfFameContainerBinding.bind(findChildViewById);
                    i = R.id.headerContainer;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.leaderboardButtonContainer))) != null) {
                        ProfileLeaderboardButtonContainerBinding bind2 = ProfileLeaderboardButtonContainerBinding.bind(findChildViewById2);
                        i = R.id.leaderboardUserDataContainer;
                        View findChildViewById5 = ViewBindings.findChildViewById(view, i);
                        if (findChildViewById5 != null) {
                            ProfileLeaderboardUserDataContainerBinding bind3 = ProfileLeaderboardUserDataContainerBinding.bind(findChildViewById5);
                            i = R.id.loader;
                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                            if (frameLayout != null) {
                                i = R.id.loaderProgress;
                                CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) ViewBindings.findChildViewById(view, i);
                                if (circularProgressIndicator != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.loginButton))) != null) {
                                    ProfileLoginButtonBinding bind4 = ProfileLoginButtonBinding.bind(findChildViewById3);
                                    i = R.id.settingsButton;
                                    ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                    if (imageButton2 != null && (findChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.socialContainer))) != null) {
                                        ProfileSocialContainerBinding bind5 = ProfileSocialContainerBinding.bind(findChildViewById4);
                                        i = R.id.subscriptionButton;
                                        Button button = (Button) ViewBindings.findChildViewById(view, i);
                                        if (button != null) {
                                            i = R.id.subscriptionContainer;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout != null) {
                                                i = R.id.usersStreak;
                                                UsersStreakComponent usersStreakComponent = (UsersStreakComponent) ViewBindings.findChildViewById(view, i);
                                                if (usersStreakComponent != null) {
                                                    i = R.id.wordsSpoken;
                                                    ProfilePalmComponent profilePalmComponent2 = (ProfilePalmComponent) ViewBindings.findChildViewById(view, i);
                                                    if (profilePalmComponent2 != null) {
                                                        return new ActivityProfileBinding((FrameLayout) view, profilePalmComponent, imageButton, nestedScrollView, bind, constraintLayout, bind2, bind3, frameLayout, circularProgressIndicator, bind4, imageButton2, bind5, button, linearLayout, usersStreakComponent, profilePalmComponent2);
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
