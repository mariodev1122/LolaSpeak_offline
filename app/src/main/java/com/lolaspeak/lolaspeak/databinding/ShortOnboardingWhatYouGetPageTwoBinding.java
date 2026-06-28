package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class ShortOnboardingWhatYouGetPageTwoBinding implements ViewBinding {
    private final LinearLayout rootView;

    private ShortOnboardingWhatYouGetPageTwoBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ShortOnboardingWhatYouGetPageTwoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ShortOnboardingWhatYouGetPageTwoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.short_onboarding_what_you_get_page_two, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ShortOnboardingWhatYouGetPageTwoBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new ShortOnboardingWhatYouGetPageTwoBinding((LinearLayout) view);
    }
}
