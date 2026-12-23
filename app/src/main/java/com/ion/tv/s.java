package com.ion.tv;

import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.media3.exoplayer.ExoPlayer;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final /* synthetic */ class s implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4457c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4458m;

    public /* synthetic */ s(MainActivity mainActivity, int i5) {
        this.f4457c = i5;
        this.f4458m = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExoPlayer exoPlayer;
        int i5 = this.f4457c;
        o oVar = null;
        MainActivity mainActivity = this.f4458m;
        switch (i5) {
            case 0:
                MainActivity.channelSwitchRunnable$lambda$0(mainActivity);
                return;
            case 1:
                MainActivity.bufferingTimeoutRunnable$lambda$5(mainActivity);
                return;
            case 2:
                MainActivity.hideGuideRunnable$lambda$6(mainActivity);
                return;
            case 3:
                MainActivity.hideIndicatorRunnable$lambda$7(mainActivity);
                return;
            case 4:
                MainActivity.hideControlsRunnable$lambda$8(mainActivity);
                return;
            case 5:
                MainActivity.hideBadgeRunnable$lambda$9(mainActivity);
                return;
            case 6:
                MainActivity.hideUnlockRunnable$lambda$10(mainActivity);
                return;
            case 7:
                MainActivity.hideBrightnessRunnable$lambda$11(mainActivity);
                return;
            case 8:
                MainActivity.hideVolumeRunnable$lambda$12(mainActivity);
                return;
            case 9:
                MainActivity.longPressRunnable$lambda$13(mainActivity);
                return;
            case 10:
                MainActivity.loadSamplePlaylist$lambda$101(mainActivity);
                return;
            case 11:
                MainActivity.scrollToActiveCategory$lambda$122(mainActivity);
                return;
            case 12:
                MainActivity.showOnlineBar$lambda$19$lambda$18$lambda$17(mainActivity);
                return;
            case 13:
                MainActivity.bufferingTimeoutRunnable$lambda$5$lambda$4(mainActivity);
                return;
            case 14:
                MainActivity.initExoPlayer$lambda$64$lambda$63(mainActivity);
                return;
            case 15:
                MainActivity.initExoPlayer$lambda$68$lambda$67$lambda$66(mainActivity);
                return;
            case 16:
                MainActivity.showOnlineBar$lambda$19(mainActivity);
                return;
            case 17:
                MainActivity.showOnlineBar$lambda$19$lambda$18(mainActivity);
                return;
            case 18:
                i4.b.p(mainActivity, "this$0");
                try {
                    s3 s3Var = mainActivity.sessionManager;
                    if (s3Var != null) {
                        s3Var.i(new r1(mainActivity));
                        return;
                    } else {
                        i4.b.l0("sessionManager");
                        throw null;
                    }
                } catch (Exception unused) {
                    int size = mainActivity.allChannels.size();
                    int i6 = mainActivity.selChanIdx;
                    if (i6 >= 0 && i6 < size) {
                        oVar = (o) mainActivity.allChannels.get(mainActivity.selChanIdx);
                    }
                    o oVar2 = oVar;
                    if (oVar2 != null) {
                        MainActivity.playChannel$default(mainActivity, oVar2, 0, true, 2, null);
                        return;
                    }
                    return;
                }
            case 19:
                i4.b.p(mainActivity, "this$0");
                int size2 = mainActivity.allChannels.size();
                int i7 = mainActivity.selChanIdx;
                if (i7 >= 0 && i7 < size2) {
                    oVar = (o) mainActivity.allChannels.get(mainActivity.selChanIdx);
                }
                o oVar3 = oVar;
                if (oVar3 != null) {
                    MainActivity.playChannel$default(mainActivity, oVar3, 0, true, 2, null);
                    return;
                }
                return;
            case 20:
                i4.b.p(mainActivity, "this$0");
                int size3 = mainActivity.allChannels.size();
                int i8 = mainActivity.selChanIdx;
                if (i8 >= 0 && i8 < size3) {
                    oVar = (o) mainActivity.allChannels.get(mainActivity.selChanIdx);
                }
                o oVar4 = oVar;
                if (oVar4 != null) {
                    MainActivity.playChannel$default(mainActivity, oVar4, 0, true, 2, null);
                    return;
                }
                return;
            case 21:
                i4.b.p(mainActivity, "this$0");
                int size4 = mainActivity.allChannels.size();
                int i9 = mainActivity.selChanIdx;
                if (i9 >= 0 && i9 < size4) {
                    oVar = (o) mainActivity.allChannels.get(mainActivity.selChanIdx);
                }
                o oVar5 = oVar;
                if (oVar5 != null) {
                    MainActivity.playChannel$default(mainActivity, oVar5, 0, true, 2, null);
                    return;
                }
                return;
            case 22:
                i4.b.p(mainActivity, "this$0");
                int size5 = mainActivity.allChannels.size();
                int i10 = mainActivity.selChanIdx;
                if (i10 >= 0 && i10 < size5) {
                    MainActivity.playChannel$default(mainActivity, (o) mainActivity.allChannels.get(mainActivity.selChanIdx), 0, true, 2, null);
                    return;
                }
                ExoPlayer exoPlayer2 = mainActivity.exoPlayer;
                if (exoPlayer2 != null) {
                    exoPlayer2.prepare();
                }
                ExoPlayer exoPlayer3 = mainActivity.exoPlayer;
                if (exoPlayer3 != null) {
                    exoPlayer3.play();
                    return;
                }
                return;
            case 23:
                i4.b.p(mainActivity, "this$0");
                TextView textView = (TextView) mainActivity.findViewById(R.id.player_error_message);
                if (textView != null) {
                    textView.setText(mainActivity.getString(R.string.error_playback_failed));
                }
                TextView textView2 = (TextView) mainActivity.findViewById(R.id.player_error_detail);
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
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
                if (textView5 != null) {
                    textView5.requestFocus();
                    return;
                } else {
                    i4.b.l0("btnRetryPlay");
                    throw null;
                }
            case 24:
                i4.b.p(mainActivity, "this$0");
                if (mainActivity.hasStartedPlaying || (exoPlayer = mainActivity.exoPlayer) == null || exoPlayer.getPlaybackState() != 2) {
                    return;
                }
                ProgressBar progressBar = mainActivity.playerLoadingIndicator;
                if (progressBar != null) {
                    progressBar.setVisibility(0);
                    return;
                } else {
                    i4.b.l0("playerLoadingIndicator");
                    throw null;
                }
            case 25:
                int i11 = r2.f4454b;
                i4.b.p(mainActivity, "this$0");
                mainActivity.showOnlineBar();
                return;
            default:
                int i12 = r2.f4454b;
                i4.b.p(mainActivity, "this$0");
                mainActivity.showOfflineBar();
                return;
        }
    }
}
