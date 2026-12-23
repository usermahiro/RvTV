package com.ion.tv;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class l2 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4397c;

    public l2(MainActivity mainActivity) {
        this.f4397c = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5;
        MainActivity mainActivity = this.f4397c;
        if (mainActivity.isMenuVisible) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = mainActivity.pinnedChannels.entrySet().iterator();
            boolean z5 = false;
            boolean z6 = false;
            while (it.hasNext()) {
                if (jCurrentTimeMillis - ((Number) ((Map.Entry) it.next()).getValue()).longValue() > 7200000) {
                    it.remove();
                    z6 = true;
                }
            }
            if (z6) {
                mainActivity.savePinnedChannels();
            }
            List<o> list = mainActivity.filteredChannels;
            if ((list instanceof Collection) && list.isEmpty()) {
                i5 = 0;
            } else {
                i5 = 0;
                for (o oVar : list) {
                    if (oVar.f4421f.length() == 0 || oVar.f4422g.length() == 0 || !mainActivity.isEventPassedDuration(oVar)) {
                        i5++;
                        if (i5 < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
            }
            for (int i6 = 0; i6 < i5; i6++) {
                if (i6 >= 0 && i6 < mainActivity.filteredChannels.size()) {
                    o oVar2 = (o) mainActivity.filteredChannels.get(i6);
                    if (oVar2.f4421f.length() > 0 && oVar2.f4422g.length() > 0 && mainActivity.isEventPassedDuration(oVar2)) {
                        z5 = true;
                        break;
                    }
                }
            }
            if (z6 || z5) {
                mainActivity.applyCatFilter();
                mainActivity.updateChannelAdapter();
                mainActivity.syncCursorToAdapter();
            }
        }
        mainActivity.backHandler.postDelayed(this, 60000L);
    }
}
