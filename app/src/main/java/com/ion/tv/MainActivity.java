package com.ion.tv;

import android.animation.ObjectAnimator;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.media.MediaDrm;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.style.BulletSpan;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Rational;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.C;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.util.Log;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.okhttp.OkHttpDataSource;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.drm.DummyExoMediaDrm;
import androidx.media3.exoplayer.drm.ExoMediaDrm;
import androidx.media3.exoplayer.drm.FrameworkMediaDrm;
import androidx.media3.exoplayer.drm.HttpMediaDrmCallback;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.extractor.DefaultExtractorsFactory;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.extractor.ts.PsExtractor;
import androidx.media3.ui.PlayerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.bumptech.glide.Glide;
import com.bumptech.glide.MemoryCategory;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.common.collect.cb;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import com.google.firebase.sessions.settings.RemoteSettings;
import j$.util.DesugarTimeZone;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends f.o {
    public static final String BROWSER_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36";
    public static final String STALKER_USER_AGENT = "Lavf/58.76.100";
    public static final String VLC_USER_AGENT = "VLC/3.0.18 LibVLC/3.0.18";
    private static b4.f activeClearKey = null;
    private static String activeUrl = null;
    private static String activeUserAgent = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36";
    private static boolean isActiveCbcs;
    private final int MAX_CONSECUTIVE_ERRORS;
    private AlertDialog activeAnnouncementDialog;
    private int activeAudioIndex;
    private MediaSource.Factory activeMediaSourceFactory;
    private AlertDialog activePromoDialog;
    private int activeScreenIndex;
    private int activeSubtitleIndex;
    private Dialog activeUpdateDialog;
    private final LinkedHashSet<String> aggregatedEpgUrls;
    private final List<o> allChannels;
    private List<a> audioOptions;
    private final Handler backHandler;
    private final long[] backPressTimes;
    private TextView badgeAudioLabel;
    private final Handler badgeAutoHideHandler;
    private TextView badgeChannelName;
    private TextView badgeEpgTime;
    private TextView badgeEpgTitle;
    private ImageView badgeLogo;
    private TextView badgeQualityLabel;
    private TextView badgeRatioLabel;
    private Handler bannerHandler;
    private Runnable bannerRunnable;
    private View brightnessEmptyView;
    private View brightnessFillView;
    private LinearLayout brightnessIndicatorLayout;
    private TextView brightnessPercentText;
    private Button btnCategoryDialog;
    private Button btnCommunity;
    private TextView btnNextChannel;
    private ImageButton btnPlayerAspect;
    private ImageButton btnPlayerBack;
    private ImageButton btnPlayerFullscreen;
    private ImageButton btnPlayerLock;
    private ImageButton btnPlayerNext;
    private ImageButton btnPlayerPip;
    private ImageButton btnPlayerPlayPause;
    private ImageButton btnPlayerPlaylist;
    private ImageButton btnPlayerPrev;
    private ImageButton btnPlayerQuality;
    private ImageButton btnPlayerUnlock;
    private ImageButton btnPlayerVolume;
    private ImageButton btnPower;
    private ImageButton btnRefreshTvChip;
    private Button btnReloadPlaylist;
    private TextView btnRetryPlay;
    private Button btnSaweria;
    private final Handler bufferingTimeoutHandler;
    private final Runnable bufferingTimeoutRunnable;
    private final List<String> categories;
    private LinearLayout categoryContainer;
    private Dialog categoryDialog;
    private LinearLayout categoryPillsContainer;
    private HorizontalScrollView categoryScroll;
    private long centerKeyDownTime;
    private LinearLayout channelIndicator;
    private LinearLayout channelInfoBadge;
    private ListView channelList;
    private LinearLayout channelListDrawer;
    private FrameLayout channelListFrame;
    private final Handler channelSwitchHandler;
    private int channelSwitchId;
    private kotlinx.coroutines.f1 channelSwitchJob;
    private final Runnable channelSwitchRunnable;
    private int consecutiveErrors;
    private int currentBannerIndex;
    private int cursorChanIdx;
    private int drmRetryCount;
    private TextView errorText;
    private AlertDialog exitDialog;
    private int exitDialogFocus;
    private ExoPlayer exoPlayer;
    private int failoverSourceAttempts;
    private final Set<String> favoriteChannels;
    private final List<o> filteredChannels;
    private int formatFallbackAttempt;
    private final Handler guideAutoHideHandler;
    private boolean hasRenderedFirstFrame;
    private boolean hasShownStartupDialogs;
    private boolean hasStartedPlaying;
    private final Set<String> hiddenGroups;
    private final Runnable hideBadgeRunnable;
    private final Runnable hideBrightnessRunnable;
    private final Runnable hideControlsRunnable;
    private final Runnable hideGuideRunnable;
    private final Runnable hideIndicatorRunnable;
    private final Runnable hideUnlockRunnable;
    private final Runnable hideVolumeRunnable;
    private int hlCatIdx;
    private int hlChanIdx;
    private HlsMediaSource.Factory hlsMediaSourceFactory;
    private OkHttpDataSource.Factory httpDataSourceFactory;
    private ImageView imgIndicatorCurrLogo;
    private final Handler indicatorAutoHideHandler;
    private LinearLayout indicatorCurrContainer;
    private LinearLayout indicatorNextContainer;
    private LinearLayout indicatorPrevContainer;
    private final b4.d is4KCapable$delegate;
    private boolean isBannerVisible;
    private boolean isChannelInit;
    private boolean isFetchingPlaylist;
    private boolean isMenuVisible;
    private boolean isMuted;
    private boolean isPlayerControlsVisible;
    private boolean isPlayerLocked;
    private boolean isQualityVisible;
    private boolean isRefreshTvFocused;
    private boolean isSettingsVisible;
    private boolean isSwiping;
    private boolean isTV;
    private boolean isVpnDialogShowing;
    private long lastAutoScrollTime;
    private Boolean lastNetworkState;
    private int lastOrientation;
    private long lastPlayerInitTime;
    private long lastPlaylistFetchTime;
    private String lastSettingsFocus;
    private long lastVideoFramePos;
    private LinearLayout listOfflineContainer;
    private ProgressBar loadingIndicator;
    private final Runnable longPressRunnable;
    private int maxVolume;
    private LinearLayout navigationGuideOverlay;
    private ConnectivityManager.NetworkCallback networkCallback;
    private View networkStatusBar;
    private OrientationEventListener orientationEventListener;
    private File pendingApkFile;
    private int pendingChannelDirection;
    private o pendingChannelToPlay;
    private TextView persistentAudio;
    private LinearLayout persistentContainer;
    private ImageView persistentLogo;
    private TextView persistentName;
    private TextView persistentQuality;
    private TextView persistentRatio;
    private final l2 pinExpirationRunnable;
    private final Map<String, Long> pinnedChannels;
    private RelativeLayout playerControlsContainer;
    private LinearLayout playerErrorLayout;
    private ProgressBar playerLoadingIndicator;
    private View playerOverlay;
    private RelativeLayout playerOverlayContainer;
    private PlayerView playerView;
    private String preferredVideoResolution;
    private final List<b4.f> qualities;
    private LinearLayout qualityPanel;
    private final Map<String, String> refererMap;
    private final Handler retryHandler;
    private int selCatIdx;
    private int selChanIdx;
    private final Set<Integer> selectedQualities;
    private LinearLayout serverChipsContainer;
    private FrameLayout serverSelectContainer;
    private s3 sessionManager;
    private String settingsFocus;
    private int settingsFocusedIndex;
    private final List<String> settingsItems;
    private LinearLayout settingsPanelDrawer;
    private RecyclerView settingsRecyclerView;
    private DrmSessionManager sharedDrmSessionManager;
    private float startBrightness;
    private int startVolume;
    private List<j4> subtitleOptions;
    private SwipeRefreshLayout swipeRefreshLayout;
    private float swipeStartX;
    private float swipeStartY;
    private TextView tabAudio;
    private TextView tabQuality;
    private TextView tabSource;
    private TextView tabSubtitle;
    private TextView txtIndicatorCurrInfo;
    private TextView txtIndicatorCurrLetter;
    private TextView txtIndicatorCurrName;
    private TextView txtIndicatorNextName;
    private TextView txtIndicatorPrevName;
    private TextView txtNetworkStatus;
    private TextView txtPlayerChannelName;
    private String userAgentOverride;
    private int videoFreezeStuckCount;
    private final Handler videoFreezeWatchdogHandler;
    private final x2 videoFreezeWatchdogRunnable;
    private View volumeEmptyView;
    private View volumeFillView;
    private LinearLayout volumeIndicatorLayout;
    private TextView volumePercentText;
    private final Handler vpnCheckHandler;
    private final y2 vpnCheckRunnable;
    private WebView youtubeWebView;
    public static final r0 Companion = new r0();
    private static final ConcurrentHashMap<String, b4.f> dynamicClearKeyMap = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, b4.f> clearKeyUrlCache = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap.KeySetView<String, Boolean> activeActualKids = ConcurrentHashMap.newKeySet();
    private static String activeDrmType = "";
    private static String activeDrmLicenseUrl = "";
    private static Map<String, String> drmLicenseHeaders = new LinkedHashMap();
    private static List<e> clearKeyPatterns = kotlin.collections.p.INSTANCE;
    private static final UUID W3C_CLEARKEY_UUID = UUID.fromString("1077efec-c0b2-4d02-ace3-3c1e52e2fb4b");
    private String lastM3uHash = "";
    private List<q0> bannerList = kotlin.collections.p.INSTANCE;
    private String currentBannerClickUrl = "";
    private final Map<String, String> currentHeaders = new LinkedHashMap();

    public MainActivity() {
        b4.f[] fVarArr = {new b4.f("cloudfront.net", "https://www.visionplus.id/"), new b4.f("visionplus", "https://www.visionplus.id/")};
        LinkedHashMap linkedHashMap = new LinkedHashMap(i2.f.S(2));
        kotlin.collections.k.E0(linkedHashMap, fVarArr);
        this.refererMap = linkedHashMap;
        this.isChannelInit = true;
        this.is4KCapable$delegate = i2.f.O(new v1(this));
        this.MAX_CONSECUTIVE_ERRORS = 3;
        this.settingsFocus = "quality";
        this.lastSettingsFocus = "";
        this.selChanIdx = -1;
        this.hlChanIdx = -1;
        this.settingsItems = new ArrayList();
        this.aggregatedEpgUrls = new LinkedHashSet<>();
        this.channelSwitchHandler = new Handler(Looper.getMainLooper());
        this.channelSwitchRunnable = new s(this, 0);
        this.allChannels = new ArrayList();
        this.filteredChannels = new ArrayList();
        this.categories = new ArrayList();
        this.qualities = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet(i2.f.S(1));
        linkedHashSet.add(new Integer[]{0}[0]);
        this.selectedQualities = linkedHashSet;
        this.preferredVideoResolution = TtmlNode.TEXT_EMPHASIS_AUTO;
        this.activeScreenIndex = 1;
        this.favoriteChannels = new LinkedHashSet();
        this.hiddenGroups = new LinkedHashSet();
        this.audioOptions = i2.f.U(new a(TtmlNode.ATTR_ID, "Bahasa Indonesia"), new a("en", "English"), new a("original", "Original"));
        this.subtitleOptions = new ArrayList();
        this.backPressTimes = new long[3];
        this.backHandler = new Handler(Looper.getMainLooper());
        this.bufferingTimeoutHandler = new Handler(Looper.getMainLooper());
        this.retryHandler = new Handler(Looper.getMainLooper());
        this.bufferingTimeoutRunnable = new s(this, 1);
        this.vpnCheckHandler = new Handler(Looper.getMainLooper());
        this.vpnCheckRunnable = new y2(this);
        this.lastVideoFramePos = -1L;
        this.videoFreezeWatchdogHandler = new Handler(Looper.getMainLooper());
        this.videoFreezeWatchdogRunnable = new x2(this);
        this.badgeAutoHideHandler = new Handler(Looper.getMainLooper());
        this.guideAutoHideHandler = new Handler(Looper.getMainLooper());
        this.hideGuideRunnable = new s(this, 2);
        this.indicatorAutoHideHandler = new Handler(Looper.getMainLooper());
        this.hideIndicatorRunnable = new s(this, 3);
        this.hideControlsRunnable = new s(this, 4);
        this.hideBadgeRunnable = new s(this, 5);
        this.hideUnlockRunnable = new s(this, 6);
        this.hideBrightnessRunnable = new s(this, 7);
        this.hideVolumeRunnable = new s(this, 8);
        this.pinnedChannels = new LinkedHashMap();
        this.longPressRunnable = new s(this, 9);
        this.pinExpirationRunnable = new l2(this);
    }

    private final void adjustIndicatorBarHeight(LinearLayout linearLayout, int i5) {
        if (linearLayout == null || i5 <= 0) {
            return;
        }
        float f3 = getResources().getDisplayMetrics().density;
        int iMax = (int) (Math.max(28.0f, Math.min(75.0f, Math.max(30.0f, (i5 / f3) - 120) * 0.4f)) * f3);
        if (linearLayout.getLayoutParams().height != iMax) {
            linearLayout.getLayoutParams().height = iMax;
            linearLayout.requestLayout();
        }
    }

    private final void adjustLayoutForOrientation(int i5) {
        ImageButton imageButton;
        int i6;
        if (this.playerView == null || this.channelListDrawer == null) {
            return;
        }
        boolean z5 = i5 == 1;
        if (!z5 && this.lastOrientation == 1) {
            this.isMenuVisible = false;
        }
        this.lastOrientation = i5;
        setToFullscreen();
        if (isInPictureInPictureMode()) {
            getMenuPanel().setVisibility(8);
            LinearLayout linearLayout = this.settingsPanelDrawer;
            if (linearLayout == null) {
                i4.b.l0("settingsPanelDrawer");
                throw null;
            }
            linearLayout.setVisibility(8);
            RelativeLayout relativeLayout = this.playerOverlayContainer;
            if (relativeLayout == null) {
                i4.b.l0("playerOverlayContainer");
                throw null;
            }
            relativeLayout.setVisibility(8);
            LinearLayout linearLayout2 = this.persistentContainer;
            if (linearLayout2 == null) {
                i4.b.l0("persistentContainer");
                throw null;
            }
            linearLayout2.setVisibility(8);
            LinearLayout linearLayout3 = this.channelInfoBadge;
            if (linearLayout3 == null) {
                i4.b.l0("channelInfoBadge");
                throw null;
            }
            linearLayout3.setVisibility(8);
            LinearLayout linearLayout4 = this.qualityPanel;
            if (linearLayout4 == null) {
                i4.b.l0("qualityPanel");
                throw null;
            }
            linearLayout4.setVisibility(8);
            LinearLayout linearLayout5 = this.navigationGuideOverlay;
            if (linearLayout5 != null) {
                linearLayout5.setVisibility(8);
                return;
            } else {
                i4.b.l0("navigationGuideOverlay");
                throw null;
            }
        }
        float f3 = getResources().getDisplayMetrics().density;
        int i7 = (getResources().getDisplayMetrics().widthPixels * 9) / 16;
        double d6 = i7;
        double d7 = ((double) getResources().getDisplayMetrics().heightPixels) * 0.6d;
        if (d6 > d7) {
            i7 = (int) d7;
        }
        PlayerView playerView = this.playerView;
        if (playerView == null) {
            i4.b.l0("playerView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = playerView.getLayoutParams();
        i4.b.n(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.width = -1;
        if (z5) {
            layoutParams2.height = i7;
            layoutParams2.addRule(10, -1);
            layoutParams2.removeRule(12);
            TextView textView = this.txtPlayerChannelName;
            if (textView == null) {
                i4.b.l0("txtPlayerChannelName");
                throw null;
            }
            textView.setVisibility(8);
            ImageButton imageButton2 = this.btnPlayerBack;
            if (imageButton2 == null) {
                i4.b.l0("btnPlayerBack");
                throw null;
            }
            imageButton2.setVisibility(8);
        } else {
            layoutParams2.height = -1;
            layoutParams2.addRule(10, 0);
            layoutParams2.removeRule(10);
            TextView textView2 = this.txtPlayerChannelName;
            if (textView2 == null) {
                i4.b.l0("txtPlayerChannelName");
                throw null;
            }
            textView2.setVisibility(0);
            ImageButton imageButton3 = this.btnPlayerBack;
            if (imageButton3 == null) {
                i4.b.l0("btnPlayerBack");
                throw null;
            }
            imageButton3.setVisibility(0);
        }
        PlayerView playerView2 = this.playerView;
        if (playerView2 == null) {
            i4.b.l0("playerView");
            throw null;
        }
        playerView2.setLayoutParams(layoutParams2);
        View viewFindViewById = findViewById(R.id.tv_screen_area);
        ViewGroup.LayoutParams layoutParams3 = viewFindViewById.getLayoutParams();
        i4.b.n(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        layoutParams4.width = -1;
        if (z5) {
            layoutParams4.height = i7;
            layoutParams4.addRule(10, -1);
        } else {
            layoutParams4.height = -1;
            layoutParams4.addRule(10, 0);
            layoutParams4.removeRule(10);
        }
        viewFindViewById.setLayoutParams(layoutParams4);
        RelativeLayout relativeLayout2 = this.playerOverlayContainer;
        if (relativeLayout2 == null) {
            i4.b.l0("playerOverlayContainer");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams5 = relativeLayout2.getLayoutParams();
        i4.b.n(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
        layoutParams6.width = -1;
        if (z5) {
            layoutParams6.height = i7;
        } else {
            layoutParams6.height = -1;
        }
        RelativeLayout relativeLayout3 = this.playerOverlayContainer;
        if (relativeLayout3 == null) {
            i4.b.l0("playerOverlayContainer");
            throw null;
        }
        relativeLayout3.setLayoutParams(layoutParams6);
        ViewGroup.LayoutParams layoutParams7 = getMenuPanel().getLayoutParams();
        i4.b.n(layoutParams7, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) layoutParams7;
        if (z5) {
            layoutParams8.width = -1;
            layoutParams8.height = -1;
            layoutParams8.addRule(3, R.id.player_view);
            layoutParams8.addRule(12, -1);
            layoutParams8.addRule(20, 0);
            layoutParams8.removeRule(20);
        } else {
            layoutParams8.width = (int) (360 * f3);
            layoutParams8.height = -1;
            layoutParams8.addRule(3, 0);
            layoutParams8.removeRule(3);
            layoutParams8.addRule(20, -1);
        }
        getMenuPanel().setLayoutParams(layoutParams8);
        LinearLayout linearLayout6 = this.settingsPanelDrawer;
        if (linearLayout6 == null) {
            i4.b.l0("settingsPanelDrawer");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams9 = linearLayout6.getLayoutParams();
        i4.b.n(layoutParams9, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams10 = (RelativeLayout.LayoutParams) layoutParams9;
        if (z5) {
            layoutParams10.width = -1;
            layoutParams10.height = -1;
            layoutParams10.addRule(3, R.id.player_view);
            layoutParams10.addRule(12, -1);
            layoutParams10.addRule(21, 0);
            layoutParams10.removeRule(21);
        } else {
            layoutParams10.width = (int) (320 * f3);
            layoutParams10.height = -1;
            layoutParams10.addRule(3, 0);
            layoutParams10.removeRule(3);
            layoutParams10.addRule(21, -1);
        }
        LinearLayout linearLayout7 = this.settingsPanelDrawer;
        if (linearLayout7 == null) {
            i4.b.l0("settingsPanelDrawer");
            throw null;
        }
        linearLayout7.setLayoutParams(layoutParams10);
        ImageButton imageButton4 = this.btnPlayerPlaylist;
        if (z5) {
            if (imageButton4 == null) {
                i4.b.l0("btnPlayerPlaylist");
                throw null;
            }
            imageButton4.setVisibility(8);
            imageButton = this.btnPlayerFullscreen;
            if (imageButton == null) {
                i4.b.l0("btnPlayerFullscreen");
                throw null;
            }
            i6 = R.drawable.ic_fullscreen;
        } else {
            if (imageButton4 == null) {
                i4.b.l0("btnPlayerPlaylist");
                throw null;
            }
            imageButton4.setVisibility(0);
            imageButton = this.btnPlayerFullscreen;
            if (imageButton == null) {
                i4.b.l0("btnPlayerFullscreen");
                throw null;
            }
            i6 = R.drawable.ic_fullscreen_exit;
        }
        imageButton.setImageResource(i6);
        if (this.isTV) {
            HorizontalScrollView horizontalScrollView = this.categoryScroll;
            if (horizontalScrollView == null) {
                i4.b.l0("categoryScroll");
                throw null;
            }
            horizontalScrollView.setVisibility(0);
            ImageButton imageButton5 = this.btnRefreshTvChip;
            if (imageButton5 == null) {
                i4.b.l0("btnRefreshTvChip");
                throw null;
            }
            imageButton5.setVisibility(this.isTV ? 0 : 8);
            LinearLayout linearLayout8 = this.categoryPillsContainer;
            if (linearLayout8 == null) {
                i4.b.l0("categoryPillsContainer");
                throw null;
            }
            linearLayout8.setVisibility(0);
            Button button = this.btnCommunity;
            if (button == null) {
                i4.b.l0("btnCommunity");
                throw null;
            }
            button.setVisibility(0);
            Button button2 = this.btnSaweria;
            if (button2 == null) {
                i4.b.l0("btnSaweria");
                throw null;
            }
            button2.setVisibility(0);
        } else {
            HorizontalScrollView horizontalScrollView2 = this.categoryScroll;
            if (horizontalScrollView2 == null) {
                i4.b.l0("categoryScroll");
                throw null;
            }
            horizontalScrollView2.setVisibility(8);
            ImageButton imageButton6 = this.btnRefreshTvChip;
            if (imageButton6 == null) {
                i4.b.l0("btnRefreshTvChip");
                throw null;
            }
            imageButton6.setVisibility(8);
            LinearLayout linearLayout9 = this.categoryPillsContainer;
            if (linearLayout9 == null) {
                i4.b.l0("categoryPillsContainer");
                throw null;
            }
            linearLayout9.setVisibility(8);
            Button button3 = this.btnCommunity;
            if (z5) {
                if (button3 == null) {
                    i4.b.l0("btnCommunity");
                    throw null;
                }
                button3.setVisibility(0);
                Button button4 = this.btnSaweria;
                if (button4 == null) {
                    i4.b.l0("btnSaweria");
                    throw null;
                }
                button4.setVisibility(0);
            } else {
                if (button3 == null) {
                    i4.b.l0("btnCommunity");
                    throw null;
                }
                button3.setVisibility(8);
                Button button5 = this.btnSaweria;
                if (button5 == null) {
                    i4.b.l0("btnSaweria");
                    throw null;
                }
                button5.setVisibility(8);
            }
        }
        syncDrawerVisibilities();
        int size = this.allChannels.size();
        int i8 = this.selChanIdx;
        if (i8 < 0 || i8 >= size) {
            return;
        }
        updateServerChips(this.allChannels.get(i8));
    }

    private final void applyAspectRatio(int i5) {
        PlayerView playerView;
        int i6;
        this.activeScreenIndex = i5;
        if (i5 == 0) {
            playerView = this.playerView;
            if (playerView == null) {
                i4.b.l0("playerView");
                throw null;
            }
            i6 = 0;
        } else if (i5 == 1) {
            playerView = this.playerView;
            if (playerView == null) {
                i4.b.l0("playerView");
                throw null;
            }
            i6 = 3;
        } else {
            if (i5 != 2) {
                return;
            }
            playerView = this.playerView;
            if (playerView == null) {
                i4.b.l0("playerView");
                throw null;
            }
            i6 = 4;
        }
        playerView.setResizeMode(i6);
    }

    private final void applyAudioTrack(int i5) {
        TrackSelectionParameters trackSelectionParameters;
        this.activeAudioIndex = i5;
        String str = this.audioOptions.get(i5).f4313a;
        ExoPlayer exoPlayer = this.exoPlayer;
        TrackSelectionParameters.Builder builderBuildUpon = (exoPlayer == null || (trackSelectionParameters = exoPlayer.getTrackSelectionParameters()) == null) ? null : trackSelectionParameters.buildUpon();
        if (builderBuildUpon != null) {
            if (i4.b.b(str, TtmlNode.TEXT_EMPHASIS_AUTO) || i4.b.b(str, "original")) {
                builderBuildUpon.setPreferredAudioLanguage(null);
            } else {
                builderBuildUpon.setPreferredAudioLanguage(str);
            }
            TrackSelectionParameters trackSelectionParametersBuild = builderBuildUpon.build();
            i4.b.o(trackSelectionParametersBuild, "build(...)");
            ExoPlayer exoPlayer2 = this.exoPlayer;
            if (exoPlayer2 == null) {
                return;
            }
            exoPlayer2.setTrackSelectionParameters(trackSelectionParametersBuild);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyCatFilter() {
        List<o> list;
        this.filteredChannels.clear();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<Map.Entry<String, Long>> it = this.pinnedChannels.entrySet().iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            if (jCurrentTimeMillis - it.next().getValue().longValue() > 7200000) {
                it.remove();
                z5 = true;
            }
        }
        if (z5) {
            savePinnedChannels();
        }
        if (this.categories.isEmpty()) {
            return;
        }
        if (this.selCatIdx >= this.categories.size()) {
            this.selCatIdx = 0;
        }
        String str = this.categories.get(this.selCatIdx);
        if (i4.b.b(str, "All")) {
            list = this.allChannels;
        } else {
            List<o> list2 = this.allChannels;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (i4.b.b(((o) obj).f4419d, str)) {
                    arrayList.add(obj);
                }
            }
            list = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (!isEventHidden((o) obj2)) {
                arrayList2.add(obj2);
            }
        }
        List<o> list3 = this.allChannels;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list3) {
            o oVar = (o) obj3;
            if (oVar.f4421f.length() <= 0 || oVar.f4422g.length() <= 0 || !isEventPassedDuration(oVar)) {
                if (getChannelEventStatus(oVar) == s0.LIVE) {
                    arrayList3.add(obj3);
                }
            }
        }
        ArrayList<o> arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList3);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : arrayList2) {
            o oVar2 = (o) obj4;
            if (oVar2.f4421f.length() <= 0 || oVar2.f4422g.length() <= 0 || !isEventPassedDuration(oVar2)) {
                if (this.pinnedChannels.containsKey(oVar2.f4417b) && !arrayList4.contains(oVar2)) {
                    arrayList5.add(obj4);
                }
            }
        }
        arrayList4.addAll(arrayList5);
        ArrayList<o> arrayList6 = new ArrayList();
        for (Object obj5 : arrayList2) {
            o oVar3 = (o) obj5;
            if (oVar3.f4421f.length() <= 0 || oVar3.f4422g.length() <= 0 || !isEventPassedDuration(oVar3)) {
                if (!arrayList4.contains(oVar3)) {
                    arrayList6.add(obj5);
                }
            }
        }
        ArrayList<o> arrayList7 = new ArrayList();
        for (Object obj6 : arrayList2) {
            o oVar4 = (o) obj6;
            if (oVar4.f4421f.length() > 0 && oVar4.f4422g.length() > 0 && isEventPassedDuration(oVar4)) {
                arrayList7.add(obj6);
            }
        }
        for (o oVar5 : arrayList4) {
            List<o> list4 = this.filteredChannels;
            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                Iterator<T> it2 = list4.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        o oVar6 = (o) it2.next();
                        if (i4.b.b(oVar6.f4417b, oVar5.f4417b) && i4.b.b(oVar6.f4416a, oVar5.f4416a) && i4.b.b(oVar6.f4421f, oVar5.f4421f)) {
                            break;
                        }
                    }
                }
            }
            this.filteredChannels.add(oVar5);
        }
        for (o oVar7 : arrayList6) {
            List<o> list5 = this.filteredChannels;
            if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                Iterator<T> it3 = list5.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        o oVar8 = (o) it3.next();
                        if (i4.b.b(oVar8.f4417b, oVar7.f4417b) && i4.b.b(oVar8.f4416a, oVar7.f4416a) && i4.b.b(oVar8.f4421f, oVar7.f4421f)) {
                            break;
                        }
                    }
                }
            }
            this.filteredChannels.add(oVar7);
        }
        for (o oVar9 : arrayList7) {
            List<o> list6 = this.filteredChannels;
            if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                Iterator<T> it4 = list6.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        o oVar10 = (o) it4.next();
                        if (i4.b.b(oVar10.f4417b, oVar9.f4417b) && i4.b.b(oVar10.f4416a, oVar9.f4416a) && i4.b.b(oVar10.f4421f, oVar9.f4421f)) {
                            break;
                        }
                    }
                }
            }
            this.filteredChannels.add(oVar9);
        }
        if (this.cursorChanIdx >= this.filteredChannels.size()) {
            this.cursorChanIdx = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    /* JADX WARN: Code duplicated, block: B:27:0x0085 A[LOOP:1: B:25:0x007f->B:27:0x0085, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x00af  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:41:0x0101  */
    /* JADX WARN: Code duplicated, block: B:44:0x010b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0147  */
    /* JADX WARN: Code duplicated, block: B:57:0x0158  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f1 A[LOOP:6: B:77:0x01eb->B:79:0x01f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x006e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:? A[LOOP:2: B:42:0x0105->B:91:?, LOOP_END, SYNTHETIC] */
    private final void applyQualityAt(int i5, boolean z5) {
        ExoPlayer exoPlayer;
        Iterator<Integer> it;
        TrackSelectionParameters.Builder builderClearOverridesOfType;
        TrackSelectionParameters trackSelectionParametersBuild;
        int iIntValue;
        Collection collection;
        Iterator it2;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it3;
        String strS0;
        if (i5 >= this.qualities.size()) {
            return;
        }
        boolean z6 = false;
        if (i5 != 0) {
            if (i5 > 0) {
                this.selectedQualities.remove(0);
                if (this.selectedQualities.contains(Integer.valueOf(i5))) {
                    this.selectedQualities.remove(Integer.valueOf(i5));
                } else {
                    this.selectedQualities.add(Integer.valueOf(i5));
                }
                if (this.selectedQualities.isEmpty()) {
                }
            }
            if (z5) {
                Set<Integer> set = this.selectedQualities;
                arrayList = new ArrayList();
                for (Object obj : set) {
                    if (((Number) obj).intValue() > 0) {
                        arrayList.add(obj);
                    }
                }
                arrayList2 = new ArrayList(kotlin.collections.k.w0(arrayList));
                it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(getResolutionBucket(((Number) this.qualities.get(((Number) it3.next()).intValue()).getSecond()).intValue()));
                }
                if (arrayList2.isEmpty()) {
                    strS0 = TtmlNode.TEXT_EMPHASIS_AUTO;
                } else {
                    strS0 = kotlin.collections.n.S0(arrayList2, ",", null, null, null, 62);
                }
                this.preferredVideoResolution = strS0;
                getSharedPreferences("user_prefs", 0).edit().putString("preferred_video_resolution", this.preferredVideoResolution).apply();
            }
            exoPlayer = this.exoPlayer;
            if (exoPlayer == null) {
                return;
            }
            if (this.selectedQualities.contains(0)) {
                Collection collectionValues = exoPlayer.getTrackSelectionParameters().overrides.values();
                i4.b.o(collectionValues, "<get-values>(...)");
                collection = collectionValues;
                if (!collection.isEmpty()) {
                    it2 = collection.iterator();
                    while (it2.hasNext()) {
                        if (((TrackSelectionOverride) it2.next()).getType() == 2) {
                            z6 = true;
                            break;
                        }
                    }
                }
                int i6 = exoPlayer.getTrackSelectionParameters().maxVideoWidth;
                int i7 = exoPlayer.getTrackSelectionParameters().maxVideoHeight;
                if (z6 && i6 == Integer.MAX_VALUE && i7 == Integer.MAX_VALUE) {
                    return;
                } else {
                    trackSelectionParametersBuild = exoPlayer.getTrackSelectionParameters().buildUpon().clearOverridesOfType(2).setMaxVideoSize(Log.LOG_LEVEL_OFF, Log.LOG_LEVEL_OFF).build();
                }
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                it = this.selectedQualities.iterator();
                while (it.hasNext()) {
                    iIntValue = it.next().intValue();
                    if (iIntValue <= 0 && iIntValue < this.qualities.size()) {
                        int iIntValue2 = ((Number) this.qualities.get(iIntValue).getSecond()).intValue();
                        cb it4 = exoPlayer.getCurrentTracks().getGroups().iterator();
                        while (it4.hasNext()) {
                            Tracks.Group group = (Tracks.Group) it4.next();
                            if (group.getType() == 2) {
                                int i8 = group.length;
                                for (int i9 = 0; i9 < i8; i9++) {
                                    Format trackFormat = group.getTrackFormat(i9);
                                    i4.b.o(trackFormat, "getTrackFormat(...)");
                                    if (trackFormat.height == iIntValue2) {
                                        TrackGroup mediaTrackGroup = group.getMediaTrackGroup();
                                        i4.b.o(mediaTrackGroup, "getMediaTrackGroup(...)");
                                        Object arrayList3 = linkedHashMap.get(mediaTrackGroup);
                                        if (arrayList3 == null) {
                                            arrayList3 = new ArrayList();
                                            linkedHashMap.put(mediaTrackGroup, arrayList3);
                                        }
                                        ((List) arrayList3).add(Integer.valueOf(i9));
                                    }
                                }
                            }
                        }
                    }
                }
                builderClearOverridesOfType = exoPlayer.getTrackSelectionParameters().buildUpon().clearOverridesOfType(2);
                i4.b.o(builderClearOverridesOfType, "clearOverridesOfType(...)");
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    builderClearOverridesOfType = builderClearOverridesOfType.addOverride(new TrackSelectionOverride((TrackGroup) entry.getKey(), (List<Integer>) entry.getValue()));
                    i4.b.o(builderClearOverridesOfType, "addOverride(...)");
                }
                trackSelectionParametersBuild = builderClearOverridesOfType.build();
            }
            exoPlayer.setTrackSelectionParameters(trackSelectionParametersBuild);
            updateBadgeLabels();
        }
        this.selectedQualities.clear();
        this.selectedQualities.add(0);
        if (z5) {
            Set<Integer> set2 = this.selectedQualities;
            arrayList = new ArrayList();
            while (r11.hasNext()) {
                if (((Number) obj).intValue() > 0) {
                    arrayList.add(obj);
                }
            }
            arrayList2 = new ArrayList(kotlin.collections.k.w0(arrayList));
            it3 = arrayList.iterator();
            while (it3.hasNext()) {
                arrayList2.add(getResolutionBucket(((Number) this.qualities.get(((Number) it3.next()).intValue()).getSecond()).intValue()));
            }
            if (arrayList2.isEmpty()) {
                strS0 = TtmlNode.TEXT_EMPHASIS_AUTO;
            } else {
                strS0 = kotlin.collections.n.S0(arrayList2, ",", null, null, null, 62);
            }
            this.preferredVideoResolution = strS0;
            getSharedPreferences("user_prefs", 0).edit().putString("preferred_video_resolution", this.preferredVideoResolution).apply();
        }
        exoPlayer = this.exoPlayer;
        if (exoPlayer == null) {
            return;
        }
        if (this.selectedQualities.contains(0)) {
            Collection collectionValues2 = exoPlayer.getTrackSelectionParameters().overrides.values();
            i4.b.o(collectionValues2, "<get-values>(...)");
            collection = collectionValues2;
            if (!collection.isEmpty()) {
                it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (((TrackSelectionOverride) it2.next()).getType() == 2) {
                        z6 = true;
                        break;
                    }
                }
            }
            int i10 = exoPlayer.getTrackSelectionParameters().maxVideoWidth;
            int i11 = exoPlayer.getTrackSelectionParameters().maxVideoHeight;
            if (z6) {
            }
            trackSelectionParametersBuild = exoPlayer.getTrackSelectionParameters().buildUpon().clearOverridesOfType(2).setMaxVideoSize(Log.LOG_LEVEL_OFF, Log.LOG_LEVEL_OFF).build();
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            it = this.selectedQualities.iterator();
            while (it.hasNext()) {
                iIntValue = it.next().intValue();
                if (iIntValue <= 0) {
                }
            }
            builderClearOverridesOfType = exoPlayer.getTrackSelectionParameters().buildUpon().clearOverridesOfType(2);
            i4.b.o(builderClearOverridesOfType, "clearOverridesOfType(...)");
            while (r12.hasNext()) {
                builderClearOverridesOfType = builderClearOverridesOfType.addOverride(new TrackSelectionOverride((TrackGroup) entry.getKey(), (List<Integer>) entry.getValue()));
                i4.b.o(builderClearOverridesOfType, "addOverride(...)");
            }
            trackSelectionParametersBuild = builderClearOverridesOfType.build();
        }
        exoPlayer.setTrackSelectionParameters(trackSelectionParametersBuild);
        updateBadgeLabels();
    }

    public static /* synthetic */ void applyQualityAt$default(MainActivity mainActivity, int i5, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        mainActivity.applyQualityAt(i5, z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void applySettingsSelection() {
        int size = this.allChannels.size();
        int i5 = this.selChanIdx;
        if (i5 < 0 || i5 >= size) {
            return;
        }
        o oVar = this.allChannels.get(i5);
        String str = this.settingsFocus;
        switch (str.hashCode()) {
            case -2060497896:
                if (str.equals("subtitle")) {
                    int size2 = this.subtitleOptions.size();
                    int i6 = this.settingsFocusedIndex;
                    if (i6 >= 0 && i6 < size2) {
                        applySubtitleTrack(i6);
                        break;
                    }
                }
                break;
            case -896505829:
                if (str.equals("source")) {
                    int size3 = oVar.f4432q.size();
                    int i7 = this.settingsFocusedIndex;
                    if (i7 >= 0 && i7 < size3) {
                        oVar.m(i7);
                        playChannel$default(this, oVar, 0, false, 6, null);
                        break;
                    }
                }
                break;
            case 93166550:
                if (str.equals(MimeTypes.BASE_TYPE_AUDIO)) {
                    int size4 = this.audioOptions.size();
                    int i8 = this.settingsFocusedIndex;
                    if (i8 >= 0 && i8 < size4) {
                        applyAudioTrack(i8);
                        break;
                    }
                }
                break;
            case 651215103:
                if (str.equals("quality")) {
                    int size5 = this.qualities.size();
                    int i9 = this.settingsFocusedIndex;
                    if (i9 >= 0 && i9 < size5) {
                        applyQualityAt(i9, true);
                        break;
                    }
                }
                break;
        }
    }

    private final void applySubtitleTrack(int i5) {
        TrackSelectionParameters trackSelectionParameters;
        this.activeSubtitleIndex = i5;
        String str = this.subtitleOptions.get(i5).f4383a;
        ExoPlayer exoPlayer = this.exoPlayer;
        TrackSelectionParameters.Builder builderBuildUpon = (exoPlayer == null || (trackSelectionParameters = exoPlayer.getTrackSelectionParameters()) == null) ? null : trackSelectionParameters.buildUpon();
        if (builderBuildUpon != null) {
            if (i4.b.b(str, "off")) {
                builderBuildUpon.setTrackTypeDisabled(3, true);
            } else {
                boolean zB = i4.b.b(str, TtmlNode.TEXT_EMPHASIS_AUTO);
                builderBuildUpon.setTrackTypeDisabled(3, false);
                if (zB) {
                    builderBuildUpon.setPreferredTextLanguage(null);
                } else {
                    builderBuildUpon.setPreferredTextLanguage(str);
                }
            }
            TrackSelectionParameters trackSelectionParametersBuild = builderBuildUpon.build();
            i4.b.o(trackSelectionParametersBuild, "build(...)");
            ExoPlayer exoPlayer2 = this.exoPlayer;
            if (exoPlayer2 == null) {
                return;
            }
            exoPlayer2.setTrackSelectionParameters(trackSelectionParametersBuild);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String base64UrlToHex(String str) {
        try {
            String strQ0 = kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.f1(str).toString(), "_", RemoteSettings.FORWARD_SLASH_STRING, false), "-", "+", false);
            int length = strQ0.length() % 4;
            if (length > 0) {
                String strSubstring = "====".substring(length);
                i4.b.o(strSubstring, "substring(...)");
                strQ0 = strQ0.concat(strSubstring);
            }
            byte[] bArrDecode = Base64.decode(strQ0, 0);
            i4.b.m(bArrDecode);
            return kotlin.collections.k.C0(bArrDecode, "", v0.INSTANCE);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bufferingTimeoutRunnable$lambda$5(MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        ExoPlayer exoPlayer = mainActivity.exoPlayer;
        if (exoPlayer == null || !(exoPlayer.isPlaying() || exoPlayer.getPlaybackState() == 3)) {
            mainActivity.runOnUiThread(new s(mainActivity, 13));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bufferingTimeoutRunnable$lambda$5$lambda$4(MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        int size = mainActivity.allChannels.size();
        int i5 = mainActivity.selChanIdx;
        o oVar = (i5 < 0 || i5 >= size) ? null : mainActivity.allChannels.get(i5);
        if (oVar != null) {
            int i6 = mainActivity.consecutiveErrors + 1;
            mainActivity.consecutiveErrors = i6;
            if (i6 <= mainActivity.MAX_CONSECUTIVE_ERRORS) {
                playChannel$default(mainActivity, oVar, 0, true, 2, null);
                return;
            }
            List list = oVar.f4432q;
            int size2 = list.size() * 4;
            if ((!list.isEmpty()) && mainActivity.failoverSourceAttempts < size2) {
                int size3 = (oVar.f4433r + 1) % list.size();
                mainActivity.failoverSourceAttempts++;
                String str = ((i4) list.get(size3)).f4366a;
                oVar.m(size3);
                mainActivity.consecutiveErrors = 0;
                playChannel$default(mainActivity, oVar, 0, true, 2, null);
                return;
            }
            ProgressBar progressBar = mainActivity.playerLoadingIndicator;
            if (progressBar == null) {
                i4.b.l0("playerLoadingIndicator");
                throw null;
            }
            progressBar.setVisibility(8);
            mainActivity.failoverSourceAttempts = 0;
            LinearLayout linearLayout = mainActivity.playerErrorLayout;
            if (linearLayout == null) {
                i4.b.l0("playerErrorLayout");
                throw null;
            }
            linearLayout.setVisibility(0);
            if (mainActivity.isMenuVisible) {
                mainActivity.hideMenu();
            }
            if (mainActivity.isSettingsVisible) {
                mainActivity.isSettingsVisible = false;
                mainActivity.syncDrawerVisibilities();
            }
            TextView textView = (TextView) mainActivity.findViewById(R.id.player_error_message);
            if (textView != null) {
                textView.setText(mainActivity.getString(R.string.error_stream_slow));
            }
            TextView textView2 = (TextView) mainActivity.findViewById(R.id.player_error_detail);
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            TextView textView3 = mainActivity.btnRetryPlay;
            if (textView3 == null) {
                i4.b.l0("btnRetryPlay");
                throw null;
            }
            textView3.setVisibility(0);
            TextView textView4 = mainActivity.btnNextChannel;
            if (textView4 == null) {
                i4.b.l0("btnNextChannel");
                throw null;
            }
            textView4.setVisibility(0);
            TextView textView5 = mainActivity.btnRetryPlay;
            if (textView5 == null) {
                i4.b.l0("btnRetryPlay");
                throw null;
            }
            textView5.requestFocus();
            ExoPlayer exoPlayer = mainActivity.exoPlayer;
            if (exoPlayer != null) {
                exoPlayer.stop();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void buildCategories() {
        LinearLayout linearLayout = this.categoryContainer;
        if (linearLayout == null) {
            i4.b.l0("categoryContainer");
            throw null;
        }
        linearLayout.removeAllViews();
        int size = this.categories.size();
        int i5 = 0;
        int i6 = 0;
        while (i6 < size) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
            LinearLayout linearLayout2 = this.categoryContainer;
            if (linearLayout2 == null) {
                i4.b.l0("categoryContainer");
                throw null;
            }
            View viewInflate = layoutInflaterFrom.inflate(R.layout.item_category_chip, (ViewGroup) linearLayout2, false);
            TextView textView = (TextView) viewInflate.findViewById(R.id.categoryChipText);
            textView.setText(this.categories.get(i6));
            boolean z5 = i6 == this.selCatIdx && !this.isRefreshTvFocused;
            textView.setBackgroundResource(z5 ? R.drawable.chip_focused_bg : R.drawable.category_chip_bg);
            textView.setTextColor(z5 ? getColor(R.color.ion_on_primary_container) : getColor(R.color.ion_on_surface_variant));
            viewInflate.setFocusable(false);
            viewInflate.setOnClickListener(new o0(this, i6, i5));
            LinearLayout linearLayout3 = this.categoryContainer;
            if (linearLayout3 == null) {
                i4.b.l0("categoryContainer");
                throw null;
            }
            linearLayout3.addView(viewInflate);
            i6++;
        }
        scrollToActiveCategory();
        int size2 = this.categories.size();
        int i7 = this.selCatIdx;
        if (i7 < 0 || i7 >= size2) {
            return;
        }
        String str = this.categories.get(i7);
        if (i4.b.b(str, "All")) {
            Button button = this.btnCategoryDialog;
            if (button != null) {
                button.setText(getString(R.string.title_category));
                return;
            } else {
                i4.b.l0("btnCategoryDialog");
                throw null;
            }
        }
        Button button2 = this.btnCategoryDialog;
        if (button2 == null) {
            i4.b.l0("btnCategoryDialog");
            throw null;
        }
        button2.setText(str + " ▾");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildCategories$lambda$121(MainActivity mainActivity, int i5, View view) {
        i4.b.p(mainActivity, "this$0");
        mainActivity.selCatIdx = i5;
        mainActivity.applyCatFilter();
        mainActivity.resetCursorForNewCategory();
        mainActivity.buildCategories();
        mainActivity.updateChannelAdapter();
        mainActivity.syncCursorToAdapter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final okhttp3.b0 buildPermissiveMediaClient() {
        try {
            okhttp3.a0 a0Var = new okhttp3.a0();
            a0Var.b(i2.f.Q(okhttp3.d0.HTTP_2, okhttp3.d0.HTTP_1_1));
            TimeUnit timeUnit = TimeUnit.SECONDS;
            a0Var.a(15L, timeUnit);
            a0Var.c(15L, timeUnit);
            a0Var.f6675h = true;
            a0Var.f6676i = true;
            a0Var.f6670c.add(new w0(this));
            return new okhttp3.b0(a0Var);
        } catch (Exception unused) {
            okhttp3.a0 a0Var2 = new okhttp3.a0();
            a0Var2.b(i2.f.Q(okhttp3.d0.HTTP_2, okhttp3.d0.HTTP_1_1));
            TimeUnit timeUnit2 = TimeUnit.SECONDS;
            a0Var2.a(15L, timeUnit2);
            a0Var2.c(15L, timeUnit2);
            return new okhttp3.b0(a0Var2);
        }
    }

    private final okhttp3.b0 buildSecureHttpClient() {
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            InputStream inputStreamOpenRawResource = getResources().openRawResource(R.raw.isrg_root_x1);
            try {
                Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(inputStreamOpenRawResource);
                i2.f.m(inputStreamOpenRawResource, null);
                KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
                keyStore.load(null, null);
                KeyStore keyStore2 = KeyStore.getInstance("AndroidCAStore");
                keyStore2.load(null, null);
                Enumeration<String> enumerationAliases = keyStore2.aliases();
                i4.b.o(enumerationAliases, "aliases(...)");
                ArrayList<String> list = Collections.list(enumerationAliases);
                i4.b.o(list, "list(...)");
                for (String str : list) {
                    keyStore.setCertificateEntry(str, keyStore2.getCertificate(str));
                }
                keyStore.setCertificateEntry("isrg_root_x1", certificateGenerateCertificate);
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init(keyStore);
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, trustManagerFactory.getTrustManagers(), null);
                okhttp3.a0 a0Var = new okhttp3.a0();
                SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
                i4.b.o(socketFactory, "getSocketFactory(...)");
                TrustManager trustManager = trustManagerFactory.getTrustManagers()[0];
                i4.b.n(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                a0Var.d(socketFactory, (X509TrustManager) trustManager);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                a0Var.a(15L, timeUnit);
                a0Var.c(20L, timeUnit);
                return new okhttp3.b0(a0Var);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    i2.f.m(inputStreamOpenRawResource, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            okhttp3.a0 a0Var2 = new okhttp3.a0();
            TimeUnit timeUnit2 = TimeUnit.SECONDS;
            a0Var2.a(15L, timeUnit2);
            a0Var2.c(20L, timeUnit2);
            return new okhttp3.b0(a0Var2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void channelSwitchRunnable$lambda$0(MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        o oVar = mainActivity.pendingChannelToPlay;
        if (oVar == null) {
            return;
        }
        int i5 = mainActivity.pendingChannelDirection;
        mainActivity.pendingChannelToPlay = null;
        playChannel$default(mainActivity, oVar, i5, false, 4, null);
    }

    private final void checkAndShowAnnouncement(boolean z5, final String str, String str2, String str3, String str4, String str5, String str6) {
        if (!z5 || isFinishing() || isDestroyed()) {
            return;
        }
        AlertDialog alertDialog = this.activeAnnouncementDialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            final SharedPreferences sharedPreferences = getSharedPreferences("announcements", 0);
            if (i4.b.b(str, sharedPreferences.getString("last_seen_version", "0"))) {
                return;
            }
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.dialog_announcement, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.txt_announcement_title);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.txt_announcement_message);
            TextView textView3 = (TextView) viewInflate.findViewById(R.id.txt_announcement_saweria);
            TextView textView4 = (TextView) viewInflate.findViewById(R.id.txt_announcement_coffee);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.img_announcement_qr);
            TextView textView5 = (TextView) viewInflate.findViewById(R.id.btn_announcement_close);
            textView.setText(str2);
            textView2.setText(str3);
            textView3.setText(str4);
            textView4.setText(str5);
            if (str6.length() > 0) {
                Glide.with((androidx.fragment.app.h0) this).load(str6).diskCacheStrategy(DiskCacheStrategy.ALL).into(imageView);
            } else {
                imageView.setVisibility(8);
            }
            final AlertDialog alertDialogCreate = new AlertDialog.Builder(this, R.style.Theme_NerbyTV_Dialog).setView(viewInflate).setCancelable(false).create();
            this.activeAnnouncementDialog = alertDialogCreate;
            textView5.setOnClickListener(new View.OnClickListener() { // from class: com.ion.tv.m0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MainActivity.checkAndShowAnnouncement$lambda$136(sharedPreferences, str, alertDialogCreate, this, view);
                }
            });
            if (this.isTV) {
                textView5.setFocusable(true);
            } else {
                textView5.setFocusable(false);
            }
            if (isFinishing() || isDestroyed()) {
                return;
            }
            alertDialogCreate.show();
            i2.f.i0(alertDialogCreate);
            if (this.isTV) {
                textView5.post(new RunnableC0011r(textView5, 2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAndShowAnnouncement$lambda$136(SharedPreferences sharedPreferences, String str, AlertDialog alertDialog, MainActivity mainActivity, View view) {
        i4.b.p(str, "$version");
        i4.b.p(mainActivity, "this$0");
        sharedPreferences.edit().putString("last_seen_version", str).apply();
        alertDialog.dismiss();
        mainActivity.activeAnnouncementDialog = null;
    }

    private final void checkAndShowMobileStartupDialog(FirebaseRemoteConfig firebaseRemoteConfig) {
        AlertDialog alertDialog = this.activePromoDialog;
        int i5 = 1;
        if (alertDialog == null || !alertDialog.isShowing()) {
            String string = firebaseRemoteConfig.getString("mobile_startup_dialog_show");
            i4.b.o(string, "getString(...)");
            String lowerCase = kotlin.text.x.f1(string).toString().toLowerCase(Locale.ROOT);
            i4.b.o(lowerCase, "toLowerCase(...)");
            if (i4.b.b(lowerCase, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) || i4.b.b(lowerCase, "true")) {
                String str = "Version " + getAppVersionName();
                String string2 = firebaseRemoteConfig.getString("mobile_startup_dialog_message");
                i4.b.o(string2, "getString(...)");
                String string3 = firebaseRemoteConfig.getString("mobile_startup_dialog_btn1_text");
                i4.b.o(string3, "getString(...)");
                String string4 = firebaseRemoteConfig.getString("mobile_startup_dialog_btn1_url");
                i4.b.o(string4, "getString(...)");
                String string5 = firebaseRemoteConfig.getString("mobile_startup_dialog_btn2_text");
                i4.b.o(string5, "getString(...)");
                String string6 = firebaseRemoteConfig.getString("mobile_startup_dialog_btn2_url");
                i4.b.o(string6, "getString(...)");
                try {
                    View viewInflate = LayoutInflater.from(this).inflate(R.layout.dialog_promo, (ViewGroup) null);
                    TextView textView = (TextView) viewInflate.findViewById(R.id.txt_promo_title);
                    TextView textView2 = (TextView) viewInflate.findViewById(R.id.txt_promo_message);
                    TextView textView3 = (TextView) viewInflate.findViewById(R.id.btn_promo_1);
                    TextView textView4 = (TextView) viewInflate.findViewById(R.id.btn_promo_2);
                    TextView textView5 = (TextView) viewInflate.findViewById(R.id.btn_promo_3);
                    if (str.length() > 0) {
                        textView.setText(str);
                    }
                    if (string2.length() > 0) {
                        textView2.setText(string2);
                    }
                    int i6 = 0;
                    if (string3.length() > 0) {
                        textView3.setText(string3);
                        textView3.setVisibility(0);
                        textView3.setOnClickListener(new u(string4, this, i6));
                    } else {
                        textView3.setVisibility(8);
                    }
                    if (string5.length() > 0) {
                        textView4.setText(string5);
                        textView4.setVisibility(0);
                        textView4.setOnClickListener(new u(string6, this, i5));
                    } else {
                        textView4.setVisibility(8);
                    }
                    AlertDialog alertDialogCreate = new AlertDialog.Builder(this, R.style.Theme_NerbyTV_Dialog).setView(viewInflate).setCancelable(false).create();
                    this.activePromoDialog = alertDialogCreate;
                    textView5.setOnClickListener(new q(alertDialogCreate, this, i5));
                    if (isFinishing() || isDestroyed()) {
                        return;
                    }
                    alertDialogCreate.show();
                    i2.f.i0(alertDialogCreate);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAndShowMobileStartupDialog$lambda$140(String str, MainActivity mainActivity, View view) {
        i4.b.p(str, "$btn1Url");
        i4.b.p(mainActivity, "this$0");
        if (str.length() > 0) {
            mainActivity.safeOpenUrl(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAndShowMobileStartupDialog$lambda$141(String str, MainActivity mainActivity, View view) {
        i4.b.p(str, "$btn2Url");
        i4.b.p(mainActivity, "this$0");
        if (str.length() > 0) {
            mainActivity.safeOpenUrl(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAndShowMobileStartupDialog$lambda$142(AlertDialog alertDialog, MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        alertDialog.dismiss();
        mainActivity.activePromoDialog = null;
    }

    private final void checkAndShowTvStartupDialog(FirebaseRemoteConfig firebaseRemoteConfig) {
        AlertDialog alertDialog = this.activePromoDialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            String string = firebaseRemoteConfig.getString("tv_startup_dialog_show");
            i4.b.o(string, "getString(...)");
            String lowerCase = kotlin.text.x.f1(string).toString().toLowerCase(Locale.ROOT);
            i4.b.o(lowerCase, "toLowerCase(...)");
            if (i4.b.b(lowerCase, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) || i4.b.b(lowerCase, "true")) {
                String str = "Version " + getAppVersionName();
                String string2 = firebaseRemoteConfig.getString("tv_startup_dialog_message");
                i4.b.o(string2, "getString(...)");
                String string3 = firebaseRemoteConfig.getString("tv_startup_dialog_url1_title");
                i4.b.o(string3, "getString(...)");
                String string4 = firebaseRemoteConfig.getString("tv_startup_dialog_url1");
                i4.b.o(string4, "getString(...)");
                String string5 = firebaseRemoteConfig.getString("tv_startup_dialog_url2_title");
                i4.b.o(string5, "getString(...)");
                String string6 = firebaseRemoteConfig.getString("tv_startup_dialog_url2");
                i4.b.o(string6, "getString(...)");
                String string7 = firebaseRemoteConfig.getString("tv_startup_dialog_qr_url");
                i4.b.o(string7, "getString(...)");
                try {
                    View viewInflate = LayoutInflater.from(this).inflate(R.layout.dialog_tv_startup, (ViewGroup) null);
                    TextView textView = (TextView) viewInflate.findViewById(R.id.txt_promo_title);
                    TextView textView2 = (TextView) viewInflate.findViewById(R.id.txt_promo_message);
                    TextView textView3 = (TextView) viewInflate.findViewById(R.id.txt_promo_title1);
                    TextView textView4 = (TextView) viewInflate.findViewById(R.id.txt_promo_url1);
                    TextView textView5 = (TextView) viewInflate.findViewById(R.id.txt_promo_title2);
                    TextView textView6 = (TextView) viewInflate.findViewById(R.id.txt_promo_url2);
                    ImageView imageView = (ImageView) viewInflate.findViewById(R.id.img_promo_qr);
                    try {
                        TextView textView7 = (TextView) viewInflate.findViewById(R.id.btn_close);
                        if (str.length() > 0) {
                            textView.setText(str);
                        }
                        if (string2.length() > 0) {
                            textView2.setText(string2);
                        }
                        int i5 = 0;
                        if (string3.length() > 0) {
                            textView3.setText(string3);
                            textView3.setVisibility(0);
                        } else {
                            textView3.setVisibility(8);
                        }
                        if (string4.length() > 0) {
                            textView4.setText(string4);
                            textView4.setVisibility(0);
                        } else {
                            textView4.setVisibility(8);
                        }
                        if (string5.length() > 0) {
                            textView5.setText(string5);
                            textView5.setVisibility(0);
                        } else {
                            textView5.setVisibility(8);
                        }
                        if (string6.length() > 0) {
                            textView6.setText(string6);
                            textView6.setVisibility(0);
                        } else {
                            textView6.setVisibility(8);
                        }
                        if (string7.length() > 0) {
                            imageView.setVisibility(0);
                            Glide.with((androidx.fragment.app.h0) this).load(string7).diskCacheStrategy(DiskCacheStrategy.ALL).into(imageView);
                        } else {
                            imageView.setVisibility(8);
                        }
                        try {
                            AlertDialog alertDialogCreate = new AlertDialog.Builder(this, R.style.Theme_NerbyTV_Dialog).setView(viewInflate).setCancelable(false).create();
                            this.activePromoDialog = alertDialogCreate;
                            textView7.setOnClickListener(new q(alertDialogCreate, this, i5));
                            if (isFinishing() || isDestroyed()) {
                                return;
                            }
                            try {
                                alertDialogCreate.show();
                                i2.f.i0(alertDialogCreate);
                                int i6 = (int) (600 * getResources().getDisplayMetrics().density);
                                double d6 = ((double) getResources().getDisplayMetrics().widthPixels) * 0.9d;
                                if (d6 <= i6) {
                                    i6 = (int) d6;
                                }
                                Window window = alertDialogCreate.getWindow();
                                if (window != null) {
                                    window.setLayout(i6, -2);
                                }
                                textView7.post(new RunnableC0011r(textView7, i5));
                            } catch (Exception e6) {
                                e6.getMessage();
                            }
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAndShowTvStartupDialog$lambda$138(AlertDialog alertDialog, MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        alertDialog.dismiss();
        mainActivity.activePromoDialog = null;
    }

    private final void checkAndShowUpdate(long j5, String str, final String str2, final boolean z5, String str3) {
        int i5;
        int i6;
        TextView textView;
        ProgressBar progressBar;
        Dialog dialog = this.activeUpdateDialog;
        if ((dialog != null && dialog.isShowing()) || getAppVersionCode() >= j5 || isFinishing() || isDestroyed() || str2.length() == 0) {
            return;
        }
        int i7 = 0;
        if (kotlin.text.x.X0(str2, "https://raw.githubusercontent.com/", false) || kotlin.text.x.X0(str2, "https://github.com/", false) || kotlin.text.x.X0(str2, "https://cdn.jsdelivr.net/", false)) {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.dialog_update, (ViewGroup) null);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.txt_update_version_info);
            TextView textView3 = (TextView) viewInflate.findViewById(R.id.txt_update_release_notes);
            View viewFindViewById = viewInflate.findViewById(R.id.btn_update_now);
            View viewFindViewById2 = viewInflate.findViewById(R.id.btn_update_later);
            if (this.isTV) {
                viewFindViewById.setFocusable(true);
                viewFindViewById2.setFocusable(true);
            } else {
                viewFindViewById.setFocusable(false);
                viewFindViewById2.setFocusable(false);
            }
            final View viewFindViewById3 = viewInflate.findViewById(R.id.progress_container);
            ProgressBar progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.progress_bar);
            TextView textView4 = (TextView) viewInflate.findViewById(R.id.txt_progress_percent);
            final View viewFindViewById4 = viewInflate.findViewById(R.id.update_buttons_container);
            String string = getString(R.string.update_version_info, getAppVersionName(), str);
            i4.b.o(string, "getString(...)");
            textView2.setText(Html.fromHtml(string));
            List listV0 = kotlin.text.x.V0(kotlin.text.x.f1(new kotlin.text.o("(?<!\\d)\\s*\\.\\s*(?!\\d)").replace(kotlin.text.x.Q0(str3, "\\n", "\n", false), "\n")).toString(), new String[]{"\n"}, 0, 6);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int size = listV0.size();
            while (i7 < size) {
                String string2 = kotlin.text.x.f1((String) listV0.get(i7)).toString();
                if (string2.length() == 0) {
                    progressBar = progressBar2;
                    textView = textView4;
                    i6 = size;
                } else {
                    i6 = size;
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) string2);
                    textView = textView4;
                    progressBar = progressBar2;
                    spannableStringBuilder.setSpan(new BulletSpan((int) (8 * getResources().getDisplayMetrics().density), textView3.getCurrentTextColor()), length, spannableStringBuilder.length(), 33);
                    if (i7 < listV0.size() - 1) {
                        spannableStringBuilder.append((CharSequence) "\n");
                    }
                }
                i7++;
                size = i6;
                progressBar2 = progressBar;
                textView4 = textView;
            }
            final ProgressBar progressBar3 = progressBar2;
            final TextView textView5 = textView4;
            textView3.setText(spannableStringBuilder);
            final TextView textView6 = viewFindViewById2 instanceof TextView ? (TextView) viewFindViewById2 : null;
            final int i8 = 0;
            viewFindViewById2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ion.tv.v
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z6) {
                    int i9 = i8;
                    TextView textView7 = textView6;
                    switch (i9) {
                        case 0:
                            MainActivity.checkAndShowUpdate$lambda$143(textView7, view, z6);
                            break;
                        default:
                            MainActivity.checkAndShowUpdate$lambda$144(textView7, view, z6);
                            break;
                    }
                }
            });
            final TextView textView7 = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
            final int i9 = 1;
            viewFindViewById.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ion.tv.v
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z6) {
                    int i10 = i9;
                    TextView textView8 = textView7;
                    switch (i10) {
                        case 0:
                            MainActivity.checkAndShowUpdate$lambda$143(textView8, view, z6);
                            break;
                        default:
                            MainActivity.checkAndShowUpdate$lambda$144(textView8, view, z6);
                            break;
                    }
                }
            });
            if (z5) {
                viewFindViewById2.setVisibility(8);
                try {
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    i4.b.n(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.setMarginEnd(0);
                    viewFindViewById.setLayoutParams(layoutParams2);
                } catch (Exception unused) {
                }
            }
            final Dialog dialog2 = new Dialog(this, R.style.Theme_NerbyTV_Dialog);
            dialog2.setContentView(viewInflate);
            dialog2.setCancelable(!z5);
            Window window = dialog2.getWindow();
            if (window != null) {
                i5 = 0;
                window.setBackgroundDrawable(new ColorDrawable(0));
            } else {
                i5 = 0;
            }
            this.activeUpdateDialog = dialog2;
            dialog2.setOnDismissListener(new w(this, i5));
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.ion.tv.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MainActivity.checkAndShowUpdate$lambda$146(viewFindViewById4, viewFindViewById3, dialog2, this, str2, progressBar3, textView5, z5, view);
                }
            });
            viewFindViewById2.setOnClickListener(new y(dialog2, 0));
            dialog2.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.ion.tv.z
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                    return MainActivity.checkAndShowUpdate$lambda$148(z5, this, dialogInterface, i10, keyEvent);
                }
            });
            if (isFinishing() || isDestroyed()) {
                return;
            }
            dialog2.show();
            i2.f.i0(dialog2);
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            int i10 = displayMetrics.widthPixels;
            float f3 = displayMetrics.density;
            int iMin = Math.min(i10 - (((int) f3) * 80), (int) (400 * f3));
            Window window2 = dialog2.getWindow();
            if (window2 != null) {
                window2.setLayout(iMin, -2);
            }
            if (this.isTV) {
                viewFindViewById.post(new androidx.core.view.c0(viewFindViewById, 1));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAndShowUpdate$lambda$143(TextView textView, View view, boolean z5) {
        int i5;
        if (z5) {
            if (textView != null) {
                textView.setTextColor(textView.getContext().getColor(R.color.ion_on_surface));
            }
            if (textView == null) {
                return;
            } else {
                i5 = 1;
            }
        } else {
            if (textView != null) {
                textView.setTextColor(textView.getContext().getColor(R.color.ion_on_surface_variant));
            }
            if (textView == null) {
                return;
            } else {
                i5 = 0;
            }
        }
        textView.setTypeface(null, i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAndShowUpdate$lambda$144(TextView textView, View view, boolean z5) {
        int color;
        if (z5) {
            if (textView == null) {
                return;
            } else {
                color = textView.getContext().getColor(R.color.ion_on_primary_container);
            }
        } else if (textView == null) {
            return;
        } else {
            color = textView.getContext().getColor(R.color.ion_primary);
        }
        textView.setTextColor(color);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAndShowUpdate$lambda$145(MainActivity mainActivity, DialogInterface dialogInterface) {
        i4.b.p(mainActivity, "this$0");
        mainActivity.activeUpdateDialog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAndShowUpdate$lambda$146(View view, View view2, Dialog dialog, MainActivity mainActivity, String str, ProgressBar progressBar, TextView textView, boolean z5, View view3) {
        i4.b.p(dialog, "$dialog");
        i4.b.p(mainActivity, "this$0");
        i4.b.p(str, "$updateUrl");
        view.setVisibility(8);
        view2.setVisibility(0);
        dialog.setCancelable(false);
        kotlinx.coroutines.f0.l(i2.f.H(mainActivity), kotlinx.coroutines.n0.f6144b, new a1(str, mainActivity, progressBar, textView, z5, dialog, view, view2, null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAndShowUpdate$lambda$147(Dialog dialog, View view) {
        i4.b.p(dialog, "$dialog");
        dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean checkAndShowUpdate$lambda$148(boolean z5, MainActivity mainActivity, DialogInterface dialogInterface, int i5, KeyEvent keyEvent) {
        i4.b.p(mainActivity, "this$0");
        if (!z5 || i5 != 4) {
            return false;
        }
        mainActivity.finishAndRemoveTask();
        return true;
    }

    private final void debouncePlayChannel(o oVar, int i5, long j5) {
        this.channelSwitchHandler.removeCallbacksAndMessages(null);
        this.pendingChannelToPlay = oVar;
        this.pendingChannelDirection = i5;
        this.channelSwitchHandler.postDelayed(this.channelSwitchRunnable, j5);
    }

    public static /* synthetic */ void debouncePlayChannel$default(MainActivity mainActivity, o oVar, int i5, long j5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i5 = 0;
        }
        if ((i6 & 4) != 0) {
            j5 = 350;
        }
        mainActivity.debouncePlayChannel(oVar, i5, j5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void detectQualities() {
        String string;
        String str;
        String strB;
        String str2;
        String str3;
        String string2;
        Format format;
        this.qualities.clear();
        this.qualities.add(new b4.f("Auto", 0));
        this.audioOptions.clear();
        this.audioOptions.add(new a("original", "Default"));
        ExoPlayer exoPlayer = this.exoPlayer;
        Tracks currentTracks = exoPlayer != null ? exoPlayer.getCurrentTracks() : null;
        if (currentTracks == null) {
            if (this.activeAudioIndex >= this.audioOptions.size()) {
                this.activeAudioIndex = 0;
            }
            updateBadgeLabels();
            if (this.isSettingsVisible) {
                renderSettingsItems();
                return;
            }
            return;
        }
        com.google.common.collect.b3 groups = currentTracks.getGroups();
        i4.b.o(groups, "getGroups(...)");
        ArrayList<Tracks.Group> arrayList = new ArrayList();
        for (Object obj : groups) {
            if (((Tracks.Group) obj).getType() == 2) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Tracks.Group group : arrayList) {
            int i5 = group.length;
            for (int i6 = 0; i6 < i5; i6++) {
                Format trackFormat = group.getTrackFormat(i6);
                i4.b.o(trackFormat, "getTrackFormat(...)");
                int i7 = trackFormat.height;
                if (i7 > 0 && ((format = (Format) linkedHashMap.get(Integer.valueOf(i7))) == null || trackFormat.bitrate > format.bitrate)) {
                    linkedHashMap.put(Integer.valueOf(i7), trackFormat);
                    linkedHashSet.remove(Integer.valueOf(i7));
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            string = "";
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            int iIntValue = ((Number) entry.getKey()).intValue();
            int i8 = ((Format) entry.getValue()).bitrate;
            if (i8 <= 0) {
                str3 = "";
            } else if (i8 >= 1000000) {
                str3 = String.format(Locale.US, " (%.1f Mbps)", Arrays.copyOf(new Object[]{Double.valueOf(((double) i8) / 1000000.0d)}, 1));
                i4.b.o(str3, "format(...)");
            } else {
                str3 = " (" + (i8 / 1000) + " kbps)";
            }
            if (iIntValue >= 2160) {
                string2 = "4K";
            } else if (iIntValue >= 1440) {
                string2 = "1440p";
            } else if (iIntValue >= 1080) {
                string2 = "1080p";
            } else if (iIntValue >= 720) {
                string2 = "720p";
            } else if (iIntValue >= 480) {
                string2 = "480p";
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(iIntValue);
                sb.append('p');
                string2 = sb.toString();
            }
            if (linkedHashSet.contains(Integer.valueOf(iIntValue))) {
                string = getString(R.string.quality_unsupported);
            }
            i4.b.m(string);
            arrayList2.add(new b4.f(string2 + str3 + string, Integer.valueOf(iIntValue)));
        }
        if (arrayList2.size() > 1) {
            t.g gVar = new t.g(5);
            if (arrayList2.size() > 1) {
                Collections.sort(arrayList2, gVar);
            }
        }
        this.qualities.addAll(arrayList2);
        if (this.qualities.size() > 1) {
            Iterator<b4.f> it2 = this.qualities.iterator();
            int i9 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i9 = -1;
                    break;
                } else if (((Number) it2.next().getSecond()).intValue() == 0) {
                    break;
                } else {
                    i9++;
                }
            }
            if (i9 > 0) {
                this.qualities.add(0, this.qualities.remove(i9));
            }
        }
        com.google.common.collect.b3 groups2 = currentTracks.getGroups();
        i4.b.o(groups2, "getGroups(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : groups2) {
            if (((Tracks.Group) obj2).getType() == 1) {
                arrayList3.add(obj2);
            }
        }
        boolean z5 = !arrayList3.isEmpty();
        String str4 = C.LANGUAGE_UNDETERMINED;
        if (z5) {
            this.audioOptions.clear();
            List<a> list = this.audioOptions;
            String string3 = getString(R.string.track_auto);
            i4.b.o(string3, "getString(...)");
            list.add(new a(TtmlNode.TEXT_EMPHASIS_AUTO, string3));
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                Tracks.Group group2 = (Tracks.Group) it3.next();
                int i10 = group2.length;
                int i11 = 0;
                while (i11 < i10) {
                    Format trackFormat2 = group2.getTrackFormat(i11);
                    i4.b.o(trackFormat2, "getTrackFormat(...)");
                    String str5 = trackFormat2.language;
                    Iterator it4 = it3;
                    if (str5 == null) {
                        str5 = str4;
                    }
                    String localizedLanguageName = getLocalizedLanguageName(str5);
                    Tracks.Group group3 = group2;
                    int i12 = trackFormat2.channelCount;
                    int i13 = i10;
                    if (i12 == 1) {
                        str = string;
                        strB = "Mono";
                    } else if (i12 == 2) {
                        str = string;
                        strB = "Stereo";
                    } else if (i12 == 6) {
                        str = string;
                        strB = "5.1";
                    } else if (i12 == 8) {
                        str = string;
                        strB = "7.1";
                    } else if (i12 > 0) {
                        str = string;
                        strB = p.f.b(new StringBuilder(), trackFormat2.channelCount, " Ch");
                    } else {
                        str = string;
                        strB = str;
                    }
                    int i14 = trackFormat2.bitrate;
                    if (i14 > 0) {
                        str2 = String.format(Locale.US, "%.2f Mbps", Arrays.copyOf(new Object[]{Double.valueOf(((double) i14) / 1000000.0d)}, 1));
                        i4.b.o(str2, "format(...)");
                    } else {
                        str2 = str;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    if (strB.length() > 0) {
                        arrayList4.add(strB);
                    }
                    if (str2.length() > 0) {
                        arrayList4.add(str2);
                    }
                    String strJ = android.support.v4.media.session.a.j(localizedLanguageName, arrayList4.isEmpty() ^ true ? ", ".concat(kotlin.collections.n.S0(arrayList4, ", ", null, null, null, 62)) : str);
                    List<a> list2 = this.audioOptions;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it5 = list2.iterator();
                        do {
                            if (!it5.hasNext()) {
                                this.audioOptions.add(new a(str5, strJ));
                                break;
                            }
                        } while (!i4.b.b(((a) it5.next()).f4313a, str5));
                    } else {
                        this.audioOptions.add(new a(str5, strJ));
                        break;
                        break;
                    }
                    i11++;
                    it3 = it4;
                    group2 = group3;
                    i10 = i13;
                    string = str;
                    str4 = str4;
                }
            }
        }
        String str6 = string;
        String str7 = str4;
        com.google.common.collect.b3 groups3 = currentTracks.getGroups();
        i4.b.o(groups3, "getGroups(...)");
        ArrayList<Tracks.Group> arrayList5 = new ArrayList();
        for (Object obj3 : groups3) {
            if (((Tracks.Group) obj3).getType() == 3) {
                arrayList5.add(obj3);
            }
        }
        this.subtitleOptions.clear();
        List<j4> list3 = this.subtitleOptions;
        String string4 = getString(R.string.track_none);
        i4.b.o(string4, "getString(...)");
        list3.add(new j4("off", string4));
        List<j4> list4 = this.subtitleOptions;
        String string5 = getString(R.string.track_auto);
        i4.b.o(string5, "getString(...)");
        list4.add(new j4(TtmlNode.TEXT_EMPHASIS_AUTO, string5));
        if (!arrayList5.isEmpty()) {
            for (Tracks.Group group4 : arrayList5) {
                int i15 = group4.length;
                for (int i16 = 0; i16 < i15; i16++) {
                    Format trackFormat3 = group4.getTrackFormat(i16);
                    i4.b.o(trackFormat3, "getTrackFormat(...)");
                    String str8 = trackFormat3.language;
                    if (str8 == null) {
                        str8 = str7;
                    }
                    String strJ2 = android.support.v4.media.session.a.j(getLocalizedLanguageName(str8), ((trackFormat3.roleFlags & 1024) != 0 || i4.b.b(trackFormat3.sampleMimeType, MimeTypes.APPLICATION_CEA608) || i4.b.b(trackFormat3.sampleMimeType, MimeTypes.APPLICATION_CEA708)) ? ", CC" : str6);
                    List<j4> list5 = this.subtitleOptions;
                    if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                        Iterator<T> it6 = list5.iterator();
                        do {
                            if (!it6.hasNext()) {
                                this.subtitleOptions.add(new j4(str8, strJ2));
                                break;
                            }
                        } while (!i4.b.b(((j4) it6.next()).f4383a, str8));
                    } else {
                        this.subtitleOptions.add(new j4(str8, strJ2));
                        break;
                    }
                }
            }
        }
        List listV0 = kotlin.text.x.V0(this.preferredVideoResolution, new String[]{","}, 0, 6);
        if (this.isChannelInit) {
            this.isChannelInit = false;
            this.selectedQualities.clear();
            if (i4.b.b(this.preferredVideoResolution, TtmlNode.TEXT_EMPHASIS_AUTO) || listV0.isEmpty()) {
                this.selectedQualities.add(0);
                applyQualityAt(0, false);
            } else {
                Iterator it7 = listV0.iterator();
                while (it7.hasNext()) {
                    int targetHeightForBucket = getTargetHeightForBucket(kotlin.text.x.f1((String) it7.next()).toString());
                    if (targetHeightForBucket > 0) {
                        int size = this.qualities.size();
                        int i17 = Log.LOG_LEVEL_OFF;
                        int i18 = -1;
                        for (int i19 = 1; i19 < size; i19++) {
                            int iAbs = Math.abs(((Number) this.qualities.get(i19).getSecond()).intValue() - targetHeightForBucket);
                            if (iAbs < i17) {
                                i17 = iAbs;
                                i18 = i19;
                            }
                        }
                        if (i18 > 0) {
                            this.selectedQualities.add(Integer.valueOf(i18));
                        }
                    }
                }
                if (this.selectedQualities.isEmpty()) {
                    this.selectedQualities.add(0);
                }
                applyQualityAt(-1, false);
            }
        }
        Set<Integer> set = this.selectedQualities;
        ArrayList arrayList6 = new ArrayList();
        for (Object obj4 : set) {
            int iIntValue2 = ((Number) obj4).intValue();
            if (iIntValue2 >= 0 && iIntValue2 < this.qualities.size()) {
                arrayList6.add(obj4);
            }
        }
        Set setZ0 = kotlin.collections.n.Z0(arrayList6);
        this.selectedQualities.clear();
        if (setZ0.isEmpty()) {
            this.selectedQualities.add(0);
        } else {
            this.selectedQualities.addAll(setZ0);
        }
        if (this.activeAudioIndex >= this.audioOptions.size()) {
            this.activeAudioIndex = 0;
        }
        if (this.activeSubtitleIndex >= this.subtitleOptions.size()) {
            this.activeSubtitleIndex = 0;
        }
        TextView textView = this.tabSubtitle;
        if (textView == null) {
            i4.b.l0("tabSubtitle");
            throw null;
        }
        textView.setVisibility(this.subtitleOptions.size() > 1 ? 0 : 8);
        if (this.subtitleOptions.size() <= 1 && i4.b.b(this.settingsFocus, "subtitle")) {
            this.settingsFocus = "quality";
            Integer num = (Integer) kotlin.collections.n.P0(this.selectedQualities);
            this.settingsFocusedIndex = num != null ? num.intValue() : 0;
        }
        updateBadgeLabels();
        if (this.isSettingsVisible) {
            updateSettingsTabs();
            renderSettingsItems();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final t0 downloadBytes(String str, String str2) {
        int i5 = 0;
        while (i5 < 3) {
            i5++;
            try {
                SharedPreferences sharedPreferences = getSharedPreferences("playlist_cache", 0);
                Charset charset = kotlin.text.a.f5945a;
                String string = sharedPreferences.getString("cached_playlist_token", new String("s3cur3_d0wnl04d_t0k3n".getBytes(), charset));
                if (string == null) {
                    string = "";
                }
                okhttp3.e0 e0Var = new okhttp3.e0();
                e0Var.e(str);
                e0Var.c("User-Agent", BROWSER_USER_AGENT);
                e0Var.c(new String("X-Ion-Token".getBytes(), charset), string);
                if (str2 == null || str2.length() == 0) {
                    e0Var.c("Cache-Control", "no-cache, no-store, must-revalidate");
                    e0Var.c("Pragma", "no-cache");
                } else {
                    e0Var.c("If-None-Match", str2);
                }
                okhttp3.i0 i0VarExecute = FirebasePerfOkHttpClient.execute(buildSecureHttpClient().a(e0Var.b()));
                if (i0VarExecute.f6779o == 304) {
                    return new t0(null, str2, true);
                }
                String strI = okhttp3.i0.i(i0VarExecute, "ETag");
                okhttp3.k0 k0Var = i0VarExecute.f6782r;
                byte[] bArrB = k0Var != null ? k0Var.b() : null;
                if (i0VarExecute.k() && bArrB != null) {
                    if (!(bArrB.length == 0)) {
                        return new t0(bArrB, strI, false);
                    }
                }
            } catch (Exception e6) {
                e6.getMessage();
                if (i5 >= 3) {
                    return new t0(null, null, false);
                }
                try {
                    Thread.sleep(1000L);
                } catch (Exception unused) {
                }
            }
        }
        return new t0(null, null, false);
    }

    public static /* synthetic */ t0 downloadBytes$default(MainActivity mainActivity, String str, String str2, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            str2 = null;
        }
        return mainActivity.downloadBytes(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String extractAttribute(String str, String str2) {
        String strJ = android.support.v4.media.session.a.j(str2, "=\"");
        int iF0 = kotlin.text.x.F0(str, strJ, 0, false, 6);
        if (iF0 < 0) {
            return "";
        }
        int length = strJ.length() + iF0;
        int iF1 = kotlin.text.x.F0(str, "\"", length, false, 4);
        if (length <= 0 || iF1 <= length) {
            return "";
        }
        String strSubstring = str.substring(length, iF1);
        i4.b.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchAndDecryptPlaylist(String str, String str2, String str3, boolean z5, boolean z6, boolean z7) {
        kotlinx.coroutines.f0.l(i2.f.H(this), null, new n1(this, z6, z7, z5, str3, str, str2, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:110:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x01d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c1  */
    public final void fetchAndRegisterClearKeys(String str, String str2) throws InterruptedException {
        s3 s3Var;
        CountDownLatch countDownLatch;
        s3 s3Var2;
        for (int i5 = 1; i5 < 3; i5++) {
            try {
                try {
                    URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection());
                    i4.b.n(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(10000);
                    try {
                        String queryParameter = Uri.parse(str).getQueryParameter("clearkey");
                        if (queryParameter == null) {
                            queryParameter = "";
                        }
                        s3 s3Var3 = this.sessionManager;
                        if (s3Var3 == null) {
                            i4.b.l0("sessionManager");
                            throw null;
                        }
                        LinkedHashMap linkedHashMapM = s3Var3.m(queryParameter);
                        linkedHashMapM.containsKey("View-State");
                        linkedHashMapM.containsKey("Paint-Layer");
                        linkedHashMapM.containsKey("Render-Seq");
                        for (Map.Entry entry : linkedHashMapM.entrySet()) {
                            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                        }
                    } catch (Exception unused) {
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        i4.b.o(inputStream, "getInputStream(...)");
                        Charset charset = StandardCharsets.UTF_8;
                        i4.b.o(charset, "UTF_8");
                        Reader inputStreamReader = new InputStreamReader(inputStream, charset);
                        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                        try {
                            String strZ = i4.b.Z(bufferedReader);
                            i2.f.m(bufferedReader, null);
                            Iterator it = kotlin.text.o.findAll$default(new kotlin.text.o("\\{[^{}]*\\}"), strZ, 0, 2, null).iterator();
                            while (it.hasNext()) {
                                String strGroup = ((kotlin.text.g) ((kotlin.text.e) it.next())).f5959a.group();
                                i4.b.o(strGroup, "group(...)");
                                if (kotlin.text.x.w0(strGroup, "\"kty\"", true) && kotlin.text.x.w0(strGroup, "\"oct\"", true)) {
                                    kotlin.text.p pVar = kotlin.text.p.IGNORE_CASE;
                                    kotlin.text.e eVarFind$default = kotlin.text.o.find$default(new kotlin.text.o("\"k\"\\s*:\\s*\"([A-Za-z0-9_=-]+)\"", pVar), strGroup, 0, 2, null);
                                    kotlin.text.e eVarFind$default2 = kotlin.text.o.find$default(new kotlin.text.o("\"kid\"\\s*:\\s*\"([A-Za-z0-9_=-]+)\"", pVar), strGroup, 0, 2, null);
                                    if (eVarFind$default != null && eVarFind$default2 != null) {
                                        String str3 = (String) ((kotlin.text.f) ((kotlin.text.g) eVarFind$default).a()).get(1);
                                        String str4 = (String) ((kotlin.text.f) ((kotlin.text.g) eVarFind$default2).a()).get(1);
                                        String strBase64UrlToHex = base64UrlToHex(str3);
                                        String strBase64UrlToHex2 = base64UrlToHex(str4);
                                        if (strBase64UrlToHex.length() > 0 && strBase64UrlToHex2.length() > 0) {
                                            b4.f fVar = new b4.f(strBase64UrlToHex2, strBase64UrlToHex);
                                            ConcurrentHashMap<String, b4.f> concurrentHashMap = dynamicClearKeyMap;
                                            concurrentHashMap.put(strBase64UrlToHex2, fVar);
                                            if (str2.length() > 0) {
                                                concurrentHashMap.put(str2, fVar);
                                                Companion.getClass();
                                                concurrentHashMap.put(r0.a(str2), fVar);
                                            }
                                        }
                                    }
                                }
                            }
                            return;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                i2.f.m(bufferedReader, th);
                                throw th2;
                            }
                        }
                    }
                    try {
                        httpURLConnection.disconnect();
                        if (i5 == 1 && responseCode == 302) {
                            s3 s3Var4 = this.sessionManager;
                            if (s3Var4 == null) {
                                i4.b.l0("sessionManager");
                                throw null;
                            }
                            s3Var4.g();
                            CountDownLatch countDownLatch2 = new CountDownLatch(1);
                            s3 s3Var5 = this.sessionManager;
                            if (s3Var5 == null) {
                                i4.b.l0("sessionManager");
                                throw null;
                            }
                            s3Var5.j(new o1(countDownLatch2));
                            countDownLatch2.await(8L, TimeUnit.SECONDS);
                        } else if (i5 != 1) {
                            continue;
                        } else {
                            s3 s3Var6 = this.sessionManager;
                            if (s3Var6 == null) {
                                i4.b.l0("sessionManager");
                                throw null;
                            }
                            s3Var6.b();
                        }
                    } catch (Exception unused2) {
                        if (i5 == 1) {
                            s3Var = this.sessionManager;
                            if (s3Var != null) {
                                i4.b.l0("sessionManager");
                                throw null;
                            }
                            s3Var.g();
                            countDownLatch = new CountDownLatch(1);
                            s3Var2 = this.sessionManager;
                            if (s3Var2 != null) {
                                i4.b.l0("sessionManager");
                                throw null;
                            }
                            s3Var2.j(new p1(countDownLatch));
                            countDownLatch.await(8L, TimeUnit.SECONDS);
                        } else {
                            continue;
                        }
                    }
                } catch (Exception unused3) {
                }
            } catch (Exception unused4) {
            }
            if (i5 == 1) {
                continue;
            } else {
                s3Var = this.sessionManager;
                if (s3Var != null) {
                    i4.b.l0("sessionManager");
                    throw null;
                }
                s3Var.g();
                countDownLatch = new CountDownLatch(1);
                s3Var2 = this.sessionManager;
                if (s3Var2 != null) {
                    i4.b.l0("sessionManager");
                    throw null;
                }
                s3Var2.j(new p1(countDownLatch));
                countDownLatch.await(8L, TimeUnit.SECONDS);
            }
        }
    }

    public static /* synthetic */ void fetchAndRegisterClearKeys$default(MainActivity mainActivity, String str, String str2, int i5, Object obj) throws InterruptedException {
        if ((i5 & 2) != 0) {
            str2 = "";
        }
        mainActivity.fetchAndRegisterClearKeys(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String formatEventBadgeTime(String str) {
        String str2 = "";
        if (str.length() == 0) {
            return "";
        }
        try {
            try {
                String strQ0 = kotlin.text.x.Q0(str, "T", " ", false);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US);
                simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("Asia/Jakarta"));
                Date date = simpleDateFormat.parse(strQ0);
                if (date == null) {
                    return "";
                }
                String str3 = new SimpleDateFormat("d MMM HH:mm", Locale.getDefault()).format(date);
                i4.b.m(str3);
                return str3;
            } catch (Exception unused) {
                String strQ1 = kotlin.text.x.Q0(str, "T", " ", false);
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
                simpleDateFormat2.setTimeZone(DesugarTimeZone.getTimeZone("Asia/Jakarta"));
                Date date2 = simpleDateFormat2.parse(strQ1);
                if (date2 == null) {
                    return "";
                }
                str2 = new SimpleDateFormat("d MMM HH:mm", Locale.getDefault()).format(date2);
                i4.b.m(str2);
                return str2;
            }
        } catch (Exception unused2) {
        }
        i4.b.m(str2);
        return str2;
    }

    private final String formatReadableDateTime(String str) {
        String str2 = "";
        if (str.length() == 0) {
            return "";
        }
        try {
            try {
                String strQ0 = kotlin.text.x.Q0(str, "T", " ", false);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US);
                simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("Asia/Jakarta"));
                Date date = simpleDateFormat.parse(strQ0);
                if (date == null) {
                    return "";
                }
                String str3 = new SimpleDateFormat("HH:mm z ' - ' d MMM", Locale.getDefault()).format(date);
                i4.b.m(str3);
                return str3;
            } catch (Exception unused) {
                String strQ1 = kotlin.text.x.Q0(str, "T", " ", false);
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
                simpleDateFormat2.setTimeZone(DesugarTimeZone.getTimeZone("Asia/Jakarta"));
                Date date2 = simpleDateFormat2.parse(strQ1);
                if (date2 == null) {
                    return "";
                }
                str2 = new SimpleDateFormat("HH:mm z ' - ' d MMM", Locale.getDefault()).format(date2);
                i4.b.m(str2);
                return str2;
            }
        } catch (Exception unused2) {
        }
        i4.b.m(str2);
        return str2;
    }

    private final List<String> getActiveCategoriesList() {
        ArrayList arrayList = new ArrayList();
        if (!this.favoriteChannels.isEmpty()) {
            arrayList.add("⭐ FAVORIT");
        }
        List<String> list = this.categories;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!this.hiddenGroups.contains((String) obj)) {
                arrayList2.add(obj);
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    private final long getAppVersionCode() {
        try {
            PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            return Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
        } catch (Exception unused) {
            return 1L;
        }
    }

    private final String getAppVersionName() {
        try {
            String str = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
            return str == null ? "1.0.0" : str;
        } catch (Exception unused) {
            return "1.0.0";
        }
    }

    private final String getBaseMergeName(String str) {
        String lowerCase = new kotlin.text.o("[^a-zA-Z0-9]").replace(new kotlin.text.o("(?i)\\b(4k|fhd|hd|sd|hevc|h265|50fps|60fps|server\\s*\\d*|backup|vip)\\b").replace(str, ""), "").toLowerCase(Locale.ROOT);
        i4.b.o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    private final String getChannelDisplayString(o oVar) {
        StringBuilder sb;
        String str;
        if (oVar.f4421f.length() != 0) {
            String str2 = oVar.f4422g;
            if (str2.length() != 0) {
                s0 channelEventStatus = getChannelEventStatus(oVar);
                String readableDateTime = formatReadableDateTime(str2);
                int i5 = u0.f4477a[channelEventStatus.ordinal()];
                String str3 = oVar.f4421f;
                if (i5 == 1) {
                    sb = new StringBuilder();
                    sb.append(oVar.f4416a);
                    str = " | ⏳ JADWAL ";
                } else if (i5 == 2) {
                    sb = new StringBuilder();
                    sb.append(oVar.f4416a);
                    str = " | 🔴 LIVE ";
                } else {
                    if (i5 != 3) {
                        return oVar.f4416a;
                    }
                    sb = new StringBuilder();
                    sb.append(oVar.f4416a);
                    str = " | ";
                }
                sb.append(str);
                sb.append(str3);
                sb.append(" (");
                sb.append(readableDateTime);
                sb.append(')');
                return sb.toString();
            }
        }
        String str4 = oVar.f4424i;
        return str4.length() == 0 ? oVar.f4416a : str4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final s0 getChannelEventStatus(o oVar) {
        if (oVar.f4421f.length() != 0) {
            String str = oVar.f4422g;
            if (str.length() != 0) {
                long isoDateTime = parseIsoDateTime(str);
                if (isoDateTime == 0) {
                    return s0.NONE;
                }
                if (System.currentTimeMillis() - isoDateTime < 0) {
                    return s0.SCHEDULED;
                }
                return isEventPassedDuration(oVar) ? s0.PASSED : s0.LIVE;
            }
        }
        return s0.NONE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getCleanChannelName(String str) {
        String strReplace = new kotlin.text.o("\\s*([(\\[{][^)\\]}]+[)\\]}])\\s*$").replace(str, "");
        Iterator it = i2.f.Q(" - ", " | ").iterator();
        while (it.hasNext()) {
            int iF0 = kotlin.text.x.F0(strReplace, (String) it.next(), 0, false, 6);
            if (iF0 != -1) {
                strReplace = strReplace.substring(0, iF0);
                i4.b.o(strReplace, "substring(...)");
            }
        }
        return kotlin.text.x.f1(strReplace).toString();
    }

    private final String getDefaultDecoderMode() {
        return isEmulatorDevice() ? "software" : "hardware";
    }

    private final String getFriendlyErrorMessage(PlaybackException playbackException) {
        String message;
        String string;
        int i5;
        String string2;
        Throwable cause = playbackException.getCause();
        if (cause == null || (message = cause.getMessage()) == null) {
            message = "";
        }
        String simpleName = cause != null ? cause.getClass().getSimpleName() : null;
        String str = simpleName != null ? simpleName : "";
        int i6 = playbackException.errorCode;
        if ((6000 > i6 || i6 >= 7000) && !kotlin.text.x.w0(str, "Drm", true) && !kotlin.text.x.w0(str, "License", true) && !kotlin.text.x.w0(message, "DRM", true) && !kotlin.text.x.w0(message, "license", true) && !kotlin.text.x.w0(message, "key", true)) {
            if (cause instanceof HttpDataSource.InvalidResponseCodeException) {
                int i7 = ((HttpDataSource.InvalidResponseCodeException) cause).responseCode;
                if (i7 == 403) {
                    string2 = getString(R.string.error_403);
                } else if (i7 != 404) {
                    string2 = getString(i7 != 509 ? R.string.error_generic_server : R.string.error_509);
                } else {
                    string2 = getString(R.string.error_404);
                }
                i4.b.o(string2, "getString(...)");
                return string2;
            }
            if (kotlin.text.x.w0(message, "Response code: 403", false) || kotlin.text.x.w0(message, "403", false)) {
                string = getString(R.string.error_403);
            } else if (kotlin.text.x.w0(message, "Response code: 404", false) || kotlin.text.x.w0(message, "404", false)) {
                string = getString(R.string.error_404);
            } else if ((cause instanceof ConnectException) || (cause instanceof SocketTimeoutException) || (cause instanceof UnknownHostException) || kotlin.text.x.w0(message, "Unable to connect", true) || kotlin.text.x.w0(message, "timeout", true)) {
                i5 = R.string.error_connection_busy;
            } else if (kotlin.text.x.w0(str, "UnrecognizedInputFormatException", false) || kotlin.text.x.w0(message, "unrecognized", true)) {
                i5 = R.string.error_stream_format;
            } else {
                i5 = (kotlin.text.x.w0(str, "DecoderInitializationException", false) || kotlin.text.x.w0(str, "Codec", true)) ? R.string.error_format_unsupported : R.string.error_generic_load;
            }
            i4.b.o(string, "getString(...)");
            return string;
        }
        i5 = R.string.error_drm;
        string = getString(i5);
        i4.b.o(string, "getString(...)");
        return string;
    }

    private final String getLocalizedLanguageName(String str) {
        String strValueOf;
        String strValueOf2;
        String lowerCase = kotlin.text.x.f1(str).toString().toLowerCase(Locale.ROOT);
        i4.b.o(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() == 0 || i4.b.b(lowerCase, C.LANGUAGE_UNDETERMINED) || i4.b.b(lowerCase, "original")) {
            return "Default";
        }
        try {
            Locale locale = new Locale(TtmlNode.ATTR_ID);
            Locale locale2 = new Locale(lowerCase);
            String displayLanguage = locale2.getDisplayLanguage(locale);
            i4.b.m(displayLanguage);
            if (displayLanguage.length() > 0 && !i4.b.b(displayLanguage, lowerCase)) {
                if (displayLanguage.length() <= 0) {
                    return displayLanguage;
                }
                StringBuilder sb = new StringBuilder();
                char cCharAt = displayLanguage.charAt(0);
                sb.append((Object) (Character.isLowerCase(cCharAt) ? i4.b.m0(cCharAt, locale) : String.valueOf(cCharAt)));
                String strSubstring = displayLanguage.substring(1);
                i4.b.o(strSubstring, "substring(...)");
                sb.append(strSubstring);
                return sb.toString();
            }
            Locale locale3 = Locale.ENGLISH;
            String displayLanguage2 = locale2.getDisplayLanguage(locale3);
            i4.b.m(displayLanguage2);
            if (displayLanguage2.length() > 0 && !i4.b.b(displayLanguage2, lowerCase)) {
                if (displayLanguage2.length() <= 0) {
                    return displayLanguage2;
                }
                StringBuilder sb2 = new StringBuilder();
                char cCharAt2 = displayLanguage2.charAt(0);
                if (Character.isLowerCase(cCharAt2)) {
                    i4.b.o(locale3, "ENGLISH");
                    strValueOf2 = i4.b.m0(cCharAt2, locale3);
                } else {
                    strValueOf2 = String.valueOf(cCharAt2);
                }
                sb2.append((Object) strValueOf2);
                String strSubstring2 = displayLanguage2.substring(1);
                i4.b.o(strSubstring2, "substring(...)");
                sb2.append(strSubstring2);
                return sb2.toString();
            }
            if (lowerCase.length() <= 0) {
                return lowerCase;
            }
            StringBuilder sb3 = new StringBuilder();
            char cCharAt3 = lowerCase.charAt(0);
            if (Character.isLowerCase(cCharAt3)) {
                Locale locale4 = Locale.getDefault();
                i4.b.o(locale4, "getDefault(...)");
                strValueOf = i4.b.m0(cCharAt3, locale4);
            } else {
                strValueOf = String.valueOf(cCharAt3);
            }
            sb3.append((Object) strValueOf);
            String strSubstring3 = lowerCase.substring(1);
            i4.b.o(strSubstring3, "substring(...)");
            sb3.append(strSubstring3);
            return sb3.toString();
        } catch (Exception unused) {
        }
    }

    private final LinearLayout getMenuPanel() {
        LinearLayout linearLayout = this.channelListDrawer;
        if (linearLayout != null) {
            return linearLayout;
        }
        i4.b.l0("channelListDrawer");
        throw null;
    }

    private final String getResolutionBucket(int i5) {
        if (i5 <= 0) {
            return TtmlNode.TEXT_EMPHASIS_AUTO;
        }
        if (i5 >= 2160) {
            return "4k";
        }
        if (i5 >= 1440) {
            return "1440p";
        }
        if (i5 >= 1080) {
            return "1080p";
        }
        if (i5 >= 720) {
            return "720p";
        }
        if (i5 >= 480) {
            return "480p";
        }
        return i5 >= 360 ? "360p" : "240p";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSourceName(String str) {
        String strSubstring;
        kotlin.text.e eVarMatchEntire = new kotlin.text.o(".*?[(\\[{]([^)\\]}]+)[)\\]}]\\s*$").matchEntire(kotlin.text.x.f1(str).toString());
        if (eVarMatchEntire == null) {
            for (String str2 : i2.f.Q(" - ", " | ")) {
                int iF0 = kotlin.text.x.F0(str, str2, 0, false, 6);
                if (iF0 != -1) {
                    strSubstring = str.substring(str2.length() + iF0);
                    i4.b.o(strSubstring, "substring(...)");
                }
            }
            return "Default";
        }
        strSubstring = (String) ((kotlin.text.f) ((kotlin.text.g) eVarMatchEntire).a()).get(1);
        return kotlin.text.x.f1(strSubstring).toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x0058 A[RETURN, SYNTHETIC] */
    private final int getTargetHeightForBucket(String str) {
        switch (str) {
            case "4k":
                return 2160;
            case "240p":
                return PsExtractor.VIDEO_STREAM_MASK;
            case "360p":
                return 360;
            case "480p":
                return 480;
            case "720p":
                return 720;
            case "1080p":
                return 1080;
            case "1440p":
                return 1440;
            default:
                return 0;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final boolean handleSettingsKey(KeyEvent keyEvent) {
        List list;
        List list2;
        Integer num;
        Integer num2;
        if (keyEvent.getAction() != 0) {
            return true;
        }
        int size = this.allChannels.size();
        int i5 = this.selChanIdx;
        o oVar = (i5 < 0 || i5 >= size) ? null : this.allChannels.get(i5);
        int keyCode = keyEvent.getKeyCode();
        int size2 = 0;
        if (keyCode == 4) {
            this.isSettingsVisible = false;
            syncDrawerVisibilities();
            return true;
        }
        if (keyCode != 66) {
            int size3 = 2;
            switch (keyCode) {
                case 19:
                    String str = this.settingsFocus;
                    switch (str.hashCode()) {
                        case -2060497896:
                            if (str.equals("subtitle")) {
                                list = this.subtitleOptions;
                                size2 = list.size();
                            }
                            break;
                        case -896505829:
                            if (str.equals("source") && oVar != null && (list = oVar.f4432q) != null) {
                                size2 = list.size();
                            }
                            break;
                        case 93166550:
                            if (str.equals(MimeTypes.BASE_TYPE_AUDIO)) {
                                list = this.audioOptions;
                                size2 = list.size();
                            }
                            break;
                        case 651215103:
                            if (str.equals("quality")) {
                                list = this.qualities;
                                size2 = list.size();
                            }
                            break;
                        case 1542433860:
                            if (str.equals("decoder")) {
                                size2 = 2;
                            }
                            break;
                    }
                    if (size2 > 0) {
                        int i6 = this.settingsFocusedIndex;
                        this.settingsFocusedIndex = i6 > 0 ? i6 - 1 : size2 - 1;
                    }
                    renderSettingsItems();
                    break;
                case 20:
                    String str2 = this.settingsFocus;
                    switch (str2.hashCode()) {
                        case -2060497896:
                            if (!str2.equals("subtitle")) {
                                size3 = 0;
                            } else {
                                list2 = this.subtitleOptions;
                            }
                            break;
                        case -896505829:
                            size3 = (str2.equals("source") && oVar != null && (list2 = oVar.f4432q) != null) ? list2.size() : 0;
                            break;
                        case 93166550:
                            if (!str2.equals(MimeTypes.BASE_TYPE_AUDIO)) {
                                size3 = 0;
                            } else {
                                list2 = this.audioOptions;
                            }
                            break;
                        case 651215103:
                            if (!str2.equals("quality")) {
                                size3 = 0;
                            } else {
                                list2 = this.qualities;
                            }
                            break;
                        case 1542433860:
                            if (!str2.equals("decoder")) {
                                size3 = 0;
                            }
                            break;
                        default:
                            size3 = 0;
                            break;
                    }
                    if (size3 > 0) {
                        int i7 = this.settingsFocusedIndex;
                        this.settingsFocusedIndex = i7 < size3 - 1 ? i7 + 1 : 0;
                    }
                    renderSettingsItems();
                    break;
                case 21:
                    ArrayList arrayListU = i2.f.U("quality", "source", MimeTypes.BASE_TYPE_AUDIO);
                    if (this.subtitleOptions.size() > 1) {
                        arrayListU.add("subtitle");
                    }
                    int iIndexOf = arrayListU.indexOf(this.settingsFocus);
                    if (iIndexOf <= 0) {
                        this.isSettingsVisible = false;
                        syncDrawerVisibilities();
                    } else {
                        String str3 = (String) arrayListU.get(iIndexOf - 1);
                        this.settingsFocus = str3;
                        switch (str3.hashCode()) {
                            case -2060497896:
                                if (str3.equals("subtitle")) {
                                    size2 = this.activeSubtitleIndex;
                                }
                                break;
                            case -896505829:
                                if (str3.equals("source") && oVar != null) {
                                    size2 = oVar.f4433r;
                                }
                                break;
                            case 93166550:
                                if (str3.equals(MimeTypes.BASE_TYPE_AUDIO)) {
                                    size2 = this.activeAudioIndex;
                                }
                                break;
                            case 651215103:
                                if (str3.equals("quality") && (num = (Integer) kotlin.collections.n.P0(this.selectedQualities)) != null) {
                                    size2 = num.intValue();
                                }
                                break;
                            case 1542433860:
                                if (str3.equals("decoder") && i4.b.b(getSharedPreferences("settings", 0).getString("decoder_mode", getDefaultDecoderMode()), "software")) {
                                    size2 = 1;
                                }
                                break;
                        }
                        this.settingsFocusedIndex = size2;
                        updateSettingsTabs();
                        renderSettingsItems();
                    }
                    break;
                case 22:
                    ArrayList arrayListU2 = i2.f.U("quality", "source", MimeTypes.BASE_TYPE_AUDIO);
                    if (this.subtitleOptions.size() > 1) {
                        arrayListU2.add("subtitle");
                    }
                    int iIndexOf2 = arrayListU2.indexOf(this.settingsFocus);
                    if (iIndexOf2 < arrayListU2.size() - 1) {
                        String str4 = (String) arrayListU2.get(iIndexOf2 + 1);
                        this.settingsFocus = str4;
                        switch (str4.hashCode()) {
                            case -2060497896:
                                if (str4.equals("subtitle")) {
                                    size2 = this.activeSubtitleIndex;
                                }
                                break;
                            case -896505829:
                                if (str4.equals("source") && oVar != null) {
                                    size2 = oVar.f4433r;
                                }
                                break;
                            case 93166550:
                                if (str4.equals(MimeTypes.BASE_TYPE_AUDIO)) {
                                    size2 = this.activeAudioIndex;
                                }
                                break;
                            case 651215103:
                                if (str4.equals("quality") && (num2 = (Integer) kotlin.collections.n.P0(this.selectedQualities)) != null) {
                                    size2 = num2.intValue();
                                }
                                break;
                            case 1542433860:
                                if (str4.equals("decoder") && i4.b.b(getSharedPreferences("settings", 0).getString("decoder_mode", getDefaultDecoderMode()), "software")) {
                                    size2 = 1;
                                }
                                break;
                        }
                        this.settingsFocusedIndex = size2;
                        updateSettingsTabs();
                        renderSettingsItems();
                    }
                    break;
            }
            return true;
        }
        applySettingsSelection();
        renderSettingsItems();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String hexToBase64Url(String str) {
        String strQ0 = kotlin.text.x.Q0(kotlin.text.x.Q0(str, " ", "", false), ":", "", false);
        int length = strQ0.length() / 2;
        byte[] bArr = new byte[length];
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = i5 * 2;
            String strSubstring = strQ0.substring(i6, i6 + 2);
            i4.b.o(strSubstring, "substring(...)");
            i4.b.q(16);
            bArr[i5] = (byte) Integer.parseInt(strSubstring, 16);
        }
        String strEncodeToString = Base64.encodeToString(bArr, 11);
        i4.b.o(strEncodeToString, "encodeToString(...)");
        return kotlin.text.x.f1(strEncodeToString).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] hexToBytes(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i5 = 0; i5 < length; i5 += 2) {
            bArr[i5 / 2] = (byte) (Character.digit(str.charAt(i5 + 1), 16) + (Character.digit(str.charAt(i5), 16) << 4));
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideBadgeRunnable$lambda$9(MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        LinearLayout linearLayout = mainActivity.persistentContainer;
        if (linearLayout == null) {
            i4.b.l0("persistentContainer");
            throw null;
        }
        linearLayout.setVisibility(8);
        LinearLayout linearLayout2 = mainActivity.channelInfoBadge;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        } else {
            i4.b.l0("channelInfoBadge");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideBrightnessRunnable$lambda$11(MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        if (mainActivity.isPlayerControlsVisible) {
            return;
        }
        LinearLayout linearLayout = mainActivity.brightnessIndicatorLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        } else {
            i4.b.l0("brightnessIndicatorLayout");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideControlsRunnable$lambda$8(MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        mainActivity.hidePlayerControls();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideGuideRunnable$lambda$6(MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        LinearLayout linearLayout = mainActivity.navigationGuideOverlay;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        } else {
            i4.b.l0("navigationGuideOverlay");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideIndicatorRunnable$lambda$7(MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        LinearLayout linearLayout = mainActivity.channelIndicator;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        } else {
            i4.b.l0("channelIndicator");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideMenu() {
        this.isMenuVisible = false;
        syncDrawerVisibilities();
    }

    private final void hidePlayerControls() {
        RelativeLayout relativeLayout = this.playerControlsContainer;
        if (relativeLayout == null) {
            i4.b.l0("playerControlsContainer");
            throw null;
        }
        relativeLayout.setVisibility(8);
        this.isPlayerControlsVisible = false;
        this.backHandler.removeCallbacks(this.hideControlsRunnable);
        if (this.isTV) {
            return;
        }
        LinearLayout linearLayout = this.brightnessIndicatorLayout;
        if (linearLayout == null) {
            i4.b.l0("brightnessIndicatorLayout");
            throw null;
        }
        linearLayout.setVisibility(8);
        LinearLayout linearLayout2 = this.volumeIndicatorLayout;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        } else {
            i4.b.l0("volumeIndicatorLayout");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideUnlockRunnable$lambda$10(MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        ImageButton imageButton = mainActivity.btnPlayerUnlock;
        if (imageButton != null) {
            imageButton.setVisibility(8);
        } else {
            i4.b.l0("btnPlayerUnlock");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideVolumeRunnable$lambda$12(MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        if (mainActivity.isPlayerControlsVisible) {
            return;
        }
        LinearLayout linearLayout = mainActivity.volumeIndicatorLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        } else {
            i4.b.l0("volumeIndicatorLayout");
            throw null;
        }
    }

    private final void initDrmProvisioningCheck() {
        try {
            Signature[] signatureArr = getPackageManager().getPackageInfo(getPackageName(), 64).signatures;
            StringBuilder sb = new StringBuilder();
            Charset charset = kotlin.text.a.f5945a;
            sb.append(new String("00:DB:4F:24:69:FF".getBytes(), charset));
            sb.append(new String(":A4:25:82:BF:AD:43".getBytes(), charset));
            sb.append(new String(":91:DE:8F:A1:FB:AE".getBytes(), charset));
            sb.append(new String(":B8:CE:13:14:80:31".getBytes(), charset));
            sb.append(new String(":E2:97:B5:6B:60:5E:75:BD".getBytes(), charset));
            List listQ = i2.f.Q(sb.toString(), new String("D1:4D:3E:59:04:9E".getBytes(), charset) + new String(":1E:E4:E5:66:5C:B5".getBytes(), charset) + new String(":4E:E7:C5:5A:48:08".getBytes(), charset) + new String(":99:55:E5:C9:2C:CF".getBytes(), charset) + new String(":1E:20:C3:D9:83:E7:42:9A".getBytes(), charset));
            if (signatureArr != null) {
                androidx.core.view.k1 k1Var = new androidx.core.view.k1(signatureArr);
                while (k1Var.hasNext()) {
                    Signature signature = (Signature) k1Var.next();
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    messageDigest.update(signature.toByteArray());
                    byte[] bArrDigest = messageDigest.digest();
                    i4.b.m(bArrDigest);
                    String upperCase = kotlin.collections.k.C0(bArrDigest, ":", q1.INSTANCE).toUpperCase(Locale.ROOT);
                    i4.b.o(upperCase, "toUpperCase(...)");
                    if (listQ.contains(upperCase)) {
                        return;
                    }
                }
            }
            Toast.makeText(this, "Perangkat tidak mendukung pemutaran konten terproteksi. Gunakan perangkat resmi.", 1).show();
            finishAffinity();
        } catch (Exception e6) {
            e6.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initExoPlayer() {
        if (this.playerView == null) {
            return;
        }
        OkHttpDataSource.Factory factory = new OkHttpDataSource.Factory(buildPermissiveMediaClient());
        factory.setUserAgent(activeUserAgent);
        this.httpDataSourceFactory = factory;
        int i5 = 0;
        int i6 = 1;
        if (this.sharedDrmSessionManager == null) {
            t1 t1Var = new t1(this);
            DefaultDrmSessionManager defaultDrmSessionManagerBuild = new DefaultDrmSessionManager.Builder().setUuidAndExoMediaDrmProvider(C.CLEARKEY_UUID, new f0(this, i5)).setMultiSession(true).setPlayClearSamplesWithoutKeys(true).setUseDrmSessionsForClearContent(2, 1).build(t1Var);
            i4.b.o(defaultDrmSessionManagerBuild, "build(...)");
            DefaultDrmSessionManager defaultDrmSessionManagerBuild2 = new DefaultDrmSessionManager.Builder().setUuidAndExoMediaDrmProvider(C.WIDEVINE_UUID, new androidx.media3.exoplayer.drm.g(i6)).setMultiSession(true).setPlayClearSamplesWithoutKeys(true).setUseDrmSessionsForClearContent(2, 1).build(t1Var);
            i4.b.o(defaultDrmSessionManagerBuild2, "build(...)");
            this.sharedDrmSessionManager = new h(defaultDrmSessionManagerBuild, defaultDrmSessionManagerBuild2);
        }
        DrmSessionManagerProvider drmSessionManagerProvider = new DrmSessionManagerProvider() { // from class: com.ion.tv.g0
            @Override // androidx.media3.exoplayer.drm.DrmSessionManagerProvider
            public final DrmSessionManager get(MediaItem mediaItem) {
                return MainActivity.initExoPlayer$lambda$68(this.f4355a, mediaItem);
            }
        };
        DataSource.Factory factory2 = new DataSource.Factory() { // from class: com.ion.tv.h0
            @Override // androidx.media3.datasource.DataSource.Factory
            public final DataSource createDataSource() {
                return MainActivity.initExoPlayer$lambda$69(this.f4361a);
            }
        };
        DefaultExtractorsFactory tsExtractorFlags = new DefaultExtractorsFactory().setTsExtractorFlags(24);
        i4.b.o(tsExtractorFlags, "setTsExtractorFlags(...)");
        this.hlsMediaSourceFactory = null;
        DefaultMediaSourceFactory drmSessionManagerProvider2 = new DefaultMediaSourceFactory(factory2, tsExtractorFlags).setDrmSessionManagerProvider(drmSessionManagerProvider);
        i4.b.o(drmSessionManagerProvider2, "setDrmSessionManagerProvider(...)");
        this.activeMediaSourceFactory = drmSessionManagerProvider2;
        isEmulatorDevice();
        isTvOrStbBox();
        g gVar = new g(this);
        DefaultLoadControl defaultLoadControlBuild = new DefaultLoadControl.Builder().setBufferDurationsMs(50000, 50000, 1500, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS).build();
        i4.b.o(defaultLoadControlBuild, "build(...)");
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(3).build();
        i4.b.o(audioAttributesBuild, "build(...)");
        getPackageManager().hasSystemFeature("android.software.leanback");
        DefaultTrackSelector defaultTrackSelector = new DefaultTrackSelector(this);
        DefaultTrackSelector.Parameters.Builder tunnelingEnabled = defaultTrackSelector.getParameters().buildUpon().setAllowMultipleAdaptiveSelections(true).setAllowVideoMixedMimeTypeAdaptiveness(true).setAllowVideoNonSeamlessAdaptiveness(true).setPreferredAudioLanguages(TtmlNode.ATTR_ID, "ind", "ms", "zlm", "en", "eng").setTunnelingEnabled(false);
        i4.b.o(tunnelingEnabled, "setTunnelingEnabled(...)");
        if (isTvOrStbBox()) {
            tunnelingEnabled.setMaxVideoSize(1920, 1080).setExceedRendererCapabilitiesIfNecessary(false).setExceedVideoConstraintsIfNecessary(false);
        } else {
            tunnelingEnabled.setExceedRendererCapabilitiesIfNecessary(true).setExceedVideoConstraintsIfNecessary(true);
        }
        defaultTrackSelector.setParameters(tunnelingEnabled.build());
        ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(this, gVar).setMediaSourceFactory(drmSessionManagerProvider2).setLoadControl(defaultLoadControlBuild).setAudioAttributes(audioAttributesBuild, true).setTrackSelector(defaultTrackSelector).build();
        i4.b.o(exoPlayerBuild, "build(...)");
        this.exoPlayer = exoPlayerBuild;
        PlayerView playerView = this.playerView;
        if (playerView == null) {
            i4.b.l0("playerView");
            throw null;
        }
        playerView.setPlayer(exoPlayerBuild);
        ExoPlayer exoPlayer = this.exoPlayer;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(true);
        }
        ExoPlayer exoPlayer2 = this.exoPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.setRepeatMode(0);
        }
        ExoPlayer exoPlayer3 = this.exoPlayer;
        if (exoPlayer3 != null) {
            exoPlayer3.setVolume(this.isMuted ? 0.0f : 1.0f);
        }
        ExoPlayer exoPlayer4 = this.exoPlayer;
        if (exoPlayer4 != null) {
            exoPlayer4.addListener(new s1(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExoMediaDrm initExoPlayer$lambda$64(MainActivity mainActivity, UUID uuid) {
        ExoMediaDrm dummyExoMediaDrm;
        String str;
        i4.b.p(mainActivity, "this$0");
        i4.b.p(uuid, "uuid");
        uuid.toString();
        if (i4.b.b(uuid, UUID.fromString("1077efec-c0b2-4d02-ace3-3c1e52e2fb4b")) || i4.b.b(uuid, UUID.fromString("e2719d58-a985-b3c9-781a-b030af78d30e")) || i4.b.b(uuid, C.CLEARKEY_UUID)) {
            uuid = C.CLEARKEY_UUID;
        }
        i4.b.m(uuid);
        uuid.toString();
        try {
            dummyExoMediaDrm = FrameworkMediaDrm.newInstance(uuid);
            i4.b.m(dummyExoMediaDrm);
        } catch (Throwable unused) {
            uuid.toString();
            mainActivity.runOnUiThread(new s(mainActivity, 14));
            dummyExoMediaDrm = new DummyExoMediaDrm();
        }
        if (!i4.b.b(uuid, C.CLEARKEY_UUID)) {
            return dummyExoMediaDrm;
        }
        b4.f fVar = activeClearKey;
        if (fVar == null || (str = (String) fVar.getFirst()) == null) {
            str = "";
        }
        return new e3(dummyExoMediaDrm, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initExoPlayer$lambda$64$lambda$63(MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        LinearLayout linearLayout = mainActivity.playerErrorLayout;
        if (linearLayout == null) {
            i4.b.l0("playerErrorLayout");
            throw null;
        }
        linearLayout.setVisibility(0);
        if (mainActivity.isMenuVisible) {
            mainActivity.hideMenu();
        }
        if (mainActivity.isSettingsVisible) {
            mainActivity.isSettingsVisible = false;
            mainActivity.syncDrawerVisibilities();
        }
        TextView textView = (TextView) mainActivity.findViewById(R.id.player_error_message);
        if (textView != null) {
            textView.setText(R.string.error_failed_to_load);
        }
        ProgressBar progressBar = mainActivity.playerLoadingIndicator;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        } else {
            i4.b.l0("playerLoadingIndicator");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExoMediaDrm initExoPlayer$lambda$65(UUID uuid) {
        ExoMediaDrm dummyExoMediaDrm;
        i4.b.p(uuid, "uuid");
        try {
            dummyExoMediaDrm = FrameworkMediaDrm.newInstance(uuid);
            i4.b.m(dummyExoMediaDrm);
        } catch (Throwable unused) {
            dummyExoMediaDrm = new DummyExoMediaDrm();
        }
        if (i4.b.b(uuid, C.WIDEVINE_UUID) && (dummyExoMediaDrm instanceof FrameworkMediaDrm)) {
            try {
                dummyExoMediaDrm.setPropertyString("securityLevel", "L3");
            } catch (Throwable unused2) {
            }
        }
        return dummyExoMediaDrm;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DrmSessionManager initExoPlayer$lambda$68(MainActivity mainActivity, MediaItem mediaItem) {
        String string;
        Uri uri;
        i4.b.p(mainActivity, "this$0");
        i4.b.p(mediaItem, "mediaItem");
        MediaItem.LocalConfiguration localConfiguration = mediaItem.localConfiguration;
        if (localConfiguration == null || (uri = localConfiguration.uri) == null || (string = uri.toString()) == null) {
            string = mediaItem.mediaId;
        }
        i4.b.m(string);
        if (!kotlin.text.x.A0(activeDrmType, "com.widevine.alpha") || activeDrmLicenseUrl.length() <= 0) {
            Companion.getClass();
            b4.f fVarB = r0.b(string);
            if (fVarB != null && mainActivity.sharedDrmSessionManager != null) {
                DrmSessionManager drmSessionManager = mainActivity.sharedDrmSessionManager;
                i4.b.m(drmSessionManager);
                return new f(drmSessionManager, i2.f.P(fVarB.getFirst()));
            }
            kotlin.text.y.j1(60, string);
        } else {
            try {
                return new DefaultDrmSessionManager.Builder().setUuidAndExoMediaDrmProvider(C.WIDEVINE_UUID, new f0(mainActivity, 1)).setMultiSession(false).build(new HttpMediaDrmCallback(activeDrmLicenseUrl, new u1(mainActivity)));
            } catch (Exception unused) {
            }
        }
        return DrmSessionManager.DRM_UNSUPPORTED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExoMediaDrm initExoPlayer$lambda$68$lambda$67(MainActivity mainActivity, UUID uuid) {
        i4.b.p(mainActivity, "this$0");
        i4.b.p(uuid, "uuid");
        try {
            FrameworkMediaDrm frameworkMediaDrmNewInstance = FrameworkMediaDrm.newInstance(uuid);
            i4.b.o(frameworkMediaDrmNewInstance, "newInstance(...)");
            if (!i4.b.b(uuid, C.WIDEVINE_UUID)) {
                return frameworkMediaDrmNewInstance;
            }
            try {
                frameworkMediaDrmNewInstance.setPropertyString("securityLevel", "L3");
                return frameworkMediaDrmNewInstance;
            } catch (Exception unused) {
                return frameworkMediaDrmNewInstance;
            }
        } catch (Throwable unused2) {
            mainActivity.runOnUiThread(new s(mainActivity, 15));
            return new DummyExoMediaDrm();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initExoPlayer$lambda$68$lambda$67$lambda$66(MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        LinearLayout linearLayout = mainActivity.playerErrorLayout;
        if (linearLayout == null) {
            i4.b.l0("playerErrorLayout");
            throw null;
        }
        linearLayout.setVisibility(0);
        if (mainActivity.isMenuVisible) {
            mainActivity.hideMenu();
        }
        if (mainActivity.isSettingsVisible) {
            mainActivity.isSettingsVisible = false;
            mainActivity.syncDrawerVisibilities();
        }
        TextView textView = (TextView) mainActivity.findViewById(R.id.player_error_message);
        if (textView != null) {
            textView.setText(R.string.error_failed_to_load);
        }
        ProgressBar progressBar = mainActivity.playerLoadingIndicator;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        } else {
            i4.b.l0("playerLoadingIndicator");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DataSource initExoPlayer$lambda$69(MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        OkHttpDataSource.Factory factory = mainActivity.httpDataSourceFactory;
        if (factory == null) {
            i4.b.l0("httpDataSourceFactory");
            throw null;
        }
        OkHttpDataSource okHttpDataSourceCreateDataSource = factory.createDataSource();
        i4.b.o(okHttpDataSourceCreateDataSource, "createDataSource(...)");
        Map<String, String> map = mainActivity.currentHeaders;
        OkHttpDataSource.Factory factory2 = mainActivity.httpDataSourceFactory;
        if (factory2 != null) {
            return new c3(okHttpDataSourceCreateDataSource, map, factory2, mainActivity.refererMap);
        }
        i4.b.l0("httpDataSourceFactory");
        throw null;
    }

    private final void initViews() {
        int i5;
        int i6;
        int i7;
        loadFavoritesAndHidden();
        View viewFindViewById = findViewById(R.id.player_view);
        i4.b.o(viewFindViewById, "findViewById(...)");
        this.playerView = (PlayerView) viewFindViewById;
        if (isTvOrStbBox()) {
            applyAspectRatio(1);
        }
        View viewFindViewById2 = findViewById(R.id.swipeRefreshLayout);
        i4.b.o(viewFindViewById2, "findViewById(...)");
        this.swipeRefreshLayout = (SwipeRefreshLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.channelList);
        i4.b.o(viewFindViewById3, "findViewById(...)");
        this.channelList = (ListView) viewFindViewById3;
        SwipeRefreshLayout swipeRefreshLayout = this.swipeRefreshLayout;
        if (swipeRefreshLayout == null) {
            i4.b.l0("swipeRefreshLayout");
            throw null;
        }
        swipeRefreshLayout.setOnRefreshListener(new androidx.media3.common.g(this));
        SwipeRefreshLayout swipeRefreshLayout2 = this.swipeRefreshLayout;
        if (swipeRefreshLayout2 == null) {
            i4.b.l0("swipeRefreshLayout");
            throw null;
        }
        swipeRefreshLayout2.setColorSchemeResources(android.R.color.holo_blue_bright, android.R.color.holo_green_light, android.R.color.holo_orange_light, android.R.color.holo_red_light);
        View viewFindViewById4 = findViewById(R.id.qualityPanel);
        i4.b.o(viewFindViewById4, "findViewById(...)");
        this.qualityPanel = (LinearLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.settings_panel_drawer);
        i4.b.o(viewFindViewById5, "findViewById(...)");
        this.settingsPanelDrawer = (LinearLayout) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.channel_list_drawer);
        i4.b.o(viewFindViewById6, "findViewById(...)");
        this.channelListDrawer = (LinearLayout) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.categoryContainer);
        i4.b.o(viewFindViewById7, "findViewById(...)");
        this.categoryContainer = (LinearLayout) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.categoryScroll);
        i4.b.o(viewFindViewById8, "findViewById(...)");
        this.categoryScroll = (HorizontalScrollView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.btn_refresh_tv_chip);
        i4.b.o(viewFindViewById9, "findViewById(...)");
        this.btnRefreshTvChip = (ImageButton) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.category_pills_container);
        i4.b.o(viewFindViewById10, "findViewById(...)");
        this.categoryPillsContainer = (LinearLayout) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.server_select_container);
        i4.b.o(viewFindViewById11, "findViewById(...)");
        this.serverSelectContainer = (FrameLayout) viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.server_chips_container);
        i4.b.o(viewFindViewById12, "findViewById(...)");
        this.serverChipsContainer = (LinearLayout) viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.loadingIndicator);
        i4.b.o(viewFindViewById13, "findViewById(...)");
        this.loadingIndicator = (ProgressBar) viewFindViewById13;
        View viewFindViewById14 = findViewById(R.id.errorText);
        i4.b.o(viewFindViewById14, "findViewById(...)");
        this.errorText = (TextView) viewFindViewById14;
        View viewFindViewById15 = findViewById(R.id.channelListFrame);
        i4.b.o(viewFindViewById15, "findViewById(...)");
        this.channelListFrame = (FrameLayout) viewFindViewById15;
        View viewFindViewById16 = findViewById(R.id.badgeLogo);
        i4.b.o(viewFindViewById16, "findViewById(...)");
        this.badgeLogo = (ImageView) viewFindViewById16;
        View viewFindViewById17 = findViewById(R.id.badgeChannelName);
        i4.b.o(viewFindViewById17, "findViewById(...)");
        this.badgeChannelName = (TextView) viewFindViewById17;
        View viewFindViewById18 = findViewById(R.id.badgeQualityLabel);
        i4.b.o(viewFindViewById18, "findViewById(...)");
        this.badgeQualityLabel = (TextView) viewFindViewById18;
        View viewFindViewById19 = findViewById(R.id.badgeEpgTitle);
        i4.b.o(viewFindViewById19, "findViewById(...)");
        this.badgeEpgTitle = (TextView) viewFindViewById19;
        View viewFindViewById20 = findViewById(R.id.badgeEpgTime);
        i4.b.o(viewFindViewById20, "findViewById(...)");
        this.badgeEpgTime = (TextView) viewFindViewById20;
        View viewFindViewById21 = findViewById(R.id.badgeAudioLabel);
        i4.b.o(viewFindViewById21, "findViewById(...)");
        this.badgeAudioLabel = (TextView) viewFindViewById21;
        View viewFindViewById22 = findViewById(R.id.badgeRatioLabel);
        i4.b.o(viewFindViewById22, "findViewById(...)");
        this.badgeRatioLabel = (TextView) viewFindViewById22;
        View viewFindViewById23 = findViewById(R.id.channelInfoBadge);
        i4.b.o(viewFindViewById23, "findViewById(...)");
        this.channelInfoBadge = (LinearLayout) viewFindViewById23;
        View viewFindViewById24 = findViewById(R.id.navigation_guide_overlay);
        i4.b.o(viewFindViewById24, "findViewById(...)");
        this.navigationGuideOverlay = (LinearLayout) viewFindViewById24;
        View viewFindViewById25 = findViewById(R.id.persistent_badges_container);
        i4.b.o(viewFindViewById25, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById25;
        this.persistentContainer = linearLayout;
        linearLayout.setVisibility(8);
        View viewFindViewById26 = findViewById(R.id.persistent_logo);
        i4.b.o(viewFindViewById26, "findViewById(...)");
        this.persistentLogo = (ImageView) viewFindViewById26;
        View viewFindViewById27 = findViewById(R.id.persistent_name);
        i4.b.o(viewFindViewById27, "findViewById(...)");
        this.persistentName = (TextView) viewFindViewById27;
        View viewFindViewById28 = findViewById(R.id.persistent_quality);
        i4.b.o(viewFindViewById28, "findViewById(...)");
        this.persistentQuality = (TextView) viewFindViewById28;
        View viewFindViewById29 = findViewById(R.id.persistent_audio);
        i4.b.o(viewFindViewById29, "findViewById(...)");
        this.persistentAudio = (TextView) viewFindViewById29;
        View viewFindViewById30 = findViewById(R.id.persistent_ratio);
        i4.b.o(viewFindViewById30, "findViewById(...)");
        this.persistentRatio = (TextView) viewFindViewById30;
        View viewFindViewById31 = findViewById(R.id.settings_recycler_view);
        i4.b.o(viewFindViewById31, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById31;
        this.settingsRecyclerView = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        View viewFindViewById32 = findViewById(R.id.tab_quality);
        i4.b.o(viewFindViewById32, "findViewById(...)");
        this.tabQuality = (TextView) viewFindViewById32;
        View viewFindViewById33 = findViewById(R.id.tab_audio);
        i4.b.o(viewFindViewById33, "findViewById(...)");
        this.tabAudio = (TextView) viewFindViewById33;
        View viewFindViewById34 = findViewById(R.id.tab_subtitle);
        i4.b.o(viewFindViewById34, "findViewById(...)");
        this.tabSubtitle = (TextView) viewFindViewById34;
        View viewFindViewById35 = findViewById(R.id.tab_source);
        i4.b.o(viewFindViewById35, "findViewById(...)");
        this.tabSource = (TextView) viewFindViewById35;
        View viewFindViewById36 = findViewById(R.id.player_overlay_container);
        i4.b.o(viewFindViewById36, "findViewById(...)");
        this.playerOverlayContainer = (RelativeLayout) viewFindViewById36;
        View viewFindViewById37 = findViewById(R.id.player_overlay);
        i4.b.o(viewFindViewById37, "findViewById(...)");
        this.playerOverlay = viewFindViewById37;
        View viewFindViewById38 = findViewById(R.id.player_loading_indicator);
        i4.b.o(viewFindViewById38, "findViewById(...)");
        this.playerLoadingIndicator = (ProgressBar) viewFindViewById38;
        View viewFindViewById39 = findViewById(R.id.player_error_layout);
        i4.b.o(viewFindViewById39, "findViewById(...)");
        this.playerErrorLayout = (LinearLayout) viewFindViewById39;
        View viewFindViewById40 = findViewById(R.id.btn_retry_play);
        i4.b.o(viewFindViewById40, "findViewById(...)");
        this.btnRetryPlay = (TextView) viewFindViewById40;
        View viewFindViewById41 = findViewById(R.id.btn_next_channel);
        i4.b.o(viewFindViewById41, "findViewById(...)");
        this.btnNextChannel = (TextView) viewFindViewById41;
        View viewFindViewById42 = findViewById(R.id.btn_category_dialog);
        i4.b.o(viewFindViewById42, "findViewById(...)");
        this.btnCategoryDialog = (Button) viewFindViewById42;
        View viewFindViewById43 = findViewById(R.id.list_offline_container);
        i4.b.o(viewFindViewById43, "findViewById(...)");
        this.listOfflineContainer = (LinearLayout) viewFindViewById43;
        View viewFindViewById44 = findViewById(R.id.btn_reload_playlist);
        i4.b.o(viewFindViewById44, "findViewById(...)");
        Button button = (Button) viewFindViewById44;
        this.btnReloadPlaylist = button;
        button.setOnClickListener(new b0(this, 12));
        boolean zIsTvOrStbBox = isTvOrStbBox();
        this.isTV = zIsTvOrStbBox;
        Button button2 = this.btnCategoryDialog;
        if (button2 == null) {
            i4.b.l0("btnCategoryDialog");
            throw null;
        }
        button2.setVisibility(zIsTvOrStbBox ? 8 : 0);
        LinearLayout linearLayout2 = this.categoryPillsContainer;
        if (linearLayout2 == null) {
            i4.b.l0("categoryPillsContainer");
            throw null;
        }
        linearLayout2.setVisibility(this.isTV ? 0 : 8);
        HorizontalScrollView horizontalScrollView = this.categoryScroll;
        if (horizontalScrollView == null) {
            i4.b.l0("categoryScroll");
            throw null;
        }
        horizontalScrollView.setVisibility(this.isTV ? 0 : 8);
        ImageButton imageButton = this.btnRefreshTvChip;
        if (imageButton == null) {
            i4.b.l0("btnRefreshTvChip");
            throw null;
        }
        imageButton.setVisibility(this.isTV ? 0 : 8);
        ImageButton imageButton2 = this.btnRefreshTvChip;
        if (imageButton2 == null) {
            i4.b.l0("btnRefreshTvChip");
            throw null;
        }
        imageButton2.setOnClickListener(new b0(this, 19));
        final View viewFindViewById45 = findViewById(R.id.ad_sidebar_container);
        final View viewFindViewById46 = findViewById(R.id.btn_container_ads);
        final ImageView imageView = (ImageView) findViewById(R.id.img_banner_ad);
        View viewFindViewById47 = findViewById(R.id.btn_community);
        i4.b.o(viewFindViewById47, "findViewById(...)");
        this.btnCommunity = (Button) viewFindViewById47;
        View viewFindViewById48 = findViewById(R.id.btn_saweria);
        i4.b.o(viewFindViewById48, "findViewById(...)");
        this.btnSaweria = (Button) viewFindViewById48;
        Button button3 = this.btnCategoryDialog;
        if (button3 == null) {
            i4.b.l0("btnCategoryDialog");
            throw null;
        }
        button3.setOnClickListener(new b0(this, 20));
        viewFindViewById45.setVisibility(this.isTV ? 8 : 0);
        Button button4 = this.btnCommunity;
        if (button4 == null) {
            i4.b.l0("btnCommunity");
            throw null;
        }
        button4.setOnClickListener(new b0(this, 21));
        Button button5 = this.btnSaweria;
        if (button5 == null) {
            i4.b.l0("btnSaweria");
            throw null;
        }
        button5.setOnClickListener(new b0(this, 22));
        int i8 = 2;
        try {
            final FirebaseRemoteConfig firebaseRemoteConfig = FirebaseRemoteConfig.getInstance();
            i4.b.o(firebaseRemoteConfig, "getInstance(...)");
            FirebaseRemoteConfigSettings firebaseRemoteConfigSettingsBuild = new FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(0L).build();
            i4.b.o(firebaseRemoteConfigSettingsBuild, "build(...)");
            firebaseRemoteConfig.setConfigSettingsAsync(firebaseRemoteConfigSettingsBuild);
            b4.f[] fVarArr = new b4.f[10];
            fVarArr[0] = new b4.f("mobile_banner_type", 0L);
            fVarArr[1] = new b4.f("mobile_banner_json_data", "");
            fVarArr[2] = new b4.f("mobile_button1_text", "Gabung Komunitas");
            fVarArr[3] = new b4.f("mobile_button1_url", "");
            fVarArr[4] = new b4.f("mobile_button2_text", "Saweria");
            try {
                fVarArr[5] = new b4.f("mobile_button2_url", "");
                fVarArr[6] = new b4.f("tv_banner_type", 0L);
                fVarArr[7] = new b4.f("tv_banner_json_data", "");
                fVarArr[8] = new b4.f("epg_url", "");
                fVarArr[9] = new b4.f("referer_map", "cloudfront.net=https://www.visionplus.id/|visionplus=https://www.visionplus.id/");
                firebaseRemoteConfig.setDefaultsAsync(kotlin.collections.k.D0(fVarArr));
                u2.j jVarFetchAndActivate = firebaseRemoteConfig.fetchAndActivate();
                i5 = 3;
                i7 = 5;
                i6 = 4;
                try {
                    jVarFetchAndActivate.addOnCompleteListener(this, new u2.e() { // from class: com.ion.tv.e0
                        @Override // u2.e
                        public final void onComplete(u2.j jVar) {
                            MainActivity.initViews$lambda$31(this.f4344a, firebaseRemoteConfig, imageView, viewFindViewById45, viewFindViewById46, jVar);
                        }
                    });
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                i5 = 3;
                i6 = 4;
                i7 = 5;
            }
        } catch (Exception unused3) {
            i5 = 3;
            i6 = 4;
            i7 = 5;
        }
        View viewFindViewById49 = findViewById(R.id.btn_power);
        i4.b.o(viewFindViewById49, "findViewById(...)");
        ImageButton imageButton3 = (ImageButton) viewFindViewById49;
        this.btnPower = imageButton3;
        imageButton3.setVisibility(this.isTV ? 8 : 0);
        ImageButton imageButton4 = this.btnPower;
        if (imageButton4 == null) {
            i4.b.l0("btnPower");
            throw null;
        }
        imageButton4.setOnClickListener(new b0(this, 23));
        View viewFindViewById50 = findViewById(R.id.player_controls_container);
        i4.b.o(viewFindViewById50, "findViewById(...)");
        this.playerControlsContainer = (RelativeLayout) viewFindViewById50;
        View viewFindViewById51 = findViewById(R.id.btn_player_volume);
        i4.b.o(viewFindViewById51, "findViewById(...)");
        this.btnPlayerVolume = (ImageButton) viewFindViewById51;
        View viewFindViewById52 = findViewById(R.id.btn_player_aspect);
        i4.b.o(viewFindViewById52, "findViewById(...)");
        this.btnPlayerAspect = (ImageButton) viewFindViewById52;
        View viewFindViewById53 = findViewById(R.id.btn_player_quality);
        i4.b.o(viewFindViewById53, "findViewById(...)");
        this.btnPlayerQuality = (ImageButton) viewFindViewById53;
        View viewFindViewById54 = findViewById(R.id.btn_player_playlist);
        i4.b.o(viewFindViewById54, "findViewById(...)");
        this.btnPlayerPlaylist = (ImageButton) viewFindViewById54;
        View viewFindViewById55 = findViewById(R.id.btn_player_fullscreen);
        i4.b.o(viewFindViewById55, "findViewById(...)");
        this.btnPlayerFullscreen = (ImageButton) viewFindViewById55;
        View viewFindViewById56 = findViewById(R.id.btn_player_back);
        i4.b.o(viewFindViewById56, "findViewById(...)");
        this.btnPlayerBack = (ImageButton) viewFindViewById56;
        View viewFindViewById57 = findViewById(R.id.txt_player_channel_name);
        i4.b.o(viewFindViewById57, "findViewById(...)");
        this.txtPlayerChannelName = (TextView) viewFindViewById57;
        View viewFindViewById58 = findViewById(R.id.btn_player_pip);
        i4.b.o(viewFindViewById58, "findViewById(...)");
        this.btnPlayerPip = (ImageButton) viewFindViewById58;
        View viewFindViewById59 = findViewById(R.id.btn_player_lock);
        i4.b.o(viewFindViewById59, "findViewById(...)");
        this.btnPlayerLock = (ImageButton) viewFindViewById59;
        View viewFindViewById60 = findViewById(R.id.btn_player_unlock);
        i4.b.o(viewFindViewById60, "findViewById(...)");
        this.btnPlayerUnlock = (ImageButton) viewFindViewById60;
        View viewFindViewById61 = findViewById(R.id.btn_player_prev);
        i4.b.o(viewFindViewById61, "findViewById(...)");
        this.btnPlayerPrev = (ImageButton) viewFindViewById61;
        View viewFindViewById62 = findViewById(R.id.btn_player_play_pause);
        i4.b.o(viewFindViewById62, "findViewById(...)");
        this.btnPlayerPlayPause = (ImageButton) viewFindViewById62;
        View viewFindViewById63 = findViewById(R.id.brightness_indicator_layout);
        i4.b.o(viewFindViewById63, "findViewById(...)");
        this.brightnessIndicatorLayout = (LinearLayout) viewFindViewById63;
        View viewFindViewById64 = findViewById(R.id.brightness_percent_text);
        i4.b.o(viewFindViewById64, "findViewById(...)");
        this.brightnessPercentText = (TextView) viewFindViewById64;
        View viewFindViewById65 = findViewById(R.id.brightness_fill_view);
        i4.b.o(viewFindViewById65, "findViewById(...)");
        this.brightnessFillView = viewFindViewById65;
        View viewFindViewById66 = findViewById(R.id.brightness_empty_view);
        i4.b.o(viewFindViewById66, "findViewById(...)");
        this.brightnessEmptyView = viewFindViewById66;
        View viewFindViewById67 = findViewById(R.id.volume_indicator_layout);
        i4.b.o(viewFindViewById67, "findViewById(...)");
        this.volumeIndicatorLayout = (LinearLayout) viewFindViewById67;
        View viewFindViewById68 = findViewById(R.id.volume_percent_text);
        i4.b.o(viewFindViewById68, "findViewById(...)");
        this.volumePercentText = (TextView) viewFindViewById68;
        View viewFindViewById69 = findViewById(R.id.volume_fill_view);
        i4.b.o(viewFindViewById69, "findViewById(...)");
        this.volumeFillView = viewFindViewById69;
        View viewFindViewById70 = findViewById(R.id.volume_empty_view);
        i4.b.o(viewFindViewById70, "findViewById(...)");
        this.volumeEmptyView = viewFindViewById70;
        View viewFindViewById71 = findViewById(R.id.btn_player_next);
        i4.b.o(viewFindViewById71, "findViewById(...)");
        this.btnPlayerNext = (ImageButton) viewFindViewById71;
        View viewFindViewById72 = findViewById(R.id.channel_indicator);
        i4.b.o(viewFindViewById72, "findViewById(...)");
        this.channelIndicator = (LinearLayout) viewFindViewById72;
        View viewFindViewById73 = findViewById(R.id.indicator_prev_container);
        i4.b.o(viewFindViewById73, "findViewById(...)");
        this.indicatorPrevContainer = (LinearLayout) viewFindViewById73;
        View viewFindViewById74 = findViewById(R.id.txt_indicator_prev_name);
        i4.b.o(viewFindViewById74, "findViewById(...)");
        this.txtIndicatorPrevName = (TextView) viewFindViewById74;
        View viewFindViewById75 = findViewById(R.id.indicator_curr_container);
        i4.b.o(viewFindViewById75, "findViewById(...)");
        this.indicatorCurrContainer = (LinearLayout) viewFindViewById75;
        View viewFindViewById76 = findViewById(R.id.img_indicator_curr_logo);
        i4.b.o(viewFindViewById76, "findViewById(...)");
        this.imgIndicatorCurrLogo = (ImageView) viewFindViewById76;
        View viewFindViewById77 = findViewById(R.id.txt_indicator_curr_letter);
        i4.b.o(viewFindViewById77, "findViewById(...)");
        this.txtIndicatorCurrLetter = (TextView) viewFindViewById77;
        View viewFindViewById78 = findViewById(R.id.txt_indicator_curr_name);
        i4.b.o(viewFindViewById78, "findViewById(...)");
        this.txtIndicatorCurrName = (TextView) viewFindViewById78;
        View viewFindViewById79 = findViewById(R.id.txt_indicator_curr_info);
        i4.b.o(viewFindViewById79, "findViewById(...)");
        this.txtIndicatorCurrInfo = (TextView) viewFindViewById79;
        View viewFindViewById80 = findViewById(R.id.indicator_next_container);
        i4.b.o(viewFindViewById80, "findViewById(...)");
        this.indicatorNextContainer = (LinearLayout) viewFindViewById80;
        View viewFindViewById81 = findViewById(R.id.txt_indicator_next_name);
        i4.b.o(viewFindViewById81, "findViewById(...)");
        this.txtIndicatorNextName = (TextView) viewFindViewById81;
        View viewFindViewById82 = findViewById(R.id.network_status_bar);
        i4.b.o(viewFindViewById82, "findViewById(...)");
        this.networkStatusBar = viewFindViewById82;
        View viewFindViewById83 = findViewById(R.id.txt_network_status);
        i4.b.o(viewFindViewById83, "findViewById(...)");
        this.txtNetworkStatus = (TextView) viewFindViewById83;
        registerNetworkCallback();
        ImageButton imageButton5 = this.btnPlayerVolume;
        if (imageButton5 == null) {
            i4.b.l0("btnPlayerVolume");
            throw null;
        }
        imageButton5.setOnClickListener(new b0(this, 24));
        ImageButton imageButton6 = this.btnPlayerAspect;
        if (imageButton6 == null) {
            i4.b.l0("btnPlayerAspect");
            throw null;
        }
        imageButton6.setOnClickListener(new b0(this, 25));
        TextView textView = this.btnRetryPlay;
        if (textView == null) {
            i4.b.l0("btnRetryPlay");
            throw null;
        }
        textView.setOnClickListener(new b0(this, i8));
        TextView textView2 = this.btnNextChannel;
        if (textView2 == null) {
            i4.b.l0("btnNextChannel");
            throw null;
        }
        textView2.setOnClickListener(new b0(this, i5));
        ImageButton imageButton7 = this.btnPlayerQuality;
        if (imageButton7 == null) {
            i4.b.l0("btnPlayerQuality");
            throw null;
        }
        imageButton7.setOnClickListener(new b0(this, i6));
        ImageButton imageButton8 = this.btnPlayerPlaylist;
        if (imageButton8 == null) {
            i4.b.l0("btnPlayerPlaylist");
            throw null;
        }
        imageButton8.setOnClickListener(new b0(this, i7));
        ImageButton imageButton9 = this.btnPlayerFullscreen;
        if (imageButton9 == null) {
            i4.b.l0("btnPlayerFullscreen");
            throw null;
        }
        imageButton9.setOnClickListener(new b0(this, 6));
        ImageButton imageButton10 = this.btnPlayerBack;
        if (imageButton10 == null) {
            i4.b.l0("btnPlayerBack");
            throw null;
        }
        imageButton10.setOnClickListener(new b0(this, 7));
        ImageButton imageButton11 = this.btnPlayerPip;
        if (imageButton11 == null) {
            i4.b.l0("btnPlayerPip");
            throw null;
        }
        imageButton11.setOnClickListener(new b0(this, 8));
        ImageButton imageButton12 = this.btnPlayerLock;
        if (imageButton12 == null) {
            i4.b.l0("btnPlayerLock");
            throw null;
        }
        imageButton12.setOnClickListener(new b0(this, 9));
        ImageButton imageButton13 = this.btnPlayerUnlock;
        if (imageButton13 == null) {
            i4.b.l0("btnPlayerUnlock");
            throw null;
        }
        imageButton13.setOnClickListener(new b0(this, 10));
        ImageButton imageButton14 = this.btnPlayerPrev;
        if (imageButton14 == null) {
            i4.b.l0("btnPlayerPrev");
            throw null;
        }
        imageButton14.setOnClickListener(new b0(this, 11));
        ImageButton imageButton15 = this.btnPlayerNext;
        if (imageButton15 == null) {
            i4.b.l0("btnPlayerNext");
            throw null;
        }
        imageButton15.setOnClickListener(new b0(this, 13));
        ImageButton imageButton16 = this.btnPlayerPlayPause;
        if (imageButton16 == null) {
            i4.b.l0("btnPlayerPlayPause");
            throw null;
        }
        imageButton16.setOnClickListener(new b0(this, 14));
        View viewFindViewById84 = findViewById(R.id.tv_screen_area);
        Object systemService = getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        i4.b.n(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        final AudioManager audioManager = (AudioManager) systemService;
        viewFindViewById84.setOnTouchListener(new View.OnTouchListener() { // from class: com.ion.tv.c0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return MainActivity.initViews$lambda$55(this.f4319c, audioManager, view, motionEvent);
            }
        });
        TextView textView3 = this.tabQuality;
        if (textView3 == null) {
            i4.b.l0("tabQuality");
            throw null;
        }
        textView3.setOnClickListener(new b0(this, 15));
        TextView textView4 = this.tabAudio;
        if (textView4 == null) {
            i4.b.l0("tabAudio");
            throw null;
        }
        textView4.setOnClickListener(new b0(this, 16));
        TextView textView5 = this.tabSubtitle;
        if (textView5 == null) {
            i4.b.l0("tabSubtitle");
            throw null;
        }
        textView5.setOnClickListener(new b0(this, 17));
        TextView textView6 = this.tabSource;
        if (textView6 == null) {
            i4.b.l0("tabSource");
            throw null;
        }
        textView6.setOnClickListener(new b0(this, 18));
        ListView listView = this.channelList;
        if (listView == null) {
            i4.b.l0("channelList");
            throw null;
        }
        listView.setFocusable(false);
        ListView listView2 = this.channelList;
        if (listView2 == null) {
            i4.b.l0("channelList");
            throw null;
        }
        listView2.setFocusableInTouchMode(false);
        ListView listView3 = this.channelList;
        if (listView3 == null) {
            i4.b.l0("channelList");
            throw null;
        }
        listView3.setItemsCanFocus(false);
        ListView listView4 = this.channelList;
        if (listView4 == null) {
            i4.b.l0("channelList");
            throw null;
        }
        listView4.setClickable(true);
        ListView listView5 = this.channelList;
        if (listView5 == null) {
            i4.b.l0("channelList");
            throw null;
        }
        listView5.setTranscriptMode(0);
        ListView listView6 = this.channelList;
        if (listView6 != null) {
            listView6.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.ion.tv.d0
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView adapterView, View view, int i9, long j5) {
                    MainActivity.initViews$lambda$61(this.f4337c, adapterView, view, i9, j5);
                }
            });
        } else {
            i4.b.l0("channelList");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$21(MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        mainActivity.loadSecurePlaylist(false, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$22(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        LinearLayout linearLayout = mainActivity.listOfflineContainer;
        if (linearLayout == null) {
            i4.b.l0("listOfflineContainer");
            throw null;
        }
        linearLayout.setVisibility(8);
        ProgressBar progressBar = mainActivity.loadingIndicator;
        if (progressBar == null) {
            i4.b.l0("loadingIndicator");
            throw null;
        }
        progressBar.setVisibility(0);
        mainActivity.loadSecurePlaylist(true, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$23(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        mainActivity.loadSecurePlaylist(false, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$24(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        mainActivity.showCategoryDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$25(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        if (mainActivity.isTV) {
            mainActivity.showAboutDialog("https://t.me/ion_tv", "https://saweria.co/iontv");
        } else {
            mainActivity.safeOpenUrl("https://t.me/ion_tv");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$26(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        if (mainActivity.isTV) {
            mainActivity.showAboutDialog("https://t.me/ion_tv", "https://saweria.co/iontv");
        } else {
            mainActivity.safeOpenUrl("https://saweria.co/iontv");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$31(MainActivity mainActivity, FirebaseRemoteConfig firebaseRemoteConfig, ImageView imageView, View view, View view2, u2.j jVar) {
        String string;
        i4.b.p(mainActivity, "this$0");
        i4.b.p(firebaseRemoteConfig, "$remoteConfig");
        i4.b.p(jVar, "task");
        int i5 = 1;
        if (!mainActivity.hasShownStartupDialogs && !mainActivity.isFinishing() && !mainActivity.isDestroyed()) {
            mainActivity.hasShownStartupDialogs = true;
            if (mainActivity.isTV) {
                mainActivity.checkAndShowTvStartupDialog(firebaseRemoteConfig);
            } else {
                mainActivity.checkAndShowMobileStartupDialog(firebaseRemoteConfig);
            }
            long j5 = firebaseRemoteConfig.getLong("latest_version_code");
            String string2 = firebaseRemoteConfig.getString("latest_version_name");
            i4.b.o(string2, "getString(...)");
            String string3 = firebaseRemoteConfig.getString("update_url");
            i4.b.o(string3, "getString(...)");
            boolean z5 = firebaseRemoteConfig.getBoolean("update_force");
            String string4 = firebaseRemoteConfig.getString("update_release_notes");
            i4.b.o(string4, "getString(...)");
            mainActivity.checkAndShowUpdate(j5, string2, string3, z5, string4);
        }
        int i6 = 0;
        if (mainActivity.isTV) {
            int i7 = (int) firebaseRemoteConfig.getLong("tv_banner_type");
            string = firebaseRemoteConfig.getString("tv_banner_json_data");
            i4.b.o(string, "getString(...)");
            imageView.setOnClickListener(new b0(mainActivity, i6));
            if (i7 == 1) {
                view.setVisibility(0);
                view2.setVisibility(8);
                imageView.setVisibility(0);
                mainActivity.isBannerVisible = true;
                mainActivity.setupBannerCarousel(string, "", imageView);
                return;
            }
            view.setVisibility(8);
        } else {
            int i8 = (int) firebaseRemoteConfig.getLong("mobile_banner_type");
            string = firebaseRemoteConfig.getString("mobile_banner_json_data");
            i4.b.o(string, "getString(...)");
            String string5 = firebaseRemoteConfig.getString("mobile_button1_text");
            i4.b.o(string5, "getString(...)");
            String string6 = firebaseRemoteConfig.getString("mobile_button1_url");
            i4.b.o(string6, "getString(...)");
            String string7 = firebaseRemoteConfig.getString("mobile_button2_text");
            i4.b.o(string7, "getString(...)");
            String string8 = firebaseRemoteConfig.getString("mobile_button2_url");
            i4.b.o(string8, "getString(...)");
            if (string5.length() > 0) {
                Button button = mainActivity.btnCommunity;
                if (button == null) {
                    i4.b.l0("btnCommunity");
                    throw null;
                }
                button.setText(string5);
            }
            if (string7.length() > 0) {
                Button button2 = mainActivity.btnSaweria;
                if (button2 == null) {
                    i4.b.l0("btnSaweria");
                    throw null;
                }
                button2.setText(string7);
            }
            int i9 = 2;
            if (string6.length() > 0) {
                Button button3 = mainActivity.btnCommunity;
                if (button3 == null) {
                    i4.b.l0("btnCommunity");
                    throw null;
                }
                button3.setOnClickListener(new u(mainActivity, string6, i9));
            }
            if (string8.length() > 0) {
                Button button4 = mainActivity.btnSaweria;
                if (button4 == null) {
                    i4.b.l0("btnSaweria");
                    throw null;
                }
                button4.setOnClickListener(new u(mainActivity, string8, 3));
            }
            imageView.setOnClickListener(new b0(mainActivity, i5));
            view.setVisibility(0);
            if (i8 == 0) {
                view.setVisibility(8);
            } else {
                if (i8 != 1) {
                    if (i8 != 2) {
                        return;
                    }
                    view2.setVisibility(8);
                    imageView.setVisibility(0);
                    mainActivity.isBannerVisible = true;
                    mainActivity.setupBannerCarousel(string, "", imageView);
                    return;
                }
                view2.setVisibility(0);
                imageView.setVisibility(8);
            }
        }
        mainActivity.isBannerVisible = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$31$lambda$27(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        String str = mainActivity.currentBannerClickUrl;
        if (str.length() > 0) {
            mainActivity.safeOpenUrl(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$31$lambda$28(MainActivity mainActivity, String str, View view) {
        i4.b.p(mainActivity, "this$0");
        i4.b.p(str, "$btn1Url");
        mainActivity.safeOpenUrl(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$31$lambda$29(MainActivity mainActivity, String str, View view) {
        i4.b.p(mainActivity, "this$0");
        i4.b.p(str, "$btn2Url");
        mainActivity.safeOpenUrl(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$31$lambda$30(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        String str = mainActivity.currentBannerClickUrl;
        if (str.length() > 0) {
            mainActivity.safeOpenUrl(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$32(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        mainActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$33(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        boolean z5 = !mainActivity.isMuted;
        mainActivity.isMuted = z5;
        ExoPlayer exoPlayer = mainActivity.exoPlayer;
        if (exoPlayer != null) {
            exoPlayer.setVolume(z5 ? 0.0f : 1.0f);
        }
        ImageButton imageButton = mainActivity.btnPlayerVolume;
        if (imageButton == null) {
            i4.b.l0("btnPlayerVolume");
            throw null;
        }
        imageButton.setImageResource(mainActivity.isMuted ? R.drawable.ic_volume_off : R.drawable.ic_volume_up);
        String string = mainActivity.getString(mainActivity.isMuted ? R.string.audio_muted : R.string.audio_unmuted);
        i4.b.m(string);
        Toast.makeText(mainActivity, string, 0).show();
        mainActivity.showPlayerControls();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public static final void initViews$lambda$34(MainActivity mainActivity, View view) {
        String string;
        int i5;
        i4.b.p(mainActivity, "this$0");
        int i6 = (mainActivity.activeScreenIndex + 1) % 3;
        mainActivity.applyAspectRatio(i6);
        if (i6 == 0) {
            string = mainActivity.getString(R.string.aspect_normal);
        } else {
            if (i6 == 1) {
                i5 = R.string.aspect_stretch;
            } else if (i6 != 2) {
                string = mainActivity.getString(R.string.aspect_normal);
            } else {
                i5 = R.string.aspect_zoom;
            }
            string = mainActivity.getString(i5);
        }
        i4.b.m(string);
        Toast.makeText(mainActivity, mainActivity.getString(R.string.screen_size, string), 0).show();
        mainActivity.showPlayerControls();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$35(MainActivity mainActivity, View view) {
        o oVar;
        i4.b.p(mainActivity, "this$0");
        LinearLayout linearLayout = mainActivity.playerErrorLayout;
        if (linearLayout == null) {
            i4.b.l0("playerErrorLayout");
            throw null;
        }
        linearLayout.setVisibility(8);
        ProgressBar progressBar = mainActivity.playerLoadingIndicator;
        if (progressBar == null) {
            i4.b.l0("playerLoadingIndicator");
            throw null;
        }
        progressBar.setVisibility(0);
        if (mainActivity.allChannels.isEmpty()) {
            loadSecurePlaylist$default(mainActivity, true, false, 2, null);
            return;
        }
        mainActivity.consecutiveErrors = 0;
        mainActivity.failoverSourceAttempts = 0;
        int size = mainActivity.allChannels.size();
        int i5 = mainActivity.selChanIdx;
        if (i5 < 0 || i5 >= size) {
            List<o> list = mainActivity.allChannels;
            i4.b.p(list, "<this>");
            oVar = list.isEmpty() ? null : list.get(0);
        } else {
            oVar = mainActivity.allChannels.get(i5);
        }
        o oVar2 = oVar;
        if (oVar2 != null) {
            playChannel$default(mainActivity, oVar2, 0, false, 6, null);
            return;
        }
        ExoPlayer exoPlayer = mainActivity.exoPlayer;
        if (exoPlayer != null) {
            exoPlayer.prepare();
        }
        ExoPlayer exoPlayer2 = mainActivity.exoPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.play();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$40(MainActivity mainActivity, View view) {
        int iIntValue;
        i4.b.p(mainActivity, "this$0");
        LinearLayout linearLayout = mainActivity.playerErrorLayout;
        if (linearLayout == null) {
            i4.b.l0("playerErrorLayout");
            throw null;
        }
        linearLayout.setVisibility(8);
        if (!(!mainActivity.filteredChannels.isEmpty())) {
            if (!mainActivity.allChannels.isEmpty()) {
                mainActivity.skipToNextChannel();
                return;
            }
            return;
        }
        int i5 = mainActivity.hlChanIdx + 1;
        int i6 = 0;
        if (i5 >= mainActivity.filteredChannels.size()) {
            i5 = 0;
        }
        o oVar = mainActivity.filteredChannels.get(i5);
        Iterator<o> it = mainActivity.allChannels.iterator();
        int i7 = 0;
        while (true) {
            if (!it.hasNext()) {
                i7 = -1;
                break;
            }
            o next = it.next();
            if (i4.b.b(next.f4417b, oVar.f4417b) && i4.b.b(next.f4416a, oVar.f4416a)) {
                break;
            } else {
                i7++;
            }
        }
        Integer numValueOf = Integer.valueOf(i7);
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            Iterator<o> it2 = mainActivity.allChannels.iterator();
            int i8 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i8 = -1;
                    break;
                } else if (it2.next() == oVar) {
                    break;
                } else {
                    i8++;
                }
            }
            Integer numValueOf2 = Integer.valueOf(i8);
            Integer num = numValueOf2.intValue() != -1 ? numValueOf2 : null;
            iIntValue = num != null ? num.intValue() : i5;
        }
        if (iIntValue >= 0 && iIntValue < mainActivity.allChannels.size()) {
            i6 = iIntValue;
        }
        mainActivity.selChanIdx = i6;
        mainActivity.hlChanIdx = i5;
        mainActivity.cursorChanIdx = i5;
        playChannel$default(mainActivity, oVar, 0, false, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$41(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        if (!mainActivity.isSettingsVisible) {
            mainActivity.toggleSettings();
        }
        mainActivity.settingsFocus = "quality";
        Integer num = (Integer) kotlin.collections.n.P0(mainActivity.selectedQualities);
        mainActivity.settingsFocusedIndex = num != null ? num.intValue() : 0;
        mainActivity.updateSettingsTabs();
        mainActivity.renderSettingsItems();
        mainActivity.showPlayerControls();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$42(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        if (mainActivity.getResources().getConfiguration().orientation == 2) {
            mainActivity.toggleMenu();
            mainActivity.showPlayerControls();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$43(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        mainActivity.toggleOrientation();
        mainActivity.showPlayerControls();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$44(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        boolean z5 = mainActivity.getResources().getConfiguration().orientation == 1;
        if (mainActivity.isSettingsVisible) {
            mainActivity.isSettingsVisible = false;
            mainActivity.syncDrawerVisibilities();
        } else if (mainActivity.isMenuVisible && !z5) {
            mainActivity.hideMenu();
        } else if (z5) {
            mainActivity.finish();
        } else {
            mainActivity.setRequestedOrientation(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$45(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        boolean zHasSystemFeature = mainActivity.getPackageManager().hasSystemFeature("android.software.leanback");
        boolean zHasSystemFeature2 = mainActivity.getPackageManager().hasSystemFeature("android.software.picture_in_picture");
        if (!zHasSystemFeature && zHasSystemFeature2 && Build.VERSION.SDK_INT >= 26) {
            try {
                com.bumptech.glide.load.resource.bitmap.a.l();
                mainActivity.enterPictureInPictureMode(com.bumptech.glide.load.resource.bitmap.a.f().build());
                return;
            } catch (Exception unused) {
            }
        }
        Toast.makeText(mainActivity, mainActivity.getString(R.string.pip_not_supported), 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$46(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        mainActivity.isPlayerLocked = true;
        mainActivity.hidePlayerControls();
        ImageButton imageButton = mainActivity.btnPlayerUnlock;
        if (imageButton == null) {
            i4.b.l0("btnPlayerUnlock");
            throw null;
        }
        imageButton.setVisibility(0);
        mainActivity.backHandler.removeCallbacks(mainActivity.hideUnlockRunnable);
        mainActivity.backHandler.postDelayed(mainActivity.hideUnlockRunnable, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        Toast.makeText(mainActivity, mainActivity.getString(R.string.screen_locked), 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$47(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        mainActivity.isPlayerLocked = false;
        ImageButton imageButton = mainActivity.btnPlayerUnlock;
        if (imageButton == null) {
            i4.b.l0("btnPlayerUnlock");
            throw null;
        }
        imageButton.setVisibility(8);
        mainActivity.showPlayerControls();
        Toast.makeText(mainActivity, mainActivity.getString(R.string.screen_unlocked), 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$50(MainActivity mainActivity, View view) {
        int i5;
        i4.b.p(mainActivity, "this$0");
        if (!mainActivity.filteredChannels.isEmpty()) {
            int size = mainActivity.allChannels.size();
            int i6 = mainActivity.selChanIdx;
            o oVar = (i6 < 0 || i6 >= size) ? null : mainActivity.allChannels.get(i6);
            int i7 = 0;
            int i8 = -1;
            if (oVar == null) {
                i5 = -1;
                return; // JADX: dangling break -> return
            }
            Iterator<o> it = mainActivity.filteredChannels.iterator();
            i5 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i5 = -1;
                    break;
                } else if (it.next() == oVar) {
                    break;
                } else {
                    i5++;
                }
            }
            int size2 = i5 > 0 ? i5 - 1 : mainActivity.filteredChannels.size() - 1;
            mainActivity.cursorChanIdx = size2;
            o oVar2 = mainActivity.filteredChannels.get(size2);
            Iterator<o> it2 = mainActivity.allChannels.iterator();
            while (it2.hasNext()) {
                if (it2.next() == oVar2) {
                    i8 = i7;
                    break;
                }
                i7++;
            }
            mainActivity.selChanIdx = i8;
            mainActivity.hlChanIdx = mainActivity.cursorChanIdx;
            playChannel$default(mainActivity, oVar2, 0, false, 6, null);
            mainActivity.syncCursorToAdapter();
            mainActivity.showPlayerControls();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$53(MainActivity mainActivity, View view) {
        int i5;
        i4.b.p(mainActivity, "this$0");
        if (!mainActivity.filteredChannels.isEmpty()) {
            int size = mainActivity.allChannels.size();
            int i6 = mainActivity.selChanIdx;
            o oVar = (i6 < 0 || i6 >= size) ? null : mainActivity.allChannels.get(i6);
            int i7 = -1;
            int i8 = 0;
            if (oVar == null) {
                i5 = -1;
                return; // JADX: dangling break -> return
            }
            Iterator<o> it = mainActivity.filteredChannels.iterator();
            i5 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i5 = -1;
                    break;
                } else if (it.next() == oVar) {
                    break;
                } else {
                    i5++;
                }
            }
            int i9 = i5 < mainActivity.filteredChannels.size() + (-1) ? i5 + 1 : 0;
            mainActivity.cursorChanIdx = i9;
            o oVar2 = mainActivity.filteredChannels.get(i9);
            Iterator<o> it2 = mainActivity.allChannels.iterator();
            while (it2.hasNext()) {
                if (it2.next() == oVar2) {
                    i7 = i8;
                    break;
                }
                i8++;
            }
            mainActivity.selChanIdx = i7;
            mainActivity.hlChanIdx = mainActivity.cursorChanIdx;
            playChannel$default(mainActivity, oVar2, 0, false, 6, null);
            mainActivity.syncCursorToAdapter();
            mainActivity.showPlayerControls();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$54(MainActivity mainActivity, View view) {
        ImageButton imageButton;
        int i5;
        i4.b.p(mainActivity, "this$0");
        ExoPlayer exoPlayer = mainActivity.exoPlayer;
        if (exoPlayer == null) {
            return;
        }
        if (exoPlayer.isPlaying()) {
            exoPlayer.pause();
            imageButton = mainActivity.btnPlayerPlayPause;
            if (imageButton == null) {
                i4.b.l0("btnPlayerPlayPause");
                throw null;
            }
            i5 = R.drawable.ic_play;
        } else {
            exoPlayer.play();
            imageButton = mainActivity.btnPlayerPlayPause;
            if (imageButton == null) {
                i4.b.l0("btnPlayerPlayPause");
                throw null;
            }
            i5 = R.drawable.ic_pause;
        }
        imageButton.setImageResource(i5);
        mainActivity.showPlayerControls();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initViews$lambda$55(MainActivity mainActivity, AudioManager audioManager, View view, MotionEvent motionEvent) {
        Handler handler;
        Runnable runnable;
        i4.b.p(mainActivity, "this$0");
        i4.b.p(audioManager, "$audioManager");
        if (mainActivity.isPlayerLocked) {
            if (motionEvent.getAction() == 1) {
                ImageButton imageButton = mainActivity.btnPlayerUnlock;
                if (imageButton == null) {
                    i4.b.l0("btnPlayerUnlock");
                    throw null;
                }
                imageButton.setVisibility(0);
                mainActivity.backHandler.removeCallbacks(mainActivity.hideUnlockRunnable);
                mainActivity.backHandler.postDelayed(mainActivity.hideUnlockRunnable, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            }
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            mainActivity.swipeStartY = motionEvent.getY();
            mainActivity.swipeStartX = motionEvent.getX();
            mainActivity.isSwiping = false;
            mainActivity.maxVolume = audioManager.getStreamMaxVolume(3);
            mainActivity.startVolume = audioManager.getStreamVolume(3);
            float f3 = mainActivity.getWindow().getAttributes().screenBrightness;
            mainActivity.startBrightness = f3;
            if (f3 < 0.0f) {
                mainActivity.startBrightness = 0.5f;
            }
            return true;
        }
        if (action == 1) {
            if (mainActivity.isSwiping) {
                mainActivity.backHandler.postDelayed(mainActivity.hideBrightnessRunnable, 1000L);
                mainActivity.backHandler.postDelayed(mainActivity.hideVolumeRunnable, 1000L);
            } else {
                boolean z5 = mainActivity.getResources().getConfiguration().orientation == 1;
                if (mainActivity.isSettingsVisible) {
                    mainActivity.isSettingsVisible = false;
                    mainActivity.syncDrawerVisibilities();
                } else if (!mainActivity.isMenuVisible || z5) {
                    mainActivity.togglePlayerControls();
                } else {
                    mainActivity.hideMenu();
                }
            }
            return true;
        }
        if (action != 2) {
            return false;
        }
        float y5 = mainActivity.swipeStartY - motionEvent.getY();
        float x5 = mainActivity.swipeStartX - motionEvent.getX();
        if (!mainActivity.isSwiping && (Math.abs(y5) > 50.0f || Math.abs(x5) > 50.0f)) {
            mainActivity.isSwiping = true;
        }
        if (mainActivity.isSwiping) {
            int height = view.getHeight();
            float f6 = y5 / height;
            if (mainActivity.swipeStartX > view.getWidth() / 2) {
                int i5 = mainActivity.startVolume;
                int i6 = mainActivity.maxVolume;
                int iMax = Math.max(0, Math.min(i6, i5 + ((int) (f6 * i6))));
                audioManager.setStreamVolume(3, iMax, 0);
                float f7 = iMax / mainActivity.maxVolume;
                TextView textView = mainActivity.volumePercentText;
                if (textView == null) {
                    i4.b.l0("volumePercentText");
                    throw null;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((int) (100 * f7));
                sb.append('%');
                textView.setText(sb.toString());
                View view2 = mainActivity.volumeFillView;
                if (view2 == null) {
                    i4.b.l0("volumeFillView");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                i4.b.n(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ((LinearLayout.LayoutParams) layoutParams).weight = f7;
                View view3 = mainActivity.volumeEmptyView;
                if (view3 == null) {
                    i4.b.l0("volumeEmptyView");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                i4.b.n(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ((LinearLayout.LayoutParams) layoutParams2).weight = 1.0f - f7;
                View view4 = mainActivity.volumeFillView;
                if (view4 == null) {
                    i4.b.l0("volumeFillView");
                    throw null;
                }
                view4.requestLayout();
                View view5 = mainActivity.volumeEmptyView;
                if (view5 == null) {
                    i4.b.l0("volumeEmptyView");
                    throw null;
                }
                view5.requestLayout();
                LinearLayout linearLayout = mainActivity.volumeIndicatorLayout;
                if (linearLayout == null) {
                    i4.b.l0("volumeIndicatorLayout");
                    throw null;
                }
                linearLayout.setVisibility(0);
                mainActivity.adjustIndicatorBarHeight((LinearLayout) mainActivity.findViewById(R.id.volume_bar_container), height);
                handler = mainActivity.backHandler;
                runnable = mainActivity.hideVolumeRunnable;
            } else {
                float fMax = Math.max(0.0f, Math.min(1.0f, mainActivity.startBrightness + f6));
                WindowManager.LayoutParams attributes = mainActivity.getWindow().getAttributes();
                attributes.screenBrightness = fMax;
                mainActivity.getWindow().setAttributes(attributes);
                TextView textView2 = mainActivity.brightnessPercentText;
                if (textView2 == null) {
                    i4.b.l0("brightnessPercentText");
                    throw null;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append((int) (100 * fMax));
                sb2.append('%');
                textView2.setText(sb2.toString());
                View view6 = mainActivity.brightnessFillView;
                if (view6 == null) {
                    i4.b.l0("brightnessFillView");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams3 = view6.getLayoutParams();
                i4.b.n(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ((LinearLayout.LayoutParams) layoutParams3).weight = fMax;
                View view7 = mainActivity.brightnessEmptyView;
                if (view7 == null) {
                    i4.b.l0("brightnessEmptyView");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams4 = view7.getLayoutParams();
                i4.b.n(layoutParams4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ((LinearLayout.LayoutParams) layoutParams4).weight = 1.0f - fMax;
                View view8 = mainActivity.brightnessFillView;
                if (view8 == null) {
                    i4.b.l0("brightnessFillView");
                    throw null;
                }
                view8.requestLayout();
                View view9 = mainActivity.brightnessEmptyView;
                if (view9 == null) {
                    i4.b.l0("brightnessEmptyView");
                    throw null;
                }
                view9.requestLayout();
                LinearLayout linearLayout2 = mainActivity.brightnessIndicatorLayout;
                if (linearLayout2 == null) {
                    i4.b.l0("brightnessIndicatorLayout");
                    throw null;
                }
                linearLayout2.setVisibility(0);
                mainActivity.adjustIndicatorBarHeight((LinearLayout) mainActivity.findViewById(R.id.brightness_bar_container), height);
                handler = mainActivity.backHandler;
                runnable = mainActivity.hideBrightnessRunnable;
            }
            handler.removeCallbacks(runnable);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$56(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        mainActivity.settingsFocus = "quality";
        Integer num = (Integer) kotlin.collections.n.P0(mainActivity.selectedQualities);
        mainActivity.settingsFocusedIndex = num != null ? num.intValue() : 0;
        mainActivity.updateSettingsTabs();
        mainActivity.renderSettingsItems();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$57(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        mainActivity.settingsFocus = MimeTypes.BASE_TYPE_AUDIO;
        mainActivity.settingsFocusedIndex = mainActivity.activeAudioIndex;
        mainActivity.updateSettingsTabs();
        mainActivity.renderSettingsItems();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$58(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        mainActivity.settingsFocus = "subtitle";
        mainActivity.settingsFocusedIndex = mainActivity.activeSubtitleIndex;
        mainActivity.updateSettingsTabs();
        mainActivity.renderSettingsItems();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$59(MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        mainActivity.settingsFocus = "source";
        int size = mainActivity.allChannels.size();
        int i5 = mainActivity.selChanIdx;
        o oVar = (i5 < 0 || i5 >= size) ? null : mainActivity.allChannels.get(i5);
        mainActivity.settingsFocusedIndex = oVar != null ? oVar.f4433r : 0;
        mainActivity.updateSettingsTabs();
        mainActivity.renderSettingsItems();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$61(MainActivity mainActivity, AdapterView adapterView, View view, int i5, long j5) {
        i4.b.p(mainActivity, "this$0");
        if (i5 < 0 || i5 >= mainActivity.filteredChannels.size()) {
            return;
        }
        o oVar = mainActivity.filteredChannels.get(i5);
        Iterator<o> it = mainActivity.allChannels.iterator();
        int i6 = 0;
        while (true) {
            if (!it.hasNext()) {
                i6 = -1;
                break;
            } else if (it.next() == oVar) {
                break;
            } else {
                i6++;
            }
        }
        mainActivity.selChanIdx = i6;
        mainActivity.hlChanIdx = i5;
        mainActivity.cursorChanIdx = i5;
        playChannel$default(mainActivity, oVar, 0, false, 6, null);
        mainActivity.syncCursorToAdapter();
        if (mainActivity.getResources().getConfiguration().orientation == 1) {
            return;
        }
        mainActivity.hideMenu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void installApk(File file) {
        if (file.exists()) {
            if (Build.VERSION.SDK_INT >= 26 && !getPackageManager().canRequestPackageInstalls()) {
                Toast.makeText(this, getString(R.string.update_permission_advice), 1).show();
                Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
                intent.setData(Uri.parse("package:" + getPackageName()));
                startActivity(intent);
                this.pendingApkFile = file;
                return;
            }
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setFlags(268435457);
            v.j jVarB = FileProvider.b(this, getPackageName() + ".fileprovider");
            try {
                String canonicalPath = file.getCanonicalPath();
                Map.Entry entry = null;
                for (Map.Entry entry2 : jVarB.f8457b.entrySet()) {
                    String path = ((File) entry2.getValue()).getPath();
                    if (canonicalPath.startsWith(path) && (entry == null || path.length() > ((File) entry.getValue()).getPath().length())) {
                        entry = entry2;
                    }
                }
                if (entry == null) {
                    throw new IllegalArgumentException(p.f.a("Failed to find configured root that contains ", canonicalPath));
                }
                String path2 = ((File) entry.getValue()).getPath();
                boolean zEndsWith = path2.endsWith(RemoteSettings.FORWARD_SLASH_STRING);
                int length = path2.length();
                if (!zEndsWith) {
                    length++;
                }
                intent2.setDataAndType(new Uri.Builder().scheme(FirebaseAnalytics.Param.CONTENT).authority(jVarB.f8456a).encodedPath(Uri.encode((String) entry.getKey()) + '/' + Uri.encode(canonicalPath.substring(length), RemoteSettings.FORWARD_SLASH_STRING)).build(), "application/vnd.android.package-archive");
                try {
                    startActivity(intent2);
                } catch (Exception e6) {
                    Object[] objArr = new Object[1];
                    String message = e6.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    objArr[0] = message;
                    Toast.makeText(this, getString(R.string.update_installer_failed, objArr), 1).show();
                }
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file);
            }
        }
    }

    private final boolean is4KCapable() {
        return ((Boolean) this.is4KCapable$delegate.getValue()).booleanValue();
    }

    private final boolean isEmulatorDevice() {
        String str = Build.FINGERPRINT;
        String str2 = Build.MODEL;
        String str3 = Build.PRODUCT;
        String str4 = Build.HARDWARE;
        String str5 = Build.MANUFACTURER;
        i4.b.m(str);
        if (!kotlin.text.x.X0(str, "generic", false) && !kotlin.text.x.X0(str, "unknown", false) && !kotlin.text.x.w0(str, "sdk_gphone", false)) {
            i4.b.m(str2);
            if (!kotlin.text.x.w0(str2, "google_sdk", false) && !kotlin.text.x.w0(str2, "Emulator", false) && !kotlin.text.x.w0(str2, "Android SDK built for x86", false)) {
                i4.b.m(str5);
                if (!kotlin.text.x.w0(str5, "Genymotion", false) && !i4.b.b("google_sdk", str3)) {
                    i4.b.m(str3);
                    if (!kotlin.text.x.w0(str3, "sdk_gphone", false) && !kotlin.text.x.w0(str3, "vbox86p", false) && !i4.b.b(str4, "ranchu") && !i4.b.b(str4, "goldfish")) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private final boolean isEventHidden(o oVar) {
        long j5;
        if (oVar.f4421f.length() != 0) {
            String str = oVar.f4422g;
            if (str.length() != 0) {
                long isoDateTime = parseIsoDateTime(str);
                if (isoDateTime == 0) {
                    return false;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str2 = oVar.f4423h;
                if (str2.length() > 0) {
                    try {
                        double d6 = Double.parseDouble(str2);
                        double d7 = d6 * 60.0d;
                        if (d6 <= 24.0d) {
                            d7 *= 60.0d;
                        }
                        j5 = (long) (d7 * 1000.0d);
                    } catch (Exception unused) {
                        j5 = 14400000;
                    }
                } else {
                    j5 = 14400000;
                }
                return jCurrentTimeMillis - isoDateTime > j5 + 7200000;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isEventPassedDuration(o oVar) {
        long j5;
        if (oVar.f4422g.length() == 0) {
            return false;
        }
        long isoDateTime = parseIsoDateTime(oVar.f4422g);
        if (isoDateTime == 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = oVar.f4423h;
        if (str.length() > 0) {
            try {
                double d6 = Double.parseDouble(str);
                double d7 = d6 * 60.0d;
                if (d6 <= 24.0d) {
                    d7 *= 60.0d;
                }
                j5 = (long) (d7 * 1000.0d);
            } catch (Exception unused) {
                j5 = 14400000;
            }
        } else {
            j5 = 14400000;
        }
        return jCurrentTimeMillis - isoDateTime > j5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isInternetAvailable() {
        NetworkCapabilities networkCapabilities;
        try {
            Object systemService = getSystemService("connectivity");
            i4.b.n(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                return false;
            }
            return networkCapabilities.hasCapability(12);
        } catch (Exception unused) {
            return false;
        }
    }

    private final boolean isTvOrStbBox() {
        PackageManager packageManager = getPackageManager();
        boolean z5 = !packageManager.hasSystemFeature("android.hardware.touchscreen") || packageManager.hasSystemFeature("android.software.leanback");
        Object systemService = getSystemService("uimode");
        UiModeManager uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
        return z5 || (uiModeManager != null && uiModeManager.getCurrentModeType() == 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isVpnOrProxyActive() {
        return g2.a.z0(this);
    }

    private final void loadFavoritesAndHidden() {
        this.favoriteChannels.clear();
        this.hiddenGroups.clear();
        SharedPreferences sharedPreferences = getSharedPreferences("user_preferences", 0);
        Set<String> stringSet = sharedPreferences.getStringSet("favorites_set", null);
        if (stringSet != null) {
            this.favoriteChannels.addAll(stringSet);
        }
        Set<String> stringSet2 = sharedPreferences.getStringSet("hidden_groups_set", null);
        if (stringSet2 != null) {
            this.hiddenGroups.addAll(stringSet2);
        }
    }

    private final void loadPinnedChannels() {
        this.pinnedChannels.clear();
        Map<String, ?> all = getSharedPreferences("pinned_channels", 0).getAll();
        long jCurrentTimeMillis = System.currentTimeMillis();
        i4.b.m(all);
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if ((value instanceof Long) && jCurrentTimeMillis - ((Number) value).longValue() < 7200000) {
                Map<String, Long> map = this.pinnedChannels;
                i4.b.m(key);
                map.put(key, (Long) value);
            }
        }
        savePinnedChannels();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadPlaylistWithDefaults(boolean z5, boolean z6) {
        SharedPreferences sharedPreferences = getSharedPreferences("playlist_cache", 0);
        String string = sharedPreferences.getString("cached_url", "");
        String str = string == null ? "" : string;
        String string2 = sharedPreferences.getString("cached_key_b", "");
        String str2 = string2 == null ? "" : string2;
        String string3 = sharedPreferences.getString("cached_key_v", "v1");
        String str3 = string3 == null ? "v1" : string3;
        if (str.length() == 0) {
            showOfflineState(z5);
        } else {
            fetchAndDecryptPlaylist(str, str2, str3, z5, false, z6);
        }
    }

    public static /* synthetic */ void loadPlaylistWithDefaults$default(MainActivity mainActivity, boolean z5, boolean z6, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            z6 = false;
        }
        mainActivity.loadPlaylistWithDefaults(z5, z6);
    }

    private final void loadSamplePlaylist(boolean z5) {
        MediaItem currentMediaItem;
        this.allChannels.clear();
        this.allChannels.addAll(i2.f.Q(new o("Big Buck Bunny", "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8", "https://storage.googleapis.com/exoplayer-media-files-poster/BigBuckBunny.jpg", "Test", null, null, null, null, null, null, null, 262128), new o("Tears of Steel", "https://demo.unified-streaming.com/k8s/features/stable/video/tears-of-steel/tears-of-steel.ism/.m3u8", "https://storage.googleapis.com/exoplayer-media-files-poster/TearsOfSteel.jpg", "Test", null, null, null, null, null, null, null, 262128), new o("Sintel", "https://bitdash-a.akamaihd.net/content/sintel/hls/playlist.m3u8", "https://storage.googleapis.com/exoplayer-media-files-poster/Sintel.jpg", "Test", null, null, null, null, null, null, null, 262128), new o("Red Bull TV", "https://rbmn-live.akamaized.net/hls/live/590964/BossssTV_3/playlist.m3u8", "", "Live", null, null, null, null, null, null, null, 262128), new o("Bunny Alternative", "https://devstreaming-cdn.apple.com/videos/streaming/examples/bipbop_4x3/bipbop_4x3_variant.m3u8", "", "Test", null, null, null, null, null, null, null, 262128), new o("Advanced Stream", "https://devstreaming-cdn.apple.com/videos/streaming/examples/img_bipbop_adv_example_ts/master.m3u8", "", "Test", null, null, null, null, null, null, null, 262128)));
        this.categories.clear();
        List<o> list = this.allChannels;
        ArrayList arrayList = new ArrayList(kotlin.collections.k.w0(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((o) it.next()).f4419d);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = (String) obj;
            if (str.length() > 0 && !i4.b.b(str, "All")) {
                arrayList2.add(obj);
            }
        }
        List listW0 = kotlin.collections.n.W0(kotlin.collections.n.Y0(arrayList2));
        if (listW0.isEmpty()) {
            this.categories.add("Lainnya");
        } else {
            this.categories.addAll(listW0);
        }
        int i5 = 0;
        if (z5 || this.selCatIdx >= this.categories.size()) {
            this.selCatIdx = 0;
        }
        applyCatFilter();
        if (z5) {
            restoreLastPlayedChannel();
        }
        ProgressBar progressBar = this.loadingIndicator;
        String str2 = null;
        if (progressBar == null) {
            i4.b.l0("loadingIndicator");
            throw null;
        }
        progressBar.setVisibility(8);
        TextView textView = this.errorText;
        if (textView == null) {
            i4.b.l0("errorText");
            throw null;
        }
        textView.setVisibility(8);
        buildCategories();
        updateChannelAdapter();
        if (z5) {
            showMenu();
        } else {
            ExoPlayer exoPlayer = this.exoPlayer;
            if (exoPlayer != null && (currentMediaItem = exoPlayer.getCurrentMediaItem()) != null) {
                str2 = currentMediaItem.mediaId;
            }
            if (str2 != null) {
                Iterator<o> it2 = this.allChannels.iterator();
                int i6 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i6 = -1;
                        break;
                    } else if (i4.b.b(it2.next().f4417b, str2)) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (i6 != -1) {
                    this.selChanIdx = i6;
                    Iterator<o> it3 = this.filteredChannels.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            i5 = -1;
                            break;
                        } else if (i4.b.b(it3.next().f4417b, str2)) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                    if (i5 != -1) {
                        this.cursorChanIdx = i5;
                        this.hlChanIdx = i5;
                        syncCursorToAdapter();
                    }
                }
            }
        }
        if (z5) {
            getMenuPanel().postDelayed(new s(this, 10), 6000L);
        }
    }

    public static /* synthetic */ void loadSamplePlaylist$default(MainActivity mainActivity, boolean z5, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z5 = true;
        }
        mainActivity.loadSamplePlaylist(z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadSamplePlaylist$lambda$101(MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        if (mainActivity.isMenuVisible) {
            mainActivity.hideMenu();
        }
        if (mainActivity.isSettingsVisible) {
            mainActivity.isSettingsVisible = false;
            mainActivity.syncDrawerVisibilities();
        }
    }

    private final void loadSecurePlaylist(boolean z5, boolean z6) {
        if (this.isFetchingPlaylist) {
            return;
        }
        this.isFetchingPlaylist = true;
        if (this.isTV) {
            ImageButton imageButton = this.btnRefreshTvChip;
            if (imageButton == null) {
                i4.b.l0("btnRefreshTvChip");
                throw null;
            }
            imageButton.setAlpha(0.5f);
            ImageButton imageButton2 = this.btnRefreshTvChip;
            if (imageButton2 == null) {
                i4.b.l0("btnRefreshTvChip");
                throw null;
            }
            imageButton2.setEnabled(false);
        }
        if (z5) {
            ProgressBar progressBar = this.loadingIndicator;
            if (progressBar == null) {
                i4.b.l0("loadingIndicator");
                throw null;
            }
            progressBar.setVisibility(0);
            LinearLayout linearLayout = this.listOfflineContainer;
            if (linearLayout == null) {
                i4.b.l0("listOfflineContainer");
                throw null;
            }
            linearLayout.setVisibility(8);
        } else if (z6) {
            SwipeRefreshLayout swipeRefreshLayout = this.swipeRefreshLayout;
            if (swipeRefreshLayout == null) {
                i4.b.l0("swipeRefreshLayout");
                throw null;
            }
            swipeRefreshLayout.setRefreshing(true);
        }
        try {
            List<FirebaseApp> apps = FirebaseApp.getApps(this);
            i4.b.o(apps, "getApps(...)");
            if (!apps.isEmpty()) {
                final FirebaseRemoteConfig firebaseRemoteConfig = FirebaseRemoteConfig.getInstance();
                i4.b.o(firebaseRemoteConfig, "getInstance(...)");
                FirebaseRemoteConfigSettings firebaseRemoteConfigSettingsBuild = new FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(0L).build();
                i4.b.o(firebaseRemoteConfigSettingsBuild, "build(...)");
                firebaseRemoteConfig.setConfigSettingsAsync(firebaseRemoteConfigSettingsBuild);
                firebaseRemoteConfig.setDefaultsAsync(kotlin.collections.k.D0(new b4.f("latest_version_code", 1L), new b4.f("latest_version_name", "1.0.0"), new b4.f("update_url", ""), new b4.f("update_force", Boolean.FALSE), new b4.f("update_release_notes", "Pembaruan versi terbaru."), new b4.f("tv_startup_dialog_show", 1L), new b4.f("tv_startup_dialog_title", "Versi 1.1.5"), new b4.f("tv_startup_dialog_message", "Nonton TV gratis di Android & TV. Dukung via Saweria & join Telegram kami!"), new b4.f("tv_startup_dialog_url1_title", "SAWERIA:"), new b4.f("tv_startup_dialog_url1", "saweria.co/iontv"), new b4.f("tv_startup_dialog_url2_title", "TELEGRAM:"), new b4.f("tv_startup_dialog_url2", "t.me/iontv_link"), new b4.f("tv_startup_dialog_qr_url", "")));
                firebaseRemoteConfig.fetchAndActivate().addOnCompleteListener(new u2.e() { // from class: com.ion.tv.p0
                    @Override // u2.e
                    public final void onComplete(u2.j jVar) {
                        MainActivity.loadSecurePlaylist$lambda$85(this.f4444a, firebaseRemoteConfig, jVar);
                    }
                });
            }
        } catch (Exception e6) {
            e6.getMessage();
        }
        s3 s3Var = this.sessionManager;
        if (s3Var == null) {
            i4.b.l0("sessionManager");
            throw null;
        }
        if (s3Var.f().length() == 0) {
            String string = getSharedPreferences("playlist_cache", 0).getString("cached_drm_base", "");
            String str = string != null ? string : "";
            if (str.length() > 0) {
                s3 s3Var2 = this.sessionManager;
                if (s3Var2 == null) {
                    i4.b.l0("sessionManager");
                    throw null;
                }
                s3Var2.l(kotlin.text.x.e1(str).concat("/view.php"));
            } else {
                try {
                    List<FirebaseApp> apps2 = FirebaseApp.getApps(this);
                    i4.b.o(apps2, "getApps(...)");
                    if (!apps2.isEmpty()) {
                        String string2 = FirebaseRemoteConfig.getInstance().getString("drm_base_url");
                        i4.b.o(string2, "getString(...)");
                        if (string2.length() > 0) {
                            s3 s3Var3 = this.sessionManager;
                            if (s3Var3 == null) {
                                i4.b.l0("sessionManager");
                                throw null;
                            }
                            s3Var3.l(kotlin.text.x.e1(string2).concat("/view.php"));
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        kotlinx.coroutines.f0.l(i2.f.H(this), null, new a2(this, z5, z6, null), 3);
    }

    public static /* synthetic */ void loadSecurePlaylist$default(MainActivity mainActivity, boolean z5, boolean z6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z5 = true;
        }
        if ((i5 & 2) != 0) {
            z6 = false;
        }
        mainActivity.loadSecurePlaylist(z5, z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadSecurePlaylist$lambda$85(MainActivity mainActivity, FirebaseRemoteConfig firebaseRemoteConfig, u2.j jVar) {
        i4.b.p(mainActivity, "this$0");
        i4.b.p(firebaseRemoteConfig, "$rc");
        i4.b.p(jVar, "<anonymous parameter 0>");
        if (!mainActivity.hasShownStartupDialogs && !mainActivity.isFinishing() && !mainActivity.isDestroyed()) {
            mainActivity.hasShownStartupDialogs = true;
            if (mainActivity.isTV) {
                mainActivity.checkAndShowTvStartupDialog(firebaseRemoteConfig);
            } else {
                mainActivity.checkAndShowMobileStartupDialog(firebaseRemoteConfig);
            }
        }
        long j5 = firebaseRemoteConfig.getLong("latest_version_code");
        String string = firebaseRemoteConfig.getString("latest_version_name");
        i4.b.o(string, "getString(...)");
        String string2 = firebaseRemoteConfig.getString("update_url");
        i4.b.o(string2, "getString(...)");
        boolean z5 = firebaseRemoteConfig.getBoolean("update_force");
        String string3 = firebaseRemoteConfig.getString("update_release_notes");
        i4.b.o(string3, "getString(...)");
        mainActivity.checkAndShowUpdate(j5, string, string2, z5, string3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void longPressRunnable$lambda$13(MainActivity mainActivity) {
        int i5;
        i4.b.p(mainActivity, "this$0");
        if (!mainActivity.isMenuVisible || (i5 = mainActivity.cursorChanIdx) < 0 || i5 >= mainActivity.filteredChannels.size()) {
            return;
        }
        mainActivity.togglePinChannel(mainActivity.filteredChannels.get(i5));
    }

    private final void moveCategoryFocus(int i5) {
        int i6 = this.selCatIdx + i5;
        if (i6 < 0 || i6 >= this.categories.size() || i6 == this.selCatIdx) {
            return;
        }
        this.selCatIdx = i6;
        this.hlCatIdx = i6;
        applyCatFilter();
        resetCursorForNewCategory();
        buildCategories();
        updateChannelAdapter();
        syncCursorToAdapter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$14(u2.j jVar) {
        i4.b.p(jVar, "task");
        jVar.isSuccessful();
    }

    private final long parseIsoDateTime(String str) {
        if (str.length() == 0) {
            return 0L;
        }
        try {
            try {
                String strQ0 = kotlin.text.x.Q0(str, "T", " ", false);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US);
                simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("Asia/Jakarta"));
                Date date = simpleDateFormat.parse(strQ0);
                if (date != null) {
                    return date.getTime();
                }
                return 0L;
            } catch (Exception unused) {
                String strQ1 = kotlin.text.x.Q0(str, "T", " ", false);
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
                simpleDateFormat2.setTimeZone(DesugarTimeZone.getTimeZone("Asia/Jakarta"));
                Date date2 = simpleDateFormat2.parse(strQ1);
                if (date2 != null) {
                    return date2.getTime();
                }
                return 0L;
            }
        } catch (Exception unused2) {
            return 0L;
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object parseM3UPlaintext(String str, boolean z5, boolean z6, kotlin.coroutines.h hVar) throws Throwable {
        e2 e2Var;
        boolean z7;
        boolean z8;
        MainActivity mainActivity;
        Map map;
        Set set;
        Map map2;
        List list;
        LinkedHashSet linkedHashSet;
        if (hVar instanceof e2) {
            e2Var = (e2) hVar;
            int i5 = e2Var.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                e2Var.label = i5 - Integer.MIN_VALUE;
            } else {
                e2Var = new e2(this, hVar);
            }
        } else {
            e2Var = new e2(this, hVar);
        }
        e2 e2Var2 = e2Var;
        Object obj = e2Var2.result;
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        int i6 = e2Var2.label;
        if (i6 == 0) {
            i2.f.m0(obj);
            List<o> list2 = this.allChannels;
            int iS = i2.f.S(kotlin.collections.k.w0(list2));
            if (iS < 16) {
                iS = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iS);
            for (o oVar : list2) {
                b4.f fVar = new b4.f(oVar.f4416a + '_' + oVar.f4421f, new Integer(oVar.f4433r));
                linkedHashMap.put(fVar.getFirst(), fVar.getSecond());
            }
            ArrayList arrayList = new ArrayList();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            s4.f fVar2 = kotlinx.coroutines.n0.f6143a;
            j2 j2Var = new j2(str, this, linkedHashSet3, linkedHashSet2, linkedHashMap2, arrayList, null);
            e2Var2.L$0 = this;
            e2Var2.L$1 = linkedHashMap;
            e2Var2.L$2 = arrayList;
            e2Var2.L$3 = linkedHashSet2;
            e2Var2.L$4 = linkedHashMap2;
            e2Var2.L$5 = linkedHashSet3;
            z7 = z5;
            e2Var2.Z$0 = z7;
            z8 = z6;
            e2Var2.Z$1 = z8;
            e2Var2.label = 1;
            if (kotlinx.coroutines.f0.u(e2Var2, fVar2, j2Var) == aVar) {
                return aVar;
            }
            mainActivity = this;
            map = linkedHashMap2;
            set = linkedHashSet3;
            map2 = linkedHashMap;
            list = arrayList;
            linkedHashSet = linkedHashSet2;
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z8 = e2Var2.Z$1;
            boolean z9 = e2Var2.Z$0;
            set = (Set) e2Var2.L$5;
            map = (Map) e2Var2.L$4;
            linkedHashSet = (LinkedHashSet) e2Var2.L$3;
            list = (List) e2Var2.L$2;
            map2 = (Map) e2Var2.L$1;
            MainActivity mainActivity2 = (MainActivity) e2Var2.L$0;
            i2.f.m0(obj);
            z7 = z9;
            mainActivity = mainActivity2;
        }
        if (!z7 && !z8) {
            List<o> list3 = mainActivity.allChannels;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list3) {
                if (!kotlin.text.x.A0(((o) obj2).f4419d, "Events")) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list) {
                if (kotlin.text.x.A0(((o) obj3).f4419d, "Events")) {
                    arrayList3.add(obj3);
                }
            }
            list.clear();
            list.addAll(arrayList2);
            list.addAll(arrayList3);
            LinkedHashSet linkedHashSet4 = new LinkedHashSet();
            Iterator<T> it = mainActivity.categories.iterator();
            while (it.hasNext()) {
                linkedHashSet4.add((String) it.next());
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : linkedHashSet) {
                if (kotlin.text.x.A0((String) obj4, "Events")) {
                    arrayList4.add(obj4);
                }
            }
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                linkedHashSet4.add((String) it2.next());
            }
            linkedHashSet.clear();
            linkedHashSet.addAll(linkedHashSet4);
        }
        mainActivity.allChannels.clear();
        mainActivity.allChannels.addAll(list);
        for (Map.Entry entry : map.entrySet()) {
            dynamicClearKeyMap.put((String) entry.getKey(), (b4.f) entry.getValue());
        }
        mainActivity.aggregatedEpgUrls.clear();
        mainActivity.aggregatedEpgUrls.addAll(set);
        for (o oVar2 : mainActivity.allChannels) {
            Integer num = (Integer) map2.get(oVar2.f4416a + '_' + oVar2.f4421f);
            int iIntValue = num != null ? num.intValue() : 0;
            List list4 = oVar2.f4432q;
            if (iIntValue >= 0 && iIntValue < list4.size()) {
                oVar2.m(iIntValue);
            } else if (!list4.isEmpty()) {
                oVar2.m(0);
            }
        }
        boolean zIsEmpty = mainActivity.allChannels.isEmpty();
        b4.m mVar = b4.m.f2622a;
        if (zIsEmpty) {
            mainActivity.showOfflineState(z7);
            return mVar;
        }
        mainActivity.categories.clear();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : linkedHashSet) {
            String str2 = (String) obj5;
            if (!i4.b.b(str2, "All") && str2.length() > 0) {
                arrayList5.add(obj5);
            }
        }
        if (arrayList5.isEmpty()) {
            mainActivity.categories.add("Lainnya");
        } else {
            mainActivity.categories.addAll(arrayList5);
        }
        if (z7 || mainActivity.selCatIdx >= mainActivity.categories.size()) {
            mainActivity.selCatIdx = 0;
        }
        mainActivity.applyCatFilter();
        LinkedHashSet linkedHashSet5 = new LinkedHashSet(mainActivity.aggregatedEpgUrls);
        try {
            String string = FirebaseRemoteConfig.getInstance().getString("epg_url");
            i4.b.o(string, "getString(...)");
            if (string.length() > 0) {
                linkedHashSet5.add(kotlin.text.x.f1(string).toString());
            }
        } catch (Exception e6) {
            e6.getMessage();
        }
        if (!linkedHashSet5.isEmpty()) {
            linkedHashSet5.size();
            kotlinx.coroutines.f0.l(i2.f.H(mainActivity), null, new k2(mainActivity, linkedHashSet5, null), 3);
        }
        mainActivity.runOnUiThread(new t(mainActivity, z7));
        return mVar;
    }

    public static /* synthetic */ Object parseM3UPlaintext$default(MainActivity mainActivity, String str, boolean z5, boolean z6, kotlin.coroutines.h hVar, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            z5 = true;
        }
        if ((i5 & 4) != 0) {
            z6 = false;
        }
        return mainActivity.parseM3UPlaintext(str, z5, z6, hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void parseM3UPlaintext$lambda$95(MainActivity mainActivity, boolean z5) {
        MediaItem currentMediaItem;
        i4.b.p(mainActivity, "this$0");
        ProgressBar progressBar = mainActivity.loadingIndicator;
        String str = null;
        if (progressBar == null) {
            i4.b.l0("loadingIndicator");
            throw null;
        }
        progressBar.setVisibility(8);
        TextView textView = mainActivity.errorText;
        if (textView == null) {
            i4.b.l0("errorText");
            throw null;
        }
        textView.setVisibility(8);
        LinearLayout linearLayout = mainActivity.listOfflineContainer;
        if (linearLayout == null) {
            i4.b.l0("listOfflineContainer");
            throw null;
        }
        linearLayout.setVisibility(8);
        ListView listView = mainActivity.channelList;
        if (listView == null) {
            i4.b.l0("channelList");
            throw null;
        }
        int i5 = 0;
        listView.setVisibility(0);
        HorizontalScrollView horizontalScrollView = mainActivity.categoryScroll;
        if (horizontalScrollView == null) {
            i4.b.l0("categoryScroll");
            throw null;
        }
        horizontalScrollView.setVisibility(mainActivity.isTV ? 0 : 8);
        ImageButton imageButton = mainActivity.btnRefreshTvChip;
        if (imageButton == null) {
            i4.b.l0("btnRefreshTvChip");
            throw null;
        }
        imageButton.setVisibility(mainActivity.isTV ? 0 : 8);
        LinearLayout linearLayout2 = mainActivity.categoryPillsContainer;
        if (linearLayout2 == null) {
            i4.b.l0("categoryPillsContainer");
            throw null;
        }
        linearLayout2.setVisibility(mainActivity.isTV ? 0 : 8);
        FrameLayout frameLayout = mainActivity.serverSelectContainer;
        if (frameLayout == null) {
            i4.b.l0("serverSelectContainer");
            throw null;
        }
        frameLayout.setVisibility(8);
        Button button = mainActivity.btnCategoryDialog;
        if (button == null) {
            i4.b.l0("btnCategoryDialog");
            throw null;
        }
        button.setVisibility(mainActivity.isTV ? 8 : 0);
        int size = mainActivity.allChannels.size();
        int i6 = mainActivity.selChanIdx;
        o oVar = (i6 < 0 || i6 >= size) ? null : mainActivity.allChannels.get(i6);
        if (oVar != null) {
            mainActivity.updateServerChips(oVar);
        }
        if (z5) {
            mainActivity.restoreLastPlayedChannel();
        }
        mainActivity.buildCategories();
        mainActivity.updateChannelAdapter();
        if (z5) {
            mainActivity.showMenu();
            return;
        }
        ExoPlayer exoPlayer = mainActivity.exoPlayer;
        if (exoPlayer != null && (currentMediaItem = exoPlayer.getCurrentMediaItem()) != null) {
            str = currentMediaItem.mediaId;
        }
        if (str != null) {
            Iterator<o> it = mainActivity.allChannels.iterator();
            int i7 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i7 = -1;
                    break;
                } else if (i4.b.b(it.next().f4417b, str)) {
                    break;
                } else {
                    i7++;
                }
            }
            if (i7 != -1) {
                mainActivity.selChanIdx = i7;
                Iterator<o> it2 = mainActivity.filteredChannels.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        i5 = -1;
                        break;
                    } else if (i4.b.b(it2.next().f4417b, str)) {
                        break;
                    } else {
                        i5++;
                    }
                }
                if (i5 != -1) {
                    mainActivity.cursorChanIdx = i5;
                    mainActivity.hlChanIdx = i5;
                    mainActivity.syncCursorToAdapter();
                }
            }
        }
    }

    private final void playAt(int i5) {
        if (i5 < 0 || i5 >= this.allChannels.size()) {
            return;
        }
        this.channelSwitchHandler.removeCallbacksAndMessages(null);
        this.pendingChannelToPlay = null;
        o oVar = this.allChannels.get(i5);
        this.selChanIdx = i5;
        playChannel$default(this, oVar, 0, false, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playChannel(o oVar, int i5, boolean z5) {
        stopVlc();
        kotlinx.coroutines.f1 f1Var = this.channelSwitchJob;
        if (f1Var != null) {
            f1Var.b(null);
        }
        int i6 = this.channelSwitchId + 1;
        this.channelSwitchId = i6;
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImplH = i2.f.H(this);
        s4.f fVar = kotlinx.coroutines.n0.f6143a;
        this.channelSwitchJob = kotlinx.coroutines.f0.l(lifecycleCoroutineScopeImplH, kotlinx.coroutines.internal.q.f6122a, new p2(i5, this, oVar, z5, i6, null), 2);
    }

    public static /* synthetic */ void playChannel$default(MainActivity mainActivity, o oVar, int i5, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i5 = 0;
        }
        if ((i6 & 4) != 0) {
            z5 = false;
        }
        mainActivity.playChannel(oVar, i5, z5);
    }

    private final void prefetchSourceMpds(o oVar) {
        kotlinx.coroutines.f0.l(i2.f.H(this), kotlinx.coroutines.n0.f6144b, new q2(oVar, this, null), 2);
    }

    private final void recreatePlayer() {
        releasePlayer();
        if (this.playerView != null) {
            initExoPlayer();
        }
        int size = this.allChannels.size();
        int i5 = this.selChanIdx;
        if (i5 < 0 || i5 >= size) {
            return;
        }
        playChannel$default(this, this.allChannels.get(i5), 0, false, 6, null);
    }

    private final void registerNetworkCallback() {
        try {
            Object systemService = getSystemService("connectivity");
            i4.b.n(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            r2 r2Var = new r2(this);
            ((ConnectivityManager) systemService).registerDefaultNetworkCallback(r2Var);
            this.networkCallback = r2Var;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void releasePlayer() {
        this.channelSwitchHandler.removeCallbacksAndMessages(null);
        this.pendingChannelToPlay = null;
        this.bufferingTimeoutHandler.removeCallbacks(this.bufferingTimeoutRunnable);
        this.videoFreezeWatchdogHandler.removeCallbacksAndMessages(null);
        ExoPlayer exoPlayer = this.exoPlayer;
        if (exoPlayer != null) {
            try {
                exoPlayer.setVolume(0.0f);
                exoPlayer.pause();
                exoPlayer.stop();
                exoPlayer.clearMediaItems();
                exoPlayer.clearVideoSurface();
            } catch (Exception unused) {
            }
            PlayerView playerView = this.playerView;
            if (playerView != null) {
                if (playerView == null) {
                    i4.b.l0("playerView");
                    throw null;
                }
                playerView.setPlayer(null);
            }
            exoPlayer.release();
            this.exoPlayer = null;
        }
        this.sharedDrmSessionManager = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:44:0x00f2  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlin.collections.p] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v6 */
    public final void renderSettingsItems() {
        Object arrayList;
        String string;
        int iIntValue;
        int size = this.allChannels.size();
        int i5 = this.selChanIdx;
        if (i5 < 0 || i5 >= size) {
            return;
        }
        o oVar = this.allChannels.get(i5);
        if (!i4.b.b(this.settingsFocus, this.lastSettingsFocus)) {
            this.lastSettingsFocus = this.settingsFocus;
            RecyclerView recyclerView = this.settingsRecyclerView;
            if (recyclerView == null) {
                i4.b.l0("settingsRecyclerView");
                throw null;
            }
            recyclerView.setAdapter(null);
        }
        String str = this.settingsFocus;
        switch (str.hashCode()) {
            case -2060497896:
                if (!str.equals("subtitle")) {
                    arrayList = kotlin.collections.p.INSTANCE;
                } else {
                    List<j4> list = this.subtitleOptions;
                    arrayList = new ArrayList(kotlin.collections.k.w0(list));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((j4) it.next()).f4384b);
                    }
                }
                break;
            case -896505829:
                if (!str.equals("source")) {
                    arrayList = kotlin.collections.p.INSTANCE;
                } else if (!(!oVar.f4432q.isEmpty())) {
                    string = "Default";
                    arrayList = i2.f.P(string);
                } else {
                    List list2 = oVar.f4432q;
                    arrayList = new ArrayList(kotlin.collections.k.w0(list2));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((i4) it2.next()).f4366a);
                    }
                }
                break;
            case 93166550:
                if (!str.equals(MimeTypes.BASE_TYPE_AUDIO)) {
                    arrayList = kotlin.collections.p.INSTANCE;
                } else if (!(!this.audioOptions.isEmpty())) {
                    string = getString(R.string.no_audio);
                    arrayList = i2.f.P(string);
                } else {
                    List<a> list3 = this.audioOptions;
                    arrayList = new ArrayList(kotlin.collections.k.w0(list3));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(((a) it3.next()).f4314b);
                    }
                }
                break;
            case 651215103:
                if (!str.equals("quality")) {
                    arrayList = kotlin.collections.p.INSTANCE;
                } else {
                    List<b4.f> list4 = this.qualities;
                    arrayList = new ArrayList(kotlin.collections.k.w0(list4));
                    Iterator it4 = list4.iterator();
                    while (it4.hasNext()) {
                        arrayList.add((String) ((b4.f) it4.next()).getFirst());
                    }
                }
                break;
            default:
                arrayList = kotlin.collections.p.INSTANCE;
                break;
        }
        this.settingsItems.clear();
        this.settingsItems.addAll((Collection) arrayList);
        switch (this.settingsFocus) {
            case "subtitle":
                iIntValue = this.activeSubtitleIndex;
                break;
            case "source":
                iIntValue = oVar.f4433r;
                break;
            case "audio":
                iIntValue = this.activeAudioIndex;
                break;
            case "quality":
                Integer num = (Integer) kotlin.collections.n.P0(this.selectedQualities);
                iIntValue = num == null ? 0 : num.intValue();
                break;
            default:
                iIntValue = -1;
                break;
        }
        if (this.settingsFocusedIndex >= this.settingsItems.size()) {
            if (iIntValue < 0 || iIntValue >= this.settingsItems.size()) {
                iIntValue = 0;
            }
            this.settingsFocusedIndex = iIntValue;
        }
        RecyclerView recyclerView2 = this.settingsRecyclerView;
        if (recyclerView2 == null) {
            i4.b.l0("settingsRecyclerView");
            throw null;
        }
        if (recyclerView2.getAdapter() == null) {
            t2 t2Var = new t2(this);
            RecyclerView recyclerView3 = this.settingsRecyclerView;
            if (recyclerView3 == null) {
                i4.b.l0("settingsRecyclerView");
                throw null;
            }
            recyclerView3.setAdapter(t2Var);
            RecyclerView recyclerView4 = this.settingsRecyclerView;
            if (recyclerView4 != null) {
                recyclerView4.f0(this.settingsFocusedIndex);
                return;
            } else {
                i4.b.l0("settingsRecyclerView");
                throw null;
            }
        }
        RecyclerView recyclerView5 = this.settingsRecyclerView;
        if (recyclerView5 == null) {
            i4.b.l0("settingsRecyclerView");
            throw null;
        }
        androidx.recyclerview.widget.g0 adapter = recyclerView5.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        RecyclerView recyclerView6 = this.settingsRecyclerView;
        if (recyclerView6 == null) {
            i4.b.l0("settingsRecyclerView");
            throw null;
        }
        androidx.recyclerview.widget.r0 layoutManager = recyclerView6.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            View viewM0 = linearLayoutManager.M0(0, linearLayoutManager.v(), true, false);
            int iF = viewM0 == null ? -1 : androidx.recyclerview.widget.r0.F(viewM0);
            View viewM1 = linearLayoutManager.M0(linearLayoutManager.v() - 1, -1, true, false);
            int iF2 = viewM1 != null ? androidx.recyclerview.widget.r0.F(viewM1) : -1;
            int i6 = this.settingsFocusedIndex;
            if (iF > i6 || i6 > iF2) {
                RecyclerView recyclerView7 = this.settingsRecyclerView;
                if (recyclerView7 == null) {
                    i4.b.l0("settingsRecyclerView");
                    throw null;
                }
                recyclerView7.f0(i6);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetCursorForNewCategory() {
        List<o> list = this.allChannels;
        int i5 = this.selChanIdx;
        i4.b.p(list, "<this>");
        o oVar = (i5 < 0 || i5 > i2.f.G(list)) ? null : list.get(i5);
        Iterator<o> it = this.filteredChannels.iterator();
        int i6 = 0;
        while (true) {
            if (!it.hasNext()) {
                i6 = -1;
                break;
            } else if (it.next() == oVar) {
                break;
            } else {
                i6++;
            }
        }
        if (this.isTV && i6 < 0) {
            this.cursorChanIdx = 0;
            this.hlChanIdx = 0;
        } else {
            this.cursorChanIdx = i6;
            this.hlChanIdx = i6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String resolveMediaCodecSurface(byte[] bArr, String str, String str2) {
        if (bArr.length == 0) {
            return "";
        }
        try {
            Charset charset = StandardCharsets.UTF_8;
            i4.b.o(charset, "UTF_8");
            String string = kotlin.text.x.f1(new String(bArr, charset)).toString();
            if (kotlin.text.x.X0(string, "#EXTM3U", false) || kotlin.text.x.w0(string, "#EXTINF", false)) {
                return string;
            }
        } catch (Exception unused) {
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        int length2 = bArr.length;
        int i5 = 90;
        for (int i6 = 0; i6 < length2; i6++) {
            bArr2[i6] = (byte) (bArr[i6] ^ i5);
            i5 = (i5 + 1) % 256;
        }
        for (String str3 : i2.f.Q(getPackageName(), "com.nearby.tv", "com.nerby.tv")) {
            try {
                String str4 = NativeBridge.getKeyPartA() + str + str2 + str3;
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                Charset charset2 = StandardCharsets.UTF_8;
                i4.b.o(charset2, "UTF_8");
                byte[] bytes = str4.getBytes(charset2);
                i4.b.o(bytes, "getBytes(...)");
                SecretKeySpec secretKeySpec = new SecretKeySpec(messageDigest.digest(bytes), "AES");
                if (length >= 12) {
                    byte[] bArrZ0 = kotlin.collections.k.z0(bArr2, 0, 12);
                    byte[] bArrZ1 = kotlin.collections.k.z0(bArr2, 12, length);
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    cipher.init(2, secretKeySpec, new GCMParameterSpec(128, bArrZ0));
                    byte[] bArrDoFinal = cipher.doFinal(bArrZ1);
                    i4.b.o(bArrDoFinal, "doFinal(...)");
                    String str5 = new String(bArrDoFinal, charset2);
                    if (str5.length() > 0) {
                        return str5;
                    }
                }
            } catch (Exception unused2) {
            }
        }
        return "";
    }

    public static /* synthetic */ String resolveMediaCodecSurface$default(MainActivity mainActivity, byte[] bArr, String str, String str2, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            str2 = "v1";
        }
        return mainActivity.resolveMediaCodecSurface(bArr, str, str2);
    }

    private final void restoreLastPlayedChannel() {
        o next;
        o oVar;
        int i5;
        boolean z5;
        int i6;
        Object obj;
        Object next2;
        int i7 = 0;
        SharedPreferences sharedPreferences = getSharedPreferences("last_channel", 0);
        String string = sharedPreferences.getString("last_played_channel_name", null);
        String string2 = sharedPreferences.getString("last_played_event_name", "");
        String str = string2 != null ? string2 : "";
        int i8 = sharedPreferences.getInt("last_played_source_index", 0);
        if (string != null) {
            Iterator<T> it = this.allChannels.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
                o oVar2 = (o) next2;
                if (i4.b.b(oVar2.f4416a, string) && i4.b.b(oVar2.f4421f, str)) {
                    break;
                }
            }
            o oVar3 = (o) next2;
            if (oVar3 != null) {
                if (i8 >= 0 && i8 < oVar3.f4432q.size()) {
                    oVar3.m(i8);
                }
                if (oVar3.f4421f.length() <= 0 || oVar3.f4422g.length() <= 0 || !isEventPassedDuration(oVar3)) {
                    int iIndexOf = this.categories.indexOf(oVar3.f4419d);
                    if (iIndexOf != -1) {
                        this.selCatIdx = iIndexOf;
                        this.hlCatIdx = iIndexOf;
                    }
                    applyCatFilter();
                    Iterator<o> it2 = this.filteredChannels.iterator();
                    int i9 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            i9 = -1;
                            break;
                        } else if (it2.next() == oVar3) {
                            break;
                        } else {
                            i9++;
                        }
                    }
                    Iterator<o> it3 = this.allChannels.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            i7 = -1;
                            break;
                        } else if (it3.next() == oVar3) {
                            break;
                        } else {
                            i7++;
                        }
                    }
                    this.selChanIdx = i7;
                    if (i9 != -1) {
                        this.cursorChanIdx = i9;
                        this.hlChanIdx = i9;
                    } else {
                        resetCursorForNewCategory();
                    }
                    playChannel$default(this, oVar3, 0, false, 6, null);
                    return;
                }
                sharedPreferences.edit().remove("last_played_channel_name").apply();
            }
        }
        Iterator<o> it4 = this.allChannels.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
            if (next.f4421f.length() > 0 && next.f4422g.length() > 0 && getChannelEventStatus(next) == s0.LIVE) {
                break;
            }
        }
        if (next != null) {
            int iIndexOf2 = this.categories.indexOf(next.f4419d);
            if (iIndexOf2 != -1) {
                this.selCatIdx = iIndexOf2;
                this.hlCatIdx = iIndexOf2;
            }
            applyCatFilter();
            Iterator<o> it5 = this.filteredChannels.iterator();
            int i10 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    i10 = -1;
                    break;
                } else if (it5.next() == next) {
                    break;
                } else {
                    i10++;
                }
            }
            Iterator<o> it6 = this.allChannels.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    i7 = -1;
                    break;
                } else if (it6.next() == next) {
                    break;
                } else {
                    i7++;
                }
            }
            this.selChanIdx = i7;
            if (i10 != -1) {
                this.cursorChanIdx = i10;
                this.hlChanIdx = i10;
            } else {
                resetCursorForNewCategory();
            }
            oVar = next;
            i5 = 0;
            z5 = false;
            i6 = 6;
            obj = null;
        } else {
            applyCatFilter();
            if (!(!this.filteredChannels.isEmpty())) {
                return;
            }
            oVar = this.filteredChannels.get(0);
            i5 = 0;
            z5 = false;
            i6 = 6;
            obj = null;
        }
        playChannel$default(this, oVar, i5, z5, i6, obj);
    }

    private final void safeOpenUrl(String str) {
        String string = kotlin.text.x.f1(str).toString();
        if (string.length() > 0 && !kotlin.text.x.X0(string, "http://", false) && !kotlin.text.x.X0(string, "https://", false)) {
            string = "https://".concat(string);
        }
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string)));
        } catch (Exception unused) {
            Toast.makeText(this, getString(R.string.error_browser_not_found), 0).show();
        }
    }

    private final void saveFavorites() {
        getSharedPreferences("user_preferences", 0).edit().putStringSet("favorites_set", new HashSet(this.favoriteChannels)).apply();
    }

    private final void saveHiddenGroups() {
        getSharedPreferences("user_preferences", 0).edit().putStringSet("hidden_groups_set", new HashSet(this.hiddenGroups)).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void savePinnedChannels() {
        SharedPreferences.Editor editorEdit = getSharedPreferences("pinned_channels", 0).edit();
        editorEdit.clear();
        for (Map.Entry<String, Long> entry : this.pinnedChannels.entrySet()) {
            editorEdit.putLong(entry.getKey(), entry.getValue().longValue());
        }
        editorEdit.apply();
    }

    private final void scrollToActiveCategory() {
        HorizontalScrollView horizontalScrollView = this.categoryScroll;
        if (horizontalScrollView == null) {
            i4.b.l0("categoryScroll");
            throw null;
        }
        if (horizontalScrollView.getVisibility() != 0) {
            return;
        }
        HorizontalScrollView horizontalScrollView2 = this.categoryScroll;
        if (horizontalScrollView2 != null) {
            horizontalScrollView2.postDelayed(new s(this, 11), 150L);
        } else {
            i4.b.l0("categoryScroll");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollToActiveCategory$lambda$122(MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        LinearLayout linearLayout = mainActivity.categoryContainer;
        if (linearLayout == null) {
            i4.b.l0("categoryContainer");
            throw null;
        }
        View childAt = linearLayout.getChildAt(mainActivity.selCatIdx);
        if (childAt != null) {
            int left = childAt.getLeft();
            HorizontalScrollView horizontalScrollView = mainActivity.categoryScroll;
            if (horizontalScrollView == null) {
                i4.b.l0("categoryScroll");
                throw null;
            }
            int width = (childAt.getWidth() / 2) + (left - (horizontalScrollView.getWidth() / 2));
            HorizontalScrollView horizontalScrollView2 = mainActivity.categoryScroll;
            if (horizontalScrollView2 != null) {
                horizontalScrollView2.smoothScrollTo(width, 0);
            } else {
                i4.b.l0("categoryScroll");
                throw null;
            }
        }
    }

    private final void setToFullscreen() {
        m3.e s2Var;
        m3.e s2Var2;
        if (getResources().getConfiguration().orientation != 2) {
            try {
                i4.b.b0(getWindow(), true);
                Window window = getWindow();
                f.p0 p0Var = new f.p0(getWindow().getDecorView(), 12);
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 30) {
                    androidx.core.view.u2 u2Var = new androidx.core.view.u2(window.getInsetsController(), p0Var);
                    u2Var.f907p = window;
                    s2Var2 = u2Var;
                } else {
                    s2Var2 = i5 >= 26 ? new androidx.core.view.s2(window, p0Var) : new androidx.core.view.r2(window, p0Var);
                }
                s2Var2.t(7);
            } catch (Exception unused) {
            }
            try {
                getWindow().getDecorView().setSystemUiVisibility(0);
            } catch (Exception unused2) {
            }
            if (Build.VERSION.SDK_INT >= 28) {
                getWindow().getAttributes().layoutInDisplayCutoutMode = 0;
                return;
            }
            return;
        }
        try {
            i4.b.b0(getWindow(), false);
            Window window2 = getWindow();
            f.p0 p0Var2 = new f.p0(getWindow().getDecorView(), 12);
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 30) {
                androidx.core.view.u2 u2Var2 = new androidx.core.view.u2(window2.getInsetsController(), p0Var2);
                u2Var2.f907p = window2;
                s2Var = u2Var2;
            } else {
                s2Var = i6 >= 26 ? new androidx.core.view.s2(window2, p0Var2) : new androidx.core.view.r2(window2, p0Var2);
            }
            s2Var.i();
            s2Var.r();
        } catch (Exception unused3) {
        }
        try {
            getWindow().getDecorView().setSystemUiVisibility(5894);
        } catch (Exception unused4) {
        }
        if (Build.VERSION.SDK_INT >= 28) {
            getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        }
    }

    private final void setupBannerCarousel(String str, String str2, ImageView imageView) {
        stopBannerRotation();
        try {
            if (!kotlin.text.x.H0(str)) {
                JSONArray jSONArray = new JSONArray(str);
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i5 = 0; i5 < length; i5++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i5);
                    String strOptString = jSONObject.optString("image_url", "");
                    i4.b.o(strOptString, "optString(...)");
                    String strOptString2 = jSONObject.optString("click_url", "");
                    i4.b.o(strOptString2, "optString(...)");
                    arrayList.add(new q0(strOptString, strOptString2, jSONObject.optInt("duration_sec", 5)));
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (((q0) obj).f4449a.length() > 0) {
                        arrayList2.add(obj);
                    }
                }
                this.bannerList = arrayList2;
            }
        } catch (Exception unused) {
        }
        if (!this.bannerList.isEmpty()) {
            this.currentBannerIndex = 0;
            this.bannerHandler = new Handler(Looper.getMainLooper());
            j.j jVar = new j.j(this, imageView, 27);
            this.bannerRunnable = jVar;
            jVar.run();
            return;
        }
        if (str2.length() <= 0) {
            imageView.setVisibility(8);
        } else {
            this.currentBannerClickUrl = "";
            Glide.with((androidx.fragment.app.h0) this).load(str2).diskCacheStrategy(DiskCacheStrategy.ALL).into(imageView);
        }
    }

    private final void showAboutDialog(String str, String str2) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.dialog_about, (ViewGroup) null);
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this).setView(viewInflate).create();
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        String strP0 = kotlin.text.x.P0(RemoteSettings.FORWARD_SLASH_STRING, kotlin.text.x.Q0(kotlin.text.x.Q0(str, "http://", "", false), "https://", "", false));
        String strP1 = kotlin.text.x.P0(RemoteSettings.FORWARD_SLASH_STRING, kotlin.text.x.Q0(kotlin.text.x.Q0(str2, "http://", "", false), "https://", "", false));
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_about_link1);
        if (textView != null) {
            textView.setText(strP0);
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_about_link2);
        if (textView2 != null) {
            textView2.setText(strP1);
        }
        ((Button) viewInflate.findViewById(R.id.btn_close_about)).setOnClickListener(new j0(alertDialogCreate, 1));
        if (isFinishing() || isDestroyed()) {
            return;
        }
        alertDialogCreate.show();
        i2.f.i0(alertDialogCreate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showBadge(o oVar) {
        if (this.isTV && !isInPictureInPictureMode()) {
            updateBadgeLabels();
            this.badgeAutoHideHandler.removeCallbacks(this.hideBadgeRunnable);
            this.badgeAutoHideHandler.postDelayed(this.hideBadgeRunnable, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }

    private final void showCategoryDialog() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        Dialog dialog = this.categoryDialog;
        int i5 = 1;
        if (dialog == null || !dialog.isShowing()) {
            Dialog dialog2 = this.categoryDialog;
            if (dialog2 != null) {
                dialog2.dismiss();
            }
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.dialog_categories, (ViewGroup) null);
            ListView listView = (ListView) viewInflate.findViewById(R.id.dialog_category_list);
            TextView textView = (TextView) viewInflate.findViewById(R.id.btn_dialog_cancel);
            final Dialog dialog3 = new Dialog(this, R.style.Theme_NerbyTV_Dialog);
            dialog3.setContentView(viewInflate);
            dialog3.setOnDismissListener(new w(this, 2));
            this.categoryDialog = dialog3;
            listView.setAdapter((ListAdapter) new u2(this, dialog3, this.categories));
            textView.setOnClickListener(new y(dialog3, i5));
            dialog3.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.ion.tv.k0
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i6, KeyEvent keyEvent) {
                    return MainActivity.showCategoryDialog$lambda$154(dialog3, dialogInterface, i6, keyEvent);
                }
            });
            if (isFinishing() || isDestroyed()) {
                return;
            }
            dialog3.show();
            i2.f.i0(dialog3);
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            int i6 = displayMetrics.widthPixels;
            int iMin = (this.isTV || (i6 <= displayMetrics.heightPixels ? 0 : 1) != 0) ? Math.min((int) (((double) i6) * 0.5d), (int) (450 * displayMetrics.density)) : (int) (((double) i6) * 0.85d);
            Window window = dialog3.getWindow();
            if (window != null) {
                window.setLayout(iMin, -2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCategoryDialog$lambda$152(MainActivity mainActivity, DialogInterface dialogInterface) {
        i4.b.p(mainActivity, "this$0");
        mainActivity.categoryDialog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCategoryDialog$lambda$153(Dialog dialog, View view) {
        i4.b.p(dialog, "$dialog");
        dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showCategoryDialog$lambda$154(Dialog dialog, DialogInterface dialogInterface, int i5, KeyEvent keyEvent) {
        i4.b.p(dialog, "$dialog");
        if (keyEvent.getAction() != 0 || i5 != 4) {
            return false;
        }
        dialog.dismiss();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showChannelIndicator(o oVar, int i5) {
        if (!this.isTV) {
            LinearLayout linearLayout = this.channelIndicator;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            } else {
                i4.b.l0("channelIndicator");
                throw null;
            }
        }
        if (!isInPictureInPictureMode() && !this.isMenuVisible && !this.isSettingsVisible) {
            LinearLayout linearLayout2 = this.qualityPanel;
            if (linearLayout2 == null) {
                i4.b.l0("qualityPanel");
                throw null;
            }
            if (linearLayout2.getVisibility() != 0) {
                updateChannelIndicator(oVar, i5);
                LinearLayout linearLayout3 = this.channelIndicator;
                if (linearLayout3 == null) {
                    i4.b.l0("channelIndicator");
                    throw null;
                }
                if (linearLayout3.getVisibility() != 0) {
                    LinearLayout linearLayout4 = this.channelIndicator;
                    if (linearLayout4 == null) {
                        i4.b.l0("channelIndicator");
                        throw null;
                    }
                    linearLayout4.setVisibility(0);
                    float f3 = getResources().getDisplayMetrics().density;
                    LinearLayout linearLayout5 = this.channelIndicator;
                    if (linearLayout5 == null) {
                        i4.b.l0("channelIndicator");
                        throw null;
                    }
                    linearLayout5.setAlpha(0.0f);
                    LinearLayout linearLayout6 = this.channelIndicator;
                    if (linearLayout6 == null) {
                        i4.b.l0("channelIndicator");
                        throw null;
                    }
                    linearLayout6.setTranslationX(f3 * (-40.0f));
                    LinearLayout linearLayout7 = this.channelIndicator;
                    if (linearLayout7 == null) {
                        i4.b.l0("channelIndicator");
                        throw null;
                    }
                    linearLayout7.animate().alpha(1.0f).translationX(0.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
                }
                showNavigationGuide();
                this.indicatorAutoHideHandler.removeCallbacks(this.hideIndicatorRunnable);
                this.indicatorAutoHideHandler.postDelayed(this.hideIndicatorRunnable, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                return;
            }
        }
        LinearLayout linearLayout8 = this.channelIndicator;
        if (linearLayout8 != null) {
            linearLayout8.setVisibility(8);
        } else {
            i4.b.l0("channelIndicator");
            throw null;
        }
    }

    public static /* synthetic */ void showChannelIndicator$default(MainActivity mainActivity, o oVar, int i5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i5 = 0;
        }
        mainActivity.showChannelIndicator(oVar, i5);
    }

    private final void showExitDialog() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        AlertDialog alertDialog = this.exitDialog;
        int i5 = 1;
        if (alertDialog == null || !alertDialog.isShowing()) {
            AlertDialog alertDialog2 = this.exitDialog;
            if (alertDialog2 != null) {
                alertDialog2.dismiss();
            }
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.dialog_exit, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.btn_yes);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.btn_no);
            AlertDialog alertDialogCreate = new AlertDialog.Builder(this, R.style.Theme_NerbyTV_Dialog).setView(viewInflate).setCancelable(false).setOnDismissListener(new w(this, i5)).create();
            this.exitDialog = alertDialogCreate;
            alertDialogCreate.setOnKeyListener(new i0());
            textView.setOnClickListener(new q(alertDialogCreate, this, 2));
            textView2.setOnClickListener(new j0(alertDialogCreate, 0));
            if (this.isTV) {
                textView.setFocusable(true);
                textView2.setFocusable(true);
            } else {
                textView.setFocusable(false);
                textView2.setFocusable(false);
            }
            if (isFinishing() || isDestroyed()) {
                return;
            }
            alertDialogCreate.show();
            i2.f.i0(alertDialogCreate);
            if (this.isTV) {
                textView2.post(new RunnableC0011r(textView2, i5));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showExitDialog$lambda$131(MainActivity mainActivity, DialogInterface dialogInterface) {
        i4.b.p(mainActivity, "this$0");
        mainActivity.exitDialog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showExitDialog$lambda$132(DialogInterface dialogInterface, int i5, KeyEvent keyEvent) {
        return keyEvent.getAction() == 0 && i5 == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showExitDialog$lambda$133(AlertDialog alertDialog, MainActivity mainActivity, View view) {
        i4.b.p(mainActivity, "this$0");
        alertDialog.dismiss();
        mainActivity.finishAndRemoveTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showMenu() {
        View view;
        int iIndexOf;
        boolean z5 = true;
        this.isMenuVisible = true;
        int size = this.allChannels.size();
        int i5 = this.selChanIdx;
        o oVar = (i5 < 0 || i5 >= size) ? null : this.allChannels.get(i5);
        if (oVar != null) {
            if (!this.pinnedChannels.containsKey(oVar.f4417b) && getChannelEventStatus(oVar) != s0.LIVE) {
                z5 = false;
            }
            int size2 = this.categories.size();
            int i6 = this.selCatIdx;
            String str = (i6 < 0 || i6 >= size2) ? "" : this.categories.get(i6);
            if (!z5 && !i4.b.b(str, "All")) {
                String str2 = oVar.f4419d;
                if (!i4.b.b(str2, str) && (iIndexOf = this.categories.indexOf(str2)) != -1) {
                    this.selCatIdx = iIndexOf;
                    this.hlCatIdx = iIndexOf;
                    buildCategories();
                }
            }
        }
        applyCatFilter();
        if (oVar != null) {
            Iterator<o> it = this.filteredChannels.iterator();
            int i7 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i7 = -1;
                    break;
                } else if (it.next() == oVar) {
                    break;
                } else {
                    i7++;
                }
            }
            if (i7 != -1) {
                this.cursorChanIdx = i7;
                this.hlChanIdx = i7;
            }
        }
        updateChannelAdapter();
        if (oVar != null) {
            updateServerChips(oVar);
        }
        syncDrawerVisibilities();
        LinearLayout linearLayout = this.channelInfoBadge;
        if (linearLayout == null) {
            i4.b.l0("channelInfoBadge");
            throw null;
        }
        linearLayout.setVisibility(8);
        if (this.isTV) {
            LinearLayout linearLayout2 = this.listOfflineContainer;
            if (linearLayout2 == null) {
                i4.b.l0("listOfflineContainer");
                throw null;
            }
            if (linearLayout2.getVisibility() == 0) {
                view = this.btnReloadPlaylist;
                if (view == null) {
                    i4.b.l0("btnReloadPlaylist");
                    throw null;
                }
            } else {
                view = this.channelList;
                if (view == null) {
                    i4.b.l0("channelList");
                    throw null;
                }
            }
            view.requestFocus();
            scrollToActiveCategory();
        }
        syncCursorToAdapter();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastPlaylistFetchTime > C.DEFAULT_SEEK_FORWARD_INCREMENT_MS) {
            this.lastPlaylistFetchTime = jCurrentTimeMillis;
            loadSecurePlaylist$default(this, false, false, 2, null);
        }
    }

    private final void showNavigationGuide() {
        if (!this.isTV || !isTvOrStbBox()) {
            LinearLayout linearLayout = this.navigationGuideOverlay;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            } else {
                i4.b.l0("navigationGuideOverlay");
                throw null;
            }
        }
        if (isInPictureInPictureMode()) {
            return;
        }
        LinearLayout linearLayout2 = this.navigationGuideOverlay;
        if (linearLayout2 == null) {
            i4.b.l0("navigationGuideOverlay");
            throw null;
        }
        linearLayout2.setVisibility(0);
        this.guideAutoHideHandler.removeCallbacks(this.hideGuideRunnable);
        this.guideAutoHideHandler.postDelayed(this.hideGuideRunnable, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showOfflineBar() {
        Boolean bool = this.lastNetworkState;
        Boolean bool2 = Boolean.FALSE;
        if (i4.b.b(bool, bool2)) {
            return;
        }
        this.lastNetworkState = bool2;
        String language = Locale.getDefault().getLanguage();
        if (!language.equals(TtmlNode.ATTR_ID)) {
            language.equals("in");
        }
        View view = this.networkStatusBar;
        if (view == null) {
            i4.b.l0("networkStatusBar");
            throw null;
        }
        view.setBackgroundColor(getColor(R.color.ion_surface_container_highest));
        TextView textView = this.txtNetworkStatus;
        if (textView == null) {
            i4.b.l0("txtNetworkStatus");
            throw null;
        }
        textView.setText(getString(R.string.no_internet_connection));
        View view2 = this.networkStatusBar;
        if (view2 == null) {
            i4.b.l0("networkStatusBar");
            throw null;
        }
        view2.setVisibility(0);
        View view3 = this.networkStatusBar;
        if (view3 == null) {
            i4.b.l0("networkStatusBar");
            throw null;
        }
        if (view3 == null) {
            i4.b.l0("networkStatusBar");
            throw null;
        }
        view3.setTranslationY(view3.getHeight());
        View view4 = this.networkStatusBar;
        if (view4 != null) {
            view4.animate().translationY(0.0f).setDuration(300L).start();
        } else {
            i4.b.l0("networkStatusBar");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showOfflineState(boolean z5) {
        runOnUiThread(new t(z5, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOfflineState$lambda$96(boolean z5, MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        if (z5 || mainActivity.allChannels.isEmpty()) {
            mainActivity.allChannels.clear();
            mainActivity.filteredChannels.clear();
            mainActivity.categories.clear();
            mainActivity.updateChannelAdapter();
            ListView listView = mainActivity.channelList;
            if (listView == null) {
                i4.b.l0("channelList");
                throw null;
            }
            listView.setVisibility(8);
            HorizontalScrollView horizontalScrollView = mainActivity.categoryScroll;
            if (horizontalScrollView == null) {
                i4.b.l0("categoryScroll");
                throw null;
            }
            horizontalScrollView.setVisibility(8);
            ImageButton imageButton = mainActivity.btnRefreshTvChip;
            if (imageButton == null) {
                i4.b.l0("btnRefreshTvChip");
                throw null;
            }
            imageButton.setVisibility(8);
            FrameLayout frameLayout = mainActivity.serverSelectContainer;
            if (frameLayout == null) {
                i4.b.l0("serverSelectContainer");
                throw null;
            }
            frameLayout.setVisibility(8);
            ProgressBar progressBar = mainActivity.loadingIndicator;
            if (progressBar == null) {
                i4.b.l0("loadingIndicator");
                throw null;
            }
            progressBar.setVisibility(8);
            TextView textView = mainActivity.errorText;
            if (textView == null) {
                i4.b.l0("errorText");
                throw null;
            }
            textView.setVisibility(8);
            Button button = mainActivity.btnCategoryDialog;
            if (button == null) {
                i4.b.l0("btnCategoryDialog");
                throw null;
            }
            button.setVisibility(8);
            LinearLayout linearLayout = mainActivity.listOfflineContainer;
            if (linearLayout == null) {
                i4.b.l0("listOfflineContainer");
                throw null;
            }
            linearLayout.setVisibility(0);
            if (mainActivity.isMenuVisible) {
                Button button2 = mainActivity.btnReloadPlaylist;
                if (button2 == null) {
                    i4.b.l0("btnReloadPlaylist");
                    throw null;
                }
                button2.requestFocus();
            }
            TextView textView2 = (TextView) mainActivity.findViewById(R.id.player_error_message);
            if (textView2 != null) {
                textView2.setText(mainActivity.getString(R.string.error_connection_lost));
            }
            TextView textView3 = (TextView) mainActivity.findViewById(R.id.player_error_detail);
            if (textView3 != null) {
                textView3.setText(mainActivity.getString(R.string.error_check_connection));
            }
            LinearLayout linearLayout2 = mainActivity.playerErrorLayout;
            if (linearLayout2 == null) {
                i4.b.l0("playerErrorLayout");
                throw null;
            }
            linearLayout2.setVisibility(0);
            if (mainActivity.isMenuVisible) {
                mainActivity.hideMenu();
            }
            if (mainActivity.isSettingsVisible) {
                mainActivity.isSettingsVisible = false;
                mainActivity.syncDrawerVisibilities();
            }
            TextView textView4 = mainActivity.btnRetryPlay;
            if (textView4 == null) {
                i4.b.l0("btnRetryPlay");
                throw null;
            }
            textView4.setVisibility(0);
            ExoPlayer exoPlayer = mainActivity.exoPlayer;
            if (exoPlayer != null) {
                exoPlayer.stop();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showOnlineBar() {
        Boolean bool = this.lastNetworkState;
        Boolean bool2 = Boolean.TRUE;
        if (i4.b.b(bool, bool2)) {
            return;
        }
        boolean zB = i4.b.b(this.lastNetworkState, Boolean.FALSE);
        this.lastNetworkState = bool2;
        if (zB) {
            String language = Locale.getDefault().getLanguage();
            if (!language.equals(TtmlNode.ATTR_ID)) {
                language.equals("in");
            }
            View view = this.networkStatusBar;
            if (view == null) {
                i4.b.l0("networkStatusBar");
                throw null;
            }
            view.setBackgroundColor(getColor(R.color.ion_live_container));
            TextView textView = this.txtNetworkStatus;
            if (textView == null) {
                i4.b.l0("txtNetworkStatus");
                throw null;
            }
            textView.setText(getString(R.string.back_online));
            View view2 = this.networkStatusBar;
            if (view2 == null) {
                i4.b.l0("networkStatusBar");
                throw null;
            }
            view2.setVisibility(0);
            View view3 = this.networkStatusBar;
            if (view3 == null) {
                i4.b.l0("networkStatusBar");
                throw null;
            }
            if (view3 == null) {
                i4.b.l0("networkStatusBar");
                throw null;
            }
            view3.setTranslationY(view3.getHeight());
            View view4 = this.networkStatusBar;
            if (view4 == null) {
                i4.b.l0("networkStatusBar");
                throw null;
            }
            view4.animate().translationY(0.0f).setDuration(300L).withEndAction(new s(this, 16)).start();
            if (this.allChannels.isEmpty()) {
                LinearLayout linearLayout = this.listOfflineContainer;
                if (linearLayout == null) {
                    i4.b.l0("listOfflineContainer");
                    throw null;
                }
                linearLayout.setVisibility(8);
                ProgressBar progressBar = this.loadingIndicator;
                if (progressBar == null) {
                    i4.b.l0("loadingIndicator");
                    throw null;
                }
                progressBar.setVisibility(0);
                loadSecurePlaylist$default(this, true, false, 2, null);
                return;
            }
            LinearLayout linearLayout2 = this.playerErrorLayout;
            if (linearLayout2 == null) {
                i4.b.l0("playerErrorLayout");
                throw null;
            }
            if (linearLayout2.getVisibility() == 0) {
                LinearLayout linearLayout3 = this.playerErrorLayout;
                if (linearLayout3 == null) {
                    i4.b.l0("playerErrorLayout");
                    throw null;
                }
                linearLayout3.setVisibility(8);
                int size = this.allChannels.size();
                int i5 = this.selChanIdx;
                if (i5 < 0 || i5 >= size) {
                    return;
                }
                this.consecutiveErrors = 0;
                this.failoverSourceAttempts = 0;
                playChannel$default(this, this.allChannels.get(i5), 0, false, 6, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOnlineBar$lambda$19(MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        View view = mainActivity.networkStatusBar;
        if (view != null) {
            view.postDelayed(new s(mainActivity, 17), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        } else {
            i4.b.l0("networkStatusBar");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOnlineBar$lambda$19$lambda$18(MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        View view = mainActivity.networkStatusBar;
        if (view == null) {
            i4.b.l0("networkStatusBar");
            throw null;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        View view2 = mainActivity.networkStatusBar;
        if (view2 != null) {
            viewPropertyAnimatorAnimate.translationY(view2.getHeight()).setDuration(300L).withEndAction(new s(mainActivity, 12)).start();
        } else {
            i4.b.l0("networkStatusBar");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOnlineBar$lambda$19$lambda$18$lambda$17(MainActivity mainActivity) {
        i4.b.p(mainActivity, "this$0");
        View view = mainActivity.networkStatusBar;
        if (view != null) {
            view.setVisibility(8);
        } else {
            i4.b.l0("networkStatusBar");
            throw null;
        }
    }

    private final void showPlayerControls() {
        if (isInPictureInPictureMode()) {
            return;
        }
        RelativeLayout relativeLayout = this.playerControlsContainer;
        if (relativeLayout == null) {
            i4.b.l0("playerControlsContainer");
            throw null;
        }
        relativeLayout.setVisibility(0);
        this.isPlayerControlsVisible = true;
        this.backHandler.removeCallbacks(this.hideControlsRunnable);
        this.backHandler.postDelayed(this.hideControlsRunnable, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showVpnWarningDialog() {
        if (isFinishing() || isDestroyed() || this.isVpnDialogShowing) {
            return;
        }
        this.isVpnDialogShowing = true;
        this.vpnCheckHandler.removeCallbacksAndMessages(null);
        this.videoFreezeWatchdogHandler.removeCallbacksAndMessages(null);
        try {
            ExoPlayer exoPlayer = this.exoPlayer;
            if (exoPlayer != null) {
                exoPlayer.stop();
            }
            ExoPlayer exoPlayer2 = this.exoPlayer;
            if (exoPlayer2 != null) {
                exoPlayer2.clearMediaItems();
            }
            releasePlayer();
        } catch (Throwable unused) {
        }
        try {
            new AlertDialog.Builder(this).setTitle("Peringatan Keamanan").setMessage("Aplikasi mendeteksi penggunaan VPN, Proxy, atau alat pelacak jaringan (seperti PCAPDroid). Harap matikan alat tersebut untuk menggunakan aplikasi ini.").setCancelable(false).setPositiveButton("Tutup Aplikasi", new n0(this, 0)).show();
        } catch (Throwable unused2) {
            finishAffinity();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVpnWarningDialog$lambda$15(MainActivity mainActivity, DialogInterface dialogInterface, int i5) {
        i4.b.p(mainActivity, "this$0");
        mainActivity.finishAffinity();
    }

    private final void skipToNextChannel() {
        this.consecutiveErrors = 0;
        if (this.allChannels.isEmpty()) {
            return;
        }
        int size = (this.selChanIdx + 1) % this.allChannels.size();
        this.selChanIdx = size;
        o oVar = this.allChannels.get(size);
        showChannelIndicator(oVar, 1);
        debouncePlayChannel$default(this, oVar, 1, 0L, 4, null);
    }

    private final void skipToPreviousChannel() {
        this.consecutiveErrors = 0;
        if (this.allChannels.isEmpty()) {
            return;
        }
        int size = this.selChanIdx;
        if (size - 1 < 0) {
            size = this.allChannels.size();
        }
        int i5 = size - 1;
        this.selChanIdx = i5;
        o oVar = this.allChannels.get(i5);
        showChannelIndicator(oVar, -1);
        debouncePlayChannel$default(this, oVar, -1, 0L, 4, null);
    }

    private final void startVlcFallback(o oVar) {
    }

    private final void stopBannerRotation() {
        Handler handler = this.bannerHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.bannerRunnable = null;
    }

    private final void stopVlc() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncCursorToAdapter() {
        int color;
        if (this.filteredChannels.isEmpty()) {
            return;
        }
        if (this.isTV) {
            int iR = i4.b.r(this.cursorChanIdx, this.filteredChannels.size() - 1);
            this.cursorChanIdx = iR;
            this.hlChanIdx = iR;
        } else {
            List<o> list = this.allChannels;
            int i5 = this.selChanIdx;
            i4.b.p(list, "<this>");
            o oVar = (i5 < 0 || i5 > i2.f.G(list)) ? null : list.get(i5);
            Iterator<o> it = this.filteredChannels.iterator();
            int i6 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i6 = -1;
                    break;
                } else if (it.next() == oVar) {
                    break;
                } else {
                    i6++;
                }
            }
            this.cursorChanIdx = i6;
            this.hlChanIdx = i6;
        }
        if (this.hlChanIdx >= 0) {
            ListView listView = this.channelList;
            if (listView == null) {
                i4.b.l0("channelList");
                throw null;
            }
            int firstVisiblePosition = listView.getFirstVisiblePosition();
            ListView listView2 = this.channelList;
            if (listView2 == null) {
                i4.b.l0("channelList");
                throw null;
            }
            int lastVisiblePosition = listView2.getLastVisiblePosition() - firstVisiblePosition;
            int i7 = lastVisiblePosition + 1;
            if (lastVisiblePosition < 1) {
                lastVisiblePosition = 1;
            }
            int i8 = this.hlChanIdx;
            int i9 = i8 - firstVisiblePosition;
            if (i8 < firstVisiblePosition + 1) {
                int i10 = i8 - 1;
                if (i10 < 0) {
                    i10 = 0;
                }
                ListView listView3 = this.channelList;
                if (listView3 == null) {
                    i4.b.l0("channelList");
                    throw null;
                }
                listView3.setSelectionFromTop(i10, 0);
            } else if (i9 >= lastVisiblePosition) {
                ListView listView4 = this.channelList;
                if (listView4 == null) {
                    i4.b.l0("channelList");
                    throw null;
                }
                if (listView4.getCount() > i7) {
                    int i11 = this.hlChanIdx - (lastVisiblePosition - 1);
                    ListView listView5 = this.channelList;
                    if (listView5 == null) {
                        i4.b.l0("channelList");
                        throw null;
                    }
                    if (i11 < 0) {
                        i11 = 0;
                    }
                    listView5.setSelectionFromTop(i11, 0);
                }
            }
        }
        ListView listView6 = this.channelList;
        if (listView6 == null) {
            i4.b.l0("channelList");
            throw null;
        }
        int childCount = listView6.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            ListView listView7 = this.channelList;
            if (listView7 == null) {
                i4.b.l0("channelList");
                throw null;
            }
            View childAt = listView7.getChildAt(i12);
            ListView listView8 = this.channelList;
            if (listView8 == null) {
                i4.b.l0("channelList");
                throw null;
            }
            boolean z5 = listView8.getFirstVisiblePosition() + i12 == this.hlChanIdx;
            View viewFindViewById = childAt.findViewById(R.id.channelCardContainer);
            View viewFindViewById2 = childAt.findViewById(R.id.channelHighlightStroke);
            TextView textView = (TextView) childAt.findViewById(R.id.channelName);
            TextView textView2 = (TextView) childAt.findViewById(R.id.channelSubtitle);
            if (viewFindViewById != null) {
                viewFindViewById.setSelected(z5);
            }
            if (viewFindViewById2 != null) {
                if (z5) {
                    viewFindViewById2.setVisibility(0);
                    if (viewFindViewById2.getTag() == null) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewFindViewById2, "alpha", 1.0f, 0.3f, 1.0f);
                        objectAnimatorOfFloat.setDuration(1500L);
                        objectAnimatorOfFloat.setRepeatCount(-1);
                        objectAnimatorOfFloat.start();
                        viewFindViewById2.setTag(objectAnimatorOfFloat);
                    }
                } else {
                    viewFindViewById2.setVisibility(4);
                    Object tag = viewFindViewById2.getTag();
                    ObjectAnimator objectAnimator = tag instanceof ObjectAnimator ? (ObjectAnimator) tag : null;
                    if (objectAnimator != null) {
                        objectAnimator.cancel();
                    }
                    viewFindViewById2.setTag(null);
                }
            }
            if (textView != null) {
                textView.setSelected(z5);
            }
            if (textView2 != null) {
                textView2.setSelected(z5);
            }
            if (z5) {
                if (textView != null) {
                    textView.setTextColor(getColor(R.color.ion_on_surface));
                }
                if (textView2 != null) {
                    color = getColor(R.color.ion_on_surface_variant);
                    textView2.setTextColor(color);
                }
            } else {
                if (textView != null) {
                    textView.setTextColor(getColor(R.color.ion_on_surface_variant));
                }
                if (textView2 != null) {
                    color = getColor(R.color.ion_outline);
                    textView2.setTextColor(color);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncDrawerVisibilities() {
        LinearLayout linearLayout;
        if (isInPictureInPictureMode()) {
            getMenuPanel().setVisibility(8);
            LinearLayout linearLayout2 = this.settingsPanelDrawer;
            if (linearLayout2 == null) {
                i4.b.l0("settingsPanelDrawer");
                throw null;
            }
            linearLayout2.setVisibility(8);
            RelativeLayout relativeLayout = this.playerOverlayContainer;
            if (relativeLayout == null) {
                i4.b.l0("playerOverlayContainer");
                throw null;
            }
            relativeLayout.setVisibility(8);
            LinearLayout linearLayout3 = this.persistentContainer;
            if (linearLayout3 == null) {
                i4.b.l0("persistentContainer");
                throw null;
            }
            linearLayout3.setVisibility(8);
            LinearLayout linearLayout4 = this.channelInfoBadge;
            if (linearLayout4 == null) {
                i4.b.l0("channelInfoBadge");
                throw null;
            }
            linearLayout4.setVisibility(8);
            LinearLayout linearLayout5 = this.qualityPanel;
            if (linearLayout5 == null) {
                i4.b.l0("qualityPanel");
                throw null;
            }
            linearLayout5.setVisibility(8);
            LinearLayout linearLayout6 = this.channelIndicator;
            if (linearLayout6 != null) {
                linearLayout6.setVisibility(8);
                return;
            } else {
                i4.b.l0("channelIndicator");
                throw null;
            }
        }
        if (getResources().getConfiguration().orientation == 1) {
            if (this.isSettingsVisible) {
                getMenuPanel().setVisibility(8);
                LinearLayout linearLayout7 = this.settingsPanelDrawer;
                if (linearLayout7 == null) {
                    i4.b.l0("settingsPanelDrawer");
                    throw null;
                }
                linearLayout7.setVisibility(0);
            } else {
                getMenuPanel().setVisibility(0);
                LinearLayout linearLayout8 = this.settingsPanelDrawer;
                if (linearLayout8 == null) {
                    i4.b.l0("settingsPanelDrawer");
                    throw null;
                }
                linearLayout8.setVisibility(8);
            }
            LinearLayout linearLayout9 = this.channelIndicator;
            if (linearLayout9 == null) {
                i4.b.l0("channelIndicator");
                throw null;
            }
            linearLayout9.setVisibility(8);
            linearLayout = this.navigationGuideOverlay;
            if (linearLayout == null) {
                i4.b.l0("navigationGuideOverlay");
                throw null;
            }
        } else {
            getMenuPanel().setVisibility(this.isMenuVisible ? 0 : 8);
            LinearLayout linearLayout10 = this.settingsPanelDrawer;
            if (linearLayout10 == null) {
                i4.b.l0("settingsPanelDrawer");
                throw null;
            }
            linearLayout10.setVisibility(this.isSettingsVisible ? 0 : 8);
            if (!this.isMenuVisible && !this.isSettingsVisible) {
                LinearLayout linearLayout11 = this.qualityPanel;
                if (linearLayout11 == null) {
                    i4.b.l0("qualityPanel");
                    throw null;
                }
                if (linearLayout11.getVisibility() != 0) {
                    return;
                }
            }
            LinearLayout linearLayout12 = this.channelIndicator;
            if (linearLayout12 == null) {
                i4.b.l0("channelIndicator");
                throw null;
            }
            linearLayout12.setVisibility(8);
            linearLayout = this.navigationGuideOverlay;
            if (linearLayout == null) {
                i4.b.l0("navigationGuideOverlay");
                throw null;
            }
        }
        linearLayout.setVisibility(8);
    }

    private final void toggleFavorite(o oVar) {
        StringBuilder sb;
        if (this.favoriteChannels.contains(oVar.f4416a)) {
            this.favoriteChannels.remove(oVar.f4416a);
            sb = new StringBuilder("💔 Dihapus dari Favorit: ");
        } else {
            this.favoriteChannels.add(oVar.f4416a);
            sb = new StringBuilder("⭐ Ditambahkan ke Favorit: ");
        }
        sb.append(oVar.f4416a);
        Toast.makeText(this, sb.toString(), 0).show();
        saveFavorites();
        buildCategories();
        applyCatFilter();
        updateChannelAdapter();
    }

    private final void toggleHideGroup(String str) {
        StringBuilder sb;
        if (this.hiddenGroups.contains(str)) {
            this.hiddenGroups.remove(str);
            sb = new StringBuilder("👁️ Dipulihkan: ");
        } else {
            this.hiddenGroups.add(str);
            sb = new StringBuilder("👁️ Sembunyikan Kategori: ");
        }
        sb.append(str);
        Toast.makeText(this, sb.toString(), 0).show();
        saveHiddenGroups();
        buildCategories();
        applyCatFilter();
        updateChannelAdapter();
    }

    private final void toggleMenu() {
        if (getResources().getConfiguration().orientation == 1) {
            return;
        }
        if (this.isMenuVisible) {
            hideMenu();
        }
        if (!this.isSettingsVisible) {
            showMenu();
        } else {
            this.isSettingsVisible = false;
            syncDrawerVisibilities();
        }
    }

    private final void toggleOrientation() {
        if (getResources().getConfiguration().orientation == 1) {
            setRequestedOrientation(6);
        } else {
            setRequestedOrientation(1);
        }
    }

    private final void togglePinChannel(o oVar) {
        String string;
        String str = oVar.f4417b;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i5 = 0;
        if (this.pinnedChannels.containsKey(str)) {
            this.pinnedChannels.remove(str);
            string = getString(R.string.pin_removed, oVar.f4416a);
        } else {
            this.pinnedChannels.put(str, Long.valueOf(jCurrentTimeMillis));
            string = getString(R.string.pin_added, oVar.f4416a);
        }
        Toast.makeText(this, string, 0).show();
        savePinnedChannels();
        applyCatFilter();
        Iterator<o> it = this.filteredChannels.iterator();
        while (true) {
            if (!it.hasNext()) {
                i5 = -1;
                break;
            } else if (i4.b.b(it.next().f4417b, str)) {
                break;
            } else {
                i5++;
            }
        }
        if (i5 != -1) {
            this.cursorChanIdx = i5;
            this.hlChanIdx = i5;
        }
        updateChannelAdapter();
        syncCursorToAdapter();
    }

    private final void togglePlayerControls() {
        if (this.isPlayerControlsVisible) {
            hidePlayerControls();
        } else {
            showPlayerControls();
        }
    }

    private final void toggleSettings() {
        if (this.isSettingsVisible) {
            this.isSettingsVisible = false;
            syncDrawerVisibilities();
            if (!this.filteredChannels.isEmpty()) {
                int size = this.filteredChannels.size();
                int i5 = this.cursorChanIdx;
                if (i5 < 0 || i5 >= size) {
                    return;
                }
                showBadge(this.filteredChannels.get(i5));
                return;
            }
            return;
        }
        boolean z5 = getResources().getConfiguration().orientation == 1;
        if (this.isMenuVisible && !z5) {
            hideMenu();
        }
        detectQualities();
        this.isSettingsVisible = true;
        syncDrawerVisibilities();
        this.settingsFocus = "quality";
        Integer num = (Integer) kotlin.collections.n.P0(this.selectedQualities);
        this.settingsFocusedIndex = num != null ? num.intValue() : 0;
        this.lastSettingsFocus = "";
        updateSettingsTabs();
        renderSettingsItems();
    }

    private final void unregisterNetworkCallback() {
        ConnectivityManager.NetworkCallback networkCallback = this.networkCallback;
        if (networkCallback != null) {
            try {
                Object systemService = getSystemService("connectivity");
                i4.b.n(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                ((ConnectivityManager) systemService).unregisterNetworkCallback(networkCallback);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateBadgeLabels() {
        if (isFinishing() || isDestroyed() || this.persistentName == null) {
            return;
        }
        int size = this.allChannels.size();
        int i5 = this.selChanIdx;
        if (i5 < 0 || i5 >= size) {
            return;
        }
        o oVar = this.allChannels.get(i5);
        RequestBuilder<Drawable> requestBuilderLoad = Glide.with((androidx.fragment.app.h0) this).load(oVar.f4418c);
        DiskCacheStrategy diskCacheStrategy = DiskCacheStrategy.ALL;
        RequestBuilder requestBuilderOverride = requestBuilderLoad.diskCacheStrategy(diskCacheStrategy).placeholder(R.drawable.badge_bg_blue).error(R.drawable.badge_bg_blue).override(64, 64);
        ImageView imageView = this.persistentLogo;
        if (imageView == null) {
            i4.b.l0("persistentLogo");
            throw null;
        }
        requestBuilderOverride.into(imageView);
        TextView textView = this.persistentName;
        if (textView == null) {
            i4.b.l0("persistentName");
            throw null;
        }
        textView.setText(oVar.f4416a);
        ImageView imageView2 = this.persistentLogo;
        if (imageView2 == null) {
            i4.b.l0("persistentLogo");
            throw null;
        }
        imageView2.setVisibility(0);
        TextView textView2 = this.persistentName;
        if (textView2 == null) {
            i4.b.l0("persistentName");
            throw null;
        }
        textView2.setVisibility(0);
        TextView textView3 = this.persistentQuality;
        if (textView3 == null) {
            i4.b.l0("persistentQuality");
            throw null;
        }
        textView3.setVisibility(8);
        TextView textView4 = this.persistentRatio;
        if (textView4 == null) {
            i4.b.l0("persistentRatio");
            throw null;
        }
        textView4.setVisibility(8);
        TextView textView5 = this.persistentAudio;
        if (textView5 == null) {
            i4.b.l0("persistentAudio");
            throw null;
        }
        textView5.setVisibility(8);
        RequestBuilder requestBuilderOverride2 = Glide.with((androidx.fragment.app.h0) this).load(oVar.f4418c).diskCacheStrategy(diskCacheStrategy).placeholder(R.drawable.badge_bg_blue).error(R.drawable.badge_bg_blue).override(64, 64);
        ImageView imageView3 = this.badgeLogo;
        if (imageView3 == null) {
            i4.b.l0("badgeLogo");
            throw null;
        }
        requestBuilderOverride2.into(imageView3);
        TextView textView6 = this.badgeChannelName;
        if (textView6 == null) {
            i4.b.l0("badgeChannelName");
            throw null;
        }
        textView6.setText(oVar.f4416a);
        LinkedHashMap linkedHashMap = j.f4374a;
        String str = oVar.f4420e;
        k kVarB = j.b(str);
        k kVarC = j.c(str);
        if (kVarB != null) {
            String str2 = kVarB.f4386a;
        }
        if (kVarB == null && oVar.f4416a.length() > 0) {
            kVarB = j.b(oVar.f4416a);
            kVarC = j.c(oVar.f4416a);
            if (kVarB != null) {
                String str3 = kVarB.f4386a;
            }
        }
        if (kVarB == null) {
            TextView textView7 = this.badgeEpgTitle;
            if (textView7 == null) {
                i4.b.l0("badgeEpgTitle");
                throw null;
            }
            textView7.setVisibility(8);
            TextView textView8 = this.badgeEpgTime;
            if (textView8 != null) {
                textView8.setVisibility(8);
                return;
            } else {
                i4.b.l0("badgeEpgTime");
                throw null;
            }
        }
        TextView textView9 = this.badgeEpgTitle;
        if (textView9 == null) {
            i4.b.l0("badgeEpgTitle");
            throw null;
        }
        textView9.setVisibility(0);
        TextView textView10 = this.badgeEpgTime;
        if (textView10 == null) {
            i4.b.l0("badgeEpgTime");
            throw null;
        }
        textView10.setVisibility(0);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.US);
        String str4 = simpleDateFormat.format(new Date(kVarB.f4387b));
        String str5 = simpleDateFormat.format(new Date(kVarB.f4388c));
        TextView textView11 = this.badgeEpgTitle;
        if (textView11 == null) {
            i4.b.l0("badgeEpgTitle");
            throw null;
        }
        textView11.setText(kVarB.f4386a);
        if (kVarC == null) {
            TextView textView12 = this.badgeEpgTime;
            if (textView12 == null) {
                i4.b.l0("badgeEpgTime");
                throw null;
            }
            textView12.setText(str4 + " - " + str5);
            return;
        }
        TextView textView13 = this.badgeEpgTime;
        if (textView13 == null) {
            i4.b.l0("badgeEpgTime");
            throw null;
        }
        textView13.setText(str4 + " - " + str5 + " | Next: " + kVarC.f4386a);
    }

    private final void updateCategoryFocus() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateChannelAdapter() {
        ListView listView = this.channelList;
        if (listView == null) {
            i4.b.l0("channelList");
            throw null;
        }
        if (listView.getAdapter() != null) {
            ListView listView2 = this.channelList;
            if (listView2 == null) {
                i4.b.l0("channelList");
                throw null;
            }
            ListAdapter adapter = listView2.getAdapter();
            ArrayAdapter arrayAdapter = adapter instanceof ArrayAdapter ? (ArrayAdapter) adapter : null;
            if (arrayAdapter != null) {
                arrayAdapter.notifyDataSetChanged();
                return;
            }
            return;
        }
        w2 w2Var = new w2(this, this.filteredChannels);
        ListView listView3 = this.channelList;
        if (listView3 == null) {
            i4.b.l0("channelList");
            throw null;
        }
        listView3.setAdapter((ListAdapter) w2Var);
        if (this.cursorChanIdx < this.filteredChannels.size()) {
            ListView listView4 = this.channelList;
            if (listView4 != null) {
                listView4.setSelection(this.cursorChanIdx);
            } else {
                i4.b.l0("channelList");
                throw null;
            }
        }
    }

    private final void updateChannelIndicator(o oVar, int i5) {
        String string;
        List<o> list = this.filteredChannels.isEmpty() ^ true ? this.filteredChannels : this.allChannels;
        if (list.isEmpty()) {
            return;
        }
        Iterator<o> it = list.iterator();
        int i6 = 0;
        while (true) {
            if (!it.hasNext()) {
                i6 = -1;
                break;
            } else if (i4.b.b(it.next().f4417b, oVar.f4417b)) {
                break;
            } else {
                i6++;
            }
        }
        if (i6 == -1) {
            LinearLayout linearLayout = this.indicatorPrevContainer;
            if (linearLayout == null) {
                i4.b.l0("indicatorPrevContainer");
                throw null;
            }
            linearLayout.setVisibility(8);
            LinearLayout linearLayout2 = this.indicatorNextContainer;
            if (linearLayout2 == null) {
                i4.b.l0("indicatorNextContainer");
                throw null;
            }
            linearLayout2.setVisibility(8);
            TextView textView = this.txtIndicatorCurrName;
            if (textView == null) {
                i4.b.l0("txtIndicatorCurrName");
                throw null;
            }
            textView.setText(oVar.f4416a);
            LinkedHashMap linkedHashMap = j.f4374a;
            k kVarB = j.b(oVar.f4420e);
            if (kVarB == null) {
                kVarB = j.b(oVar.f4416a);
            }
            TextView textView2 = this.txtIndicatorCurrInfo;
            if (textView2 == null) {
                i4.b.l0("txtIndicatorCurrInfo");
                throw null;
            }
            String string2 = oVar.f4421f;
            if (string2.length() <= 0) {
                string2 = kVarB != null ? kVarB.f4386a : getString(R.string.no_information);
            }
            textView2.setText(string2);
            List list2 = oVar.f4432q;
            if (list2.size() > 1) {
                TextView textView3 = (TextView) findViewById(R.id.txt_indicator_server_badge);
                textView3.setText("Tersedia " + list2.size() + " server");
                textView3.setVisibility(0);
            } else {
                ((TextView) findViewById(R.id.txt_indicator_server_badge)).setVisibility(8);
            }
            TextView textView4 = this.txtIndicatorCurrLetter;
            if (textView4 == null) {
                i4.b.l0("txtIndicatorCurrLetter");
                throw null;
            }
            String upperCase = kotlin.text.y.i1(1, oVar.f4416a).toUpperCase(Locale.ROOT);
            i4.b.o(upperCase, "toUpperCase(...)");
            textView4.setText(upperCase);
            String str = oVar.f4418c;
            if (str.length() <= 0) {
                ImageView imageView = this.imgIndicatorCurrLogo;
                if (imageView == null) {
                    i4.b.l0("imgIndicatorCurrLogo");
                    throw null;
                }
                imageView.setVisibility(8);
                TextView textView5 = this.txtIndicatorCurrLetter;
                if (textView5 != null) {
                    textView5.setVisibility(0);
                    return;
                } else {
                    i4.b.l0("txtIndicatorCurrLetter");
                    throw null;
                }
            }
            ImageView imageView2 = this.imgIndicatorCurrLogo;
            if (imageView2 == null) {
                i4.b.l0("imgIndicatorCurrLogo");
                throw null;
            }
            imageView2.setVisibility(0);
            TextView textView6 = this.txtIndicatorCurrLetter;
            if (textView6 == null) {
                i4.b.l0("txtIndicatorCurrLetter");
                throw null;
            }
            textView6.setVisibility(8);
            RequestBuilder requestBuilderOverride = Glide.with((androidx.fragment.app.h0) this).load(str).diskCacheStrategy(DiskCacheStrategy.ALL).placeholder(R.drawable.card_bg).error(R.drawable.card_bg).override(64, 64);
            ImageView imageView3 = this.imgIndicatorCurrLogo;
            if (imageView3 != null) {
                requestBuilderOverride.into(imageView3);
                return;
            } else {
                i4.b.l0("imgIndicatorCurrLogo");
                throw null;
            }
        }
        if (list.size() > 1) {
            o oVar2 = list.get((list.size() + (i6 - 1)) % list.size());
            TextView textView7 = this.txtIndicatorPrevName;
            if (textView7 == null) {
                i4.b.l0("txtIndicatorPrevName");
                throw null;
            }
            textView7.setText(oVar2.f4416a);
            LinearLayout linearLayout3 = this.indicatorPrevContainer;
            if (linearLayout3 == null) {
                i4.b.l0("indicatorPrevContainer");
                throw null;
            }
            linearLayout3.setVisibility(0);
        } else {
            LinearLayout linearLayout4 = this.indicatorPrevContainer;
            if (linearLayout4 == null) {
                i4.b.l0("indicatorPrevContainer");
                throw null;
            }
            linearLayout4.setVisibility(8);
        }
        TextView textView8 = this.txtIndicatorCurrName;
        if (textView8 == null) {
            i4.b.l0("txtIndicatorCurrName");
            throw null;
        }
        textView8.setText(oVar.f4416a);
        LinkedHashMap linkedHashMap2 = j.f4374a;
        k kVarB2 = j.b(oVar.f4420e);
        if (kVarB2 == null) {
            kVarB2 = j.b(oVar.f4416a);
        }
        TextView textView9 = this.txtIndicatorCurrInfo;
        if (textView9 == null) {
            i4.b.l0("txtIndicatorCurrInfo");
            throw null;
        }
        if (oVar.f4421f.length() > 0) {
            string = oVar.f4421f;
        } else {
            string = kVarB2 != null ? kVarB2.f4386a : getString(R.string.no_information);
        }
        textView9.setText(string);
        List list3 = oVar.f4432q;
        if (list3.size() > 1) {
            TextView textView10 = (TextView) findViewById(R.id.txt_indicator_server_badge);
            textView10.setText("Tersedia " + list3.size() + " server");
            textView10.setVisibility(0);
        } else {
            ((TextView) findViewById(R.id.txt_indicator_server_badge)).setVisibility(8);
        }
        TextView textView11 = this.txtIndicatorCurrLetter;
        if (textView11 == null) {
            i4.b.l0("txtIndicatorCurrLetter");
            throw null;
        }
        String upperCase2 = kotlin.text.y.i1(1, oVar.f4416a).toUpperCase(Locale.ROOT);
        i4.b.o(upperCase2, "toUpperCase(...)");
        textView11.setText(upperCase2);
        String str2 = oVar.f4418c;
        if (str2.length() > 0) {
            ImageView imageView4 = this.imgIndicatorCurrLogo;
            if (imageView4 == null) {
                i4.b.l0("imgIndicatorCurrLogo");
                throw null;
            }
            imageView4.setVisibility(0);
            TextView textView12 = this.txtIndicatorCurrLetter;
            if (textView12 == null) {
                i4.b.l0("txtIndicatorCurrLetter");
                throw null;
            }
            textView12.setVisibility(8);
            RequestBuilder requestBuilderOverride2 = Glide.with((androidx.fragment.app.h0) this).load(str2).diskCacheStrategy(DiskCacheStrategy.ALL).placeholder(R.drawable.card_bg).error(R.drawable.card_bg).override(64, 64);
            ImageView imageView5 = this.imgIndicatorCurrLogo;
            if (imageView5 == null) {
                i4.b.l0("imgIndicatorCurrLogo");
                throw null;
            }
            requestBuilderOverride2.into(imageView5);
        } else {
            ImageView imageView6 = this.imgIndicatorCurrLogo;
            if (imageView6 == null) {
                i4.b.l0("imgIndicatorCurrLogo");
                throw null;
            }
            imageView6.setVisibility(8);
            TextView textView13 = this.txtIndicatorCurrLetter;
            if (textView13 == null) {
                i4.b.l0("txtIndicatorCurrLetter");
                throw null;
            }
            textView13.setVisibility(0);
        }
        if (list.size() > 1) {
            o oVar3 = list.get((i6 + 1) % list.size());
            TextView textView14 = this.txtIndicatorNextName;
            if (textView14 == null) {
                i4.b.l0("txtIndicatorNextName");
                throw null;
            }
            textView14.setText(oVar3.f4416a);
            LinearLayout linearLayout5 = this.indicatorNextContainer;
            if (linearLayout5 == null) {
                i4.b.l0("indicatorNextContainer");
                throw null;
            }
            linearLayout5.setVisibility(0);
        } else {
            LinearLayout linearLayout6 = this.indicatorNextContainer;
            if (linearLayout6 == null) {
                i4.b.l0("indicatorNextContainer");
                throw null;
            }
            linearLayout6.setVisibility(8);
        }
        if (i5 == 0) {
            LinearLayout linearLayout7 = this.indicatorPrevContainer;
            if (linearLayout7 == null) {
                i4.b.l0("indicatorPrevContainer");
                throw null;
            }
            linearLayout7.setTranslationY(0.0f);
            LinearLayout linearLayout8 = this.indicatorPrevContainer;
            if (linearLayout8 == null) {
                i4.b.l0("indicatorPrevContainer");
                throw null;
            }
            linearLayout8.setAlpha(0.6f);
            LinearLayout linearLayout9 = this.indicatorCurrContainer;
            if (linearLayout9 == null) {
                i4.b.l0("indicatorCurrContainer");
                throw null;
            }
            linearLayout9.setTranslationY(0.0f);
            LinearLayout linearLayout10 = this.indicatorCurrContainer;
            if (linearLayout10 == null) {
                i4.b.l0("indicatorCurrContainer");
                throw null;
            }
            linearLayout10.setScaleX(1.0f);
            LinearLayout linearLayout11 = this.indicatorCurrContainer;
            if (linearLayout11 == null) {
                i4.b.l0("indicatorCurrContainer");
                throw null;
            }
            linearLayout11.setScaleY(1.0f);
            LinearLayout linearLayout12 = this.indicatorNextContainer;
            if (linearLayout12 == null) {
                i4.b.l0("indicatorNextContainer");
                throw null;
            }
            linearLayout12.setTranslationY(0.0f);
            LinearLayout linearLayout13 = this.indicatorNextContainer;
            if (linearLayout13 != null) {
                linearLayout13.setAlpha(0.6f);
                return;
            } else {
                i4.b.l0("indicatorNextContainer");
                throw null;
            }
        }
        float f3 = getResources().getDisplayMetrics().density * (i5 > 0 ? 30.0f : -30.0f);
        LinearLayout linearLayout14 = this.indicatorPrevContainer;
        if (linearLayout14 == null) {
            i4.b.l0("indicatorPrevContainer");
            throw null;
        }
        linearLayout14.animate().cancel();
        LinearLayout linearLayout15 = this.indicatorCurrContainer;
        if (linearLayout15 == null) {
            i4.b.l0("indicatorCurrContainer");
            throw null;
        }
        linearLayout15.animate().cancel();
        LinearLayout linearLayout16 = this.indicatorNextContainer;
        if (linearLayout16 == null) {
            i4.b.l0("indicatorNextContainer");
            throw null;
        }
        linearLayout16.animate().cancel();
        LinearLayout linearLayout17 = this.indicatorPrevContainer;
        if (linearLayout17 == null) {
            i4.b.l0("indicatorPrevContainer");
            throw null;
        }
        if (linearLayout17.getVisibility() == 0) {
            LinearLayout linearLayout18 = this.indicatorPrevContainer;
            if (linearLayout18 == null) {
                i4.b.l0("indicatorPrevContainer");
                throw null;
            }
            linearLayout18.setTranslationY(f3);
            LinearLayout linearLayout19 = this.indicatorPrevContainer;
            if (linearLayout19 == null) {
                i4.b.l0("indicatorPrevContainer");
                throw null;
            }
            linearLayout19.setAlpha(0.0f);
            LinearLayout linearLayout20 = this.indicatorPrevContainer;
            if (linearLayout20 == null) {
                i4.b.l0("indicatorPrevContainer");
                throw null;
            }
            linearLayout20.animate().translationY(0.0f).alpha(0.6f).setDuration(220L).start();
        } else {
            LinearLayout linearLayout21 = this.indicatorPrevContainer;
            if (linearLayout21 == null) {
                i4.b.l0("indicatorPrevContainer");
                throw null;
            }
            linearLayout21.setTranslationY(0.0f);
            LinearLayout linearLayout22 = this.indicatorPrevContainer;
            if (linearLayout22 == null) {
                i4.b.l0("indicatorPrevContainer");
                throw null;
            }
            linearLayout22.setAlpha(0.6f);
        }
        LinearLayout linearLayout23 = this.indicatorCurrContainer;
        if (linearLayout23 == null) {
            i4.b.l0("indicatorCurrContainer");
            throw null;
        }
        linearLayout23.setTranslationY(f3);
        LinearLayout linearLayout24 = this.indicatorCurrContainer;
        if (linearLayout24 == null) {
            i4.b.l0("indicatorCurrContainer");
            throw null;
        }
        linearLayout24.setScaleX(0.9f);
        LinearLayout linearLayout25 = this.indicatorCurrContainer;
        if (linearLayout25 == null) {
            i4.b.l0("indicatorCurrContainer");
            throw null;
        }
        linearLayout25.setScaleY(0.9f);
        LinearLayout linearLayout26 = this.indicatorCurrContainer;
        if (linearLayout26 == null) {
            i4.b.l0("indicatorCurrContainer");
            throw null;
        }
        linearLayout26.animate().translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).start();
        LinearLayout linearLayout27 = this.indicatorNextContainer;
        if (linearLayout27 == null) {
            i4.b.l0("indicatorNextContainer");
            throw null;
        }
        if (linearLayout27.getVisibility() != 0) {
            LinearLayout linearLayout28 = this.indicatorNextContainer;
            if (linearLayout28 == null) {
                i4.b.l0("indicatorNextContainer");
                throw null;
            }
            linearLayout28.setTranslationY(0.0f);
            LinearLayout linearLayout29 = this.indicatorNextContainer;
            if (linearLayout29 != null) {
                linearLayout29.setAlpha(0.6f);
                return;
            } else {
                i4.b.l0("indicatorNextContainer");
                throw null;
            }
        }
        LinearLayout linearLayout30 = this.indicatorNextContainer;
        if (linearLayout30 == null) {
            i4.b.l0("indicatorNextContainer");
            throw null;
        }
        linearLayout30.setTranslationY(f3);
        LinearLayout linearLayout31 = this.indicatorNextContainer;
        if (linearLayout31 == null) {
            i4.b.l0("indicatorNextContainer");
            throw null;
        }
        linearLayout31.setAlpha(0.0f);
        LinearLayout linearLayout32 = this.indicatorNextContainer;
        if (linearLayout32 != null) {
            linearLayout32.animate().translationY(0.0f).alpha(0.6f).setDuration(220L).start();
        } else {
            i4.b.l0("indicatorNextContainer");
            throw null;
        }
    }

    private final void updateRefreshTvFocus() {
        ImageButton imageButton;
        int color;
        if (this.isRefreshTvFocused) {
            ImageButton imageButton2 = this.btnRefreshTvChip;
            if (imageButton2 == null) {
                i4.b.l0("btnRefreshTvChip");
                throw null;
            }
            imageButton2.setBackgroundResource(R.drawable.chip_focused_bg);
            imageButton = this.btnRefreshTvChip;
            if (imageButton == null) {
                i4.b.l0("btnRefreshTvChip");
                throw null;
            }
            color = getColor(R.color.ion_on_primary_container);
        } else {
            ImageButton imageButton3 = this.btnRefreshTvChip;
            if (imageButton3 == null) {
                i4.b.l0("btnRefreshTvChip");
                throw null;
            }
            imageButton3.setBackgroundResource(R.drawable.category_chip_bg);
            imageButton = this.btnRefreshTvChip;
            if (imageButton == null) {
                i4.b.l0("btnRefreshTvChip");
                throw null;
            }
            color = getColor(R.color.ion_on_surface_variant);
        }
        imageButton.setColorFilter(color);
        buildCategories();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateServerChips(o oVar) {
        if (this.isTV || oVar.f4432q.size() <= 1) {
            FrameLayout frameLayout = this.serverSelectContainer;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
                return;
            } else {
                i4.b.l0("serverSelectContainer");
                throw null;
            }
        }
        FrameLayout frameLayout2 = this.serverSelectContainer;
        if (frameLayout2 == null) {
            i4.b.l0("serverSelectContainer");
            throw null;
        }
        frameLayout2.setVisibility(0);
        LinearLayout linearLayout = this.serverChipsContainer;
        if (linearLayout == null) {
            i4.b.l0("serverChipsContainer");
            throw null;
        }
        linearLayout.removeAllViews();
        List list = oVar.f4432q;
        int size = list.size();
        int i5 = 0;
        while (i5 < size) {
            i4 i4Var = (i4) list.get(i5);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
            LinearLayout linearLayout2 = this.serverChipsContainer;
            if (linearLayout2 == null) {
                i4.b.l0("serverChipsContainer");
                throw null;
            }
            View viewInflate = layoutInflaterFrom.inflate(R.layout.item_category_chip, (ViewGroup) linearLayout2, false);
            TextView textView = (TextView) viewInflate.findViewById(R.id.categoryChipText);
            textView.setText(i4Var.f4366a);
            textView.setBackgroundResource(i5 == oVar.f4433r ? R.drawable.chip_focused_bg : R.drawable.category_chip_bg);
            textView.setTextColor(i5 == oVar.f4433r ? getColor(R.color.ion_on_primary_container) : getColor(R.color.ion_on_surface_variant));
            viewInflate.setFocusable(false);
            viewInflate.setOnClickListener(new l0(this, oVar, i5));
            LinearLayout linearLayout3 = this.serverChipsContainer;
            if (linearLayout3 == null) {
                i4.b.l0("serverChipsContainer");
                throw null;
            }
            linearLayout3.addView(viewInflate);
            i5++;
        }
        LinearLayout linearLayout4 = this.serverChipsContainer;
        if (linearLayout4 == null) {
            i4.b.l0("serverChipsContainer");
            throw null;
        }
        ViewParent parent = linearLayout4.getParent();
        HorizontalScrollView horizontalScrollView = parent instanceof HorizontalScrollView ? (HorizontalScrollView) parent : null;
        if (horizontalScrollView != null) {
            horizontalScrollView.post(new androidx.emoji2.text.m(this, 15, oVar, horizontalScrollView));
        }
        prefetchSourceMpds(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateServerChips$lambda$123(int i5, o oVar, MainActivity mainActivity, View view) {
        i4.b.p(oVar, "$channel");
        i4.b.p(mainActivity, "this$0");
        if (i5 == oVar.f4433r) {
            return;
        }
        oVar.m(i5);
        playChannel$default(mainActivity, oVar, 0, true, 2, null);
        mainActivity.updateServerChips(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateServerChips$lambda$124(MainActivity mainActivity, o oVar, HorizontalScrollView horizontalScrollView) {
        i4.b.p(mainActivity, "this$0");
        i4.b.p(oVar, "$channel");
        LinearLayout linearLayout = mainActivity.serverChipsContainer;
        if (linearLayout == null) {
            i4.b.l0("serverChipsContainer");
            throw null;
        }
        View childAt = linearLayout.getChildAt(oVar.f4433r);
        if (childAt != null) {
            horizontalScrollView.smoothScrollTo((childAt.getWidth() / 2) + (childAt.getLeft() - (horizontalScrollView.getWidth() / 2)), 0);
        }
    }

    private final void updateSettingsTabs() {
        TextView textView = this.tabQuality;
        if (textView == null) {
            i4.b.l0("tabQuality");
            throw null;
        }
        boolean zB = i4.b.b(this.settingsFocus, "quality");
        int i5 = android.R.color.transparent;
        textView.setBackgroundResource(zB ? R.drawable.tab_button_active : 17170445);
        TextView textView2 = this.tabQuality;
        if (textView2 == null) {
            i4.b.l0("tabQuality");
            throw null;
        }
        textView2.setTextColor(i4.b.b(this.settingsFocus, "quality") ? getColor(R.color.ion_on_primary) : getColor(R.color.ion_on_surface_variant));
        TextView textView3 = this.tabAudio;
        if (textView3 == null) {
            i4.b.l0("tabAudio");
            throw null;
        }
        textView3.setBackgroundResource(i4.b.b(this.settingsFocus, MimeTypes.BASE_TYPE_AUDIO) ? R.drawable.tab_button_active : 17170445);
        TextView textView4 = this.tabAudio;
        if (textView4 == null) {
            i4.b.l0("tabAudio");
            throw null;
        }
        textView4.setTextColor(i4.b.b(this.settingsFocus, MimeTypes.BASE_TYPE_AUDIO) ? getColor(R.color.ion_on_primary) : getColor(R.color.ion_on_surface_variant));
        TextView textView5 = this.tabSubtitle;
        if (textView5 == null) {
            i4.b.l0("tabSubtitle");
            throw null;
        }
        textView5.setBackgroundResource(i4.b.b(this.settingsFocus, "subtitle") ? R.drawable.tab_button_active : 17170445);
        TextView textView6 = this.tabSubtitle;
        if (textView6 == null) {
            i4.b.l0("tabSubtitle");
            throw null;
        }
        textView6.setTextColor(i4.b.b(this.settingsFocus, "subtitle") ? getColor(R.color.ion_on_primary) : getColor(R.color.ion_on_surface_variant));
        TextView textView7 = this.tabSource;
        if (textView7 == null) {
            i4.b.l0("tabSource");
            throw null;
        }
        if (i4.b.b(this.settingsFocus, "source")) {
            i5 = R.drawable.tab_button_active;
        }
        textView7.setBackgroundResource(i5);
        TextView textView8 = this.tabSource;
        if (textView8 != null) {
            textView8.setTextColor(i4.b.b(this.settingsFocus, "source") ? getColor(R.color.ion_on_primary) : getColor(R.color.ion_on_surface_variant));
        } else {
            i4.b.l0("tabSource");
            throw null;
        }
    }

    @Override // f.o, androidx.core.app.o, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i5;
        TextView textView;
        i4.b.p(keyEvent, "event");
        try {
            keyEvent.getKeyCode();
            keyEvent.getAction();
            keyEvent.getRepeatCount();
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 24) {
                if (keyEvent.getAction() == 0) {
                    try {
                        Object systemService = getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                        i4.b.n(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                        ((AudioManager) systemService).adjustStreamVolume(3, 1, 1);
                    } catch (Throwable unused) {
                    }
                }
                return true;
            }
            int i6 = -1;
            if (keyCode == 25) {
                if (keyEvent.getAction() == 0) {
                    try {
                        Object systemService2 = getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                        i4.b.n(systemService2, "null cannot be cast to non-null type android.media.AudioManager");
                        ((AudioManager) systemService2).adjustStreamVolume(3, -1, 1);
                    } catch (Throwable unused2) {
                    }
                }
                return true;
            }
            if (keyCode == 164) {
                if (keyEvent.getAction() == 0) {
                    Object systemService3 = getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                    i4.b.n(systemService3, "null cannot be cast to non-null type android.media.AudioManager");
                    ((AudioManager) systemService3).adjustStreamVolume(3, 101, 1);
                }
                return true;
            }
            AlertDialog alertDialog = this.exitDialog;
            if (alertDialog != null && alertDialog.isShowing()) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (this.isSettingsVisible) {
                return handleSettingsKey(keyEvent);
            }
            LinearLayout linearLayout = this.playerErrorLayout;
            if (linearLayout == null) {
                i4.b.l0("playerErrorLayout");
                throw null;
            }
            if (linearLayout.getVisibility() == 0) {
                if (keyEvent.getAction() == 0) {
                    if (keyCode != 66) {
                        if (keyCode == 82) {
                            LinearLayout linearLayout2 = this.playerErrorLayout;
                            if (linearLayout2 == null) {
                                i4.b.l0("playerErrorLayout");
                                throw null;
                            }
                            linearLayout2.setVisibility(8);
                            toggleMenu();
                            return true;
                        }
                        if (keyCode != 166) {
                            if (keyCode != 167) {
                                switch (keyCode) {
                                    case 21:
                                        TextView textView2 = this.btnRetryPlay;
                                        if (textView2 != null) {
                                            textView2.requestFocus();
                                            return true;
                                        }
                                        i4.b.l0("btnRetryPlay");
                                        throw null;
                                    case 22:
                                        TextView textView3 = this.btnNextChannel;
                                        if (textView3 != null) {
                                            textView3.requestFocus();
                                            return true;
                                        }
                                        i4.b.l0("btnNextChannel");
                                        throw null;
                                }
                            }
                            LinearLayout linearLayout3 = this.playerErrorLayout;
                            if (linearLayout3 == null) {
                                i4.b.l0("playerErrorLayout");
                                throw null;
                            }
                            linearLayout3.setVisibility(8);
                            skipToNextChannel();
                            return true;
                        }
                        LinearLayout linearLayout4 = this.playerErrorLayout;
                        if (linearLayout4 == null) {
                            i4.b.l0("playerErrorLayout");
                            throw null;
                        }
                        linearLayout4.setVisibility(8);
                        skipToPreviousChannel();
                        return true;
                    }
                    TextView textView4 = this.btnNextChannel;
                    if (textView4 == null) {
                        i4.b.l0("btnNextChannel");
                        throw null;
                    }
                    if (textView4.isFocused()) {
                        textView = this.btnNextChannel;
                        if (textView == null) {
                            i4.b.l0("btnNextChannel");
                            throw null;
                        }
                    } else {
                        textView = this.btnRetryPlay;
                        if (textView == null) {
                            i4.b.l0("btnRetryPlay");
                            throw null;
                        }
                    }
                    textView.performClick();
                    return true;
                }
                if (keyCode == 4) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                return true;
            }
            int i7 = 0;
            if (keyCode == 23 || keyCode == 66) {
                if (keyEvent.getAction() == 0) {
                    if (keyEvent.getRepeatCount() == 0) {
                        this.centerKeyDownTime = System.currentTimeMillis();
                        this.backHandler.postDelayed(this.longPressRunnable, 1000L);
                    }
                } else if (keyEvent.getAction() == 1) {
                    this.backHandler.removeCallbacks(this.longPressRunnable);
                    if (System.currentTimeMillis() - this.centerKeyDownTime < 1000) {
                        if (!this.isMenuVisible) {
                            o oVar = this.pendingChannelToPlay;
                            if (oVar != null) {
                                i4.b.m(oVar);
                                this.channelSwitchHandler.removeCallbacksAndMessages(null);
                                this.pendingChannelToPlay = null;
                                playChannel$default(this, oVar, 0, false, 6, null);
                            } else {
                                toggleMenu();
                            }
                        } else {
                            if (this.isTV && this.isRefreshTvFocused) {
                                ImageButton imageButton = this.btnRefreshTvChip;
                                if (imageButton != null) {
                                    imageButton.performClick();
                                    return true;
                                }
                                i4.b.l0("btnRefreshTvChip");
                                throw null;
                            }
                            int i8 = this.cursorChanIdx;
                            if (i8 >= 0 && i8 < this.filteredChannels.size()) {
                                o oVar2 = this.filteredChannels.get(i8);
                                Iterator<o> it = this.allChannels.iterator();
                                while (it.hasNext()) {
                                    if (it.next() == oVar2) {
                                        i6 = i7;
                                        break;
                                    }
                                    i7++;
                                }
                                this.selChanIdx = i6;
                                this.hlChanIdx = i8;
                                playChannel$default(this, oVar2, 0, false, 6, null);
                                hideMenu();
                            }
                        }
                    }
                }
                return true;
            }
            if (keyCode == 4) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() != 0) {
                return true;
            }
            if (keyEvent.getRepeatCount() > 0) {
                if (this.isMenuVisible && (keyCode == 19 || keyCode == 20)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - this.lastAutoScrollTime < 80) {
                        return true;
                    }
                    this.lastAutoScrollTime = jCurrentTimeMillis;
                }
                return true;
            }
            if (keyCode == 82) {
                if (this.isSettingsVisible) {
                    this.isSettingsVisible = false;
                    syncDrawerVisibilities();
                } else {
                    toggleMenu();
                }
                return true;
            }
            if (keyCode == 165 || keyCode == 174 || keyCode == 185) {
                if (this.isMenuVisible && (i5 = this.cursorChanIdx) >= 0 && i5 < this.filteredChannels.size()) {
                    togglePinChannel(this.filteredChannels.get(i5));
                }
                return true;
            }
            switch (keyCode) {
                case 19:
                    if (!this.isMenuVisible) {
                        int i9 = this.cursorChanIdx;
                        if (i9 > 0) {
                            this.cursorChanIdx = i9 - 1;
                        } else {
                            this.cursorChanIdx = this.filteredChannels.size() - 1;
                        }
                        if (!this.filteredChannels.isEmpty()) {
                            o oVar3 = this.filteredChannels.get(this.cursorChanIdx);
                            Iterator<o> it2 = this.allChannels.iterator();
                            while (it2.hasNext()) {
                                if (it2.next() == oVar3) {
                                    this.selChanIdx = i7;
                                    showChannelIndicator(oVar3, -1);
                                    showBadge(oVar3);
                                    debouncePlayChannel$default(this, oVar3, -1, 0L, 4, null);
                                } else {
                                    i7++;
                                }
                            }
                            i7 = -1;
                            this.selChanIdx = i7;
                            showChannelIndicator(oVar3, -1);
                            showBadge(oVar3);
                            debouncePlayChannel$default(this, oVar3, -1, 0L, 4, null);
                        }
                    } else {
                        if (this.isTV && this.isRefreshTvFocused) {
                            return true;
                        }
                        int i10 = this.cursorChanIdx;
                        if (i10 > 0) {
                            this.cursorChanIdx = i10 - 1;
                        } else {
                            this.cursorChanIdx = this.filteredChannels.size() - 1;
                        }
                        this.hlChanIdx = this.cursorChanIdx;
                        syncCursorToAdapter();
                    }
                    return true;
                case 20:
                    if (this.isMenuVisible) {
                        if (this.isTV && this.isRefreshTvFocused) {
                            this.isRefreshTvFocused = false;
                            updateRefreshTvFocus();
                        }
                        if (this.cursorChanIdx < this.filteredChannels.size() - 1) {
                            this.cursorChanIdx++;
                        } else {
                            this.cursorChanIdx = 0;
                        }
                        this.hlChanIdx = this.cursorChanIdx;
                        syncCursorToAdapter();
                    } else {
                        if (this.cursorChanIdx < this.filteredChannels.size() - 1) {
                            this.cursorChanIdx++;
                        } else {
                            this.cursorChanIdx = 0;
                        }
                        if (!this.filteredChannels.isEmpty()) {
                            o oVar4 = this.filteredChannels.get(this.cursorChanIdx);
                            Iterator<o> it3 = this.allChannels.iterator();
                            while (it3.hasNext()) {
                                if (it3.next() == oVar4) {
                                    i6 = i7;
                                    this.selChanIdx = i6;
                                    showChannelIndicator(oVar4, 1);
                                    showBadge(oVar4);
                                    debouncePlayChannel$default(this, oVar4, 1, 0L, 4, null);
                                } else {
                                    i7++;
                                }
                            }
                            this.selChanIdx = i6;
                            showChannelIndicator(oVar4, 1);
                            showBadge(oVar4);
                            debouncePlayChannel$default(this, oVar4, 1, 0L, 4, null);
                        }
                    }
                    return true;
                case 21:
                    if (this.isMenuVisible) {
                        if (this.isTV) {
                            if (this.isRefreshTvFocused) {
                                return true;
                            }
                            if (this.selCatIdx == 0) {
                                this.isRefreshTvFocused = true;
                                updateRefreshTvFocus();
                                return true;
                            }
                        }
                        moveCategoryFocus(-1);
                    } else {
                        showMenu();
                    }
                    return true;
                case 22:
                    if (!this.isMenuVisible) {
                        toggleSettings();
                    } else {
                        if (this.isTV && this.isRefreshTvFocused) {
                            this.isRefreshTvFocused = false;
                            updateRefreshTvFocus();
                            return true;
                        }
                        moveCategoryFocus(1);
                    }
                    return true;
                default:
                    return super.dispatchKeyEvent(keyEvent);
            }
        } catch (Exception unused3) {
            return true;
        }
    }

    @Override // f.o, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        i4.b.p(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        adjustLayoutForOrientation(configuration.orientation);
    }

    @Override // androidx.fragment.app.h0, androidx.activity.ComponentActivity, androidx.core.app.o, android.app.Activity
    public void onCreate(Bundle bundle) {
        OrientationEventListener orientationEventListener;
        super.onCreate(bundle);
        initDrmProvisioningCheck();
        Object systemService = getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if ((activityManager != null && activityManager.isLowRamDevice()) || isTvOrStbBox()) {
            try {
                Glide.get(this).setMemoryCategory(MemoryCategory.LOW);
            } catch (Throwable unused) {
            }
        }
        setVolumeControlStream(3);
        if (isTvOrStbBox()) {
            getSharedPreferences("settings", 0).edit().putString("decoder_mode", "hardware").apply();
        }
        try {
            MediaDrm.isCryptoSchemeSupported(C.WIDEVINE_UUID);
            MediaDrm.isCryptoSchemeSupported(C.CLEARKEY_UUID);
        } catch (Exception unused2) {
        }
        setContentView(R.layout.activity_main);
        if (!NativeBridge.f4312a) {
            try {
                System.loadLibrary("iontv_secure");
                NativeBridge.f4312a = true;
            } catch (UnsatisfiedLinkError unused3) {
            }
        }
        s3 s3Var = new s3(this);
        this.sessionManager = s3Var;
        if (s3Var.f().length() == 0) {
            String string = getSharedPreferences("playlist_cache", 0).getString("cached_drm_base", "");
            String str = string != null ? string : "";
            if (str.length() > 0) {
                s3 s3Var2 = this.sessionManager;
                if (s3Var2 == null) {
                    i4.b.l0("sessionManager");
                    throw null;
                }
                s3Var2.l(kotlin.text.x.e1(kotlin.text.x.g1(str, '/')).concat("/view.php"));
            }
        }
        s3 s3Var3 = this.sessionManager;
        if (s3Var3 == null) {
            i4.b.l0("sessionManager");
            throw null;
        }
        s3Var3.j(b2.INSTANCE);
        initViews();
        if (isVpnOrProxyActive()) {
            showVpnWarningDialog();
            return;
        }
        Window window = getWindow();
        i4.b.o(window, "getWindow(...)");
        window.getDecorView().getViewTreeObserver().addOnGlobalFocusChangeListener(new k3());
        loadPinnedChannels();
        this.backHandler.post(this.pinExpirationRunnable);
        getOnBackPressedDispatcher().a(this, new c2(this, new kotlin.jvm.internal.s()));
        setToFullscreen();
        getWindow().addFlags(128);
        d2 d2Var = new d2(this);
        this.orientationEventListener = d2Var;
        if (d2Var.canDetectOrientation() && (orientationEventListener = this.orientationEventListener) != null) {
            orientationEventListener.enable();
        }
        SharedPreferences sharedPreferences = getSharedPreferences("user_prefs", 0);
        String str2 = TtmlNode.TEXT_EMPHASIS_AUTO;
        String string2 = sharedPreferences.getString("preferred_video_resolution", TtmlNode.TEXT_EMPHASIS_AUTO);
        if (string2 != null) {
            str2 = string2;
        }
        this.preferredVideoResolution = str2;
        adjustLayoutForOrientation(getResources().getConfiguration().orientation);
        loadSecurePlaylist$default(this, false, false, 3, null);
        try {
            List<FirebaseApp> apps = FirebaseApp.getApps(this);
            i4.b.o(apps, "getApps(...)");
            if (!apps.isEmpty()) {
                List list = MyFirebaseMessagingService.f4311c;
                l2.b.l(this);
            }
        } catch (Exception unused4) {
        }
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 101);
        }
        try {
            List<FirebaseApp> apps2 = FirebaseApp.getApps(this);
            i4.b.o(apps2, "getApps(...)");
            if (!apps2.isEmpty()) {
                FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new a0());
            }
        } catch (Exception unused5) {
        }
        registerNetworkCallback();
    }

    @Override // f.o, androidx.fragment.app.h0, android.app.Activity
    public void onDestroy() {
        this.backHandler.removeCallbacksAndMessages(null);
        this.vpnCheckHandler.removeCallbacksAndMessages(null);
        this.badgeAutoHideHandler.removeCallbacksAndMessages(null);
        this.guideAutoHideHandler.removeCallbacksAndMessages(null);
        this.indicatorAutoHideHandler.removeCallbacksAndMessages(null);
        OrientationEventListener orientationEventListener = this.orientationEventListener;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        AlertDialog alertDialog = this.exitDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        try {
            AlertDialog alertDialog2 = this.activePromoDialog;
            if (alertDialog2 != null) {
                alertDialog2.dismiss();
            }
        } catch (Exception unused) {
        }
        this.activePromoDialog = null;
        releasePlayer();
        getWindow().clearFlags(128);
        unregisterNetworkCallback();
        stopBannerRotation();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.h0, android.app.Activity
    public void onPause() {
        super.onPause();
        if (!isInPictureInPictureMode()) {
            this.vpnCheckHandler.removeCallbacksAndMessages(null);
            return;
        }
        this.vpnCheckHandler.removeCallbacksAndMessages(null);
        if (isVpnOrProxyActive()) {
            showVpnWarningDialog();
        } else {
            this.vpnCheckHandler.postDelayed(this.vpnCheckRunnable, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onPictureInPictureModeChanged(boolean z5, Configuration configuration) {
        i4.b.p(configuration, "newConfig");
        super.onPictureInPictureModeChanged(z5, configuration);
        LinearLayout linearLayout = this.channelListDrawer;
        if (linearLayout == null) {
            return;
        }
        if (!z5) {
            if (linearLayout == null) {
                return;
            }
            RelativeLayout relativeLayout = this.playerOverlayContainer;
            if (relativeLayout == null) {
                i4.b.l0("playerOverlayContainer");
                throw null;
            }
            relativeLayout.setVisibility(0);
            adjustLayoutForOrientation(getResources().getConfiguration().orientation);
            File file = this.pendingApkFile;
            if (file == null || !file.exists()) {
                return;
            }
            this.pendingApkFile = null;
            installApk(file);
            return;
        }
        if (isVpnOrProxyActive()) {
            showVpnWarningDialog();
            return;
        }
        this.vpnCheckHandler.removeCallbacksAndMessages(null);
        this.vpnCheckHandler.postDelayed(this.vpnCheckRunnable, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        LinearLayout linearLayout2 = this.channelListDrawer;
        if (linearLayout2 == null) {
            i4.b.l0("channelListDrawer");
            throw null;
        }
        linearLayout2.setVisibility(8);
        LinearLayout linearLayout3 = this.settingsPanelDrawer;
        if (linearLayout3 == null) {
            i4.b.l0("settingsPanelDrawer");
            throw null;
        }
        linearLayout3.setVisibility(8);
        RelativeLayout relativeLayout2 = this.playerOverlayContainer;
        if (relativeLayout2 == null) {
            i4.b.l0("playerOverlayContainer");
            throw null;
        }
        relativeLayout2.setVisibility(8);
        LinearLayout linearLayout4 = this.persistentContainer;
        if (linearLayout4 == null) {
            i4.b.l0("persistentContainer");
            throw null;
        }
        linearLayout4.setVisibility(8);
        LinearLayout linearLayout5 = this.channelInfoBadge;
        if (linearLayout5 == null) {
            i4.b.l0("channelInfoBadge");
            throw null;
        }
        linearLayout5.setVisibility(8);
        LinearLayout linearLayout6 = this.qualityPanel;
        if (linearLayout6 == null) {
            i4.b.l0("qualityPanel");
            throw null;
        }
        linearLayout6.setVisibility(8);
        LinearLayout linearLayout7 = this.navigationGuideOverlay;
        if (linearLayout7 != null) {
            linearLayout7.setVisibility(8);
        } else {
            i4.b.l0("navigationGuideOverlay");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x004e  */
    @Override // androidx.fragment.app.h0, android.app.Activity
    public void onResume() {
        String str;
        super.onResume();
        if (isVpnOrProxyActive()) {
            showVpnWarningDialog();
            return;
        }
        this.vpnCheckHandler.removeCallbacksAndMessages(null);
        this.vpnCheckHandler.postDelayed(this.vpnCheckRunnable, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        this.videoFreezeWatchdogHandler.removeCallbacksAndMessages(null);
        this.videoFreezeWatchdogHandler.postDelayed(this.videoFreezeWatchdogRunnable, 5000L);
        setToFullscreen();
        if (!this.categories.isEmpty()) {
            int size = this.categories.size();
            int i5 = this.selCatIdx;
            if (i5 < 0 || i5 >= size) {
                str = "";
            } else {
                str = this.categories.get(i5);
            }
        } else {
            str = "";
        }
        if (kotlin.text.x.w0(str, "Event", true)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.lastPlaylistFetchTime > C.DEFAULT_SEEK_FORWARD_INCREMENT_MS) {
                this.lastPlaylistFetchTime = jCurrentTimeMillis;
                loadSecurePlaylist$default(this, false, false, 2, null);
            }
        }
        File file = this.pendingApkFile;
        if (file == null || !file.exists() || Build.VERSION.SDK_INT < 26 || !getPackageManager().canRequestPackageInstalls()) {
            return;
        }
        this.pendingApkFile = null;
        installApk(file);
    }

    @Override // f.o, androidx.fragment.app.h0, android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.playerView == null || this.isVpnDialogShowing) {
            return;
        }
        initExoPlayer();
        int size = this.allChannels.size();
        int i5 = this.selChanIdx;
        if (i5 < 0 || i5 >= size) {
            return;
        }
        playChannel$default(this, this.allChannels.get(i5), 0, false, 6, null);
    }

    @Override // f.o, androidx.fragment.app.h0, android.app.Activity
    public void onStop() {
        super.onStop();
        this.backHandler.removeCallbacksAndMessages(null);
        if (this.playerView == null) {
            return;
        }
        releasePlayer();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i5) {
        super.onTrimMemory(i5);
        if (i5 >= 10) {
            v4.b(0L);
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        ExoPlayer exoPlayer;
        super.onUserLeaveHint();
        if (Build.VERSION.SDK_INT >= 26 && (exoPlayer = this.exoPlayer) != null && exoPlayer.getPlayWhenReady() && !isTvOrStbBox() && getPackageManager().hasSystemFeature("android.software.picture_in_picture")) {
            try {
                if (isInPictureInPictureMode() || isFinishing() || isDestroyed()) {
                    return;
                }
                Rational rational = new Rational(16, 9);
                com.bumptech.glide.load.resource.bitmap.a.l();
                enterPictureInPictureMode(com.bumptech.glide.load.resource.bitmap.a.f().setAspectRatio(rational).build());
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z5) {
        super.onWindowFocusChanged(z5);
        if (z5) {
            setToFullscreen();
        }
    }
}
