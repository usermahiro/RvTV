package com.ion.tv;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final /* synthetic */ class i0 implements DialogInterface.OnKeyListener {
    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i5, KeyEvent keyEvent) {
        return MainActivity.showExitDialog$lambda$132(dialogInterface, i5, keyEvent);
    }
}
