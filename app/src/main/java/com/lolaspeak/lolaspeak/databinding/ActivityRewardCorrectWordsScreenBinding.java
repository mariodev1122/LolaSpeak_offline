package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.OscarProgressComponent;
import com.lolaspeak.lolaspeak.components.OscarReflectionProgressComponent;
import com.lolaspeak.lolaspeak.components.RewardProgress;

/* loaded from: classes3.dex */
public final class ActivityRewardCorrectWordsScreenBinding implements ViewBinding {
    public final VideoView congratulationVideoView;
    public final ImageButton correctWordsContinueArrow;
    public final TextView description;
    public final VideoView negativeVideoView;
    public final OscarProgressComponent oscarProgress;
    public final RewardProgress progressBar;
    public final OscarReflectionProgressComponent reflectionProgressComponent;
    private final EdgeToEdgeConstraintLayout rootView;
    public final TextView titleLabel;
    public final VideoView videoView;

    private ActivityRewardCorrectWordsScreenBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, VideoView videoView, ImageButton imageButton, TextView textView, VideoView videoView2, OscarProgressComponent oscarProgressComponent, RewardProgress rewardProgress, OscarReflectionProgressComponent oscarReflectionProgressComponent, TextView textView2, VideoView videoView3) {
        this.rootView = edgeToEdgeConstraintLayout;
        this.congratulationVideoView = videoView;
        this.correctWordsContinueArrow = imageButton;
        this.description = textView;
        this.negativeVideoView = videoView2;
        this.oscarProgress = oscarProgressComponent;
        this.progressBar = rewardProgress;
        this.reflectionProgressComponent = oscarReflectionProgressComponent;
        this.titleLabel = textView2;
        this.videoView = videoView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityRewardCorrectWordsScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityRewardCorrectWordsScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_reward_correct_words_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityRewardCorrectWordsScreenBinding bind(View view) {
        int i = R.id.congratulationVideoView;
        VideoView videoView = (VideoView) ViewBindings.findChildViewById(view, i);
        if (videoView != null) {
            i = R.id.correctWordsContinueArrow;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.description;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.negativeVideoView;
                    VideoView videoView2 = (VideoView) ViewBindings.findChildViewById(view, i);
                    if (videoView2 != null) {
                        i = R.id.oscarProgress;
                        OscarProgressComponent oscarProgressComponent = (OscarProgressComponent) ViewBindings.findChildViewById(view, i);
                        if (oscarProgressComponent != null) {
                            i = R.id.progressBar;
                            RewardProgress rewardProgress = (RewardProgress) ViewBindings.findChildViewById(view, i);
                            if (rewardProgress != null) {
                                i = R.id.reflectionProgressComponent;
                                OscarReflectionProgressComponent oscarReflectionProgressComponent = (OscarReflectionProgressComponent) ViewBindings.findChildViewById(view, i);
                                if (oscarReflectionProgressComponent != null) {
                                    i = R.id.titleLabel;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R.id.videoView;
                                        VideoView videoView3 = (VideoView) ViewBindings.findChildViewById(view, i);
                                        if (videoView3 != null) {
                                            return new ActivityRewardCorrectWordsScreenBinding((EdgeToEdgeConstraintLayout) view, videoView, imageButton, textView, videoView2, oscarProgressComponent, rewardProgress, oscarReflectionProgressComponent, textView2, videoView3);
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
