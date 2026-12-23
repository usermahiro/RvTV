package com.ion.tv;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import androidx.media3.common.C;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MyFirebaseMessagingService extends FirebaseMessagingService {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f4311c = i2.f.Q("all_users", "announcements");

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onMessageReceived(RemoteMessage remoteMessage) {
        String title;
        String body;
        i4.b.p(remoteMessage, "remoteMessage");
        super.onMessageReceived(remoteMessage);
        remoteMessage.getFrom();
        RemoteMessage.Notification notification = remoteMessage.getNotification();
        if ((notification == null || (title = notification.getTitle()) == null) && (title = remoteMessage.getData().get("title")) == null) {
            title = "ION TV";
        }
        RemoteMessage.Notification notification2 = remoteMessage.getNotification();
        if ((notification2 == null || (body = notification2.getBody()) == null) && (body = remoteMessage.getData().get(TtmlNode.TAG_BODY)) == null) {
            body = "";
        }
        if (body.length() > 0) {
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            intent.addFlags(C.BUFFER_FLAG_NOT_DEPENDED_ON);
            int i5 = Build.VERSION.SDK_INT;
            PendingIntent activity = PendingIntent.getActivity(this, 0, intent, 1140850688);
            Uri defaultUri = RingtoneManager.getDefaultUri(2);
            androidx.core.app.d0 d0Var = new androidx.core.app.d0(this, "ion_tv_notifications");
            d0Var.C.icon = R.mipmap.ic_launcher;
            d0Var.f657e = androidx.core.app.d0.b(title);
            d0Var.f658f = androidx.core.app.d0.b(body);
            androidx.core.app.b0 b0Var = new androidx.core.app.b0(0);
            b0Var.f650b = androidx.core.app.d0.b(body);
            d0Var.e(b0Var);
            d0Var.c(16, true);
            Notification notification3 = d0Var.C;
            notification3.sound = defaultUri;
            notification3.audioStreamType = -1;
            notification3.audioAttributes = androidx.core.app.c0.a(androidx.core.app.c0.e(androidx.core.app.c0.c(androidx.core.app.c0.b(), 4), 5));
            Notification notification4 = d0Var.C;
            notification4.ledARGB = -16711681;
            notification4.ledOnMS = 1000;
            notification4.ledOffMS = 1000;
            notification4.flags = (notification4.flags & (-2)) | 1;
            d0Var.f662j = 1;
            d0Var.f659g = activity;
            Object systemService = getSystemService("notification");
            i4.b.n(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            if (i5 >= 26) {
                a2.e.s();
                NotificationChannel notificationChannelB = com.bumptech.glide.load.resource.bitmap.a.b();
                notificationChannelB.setDescription("Notifikasi dari ION TV");
                notificationChannelB.enableLights(true);
                notificationChannelB.setLightColor(-16711681);
                notificationChannelB.enableVibration(true);
                notificationManager.createNotificationChannel(notificationChannelB);
            }
            notificationManager.notify((int) System.currentTimeMillis(), d0Var.a());
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onNewToken(String str) {
        i4.b.p(str, "token");
        super.onNewToken(str);
        getSharedPreferences("fcm_prefs", 0).edit().putString("fcm_token", str).apply();
        l2.b.l(null);
    }
}
