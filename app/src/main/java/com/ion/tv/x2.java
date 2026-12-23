package com.ion.tv;

import androidx.media3.exoplayer.ExoPlayer;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class x2 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4510c;

    public x2(MainActivity mainActivity) {
        this.f4510c = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MainActivity mainActivity = this.f4510c;
        ExoPlayer exoPlayer = mainActivity.exoPlayer;
        if (exoPlayer == null || !mainActivity.hasRenderedFirstFrame || mainActivity.isFinishing() || mainActivity.isDestroyed() || exoPlayer.getPlaybackState() == 4) {
            mainActivity.videoFreezeStuckCount = 0;
            mainActivity.lastVideoFramePos = -1L;
        } else {
            long currentPosition = exoPlayer.getCurrentPosition();
            if (currentPosition <= 0 || currentPosition != mainActivity.lastVideoFramePos) {
                mainActivity.videoFreezeStuckCount = 0;
                mainActivity.lastVideoFramePos = currentPosition;
            } else {
                mainActivity.videoFreezeStuckCount++;
                int unused = mainActivity.videoFreezeStuckCount;
                if (mainActivity.videoFreezeStuckCount >= 3) {
                    mainActivity.videoFreezeStuckCount = 0;
                    mainActivity.videoFreezeWatchdogHandler.removeCallbacksAndMessages(null);
                    try {
                        exoPlayer.seekToDefaultPosition();
                        exoPlayer.play();
                    } catch (Throwable unused2) {
                    }
                    int size = mainActivity.allChannels.size();
                    int i5 = mainActivity.selChanIdx;
                    if (i5 < 0 || i5 >= size) {
                        return;
                    }
                    MainActivity mainActivity2 = this.f4510c;
                    MainActivity.playChannel$default(mainActivity2, (o) mainActivity2.allChannels.get(mainActivity.selChanIdx), 0, true, 2, null);
                    return;
                }
            }
        }
        mainActivity.videoFreezeWatchdogHandler.postDelayed(this, 1500L);
    }
}
