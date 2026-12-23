package com.ion.tv;

import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.media3.common.C;
import androidx.media3.common.Format;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.exoplayer.ExoPlayer;
import com.google.common.collect.cb;
import com.google.firebase.messaging.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class s1 implements Player.Listener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4459c;

    public s1(MainActivity mainActivity) {
        this.f4459c = mainActivity;
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onIsPlayingChanged(boolean z5) {
        ImageButton imageButton = this.f4459c.btnPlayerPlayPause;
        if (imageButton != null) {
            imageButton.setImageResource(z5 ? R.drawable.ic_pause : R.drawable.ic_play);
        } else {
            i4.b.l0("btnPlayerPlayPause");
            throw null;
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackStateChanged(int i5) {
        MainActivity mainActivity = this.f4459c;
        mainActivity.bufferingTimeoutHandler.removeCallbacks(mainActivity.bufferingTimeoutRunnable);
        if (i5 == 2) {
            MainActivity.Companion.getClass();
            mainActivity.bufferingTimeoutHandler.postDelayed(mainActivity.bufferingTimeoutRunnable, MainActivity.isActiveCbcs ? 20000L : 8000L);
        }
        if (i5 != 2 || mainActivity.hasStartedPlaying) {
            ProgressBar progressBar = mainActivity.playerLoadingIndicator;
            if (progressBar == null) {
                i4.b.l0("playerLoadingIndicator");
                throw null;
            }
            progressBar.removeCallbacks(null);
            ProgressBar progressBar2 = mainActivity.playerLoadingIndicator;
            if (progressBar2 == null) {
                i4.b.l0("playerLoadingIndicator");
                throw null;
            }
            progressBar2.setVisibility(8);
        } else {
            ProgressBar progressBar3 = mainActivity.playerLoadingIndicator;
            if (progressBar3 == null) {
                i4.b.l0("playerLoadingIndicator");
                throw null;
            }
            progressBar3.postDelayed(new s(mainActivity, 24), 300L);
        }
        if (i5 == 3) {
            ExoPlayer exoPlayer = mainActivity.exoPlayer;
            if (exoPlayer != null) {
                exoPlayer.setVolume(mainActivity.isMuted ? 0.0f : 1.0f);
            }
            mainActivity.hasStartedPlaying = true;
            mainActivity.consecutiveErrors = 0;
            mainActivity.drmRetryCount = 0;
            LinearLayout linearLayout = mainActivity.playerErrorLayout;
            if (linearLayout == null) {
                i4.b.l0("playerErrorLayout");
                throw null;
            }
            linearLayout.setVisibility(8);
            ProgressBar progressBar4 = mainActivity.playerLoadingIndicator;
            if (progressBar4 == null) {
                i4.b.l0("playerLoadingIndicator");
                throw null;
            }
            progressBar4.setVisibility(8);
            if (mainActivity.playerOverlay != null) {
                View view = mainActivity.playerOverlay;
                if (view != null) {
                    view.setVisibility(8);
                } else {
                    i4.b.l0("playerOverlay");
                    throw null;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:135:0x023a  */
    /* JADX WARN: Code duplicated, block: B:159:0x0299  */
    /* JADX WARN: Code duplicated, block: B:160:0x029d  */
    /* JADX WARN: Code duplicated, block: B:162:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:163:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:29:0x0071  */
    /* JADX WARN: Code duplicated, block: B:31:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x0097  */
    @Override // androidx.media3.common.Player.Listener
    public final void onPlayerError(PlaybackException playbackException) {
        String message;
        int i5;
        int size;
        List list;
        List list2;
        Throwable cause;
        boolean z5;
        String message2;
        String str;
        String message3;
        int i6;
        i4.b.p(playbackException, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
        MainActivity mainActivity = this.f4459c;
        mainActivity.bufferingTimeoutHandler.removeCallbacks(mainActivity.bufferingTimeoutRunnable);
        Throwable cause2 = playbackException.getCause();
        o oVar = null;
        String simpleName = cause2 != null ? cause2.getClass().getSimpleName() : null;
        if (simpleName == null) {
            simpleName = "";
        }
        Throwable cause3 = playbackException.getCause();
        if (cause3 == null || (message = cause3.getMessage()) == null) {
            message = "";
        }
        int i7 = playbackException.errorCode;
        if (6000 > i7 || i7 >= 7000) {
            String errorCodeName = playbackException.getErrorCodeName();
            i4.b.o(errorCodeName, "getErrorCodeName(...)");
            if (kotlin.text.x.w0(errorCodeName, "DRM", true) || kotlin.text.x.w0(simpleName, "Drm", true) || kotlin.text.x.w0(message, "DRM", true) || kotlin.text.x.w0(message, "license", true) || kotlin.text.x.w0(message, "expired", true)) {
                mainActivity.drmRetryCount++;
                i6 = mainActivity.drmRetryCount;
                int unused = mainActivity.drmRetryCount;
                if (i6 <= 3) {
                    mainActivity.consecutiveErrors = 0;
                    mainActivity.retryHandler.postDelayed(new s(mainActivity, 18), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                    return;
                }
                mainActivity.drmRetryCount = 0;
            }
        } else {
            mainActivity.drmRetryCount++;
            i6 = mainActivity.drmRetryCount;
            int unused2 = mainActivity.drmRetryCount;
            if (i6 <= 3) {
                mainActivity.consecutiveErrors = 0;
                mainActivity.retryHandler.postDelayed(new s(mainActivity, 18), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                return;
            }
            mainActivity.drmRetryCount = 0;
        }
        int i8 = playbackException.errorCode;
        if (i8 == 2002 || i8 == 2004 || i8 == 2001) {
            mainActivity.retryHandler.postDelayed(new s(mainActivity, 19), 1000L);
            return;
        }
        boolean z6 = i8 == 4001 || kotlin.text.x.w0(simpleName, "DecoderInitializationException", false) || kotlin.text.x.w0(simpleName, "Codec", true) || kotlin.text.x.w0(simpleName, "UnrecognizedInputFormatException", false) || kotlin.text.x.w0(message, "unrecognized", true) || kotlin.text.x.w0(message, "Codec", true) || kotlin.text.x.w0(simpleName, "ParserException", true);
        if ((kotlin.text.x.w0(simpleName, "ParserException", true) || kotlin.text.x.w0(simpleName, "UnrecognizedInputFormatException", true)) && mainActivity.formatFallbackAttempt < 2) {
            mainActivity.formatFallbackAttempt++;
            int unused3 = mainActivity.formatFallbackAttempt;
            mainActivity.consecutiveErrors = 0;
            mainActivity.retryHandler.postDelayed(new s(mainActivity, 20), 500L);
            return;
        }
        if (!mainActivity.isInternetAvailable()) {
            TextView textView = (TextView) mainActivity.findViewById(R.id.player_error_message);
            if (textView != null) {
                textView.setText(mainActivity.getString(R.string.error_internet_disconnected));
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
            if (textView5 == null) {
                i4.b.l0("btnRetryPlay");
                throw null;
            }
            textView5.requestFocus();
            ProgressBar progressBar = mainActivity.playerLoadingIndicator;
            if (progressBar == null) {
                i4.b.l0("playerLoadingIndicator");
                throw null;
            }
            progressBar.setVisibility(8);
            mainActivity.consecutiveErrors = 0;
            return;
        }
        if (z6) {
            int unused4 = mainActivity.consecutiveErrors;
            if (mainActivity.consecutiveErrors < 2) {
                mainActivity.consecutiveErrors++;
                int unused5 = mainActivity.consecutiveErrors;
                mainActivity.retryHandler.postDelayed(new s(mainActivity, 21), 1500L);
                return;
            }
            i5 = mainActivity.MAX_CONSECUTIVE_ERRORS;
        } else {
            i5 = mainActivity.consecutiveErrors + 1;
        }
        mainActivity.consecutiveErrors = i5;
        int unused6 = mainActivity.consecutiveErrors;
        playbackException.getErrorCodeName();
        playbackException.getMessage();
        playbackException.getCause();
        ProgressBar progressBar2 = mainActivity.playerLoadingIndicator;
        if (progressBar2 == null) {
            i4.b.l0("playerLoadingIndicator");
            throw null;
        }
        progressBar2.setVisibility(8);
        if (mainActivity.consecutiveErrors >= mainActivity.MAX_CONSECUTIVE_ERRORS) {
            int size2 = mainActivity.allChannels.size();
            int i9 = mainActivity.selChanIdx;
            if (i9 >= 0 && i9 < size2) {
                oVar = (o) mainActivity.allChannels.get(mainActivity.selChanIdx);
            }
            if (z6) {
                size = (oVar == null || (list2 = oVar.f4432q) == null) ? 1 : list2.size();
            } else {
                size = ((oVar == null || (list = oVar.f4432q) == null) ? 0 : list.size()) * 4;
            }
            if (oVar != null) {
                List list3 = oVar.f4432q;
                if (list3.size() > 1 && mainActivity.failoverSourceAttempts < size) {
                    int size3 = (oVar.f4433r + 1) % list3.size();
                    mainActivity.failoverSourceAttempts++;
                    String str2 = ((i4) list3.get(size3)).f4366a;
                    int unused7 = mainActivity.failoverSourceAttempts;
                    oVar.m(size3);
                    mainActivity.consecutiveErrors = 0;
                    mainActivity.retryHandler.postDelayed(new f.m0(mainActivity, 17, oVar), 1500L);
                    return;
                }
            }
            mainActivity.failoverSourceAttempts = 0;
            ExoPlayer exoPlayer = mainActivity.exoPlayer;
            if (exoPlayer != null) {
                exoPlayer.stop();
            }
            mainActivity.runOnUiThread(new s(mainActivity, 23));
            return;
        }
        Throwable cause4 = playbackException.getCause();
        if ((cause4 == null || (message3 = cause4.getMessage()) == null || !kotlin.text.x.w0(message3, "Response code: 403", false)) && ((cause = playbackException.getCause()) == null || (message2 = cause.getMessage()) == null || !kotlin.text.x.w0(message2, "403", false))) {
            if (playbackException.getCause() instanceof HttpDataSource.InvalidResponseCodeException) {
                Throwable cause5 = playbackException.getCause();
                i4.b.n(cause5, "null cannot be cast to non-null type androidx.media3.datasource.HttpDataSource.InvalidResponseCodeException");
                if (((HttpDataSource.InvalidResponseCodeException) cause5).responseCode == 403) {
                    z5 = true;
                }
            }
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            MainActivity.Companion.getClass();
            String str3 = MainActivity.activeUrl;
            String str4 = str3 != null ? str3 : "";
            if (kotlin.text.x.w0(str4, "googlevideo.com", false)) {
                mainActivity.userAgentOverride = MainActivity.BROWSER_USER_AGENT;
            } else {
                o4 o4Var = o4.f4437a;
                if (o4.f(str4)) {
                    mainActivity.userAgentOverride = MainActivity.BROWSER_USER_AGENT;
                } else {
                    Set setKeySet = mainActivity.refererMap.keySet();
                    if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
                        MainActivity.Companion.getClass();
                        str = MainActivity.activeUserAgent;
                        if (i4.b.b(str, MainActivity.BROWSER_USER_AGENT)) {
                            mainActivity.userAgentOverride = MainActivity.STALKER_USER_AGENT;
                        } else if (i4.b.b(str, MainActivity.STALKER_USER_AGENT)) {
                            mainActivity.userAgentOverride = MainActivity.VLC_USER_AGENT;
                        } else {
                            mainActivity.userAgentOverride = MainActivity.BROWSER_USER_AGENT;
                        }
                    } else {
                        Iterator it = setKeySet.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                MainActivity.Companion.getClass();
                                str = MainActivity.activeUserAgent;
                                if (i4.b.b(str, MainActivity.BROWSER_USER_AGENT)) {
                                    mainActivity.userAgentOverride = MainActivity.STALKER_USER_AGENT;
                                } else if (i4.b.b(str, MainActivity.STALKER_USER_AGENT)) {
                                    mainActivity.userAgentOverride = MainActivity.VLC_USER_AGENT;
                                }
                            } else if (kotlin.text.x.w0(str4, (String) it.next(), true)) {
                            }
                            mainActivity.userAgentOverride = MainActivity.BROWSER_USER_AGENT;
                        }
                    }
                }
            }
        }
        mainActivity.retryHandler.postDelayed(new s(mainActivity, 22), z5 ? 1000L : ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onRenderedFirstFrame() {
        MainActivity mainActivity = this.f4459c;
        ExoPlayer exoPlayer = mainActivity.exoPlayer;
        if (exoPlayer != null) {
            exoPlayer.setVolume(mainActivity.isMuted ? 0.0f : 1.0f);
        }
        mainActivity.hasStartedPlaying = true;
        mainActivity.hasRenderedFirstFrame = true;
        if (mainActivity.playerLoadingIndicator != null) {
            ProgressBar progressBar = mainActivity.playerLoadingIndicator;
            if (progressBar == null) {
                i4.b.l0("playerLoadingIndicator");
                throw null;
            }
            progressBar.setVisibility(8);
        }
        if (mainActivity.playerOverlay != null) {
            View view = mainActivity.playerOverlay;
            if (view == null) {
                i4.b.l0("playerOverlay");
                throw null;
            }
            view.animate().cancel();
            View view2 = mainActivity.playerOverlay;
            if (view2 == null) {
                i4.b.l0("playerOverlay");
                throw null;
            }
            view2.setAlpha(0.0f);
            View view3 = mainActivity.playerOverlay;
            if (view3 != null) {
                view3.setVisibility(8);
            } else {
                i4.b.l0("playerOverlay");
                throw null;
            }
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onTracksChanged(Tracks tracks) {
        boolean z5;
        boolean z6;
        String str;
        i4.b.p(tracks, "tracks");
        if (tracks.getGroups().isEmpty()) {
            return;
        }
        MainActivity mainActivity = this.f4459c;
        ExoPlayer exoPlayer = mainActivity.exoPlayer;
        TrackSelectionParameters trackSelectionParameters = exoPlayer != null ? exoPlayer.getTrackSelectionParameters() : null;
        if (trackSelectionParameters != null) {
            StringBuilder sb = new StringBuilder("\n  Params: disabledTrackTypes=");
            sb.append(trackSelectionParameters.disabledTrackTypes);
            sb.append(" preferredAudioLanguages=");
            sb.append(trackSelectionParameters.preferredAudioLanguages);
        }
        cb it = tracks.getGroups().iterator();
        while (true) {
            z5 = true;
            if (!it.hasNext()) {
                break;
            }
            Tracks.Group group = (Tracks.Group) it.next();
            int type = group.getType();
            if (type == 1) {
                str = "AUDIO";
            } else if (type == 2) {
                str = "VIDEO";
            } else if (type != 3) {
                str = "OTHER(" + group.getType() + ')';
            } else {
                str = "TEXT";
            }
            StringBuilder sb2 = new StringBuilder("\n  [");
            sb2.append(str);
            sb2.append("] selected=");
            sb2.append(group.isSelected());
            sb2.append(" supported=");
            sb2.append(group.isSupported());
            int i5 = group.length;
            for (int i6 = 0; i6 < i5; i6++) {
                Format trackFormat = group.getTrackFormat(i6);
                i4.b.o(trackFormat, "getTrackFormat(...)");
                boolean zIsTrackSupported = group.isTrackSupported(i6);
                boolean zIsTrackSelected = group.isTrackSelected(i6);
                StringBuilder sb3 = new StringBuilder("\n    [");
                sb3.append(i6);
                sb3.append("] supported=");
                sb3.append(zIsTrackSupported);
                sb3.append(" selected=");
                sb3.append(zIsTrackSelected);
                sb3.append(" mime=");
                String str2 = trackFormat.sampleMimeType;
                if (str2 == null) {
                    str2 = "?";
                }
                sb3.append(str2);
                sb3.append(" lang=");
                String str3 = trackFormat.language;
                if (str3 == null) {
                    str3 = C.LANGUAGE_UNDETERMINED;
                }
                sb3.append(str3);
                sb3.append(' ');
                sb3.append(trackFormat.width);
                sb3.append('x');
                sb3.append(trackFormat.height);
                sb3.append(" br=");
                sb3.append(trackFormat.bitrate);
                sb3.append(" codec=");
                String str4 = trackFormat.codecs;
                if (str4 == null) {
                    str4 = "-";
                }
                sb3.append(str4);
            }
        }
        com.google.common.collect.b3 groups = tracks.getGroups();
        i4.b.o(groups, "getGroups(...)");
        if (groups.isEmpty()) {
            z6 = false;
            /* JADX: dangling break removed */
        }
        Iterator<E> it2 = groups.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (((Tracks.Group) it2.next()).getType() == 2) {
                    z6 = true;
                    break;
                }
            } else {
                z6 = false;
                break;
            }
        }
        com.google.common.collect.b3 groups2 = tracks.getGroups();
        i4.b.o(groups2, "getGroups(...)");
        if (groups2.isEmpty()) {
            z5 = false;
            /* JADX: dangling break removed */
        }
        Iterator<E> it3 = groups2.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z5 = false;
                break;
            }
            Tracks.Group group2 = (Tracks.Group) it3.next();
            if (group2.getType() == 2 && group2.isSelected()) {
                break;
            }
        }
        if (z6 && !z5) {
            onPlayerError(new PlaybackException("No supported video track", new Throwable("Codec error: all video tracks unsupported"), PlaybackException.ERROR_CODE_DECODER_INIT_FAILED));
        }
        mainActivity.detectQualities();
        mainActivity.consecutiveErrors = 0;
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onVideoSizeChanged(VideoSize videoSize) {
        i4.b.p(videoSize, "videoSize");
    }
}
