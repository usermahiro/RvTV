package com.ion.tv;

import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;

/* JADX INFO: loaded from: classes.dex */
public final class s4 extends WebChromeClient {
    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if ((consoleMessage != null ? consoleMessage.message() : null) == null) {
            return true;
        }
        consoleMessage.lineNumber();
        consoleMessage.sourceId();
        ConsoleMessage.MessageLevel messageLevel = consoleMessage.messageLevel();
        if (messageLevel != null) {
            int i5 = r4.f4456a[messageLevel.ordinal()];
        }
        return true;
    }
}
