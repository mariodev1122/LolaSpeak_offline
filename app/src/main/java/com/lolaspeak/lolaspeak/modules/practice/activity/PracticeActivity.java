package com.lolaspeak.lolaspeak.modules.practice.activity;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.BlurMaskFilter;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.MaskFilterSpan;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bumptech.glide.Glide;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.ModalTextTooltip;
import com.lolaspeak.lolaspeak.components.ModeChooserComponent;
import com.lolaspeak.lolaspeak.components.PracticeCounterComponent;
import com.lolaspeak.lolaspeak.databinding.ActivityPracticeBinding;
import com.lolaspeak.lolaspeak.databinding.MenuCloseDialogBinding;
import com.lolaspeak.lolaspeak.databinding.MenuEpisodeSettingBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.listeners.WizardAnimationListener;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.practice.PracticeConfiguration;
import com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState;
import com.lolaspeak.lolaspeak.modules.practice.router.PracticeRouterInput;
import com.lolaspeak.lolaspeak.modules.practice.services.AudioService;
import com.lolaspeak.lolaspeak.modules.practice.services.AudioServiceInput;
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService;
import com.lolaspeak.lolaspeak.modules.practice.services.TitleState;
import com.lolaspeak.lolaspeak.modules.practice.services.UIService;
import com.lolaspeak.lolaspeak.modules.practice.services.UIServiceInput;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult;
import com.skydoves.balloon.BalloonAlign;
import io.sentry.protocol.SentryStackFrame;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import rm.com.audiowave.OnProgressListener;

/* loaded from: classes5.dex */
public class PracticeActivity extends LocalizedActivity implements PracticeActivityInput, MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnInfoListener {
    public static final String ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA";
    public static final String EPISODE_ID_EXTRA = "EPISODE_ID_EXTRA";
    public static final String EPISODE_QUALITY_EXTRA = "EPISODE_QUALITY_EXTRA";
    public static final String IMPROVE_EPISODES_PRONUNCIATION_EXTRA = "IMPROVE_EPISODES_PRONUNCIATION_EXTRA";
    public static final String NON_PAUSE_MODE_EXTRA = "NON_PAUSE_MODE_EXTRA";
    public static final String UNIT_ID_EXTRA = "UNIT_ID_EXTRA";
    public static final String USE_READ_AND_SPEAK_MODE_EXTRA = "USE_READ_AND_SPEAK_MODE_EXTRA";
    private AudioServiceInput audioService;
    private ActivityPracticeBinding binding;
    private ValueAnimator blurAnimator;
    private AlertDialog closeAlertDialog;
    private MediaPlayer congratulateSound;
    private PracticeInteractorInput interactor;
    private MediaPlayer mediaPlayer;
    private Runnable progressUpdateRunnable;
    private PracticeRouterInput router;
    private AlertDialog settingAlertDialog;
    private UIServiceInput uiService;
    private Handler progressUpdateHandler = new Handler();
    private final int progressUpdateInterval = 40;
    private String lastText = "";
    private float rate = 1.0f;
    private boolean speakAnimate = false;
    private boolean destroyed = false;
    private boolean readyToPlay = false;
    private TextToSpeech textToSpeech = null;
    private final ActivityResultLauncher<Intent> rewardResultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda0
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            PracticeActivity.this.m1139xf3038c63((ActivityResult) obj);
        }
    });
    private boolean favoritesOpen = false;
    private boolean favoritesJustClosed = false;
    private final ActivityResultLauncher<Intent> wordsCollectionSelectorLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda11
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            PracticeActivity.this.m1140x8f7188c2((ActivityResult) obj);
        }
    });
    private final ActivityResultLauncher<Intent> favoritesResultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda22
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            PracticeActivity.this.m1141x2bdf8521((ActivityResult) obj);
        }
    });

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        return false;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        return false;
    }

    /* renamed from: lambda$new$0$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1139xf3038c63(ActivityResult activityResult) {
        Intent data = activityResult.getData();
        if (activityResult.getResultCode() == -1 && data != null) {
            if (data.getBooleanExtra("TRY_AGAIN_EXTRA", false)) {
                this.interactor.requestRepeat();
                return;
            } else {
                this.interactor.backToEpisodeInfo();
                return;
            }
        }
        this.interactor.backToEpisodeInfo();
    }

    /* renamed from: lambda$new$1$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1140x8f7188c2(ActivityResult activityResult) {
        Intent data = activityResult.getData();
        if (activityResult.getResultCode() == -1 && data != null) {
            int intExtra = data.getIntExtra("WORDS_USER_PACK_ID_EXTRA", 0);
            WordsCollectionKind wordsCollectionKind = (WordsCollectionKind) data.getSerializableExtra("WORDS_COLLECTION_KIND_EXTRA");
            if (wordsCollectionKind != null) {
                this.interactor.requestAddToFavorites(wordsCollectionKind, intExtra);
                return;
            }
            return;
        }
        this.favoritesJustClosed = true;
        this.favoritesOpen = false;
    }

    /* renamed from: lambda$new$2$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1141x2bdf8521(ActivityResult activityResult) {
        this.favoritesJustClosed = true;
        this.favoritesOpen = false;
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityPracticeBinding inflate = ActivityPracticeBinding.inflate(getLayoutInflater());
        this.binding = inflate;
        setContentView(inflate.getRoot());
        getWindow().addFlags(128);
        PracticeConfiguration.INSTANCE.configure(this);
        configureView();
        this.interactor.initialize();
    }

    private void configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(this.binding.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda33
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return PracticeActivity.this.m1128x94cadb15(view, windowInsetsCompat);
            }
        });
        this.progressUpdateHandler = new Handler(Looper.getMainLooper());
        this.textToSpeech = new TextToSpeech(this, new TextToSpeech.OnInitListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda2
            @Override // android.speech.tts.TextToSpeech.OnInitListener
            public final void onInit(int i) {
                PracticeActivity.this.m1129x3138d774(i);
            }
        });
        this.binding.favoritesButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeActivity.this.m1130xcda6d3d3(view);
            }
        });
        this.binding.subtitleView.setWordClickListener(new Function2() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PracticeActivity.this.m1131x6a14d032((String) obj, (Integer) obj2);
            }
        });
        this.binding.modeChooserButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeActivity.this.m1132x682cc91(view);
            }
        });
        this.binding.audioWavePlayAnimation.setAnimation("playbutton.json");
        this.binding.audioWavePlayAnimation.setRepeatMode(1);
        this.binding.audioWavePlayAnimation.setRepeatCount(-1);
        this.binding.audioWavePlayAnimation.playAnimation();
        this.uiService = new UIService(this.binding);
        setPlayerListeners();
        configureVideo();
        setModeButtonsListeners();
        animationScaleUp();
        this.binding.micAnimation.setAnimation("DancingDots.json");
        this.binding.micAnimation.setRepeatMode(1);
        this.binding.micAnimation.setRepeatCount(-1);
        this.binding.micAnimation.addAnimatorListener(new Animator.AnimatorListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (PracticeActivity.this.speakAnimate) {
                    PracticeActivity.this.binding.micAnimation.setAnimation("Amplitude.json");
                } else {
                    PracticeActivity.this.binding.micAnimation.setAnimation("DancingDots.json");
                }
                PracticeActivity.this.binding.micAnimation.playAnimation();
            }
        });
        this.binding.micAnimation.playAnimation();
        this.binding.pressToSpeakWizardText.setText(getResources().getString(R.string.wizard_practice_press_and_speak, "Hey!"));
        this.binding.subtitlesSettingsWizardAnimation.addAnimatorListener(new WizardAnimationListener(this.binding.subtitlesSettingsWizardText));
        this.binding.audioWaveIndicator.setOnProgressListener(new OnProgressListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity.2
            @Override // rm.com.audiowave.OnProgressListener
            public void onProgressChanged(float f, boolean z) {
            }

            @Override // rm.com.audiowave.OnProgressListener
            public void onStartTracking(float f) {
            }

            @Override // rm.com.audiowave.OnProgressListener
            public void onStopTracking(float f) {
                PracticeActivity.this.audioService.seekToPercent(f);
            }
        });
        this.binding.playAudioButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeActivity.this.m1133xa2f0c8f0(view);
            }
        });
        this.binding.audioWavePlayAnimation.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeActivity.this.m1134x3f5ec54f(view);
            }
        });
        this.binding.audioWaveButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeActivity.this.m1118x87cf83bd(view);
            }
        });
        this.binding.videoView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeActivity.this.m1119x243d801c(view);
            }
        });
        this.binding.micButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeActivity.this.m1120xc0ab7c7b(view);
            }
        });
        this.binding.rewindBack.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda36
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeActivity.this.m1121x5d1978da(view);
            }
        });
        this.binding.rewindForward.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda37
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeActivity.this.m1122xf9877539(view);
            }
        });
        this.binding.speedButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda38
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeActivity.this.m1123x95f57198(view);
            }
        });
        this.binding.settingButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda39
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeActivity.this.m1124x32636df7(view);
            }
        });
        this.binding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda40
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeActivity.this.m1125xced16a56(view);
            }
        });
        this.binding.subtitleView.setShadowLayer(20, 0.0f, 0.0f, 0);
        this.binding.wizardClose.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda41
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeActivity.this.m1126x6b3f66b5(view);
            }
        });
        this.binding.wizardSpeed.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeActivity.this.m1127x7ad6314(view);
            }
        });
        Glide.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.fire_animation)).into(this.binding.fire);
    }

    /* renamed from: lambda$configureView$3$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ WindowInsetsCompat m1128x94cadb15(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        updateTopMargin(this.binding.settingButton, insets.top + UIHelper.dip2px(this, 24.0f));
        updateTopMargin(this.binding.closeButton, insets.top + UIHelper.dip2px(this, 24.0f));
        updateTopMargin(this.binding.wizardClose, insets.top + UIHelper.dip2px(this, 24.0f));
        updateBottomMargin(this.binding.rewindBack, insets.bottom + UIHelper.dip2px(this, 8.0f));
        updateBottomMargin(this.binding.rewindForward, insets.bottom + UIHelper.dip2px(this, 8.0f));
        updateBottomMargin(this.binding.pressToSpeakWizardAnimation, insets.bottom + UIHelper.dip2px(this, 110.0f));
        updateBottomMargin(this.binding.wizardSpeed, insets.bottom + UIHelper.dip2px(this, 60.0f));
        this.binding.modeChooser.setPaddingBottom(insets.bottom);
        return windowInsetsCompat;
    }

    /* renamed from: lambda$configureView$4$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1129x3138d774(int i) {
        TextToSpeech textToSpeech;
        if (i == -1 || (textToSpeech = this.textToSpeech) == null) {
            return;
        }
        textToSpeech.setLanguage(Locale.US);
    }

    /* renamed from: lambda$configureView$5$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1130xcda6d3d3(View view) {
        this.interactor.requestWordsCollectionSelector();
    }

    /* renamed from: lambda$configureView$6$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ Unit m1131x6a14d032(String str, Integer num) {
        this.interactor.onWordClicked(str);
        return Unit.INSTANCE;
    }

    /* renamed from: lambda$configureView$7$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1132x682cc91(View view) {
        this.interactor.requestPause();
        this.binding.modeChooser.setVisibility(0);
        this.interactor.notifyModeSettingOpened();
    }

    /* renamed from: lambda$configureView$8$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1133xa2f0c8f0(View view) {
        AudioServiceInput audioServiceInput = this.audioService;
        if (audioServiceInput == null || audioServiceInput.isPlaying()) {
            return;
        }
        this.interactor.requestPlayAudio();
    }

    /* renamed from: lambda$configureView$9$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1134x3f5ec54f(View view) {
        AudioServiceInput audioServiceInput = this.audioService;
        if (audioServiceInput != null) {
            if (audioServiceInput.isPlaying()) {
                this.interactor.requestPauseAudio();
            } else {
                this.interactor.requestPlayAudio();
            }
        }
    }

    /* renamed from: lambda$configureView$10$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1118x87cf83bd(View view) {
        AudioServiceInput audioServiceInput = this.audioService;
        if (audioServiceInput != null) {
            if (audioServiceInput.isPlaying()) {
                this.interactor.requestPauseAudio();
            } else {
                this.interactor.requestPlayAudio();
            }
        }
    }

    /* renamed from: lambda$configureView$11$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1119x243d801c(View view) {
        if (this.binding.videoView.isPlaying()) {
            this.interactor.requestPause();
        } else {
            this.interactor.requestPlay();
        }
    }

    /* renamed from: lambda$configureView$12$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1120xc0ab7c7b(View view) {
        if (this.audioService.isPlaying()) {
            this.interactor.requestPauseAudio();
        }
        ViewExtKt.performHapticFeedback(this.binding.micButton);
        this.interactor.requestRecognition();
    }

    /* renamed from: lambda$configureView$13$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1121x5d1978da(View view) {
        this.interactor.requestRewindBackward();
    }

    /* renamed from: lambda$configureView$14$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1122xf9877539(View view) {
        this.interactor.requestRewindForward();
    }

    /* renamed from: lambda$configureView$15$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1123x95f57198(View view) {
        this.interactor.requestUpdateSpeed();
    }

    /* renamed from: lambda$configureView$16$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1124x32636df7(View view) {
        this.interactor.requestToggleSettingMenu();
    }

    /* renamed from: lambda$configureView$17$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1125xced16a56(View view) {
        this.interactor.requestToggleCloseMenu();
    }

    /* renamed from: lambda$configureView$18$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1126x6b3f66b5(View view) {
        this.interactor.requestWizardClose();
    }

    /* renamed from: lambda$configureView$19$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1127x7ad6314(View view) {
        this.interactor.requestWizardSlowSpeed();
    }

    private void updateTopMargin(View view, int i) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        view.setLayoutParams(layoutParams);
    }

    private void updateBottomMargin(View view, int i) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
        layoutParams.bottomMargin = i;
        view.setLayoutParams(layoutParams);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void textToSpeech(String str) {
        TextToSpeech textToSpeech = this.textToSpeech;
        if (textToSpeech != null) {
            textToSpeech.speak(str, 0, null, UUID.randomUUID().toString());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void setTextToSpeechEnabled(Boolean bool) {
        this.binding.subtitleView.setEnabled(bool.booleanValue());
    }

    private void destroyAudio() {
        if (this.audioService == null) {
            return;
        }
        this.binding.audioWaveButton.setVisibility(8);
        this.binding.audioWavePlayAnimation.setVisibility(0);
        this.audioService.stop();
    }

    private void setPlayerListeners() {
        this.binding.videoView.setOnErrorListener(this);
        this.binding.videoView.setOnPreparedListener(this);
        this.binding.videoView.setOnCompletionListener(this);
        this.binding.videoView.setOnInfoListener(this);
    }

    private void configureVideo() {
        this.progressUpdateRunnable = new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda26
            @Override // java.lang.Runnable
            public final void run() {
                PracticeActivity.this.m1117x74c22b62();
            }
        };
    }

    /* renamed from: lambda$configureVideo$20$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1117x74c22b62() {
        if (this.destroyed) {
            this.progressUpdateHandler.removeCallbacks(this.progressUpdateRunnable);
            return;
        }
        if (this.binding.videoView.isPlaying()) {
            this.interactor.setVideoProgress(this.binding.videoView.getCurrentPosition());
        }
        this.progressUpdateHandler.postDelayed(this.progressUpdateRunnable, 40L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void play() {
        if (this.binding.videoView.isPlaying()) {
            return;
        }
        new Thread(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                PracticeActivity.this.m1144x4edc331f();
            }
        }).start();
    }

    /* renamed from: lambda$play$22$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1144x4edc331f() {
        try {
            final PlaybackParams playbackParams = this.mediaPlayer.getPlaybackParams();
            playbackParams.setSpeed(this.rate);
            this.progressUpdateHandler.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda27
                @Override // java.lang.Runnable
                public final void run() {
                    PracticeActivity.this.m1143xb26e36c0(playbackParams);
                }
            });
        } catch (Exception unused) {
        }
    }

    /* renamed from: lambda$play$21$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1143xb26e36c0(PlaybackParams playbackParams) {
        try {
            this.mediaPlayer.setPlaybackParams(playbackParams);
        } catch (Exception unused) {
        }
        this.progressUpdateHandler.post(this.progressUpdateRunnable);
    }

    private void pause() {
        if (!this.binding.videoView.isPlaying()) {
            this.progressUpdateHandler.removeCallbacks(this.progressUpdateRunnable);
        } else {
            this.binding.videoView.pause();
            this.progressUpdateHandler.removeCallbacks(this.progressUpdateRunnable);
        }
    }

    private void setModeButtonsListeners() {
        this.binding.modeChooser.setCallback(new ModeChooserComponent.Callback() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity.3
            @Override // com.lolaspeak.lolaspeak.components.ModeChooserComponent.Callback
            public void onShuffleModeChanged(boolean z) {
                if (z) {
                    PracticeActivity.this.binding.modeChooserButton.setImageResource(R.drawable.ic_shuffle_dialog);
                }
                PracticeActivity.this.interactor.toggleShuffleMode();
            }

            @Override // com.lolaspeak.lolaspeak.components.ModeChooserComponent.Callback
            public void onCurrentModeChanged(int i) {
                int i2 = AnonymousClass6.$SwitchMap$com$lolaspeak$lolaspeak$modules$practice$model$PracticeMode[PracticeMode.getItem(i).ordinal()];
                if (i2 == 1) {
                    PracticeActivity.this.binding.modeChooserButton.setImageResource(R.drawable.ic_read_speak);
                } else if (i2 == 2) {
                    PracticeActivity.this.binding.modeChooserButton.setImageResource(R.drawable.ic_listen_speak);
                } else if (i2 == 3) {
                    PracticeActivity.this.binding.modeChooserButton.setImageResource(R.drawable.ic_hidden_words);
                }
                PracticeActivity.this.interactor.setPracticeMode(PracticeMode.getItem(i));
            }

            @Override // com.lolaspeak.lolaspeak.components.ModeChooserComponent.Callback
            public void onCloseRequested() {
                PracticeActivity.this.binding.modeChooser.setVisibility(8);
                PracticeActivity.this.interactor.requestPlay();
            }
        });
    }

    /* renamed from: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$com$lolaspeak$lolaspeak$modules$practice$model$PracticeMode;

        static {
            int[] iArr = new int[PracticeMode.values().length];
            $SwitchMap$com$lolaspeak$lolaspeak$modules$practice$model$PracticeMode = iArr;
            try {
                iArr[PracticeMode.READ_SPEAK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lolaspeak$lolaspeak$modules$practice$model$PracticeMode[PracticeMode.LISTEN_SPEAK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lolaspeak$lolaspeak$modules$practice$model$PracticeMode[PracticeMode.HIDDEN_WORDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void animationScaleUp() {
        this.binding.micButton.animate().scaleX(0.84f).scaleY(0.84f).setDuration(1000L).withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda32
            @Override // java.lang.Runnable
            public final void run() {
                PracticeActivity.this.animationScaleDown();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animationScaleDown() {
        this.binding.micButton.animate().scaleX(1.0f).scaleY(1.0f).setDuration(1000L).withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda21
            @Override // java.lang.Runnable
            public final void run() {
                PracticeActivity.this.m1116xde26d472();
            }
        });
    }

    /* renamed from: lambda$animationScaleDown$23$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1116xde26d472() {
        if (this.binding.micButton.getVisibility() == 0) {
            animationScaleUp();
        }
    }

    public void configure(PracticeInteractorInput practiceInteractorInput, PracticeRouterInput practiceRouterInput) {
        if (this.interactor == null) {
            this.interactor = practiceInteractorInput;
        }
        if (this.router == null) {
            this.router = practiceRouterInput;
        }
    }

    private void setPlayerRate(final float f) {
        this.rate = f;
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer == null) {
            return;
        }
        try {
            if (mediaPlayer.isPlaying()) {
                new Thread(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda29
                    @Override // java.lang.Runnable
                    public final void run() {
                        PracticeActivity.this.m1147x2a8631d1(f);
                    }
                }).start();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: lambda$setPlayerRate$25$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1147x2a8631d1(float f) {
        try {
            final PlaybackParams playbackParams = this.mediaPlayer.getPlaybackParams();
            playbackParams.setSpeed(f);
            this.progressUpdateHandler.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda35
                @Override // java.lang.Runnable
                public final void run() {
                    PracticeActivity.this.m1146x8e183572(playbackParams);
                }
            });
        } catch (Exception unused) {
        }
    }

    /* renamed from: lambda$setPlayerRate$24$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1146x8e183572(PlaybackParams playbackParams) {
        try {
            this.mediaPlayer.setPlaybackParams(playbackParams);
        } catch (Exception unused) {
        }
    }

    private void stopBlurAnimation() {
        ValueAnimator valueAnimator = this.blurAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.binding.subtitleView.setText(this.binding.subtitleView.getText().toString());
    }

    private void setHiddenWords(final List<WordIndex> list) {
        stopBlurAnimation();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 15.0f);
        this.blurAnimator = ofFloat;
        ofFloat.setInterpolator(new AccelerateInterpolator());
        this.blurAnimator.setRepeatCount(-1);
        this.blurAnimator.setRepeatMode(2);
        this.blurAnimator.setDuration(1000L);
        this.blurAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda19
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PracticeActivity.this.m1145x2787b7c4(list, valueAnimator);
            }
        });
        this.blurAnimator.start();
    }

    /* renamed from: lambda$setHiddenWords$26$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1145x2787b7c4(List list, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (floatValue <= 0.0f) {
            this.binding.subtitleView.setText(this.binding.subtitleView.getText().toString());
            return;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(floatValue, BlurMaskFilter.Blur.NORMAL);
        SpannableString spannableString = new SpannableString(this.lastText);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            WordIndex wordIndex = (WordIndex) it.next();
            if (wordIndex.getEnd() > this.lastText.length()) {
                return;
            }
            spannableString.setSpan(new MaskFilterSpan(blurMaskFilter), wordIndex.getStart(), wordIndex.getEnd(), 33);
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.m_subtitles_black_blur)), wordIndex.getStart(), wordIndex.getEnd(), 33);
        }
        this.binding.subtitleView.setText(spannableString, TextView.BufferType.SPANNABLE);
    }

    private void showCloseDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.FullscreenDialogBlack);
        MenuCloseDialogBinding inflate = MenuCloseDialogBinding.inflate(LayoutInflater.from(this.binding.videoView.getContext()), null, false);
        Size fullScreenSize = ContextExtKt.getFullScreenSize(this);
        Insets systemInsets = ContextExtKt.getSystemInsets(this);
        inflate.getRoot().setMinimumWidth(fullScreenSize.getWidth());
        inflate.getRoot().setMinimumHeight(fullScreenSize.getHeight());
        inflate.getRoot().setPadding(0, systemInsets.top, 0, systemInsets.bottom);
        inflate.dismissCloseMenuButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda23
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeActivity.this.m1148xc16d9e8f(view);
            }
        });
        inflate.buttonDismiss.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda24
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeActivity.this.m1149x5ddb9aee(view);
            }
        });
        inflate.leavingEpisode.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda25
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeActivity.this.m1150xfa49974d(view);
            }
        });
        inflate.leavingEpisode.setBackground(BackgroundFactory.INSTANCE.primaryButton(this, 24.0f, 1.0f));
        builder.setView(inflate.getRoot());
        AlertDialog create = builder.create();
        this.closeAlertDialog = create;
        Window window = create.getWindow();
        if (window != null) {
            WindowCompat.enableEdgeToEdge(window);
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
            insetsController.setAppearanceLightStatusBars(false);
            insetsController.setAppearanceLightNavigationBars(false);
            window.setNavigationBarContrastEnforced(false);
        }
        try {
            this.closeAlertDialog.show();
        } catch (WindowManager.BadTokenException unused) {
        }
    }

    /* renamed from: lambda$showCloseDialog$27$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1148xc16d9e8f(View view) {
        this.interactor.requestToggleCloseMenu();
    }

    /* renamed from: lambda$showCloseDialog$28$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1149x5ddb9aee(View view) {
        this.interactor.requestToggleCloseMenu();
    }

    /* renamed from: lambda$showCloseDialog$29$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1150xfa49974d(View view) {
        this.interactor.requestLeavingEpisode();
    }

    private void showSettingDialog(boolean z, boolean z2, boolean z3) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.SettingAlertDialog);
        MenuEpisodeSettingBinding inflate = MenuEpisodeSettingBinding.inflate(LayoutInflater.from(this.binding.videoView.getContext()), null, false);
        Size fullScreenSize = ContextExtKt.getFullScreenSize(this);
        Insets systemInsets = ContextExtKt.getSystemInsets(this);
        inflate.getRoot().setMinimumWidth(fullScreenSize.getWidth());
        inflate.getRoot().setPadding(0, 0, 0, systemInsets.bottom);
        inflate.switchParentPhrases.setChecked(z2);
        inflate.switchTranslations.setChecked(z);
        inflate.switchParentPhrases.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda14
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                PracticeActivity.this.m1153xa7d7324f(compoundButton, z4);
            }
        });
        inflate.switchTranslations.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda15
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                PracticeActivity.this.m1154x44452eae(compoundButton, z4);
            }
        });
        if (!z3) {
            inflate.translationContainer.setVisibility(8);
            inflate.dividerTop.setVisibility(8);
        }
        inflate.issueContainer.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeActivity.this.m1155xe0b32b0d(view);
            }
        });
        builder.setView(inflate.getRoot());
        AlertDialog create = builder.create();
        this.settingAlertDialog = create;
        Window window = create.getWindow();
        if (window != null) {
            WindowCompat.enableEdgeToEdge(window);
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
            insetsController.setAppearanceLightStatusBars(false);
            insetsController.setAppearanceLightNavigationBars(false);
            window.setNavigationBarContrastEnforced(false);
        }
        this.settingAlertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda17
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                PracticeActivity.this.m1156x7d21276c(dialogInterface);
            }
        });
        try {
            this.settingAlertDialog.show();
            this.settingAlertDialog.getWindow().setGravity(80);
            this.settingAlertDialog.getWindow().setLayout(-1, -2);
        } catch (WindowManager.BadTokenException unused) {
        }
    }

    /* renamed from: lambda$showSettingDialog$30$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1153xa7d7324f(CompoundButton compoundButton, boolean z) {
        this.interactor.switchPhrases(z);
    }

    /* renamed from: lambda$showSettingDialog$31$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1154x44452eae(CompoundButton compoundButton, boolean z) {
        this.interactor.switchTranslations(z);
    }

    /* renamed from: lambda$showSettingDialog$32$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1155xe0b32b0d(View view) {
        this.interactor.reportIssue();
    }

    /* renamed from: lambda$showSettingDialog$33$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1156x7d21276c(DialogInterface dialogInterface) {
        this.interactor.notifySettingMenuDismissed();
    }

    private void showPermissionsAlertDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.Dialog);
        builder.setMessage(getResources().getString(R.string.screen_onboarding_permissions_alert_message)).setTitle(R.string.screen_onboarding_permissions_alert_title_android).setCancelable(false).setPositiveButton(R.string.screen_setting_title, new DialogInterface.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda30
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PracticeActivity.this.m1151xcfdbd3a7(dialogInterface, i);
            }
        }).setNegativeButton(R.string.common_cancel, new DialogInterface.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda31
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PracticeActivity.this.m1152x6c49d006(dialogInterface, i);
            }
        });
        builder.create().show();
    }

    /* renamed from: lambda$showPermissionsAlertDialog$34$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1151xcfdbd3a7(DialogInterface dialogInterface, int i) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts(SentryStackFrame.JsonKeys.PACKAGE, getPackageName(), null));
        startActivity(intent);
        this.interactor.requestLeavingEpisode();
    }

    /* renamed from: lambda$showPermissionsAlertDialog$35$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1152x6c49d006(DialogInterface dialogInterface, int i) {
        this.interactor.requestLeavingEpisode();
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        pause();
        this.interactor.destroyServices();
        this.interactor.setVideoCompleted();
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        float videoWidth = (mediaPlayer.getVideoWidth() / mediaPlayer.getVideoHeight()) / (this.binding.videoView.getWidth() / this.binding.videoView.getHeight());
        if (videoWidth >= 1.0f) {
            this.binding.videoView.setScaleX(videoWidth);
        } else {
            this.binding.videoView.setScaleY(1.0f / videoWidth);
        }
        this.mediaPlayer = mediaPlayer;
        mediaPlayer.setOnSeekCompleteListener(new MediaPlayer.OnSeekCompleteListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda28
            @Override // android.media.MediaPlayer.OnSeekCompleteListener
            public final void onSeekComplete(MediaPlayer mediaPlayer2) {
                PracticeActivity.this.m1142xe7dd0864(mediaPlayer2);
            }
        });
        if (this.binding.counter.getVisibility() == 8 && !this.favoritesOpen) {
            if (this.favoritesJustClosed) {
                this.favoritesJustClosed = false;
                this.interactor.favoritesClosed();
            } else {
                play();
            }
        }
        this.readyToPlay = true;
    }

    /* renamed from: lambda$onPrepared$36$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1142xe7dd0864(MediaPlayer mediaPlayer) {
        this.interactor.notifySeekingCompleted();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayVideo(String str) {
        try {
            this.binding.videoView.setVideoURI(Uri.parse(str));
        } catch (Exception unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayFirstEpisodeLocalVideo() {
        try {
            this.binding.videoView.setVideoURI(Uri.parse("android.resource://" + getPackageName() + DomExceptionUtils.SEPARATOR + R.raw.remember_yesterday_16mb));
        } catch (Exception unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayCurrentProgress(int i) {
        this.binding.linearProgressBar.setProgress(i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayMode(PracticeMode practiceMode) {
        this.uiService.setMode(practiceMode);
        this.binding.modeChooser.setMode(practiceMode.getModeIndex());
        int i = AnonymousClass6.$SwitchMap$com$lolaspeak$lolaspeak$modules$practice$model$PracticeMode[practiceMode.ordinal()];
        if (i == 1) {
            this.binding.modeChooserButton.setImageResource(R.drawable.ic_read_speak);
        } else if (i == 2) {
            this.binding.modeChooserButton.setImageResource(R.drawable.ic_listen_speak);
        } else {
            if (i != 3) {
                return;
            }
            this.binding.modeChooserButton.setImageResource(R.drawable.ic_hidden_words);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayModeLabel(PracticeMode practiceMode) {
        this.uiService.setMode(practiceMode);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displaySubtitles(SubtitlesService.Subtitles subtitles) {
        stopBlurAnimation();
        this.lastText = subtitles.original;
        this.binding.subtitleView.setText(subtitles.original);
        this.binding.subtitleTranslation.setText(subtitles.translation);
        TitleState titleState = TitleState.HIDDEN;
        if (!subtitles.original.isEmpty() && subtitles.isInteractive) {
            titleState = TitleState.USER;
        } else if (!subtitles.original.isEmpty()) {
            titleState = TitleState.PARENT;
        }
        TitleState titleState2 = TitleState.HIDDEN;
        if (!subtitles.translation.isEmpty()) {
            titleState2 = TitleState.USER;
        }
        this.uiService.setSubtitlesState(titleState, titleState2);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void congratulate() {
        this.binding.fire.setVisibility(0);
        ViewExtKt.performHapticFeedback(this.binding.fire);
        if (this.congratulateSound == null) {
            this.congratulateSound = MediaPlayer.create(this, R.raw.fire_sound);
        }
        this.congratulateSound.start();
        this.congratulateSound.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda34
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                PracticeActivity.this.m1135xd5ab80c2(mediaPlayer);
            }
        });
    }

    /* renamed from: lambda$congratulate$37$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1135xd5ab80c2(MediaPlayer mediaPlayer) {
        this.binding.fire.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void backToEpisodeInfo() {
        this.router.finishEpisode();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayRewardActivity(int i, String str, int i2, boolean z, boolean z2, int i3, int i4, String str2, int i5, int i6, int i7) {
        this.router.goToReward(this.rewardResultLauncher, i, str, i2, z, z2, i3, i4, str2, i5, i6, i7);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayCounter(String str, String str2) {
        this.binding.counter.start(str, str2, "android.resource://" + getPackageName() + DomExceptionUtils.SEPARATOR + R.raw.start_counter, new PracticeCounterComponent.Callback() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity.4
            @Override // com.lolaspeak.lolaspeak.components.PracticeCounterComponent.Callback
            public void onSkipClicked() {
                PracticeActivity.this.binding.counter.setVisibility(8);
                if (PracticeActivity.this.readyToPlay) {
                    PracticeActivity.this.play();
                }
            }

            @Override // com.lolaspeak.lolaspeak.components.PracticeCounterComponent.Callback
            public void onCloseClicked() {
                PracticeActivity.this.interactor.requestLeavingEpisode();
            }

            @Override // com.lolaspeak.lolaspeak.components.PracticeCounterComponent.Callback
            public void onCompleted() {
                PracticeActivity.this.binding.counter.setVisibility(8);
                if (PracticeActivity.this.readyToPlay) {
                    PracticeActivity.this.play();
                }
            }
        });
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void repeatEpisode() {
        recreate();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayTooFastWizard(boolean z) {
        this.binding.tooFastWizard.setVisibility(z ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayIssueReportModal(int i) {
        this.router.openIssueReportModal(i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayPressToSpeakWizard(boolean z) {
        if (z) {
            float max = Math.max(this.binding.subtitleTranslation.getX() + this.binding.subtitleTranslation.getWidth() + UIHelper.dip2px(this, 12.0f), this.binding.subtitleContainer.getX() + this.binding.subtitleContainer.getWidth() + UIHelper.dip2px(this, 24.0f));
            this.binding.pressToSpeakWizardText.setX(max);
            this.binding.pressToSpeakWizardAnimation.setX(max);
            ViewExtKt.visible(this.binding.pressToSpeakWizard);
            this.binding.pressToSpeakWizardAnimation.setAnimation("PressButtonArrow.json");
            this.binding.micButton.setElevation(10.0f);
            this.binding.subtitleTranslation.setElevation(10.0f);
            this.binding.subtitleContainer.setElevation(10.0f);
            this.binding.playAudioButton.setElevation(10.0f);
            this.binding.pressToSpeakWizard.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    PracticeActivity.this.m1137xe3ed954d();
                }
            }, 200L);
            return;
        }
        if (this.binding.pressToSpeakWizard.getVisibility() == 0) {
            ViewExtKt.gone(this.binding.pressToSpeakWizard);
            this.binding.pressToSpeakWizard.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    PracticeActivity.this.m1138x805b91ac();
                }
            }, 200L);
        }
    }

    /* renamed from: lambda$displayPressToSpeakWizard$38$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1137xe3ed954d() {
        this.binding.pressToSpeakWizardAnimation.playAnimation();
    }

    /* renamed from: lambda$displayPressToSpeakWizard$39$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ void m1138x805b91ac() {
        this.binding.micButton.setElevation(0.0f);
        this.binding.subtitleTranslation.setElevation(0.0f);
        this.binding.subtitleContainer.setElevation(0.0f);
        this.binding.playAudioButton.setElevation(0.0f);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displaySubtitlesSettingsWizard() {
        this.binding.subtitlesSettingsWizardAnimation.setAnimation("SettingsArrow.json");
        this.binding.subtitlesSettingsWizardAnimation.playAnimation();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayAlignedText(int i) {
        if (i > this.lastText.length()) {
            return;
        }
        SpannableString spannableString = new SpannableString(this.lastText);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.text_label01)), 0, i, 33);
        this.binding.subtitleView.setText(spannableString, TextView.BufferType.SPANNABLE);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayFavoritesScreen(int i, String str, String str2, FavoritesWordsAddedSource favoritesWordsAddedSource, int i2, String str3, WordsCollectionKind wordsCollectionKind, int i3) {
        this.router.openFavoritesScreen(this.favoritesResultLauncher, i, str, str2, favoritesWordsAddedSource, i2, str3, wordsCollectionKind, i3);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayFavoritesButton(boolean z) {
        this.binding.favoritesButton.setVisibility(z ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayActivityResult(int i) {
        Intent intent = new Intent();
        intent.putExtra(EPISODE_QUALITY_EXTRA, i);
        setResult(-1, intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayPracticeModeTooltip() {
        new ModalTextTooltip(this, this, this.binding.modeChooserButton, BalloonAlign.TOP, 200, ModalTextTooltip.HighlightShape.OVAL, ModalTextTooltip.AnchorActionType.CLICK, R.string.video_hint_training_setting).setOnDismissListener(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PracticeActivity.this.m1136x58f83bb2((Boolean) obj);
            }
        }).show();
    }

    /* renamed from: lambda$displayPracticeModeTooltip$40$com-lolaspeak-lolaspeak-modules-practice-activity-PracticeActivity, reason: not valid java name */
    /* synthetic */ Unit m1136x58f83bb2(Boolean bool) {
        if (!bool.booleanValue()) {
            this.interactor.requestPlay();
        }
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayWordsCollectionSelector() {
        this.favoritesOpen = true;
        this.router.openWordsCollectionSelector(this.wordsCollectionSelectorLauncher);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayCurrentState(PracticeState practiceState, PracticeMode practiceMode) {
        if (this.audioService != null) {
            destroyAudio();
        }
        try {
            if (practiceState == PracticeState.RECOGNITION && this.binding.videoView.isEnabled()) {
                this.mediaPlayer.setVolume(0.01f, 0.01f);
            } else if (this.binding.videoView.isEnabled()) {
                this.mediaPlayer.setVolume(1.0f, 1.0f);
            }
        } catch (IllegalStateException | NullPointerException unused) {
        }
        boolean z = practiceState == PracticeState.PAUSED || practiceState == PracticeState.WAITING_FOR_RECOGNITION;
        if (this.binding.videoView.isPlaying() && z) {
            pause();
        }
        if (!this.binding.videoView.isPlaying() && !z) {
            play();
        }
        this.uiService.setState(practiceState);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displaySegmentProgress(float f) {
        this.binding.arcProgress.setProgress(f);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void seekVideoTo(int i) {
        try {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.seekTo(i, 3);
            } else {
                this.binding.videoView.seekTo(i);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayRecognitionPhrase(List<WordIndex> list, List<WordIndex> list2) {
        stopBlurAnimation();
        SpannableString spannableString = new SpannableString(this.lastText);
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(15.0f, BlurMaskFilter.Blur.NORMAL);
        for (WordIndex wordIndex : list2) {
            if (wordIndex.getEnd() <= this.lastText.length() && !list.contains(wordIndex)) {
                spannableString.setSpan(new MaskFilterSpan(blurMaskFilter), wordIndex.getStart(), wordIndex.getEnd(), 33);
                spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.m_black_80)), wordIndex.getStart(), wordIndex.getEnd(), 33);
            }
        }
        for (WordIndex wordIndex2 : list) {
            if (wordIndex2.getEnd() > this.lastText.length()) {
                return;
            } else {
                spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.m_green)), wordIndex2.getStart(), wordIndex2.getEnd(), 33);
            }
        }
        this.binding.subtitleView.setText(spannableString, TextView.BufferType.SPANNABLE);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displaySpeakAnimation(boolean z) {
        this.speakAnimate = z;
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayRateState(boolean z) {
        if (!z) {
            this.binding.speedButton.setImageResource(R.drawable.ic_1x);
            setPlayerRate(1.0f);
        } else {
            this.binding.speedButton.setImageResource(R.drawable.ic_75x);
            setPlayerRate(0.75f);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void playAudio(int i) {
        AudioServiceInput audioServiceInput = this.audioService;
        if (audioServiceInput == null) {
            return;
        }
        audioServiceInput.play(i);
        this.binding.audioWaveButton.setVisibility(0);
        this.binding.audioWavePlayAnimation.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayAudioWave(int i) {
        AudioServiceInput audioServiceInput = this.audioService;
        if (audioServiceInput == null) {
            return;
        }
        audioServiceInput.drawWave(this.binding.audioWaveIndicator, i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void pauseAudio() {
        AudioServiceInput audioServiceInput = this.audioService;
        if (audioServiceInput == null) {
            return;
        }
        audioServiceInput.pause();
        this.binding.audioWaveButton.setVisibility(8);
        this.binding.audioWavePlayAnimation.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayAudioProgress(int i) {
        if (i > 100) {
            i = 100;
        }
        if (i < 0) {
            i = 0;
        }
        this.binding.audioWaveIndicator.setProgress(i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayHiddenWords(List<WordIndex> list) {
        setHiddenWords(list);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayCloseMenu(boolean z) {
        if (z) {
            if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
                showCloseDialog();
            }
        } else if (this.closeAlertDialog != null) {
            this.binding.counter.setVisibility(8);
            this.closeAlertDialog.dismiss();
            this.closeAlertDialog = null;
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displaySettingMenu(boolean z, boolean z2, boolean z3, boolean z4) {
        if (z) {
            if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
                showSettingDialog(z2, z3, z4);
            }
        } else {
            AlertDialog alertDialog = this.settingAlertDialog;
            if (alertDialog != null) {
                alertDialog.dismiss();
                this.settingAlertDialog = null;
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void leaveEpisode() {
        displayCloseMenu(false);
        pause();
        this.router.finishEpisode();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayModesSetting(boolean z) {
        if (z) {
            this.binding.modeChooserButton.setVisibility(0);
            this.binding.modeLabel.setVisibility(0);
        } else {
            this.binding.modeChooserButton.setVisibility(8);
            this.binding.modeLabel.setVisibility(8);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void destroy() {
        pause();
        destroyAudio();
        this.destroyed = true;
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void prepareAudioTracks(Map<Integer, String> map) {
        this.audioService = new AudioService(map, this.binding.playAudioButton, new AudioServiceInput.Callback() { // from class: com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity.5
            @Override // com.lolaspeak.lolaspeak.modules.practice.services.AudioServiceInput.Callback
            public void onProgress(int i, int i2) {
                PracticeActivity.this.interactor.setProgressAudio(i, i2);
            }

            @Override // com.lolaspeak.lolaspeak.modules.practice.services.AudioServiceInput.Callback
            public void onCompleted() {
                PracticeActivity.this.interactor.requestPauseAudio();
                PracticeActivity.this.binding.audioWaveIndicator.setProgress(0.0f);
            }
        });
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
    public void displayShuffleMode(boolean z) {
        this.binding.modeChooser.setShuffle(z);
        if (z) {
            this.binding.modeChooserButton.setImageResource(R.drawable.ic_shuffle_dialog);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        stopBlurAnimation();
        this.interactor.setActivityPaused();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.interactor.setActivityResume();
        this.destroyed = false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        this.interactor.setActivityStop();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        TextToSpeech textToSpeech = this.textToSpeech;
        if (textToSpeech != null) {
            textToSpeech.stop();
            this.textToSpeech.shutdown();
            this.textToSpeech = null;
        }
        AlertDialog alertDialog = this.closeAlertDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.closeAlertDialog = null;
        }
        AlertDialog alertDialog2 = this.settingAlertDialog;
        if (alertDialog2 != null) {
            alertDialog2.dismiss();
            this.settingAlertDialog = null;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr[i2] == 0) {
                    this.interactor.trackMicrophonePermissionsResult(PermissionsResult.GRANTED);
                } else {
                    this.interactor.trackMicrophonePermissionsResult(PermissionsResult.DENIED);
                    showPermissionsAlertDialog();
                }
            }
        }
    }
}
