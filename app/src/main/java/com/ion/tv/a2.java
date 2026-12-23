package com.ion.tv;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class a2 extends d4.i implements k4.p {
    final /* synthetic */ boolean $isInitialLoad;
    final /* synthetic */ boolean $isUserTriggered;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(MainActivity mainActivity, boolean z5, boolean z6, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.this$0 = mainActivity;
        this.$isInitialLoad = z5;
        this.$isUserTriggered = z6;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new a2(this.this$0, this.$isInitialLoad, this.$isUserTriggered, hVar);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0209 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d1 A[Catch: Exception -> 0x02ad, TryCatch #0 {Exception -> 0x02ad, blocks: (B:6:0x001a, B:45:0x00cd, B:47:0x00d1, B:49:0x00db, B:51:0x0114, B:53:0x014a, B:55:0x0152, B:56:0x015e, B:57:0x0162, B:58:0x0163, B:60:0x016c, B:62:0x0174, B:63:0x0178, B:64:0x017c, B:65:0x017d, B:67:0x018c, B:68:0x01a9, B:70:0x01af, B:72:0x01c7, B:74:0x01d5, B:76:0x01e2, B:79:0x020b, B:80:0x0214, B:82:0x021c, B:84:0x0222, B:86:0x022d, B:87:0x0257, B:88:0x0262, B:90:0x0266, B:92:0x026a, B:93:0x0279, B:11:0x0031, B:35:0x00a1, B:37:0x00a9, B:39:0x00af, B:42:0x00b7, B:94:0x028f, B:96:0x0299, B:97:0x029d, B:14:0x0038, B:16:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0064, B:26:0x006c, B:28:0x0072, B:30:0x0078, B:32:0x0092, B:98:0x029e, B:99:0x02a2, B:100:0x02a3, B:101:0x02a7, B:19:0x004c, B:102:0x02a8, B:103:0x02ac), top: B:106:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00db A[Catch: Exception -> 0x02ad, TryCatch #0 {Exception -> 0x02ad, blocks: (B:6:0x001a, B:45:0x00cd, B:47:0x00d1, B:49:0x00db, B:51:0x0114, B:53:0x014a, B:55:0x0152, B:56:0x015e, B:57:0x0162, B:58:0x0163, B:60:0x016c, B:62:0x0174, B:63:0x0178, B:64:0x017c, B:65:0x017d, B:67:0x018c, B:68:0x01a9, B:70:0x01af, B:72:0x01c7, B:74:0x01d5, B:76:0x01e2, B:79:0x020b, B:80:0x0214, B:82:0x021c, B:84:0x0222, B:86:0x022d, B:87:0x0257, B:88:0x0262, B:90:0x0266, B:92:0x026a, B:93:0x0279, B:11:0x0031, B:35:0x00a1, B:37:0x00a9, B:39:0x00af, B:42:0x00b7, B:94:0x028f, B:96:0x0299, B:97:0x029d, B:14:0x0038, B:16:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0064, B:26:0x006c, B:28:0x0072, B:30:0x0078, B:32:0x0092, B:98:0x029e, B:99:0x02a2, B:100:0x02a3, B:101:0x02a7, B:19:0x004c, B:102:0x02a8, B:103:0x02ac), top: B:106:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0114 A[Catch: Exception -> 0x02ad, TryCatch #0 {Exception -> 0x02ad, blocks: (B:6:0x001a, B:45:0x00cd, B:47:0x00d1, B:49:0x00db, B:51:0x0114, B:53:0x014a, B:55:0x0152, B:56:0x015e, B:57:0x0162, B:58:0x0163, B:60:0x016c, B:62:0x0174, B:63:0x0178, B:64:0x017c, B:65:0x017d, B:67:0x018c, B:68:0x01a9, B:70:0x01af, B:72:0x01c7, B:74:0x01d5, B:76:0x01e2, B:79:0x020b, B:80:0x0214, B:82:0x021c, B:84:0x0222, B:86:0x022d, B:87:0x0257, B:88:0x0262, B:90:0x0266, B:92:0x026a, B:93:0x0279, B:11:0x0031, B:35:0x00a1, B:37:0x00a9, B:39:0x00af, B:42:0x00b7, B:94:0x028f, B:96:0x0299, B:97:0x029d, B:14:0x0038, B:16:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0064, B:26:0x006c, B:28:0x0072, B:30:0x0078, B:32:0x0092, B:98:0x029e, B:99:0x02a2, B:100:0x02a3, B:101:0x02a7, B:19:0x004c, B:102:0x02a8, B:103:0x02ac), top: B:106:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x014a A[Catch: Exception -> 0x02ad, TryCatch #0 {Exception -> 0x02ad, blocks: (B:6:0x001a, B:45:0x00cd, B:47:0x00d1, B:49:0x00db, B:51:0x0114, B:53:0x014a, B:55:0x0152, B:56:0x015e, B:57:0x0162, B:58:0x0163, B:60:0x016c, B:62:0x0174, B:63:0x0178, B:64:0x017c, B:65:0x017d, B:67:0x018c, B:68:0x01a9, B:70:0x01af, B:72:0x01c7, B:74:0x01d5, B:76:0x01e2, B:79:0x020b, B:80:0x0214, B:82:0x021c, B:84:0x0222, B:86:0x022d, B:87:0x0257, B:88:0x0262, B:90:0x0266, B:92:0x026a, B:93:0x0279, B:11:0x0031, B:35:0x00a1, B:37:0x00a9, B:39:0x00af, B:42:0x00b7, B:94:0x028f, B:96:0x0299, B:97:0x029d, B:14:0x0038, B:16:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0064, B:26:0x006c, B:28:0x0072, B:30:0x0078, B:32:0x0092, B:98:0x029e, B:99:0x02a2, B:100:0x02a3, B:101:0x02a7, B:19:0x004c, B:102:0x02a8, B:103:0x02ac), top: B:106:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0152 A[Catch: Exception -> 0x02ad, TryCatch #0 {Exception -> 0x02ad, blocks: (B:6:0x001a, B:45:0x00cd, B:47:0x00d1, B:49:0x00db, B:51:0x0114, B:53:0x014a, B:55:0x0152, B:56:0x015e, B:57:0x0162, B:58:0x0163, B:60:0x016c, B:62:0x0174, B:63:0x0178, B:64:0x017c, B:65:0x017d, B:67:0x018c, B:68:0x01a9, B:70:0x01af, B:72:0x01c7, B:74:0x01d5, B:76:0x01e2, B:79:0x020b, B:80:0x0214, B:82:0x021c, B:84:0x0222, B:86:0x022d, B:87:0x0257, B:88:0x0262, B:90:0x0266, B:92:0x026a, B:93:0x0279, B:11:0x0031, B:35:0x00a1, B:37:0x00a9, B:39:0x00af, B:42:0x00b7, B:94:0x028f, B:96:0x0299, B:97:0x029d, B:14:0x0038, B:16:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0064, B:26:0x006c, B:28:0x0072, B:30:0x0078, B:32:0x0092, B:98:0x029e, B:99:0x02a2, B:100:0x02a3, B:101:0x02a7, B:19:0x004c, B:102:0x02a8, B:103:0x02ac), top: B:106:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x015e A[Catch: Exception -> 0x02ad, TryCatch #0 {Exception -> 0x02ad, blocks: (B:6:0x001a, B:45:0x00cd, B:47:0x00d1, B:49:0x00db, B:51:0x0114, B:53:0x014a, B:55:0x0152, B:56:0x015e, B:57:0x0162, B:58:0x0163, B:60:0x016c, B:62:0x0174, B:63:0x0178, B:64:0x017c, B:65:0x017d, B:67:0x018c, B:68:0x01a9, B:70:0x01af, B:72:0x01c7, B:74:0x01d5, B:76:0x01e2, B:79:0x020b, B:80:0x0214, B:82:0x021c, B:84:0x0222, B:86:0x022d, B:87:0x0257, B:88:0x0262, B:90:0x0266, B:92:0x026a, B:93:0x0279, B:11:0x0031, B:35:0x00a1, B:37:0x00a9, B:39:0x00af, B:42:0x00b7, B:94:0x028f, B:96:0x0299, B:97:0x029d, B:14:0x0038, B:16:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0064, B:26:0x006c, B:28:0x0072, B:30:0x0078, B:32:0x0092, B:98:0x029e, B:99:0x02a2, B:100:0x02a3, B:101:0x02a7, B:19:0x004c, B:102:0x02a8, B:103:0x02ac), top: B:106:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x016c A[Catch: Exception -> 0x02ad, TryCatch #0 {Exception -> 0x02ad, blocks: (B:6:0x001a, B:45:0x00cd, B:47:0x00d1, B:49:0x00db, B:51:0x0114, B:53:0x014a, B:55:0x0152, B:56:0x015e, B:57:0x0162, B:58:0x0163, B:60:0x016c, B:62:0x0174, B:63:0x0178, B:64:0x017c, B:65:0x017d, B:67:0x018c, B:68:0x01a9, B:70:0x01af, B:72:0x01c7, B:74:0x01d5, B:76:0x01e2, B:79:0x020b, B:80:0x0214, B:82:0x021c, B:84:0x0222, B:86:0x022d, B:87:0x0257, B:88:0x0262, B:90:0x0266, B:92:0x026a, B:93:0x0279, B:11:0x0031, B:35:0x00a1, B:37:0x00a9, B:39:0x00af, B:42:0x00b7, B:94:0x028f, B:96:0x0299, B:97:0x029d, B:14:0x0038, B:16:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0064, B:26:0x006c, B:28:0x0072, B:30:0x0078, B:32:0x0092, B:98:0x029e, B:99:0x02a2, B:100:0x02a3, B:101:0x02a7, B:19:0x004c, B:102:0x02a8, B:103:0x02ac), top: B:106:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0174 A[Catch: Exception -> 0x02ad, TryCatch #0 {Exception -> 0x02ad, blocks: (B:6:0x001a, B:45:0x00cd, B:47:0x00d1, B:49:0x00db, B:51:0x0114, B:53:0x014a, B:55:0x0152, B:56:0x015e, B:57:0x0162, B:58:0x0163, B:60:0x016c, B:62:0x0174, B:63:0x0178, B:64:0x017c, B:65:0x017d, B:67:0x018c, B:68:0x01a9, B:70:0x01af, B:72:0x01c7, B:74:0x01d5, B:76:0x01e2, B:79:0x020b, B:80:0x0214, B:82:0x021c, B:84:0x0222, B:86:0x022d, B:87:0x0257, B:88:0x0262, B:90:0x0266, B:92:0x026a, B:93:0x0279, B:11:0x0031, B:35:0x00a1, B:37:0x00a9, B:39:0x00af, B:42:0x00b7, B:94:0x028f, B:96:0x0299, B:97:0x029d, B:14:0x0038, B:16:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0064, B:26:0x006c, B:28:0x0072, B:30:0x0078, B:32:0x0092, B:98:0x029e, B:99:0x02a2, B:100:0x02a3, B:101:0x02a7, B:19:0x004c, B:102:0x02a8, B:103:0x02ac), top: B:106:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0178 A[Catch: Exception -> 0x02ad, TryCatch #0 {Exception -> 0x02ad, blocks: (B:6:0x001a, B:45:0x00cd, B:47:0x00d1, B:49:0x00db, B:51:0x0114, B:53:0x014a, B:55:0x0152, B:56:0x015e, B:57:0x0162, B:58:0x0163, B:60:0x016c, B:62:0x0174, B:63:0x0178, B:64:0x017c, B:65:0x017d, B:67:0x018c, B:68:0x01a9, B:70:0x01af, B:72:0x01c7, B:74:0x01d5, B:76:0x01e2, B:79:0x020b, B:80:0x0214, B:82:0x021c, B:84:0x0222, B:86:0x022d, B:87:0x0257, B:88:0x0262, B:90:0x0266, B:92:0x026a, B:93:0x0279, B:11:0x0031, B:35:0x00a1, B:37:0x00a9, B:39:0x00af, B:42:0x00b7, B:94:0x028f, B:96:0x0299, B:97:0x029d, B:14:0x0038, B:16:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0064, B:26:0x006c, B:28:0x0072, B:30:0x0078, B:32:0x0092, B:98:0x029e, B:99:0x02a2, B:100:0x02a3, B:101:0x02a7, B:19:0x004c, B:102:0x02a8, B:103:0x02ac), top: B:106:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x018c A[Catch: Exception -> 0x02ad, TryCatch #0 {Exception -> 0x02ad, blocks: (B:6:0x001a, B:45:0x00cd, B:47:0x00d1, B:49:0x00db, B:51:0x0114, B:53:0x014a, B:55:0x0152, B:56:0x015e, B:57:0x0162, B:58:0x0163, B:60:0x016c, B:62:0x0174, B:63:0x0178, B:64:0x017c, B:65:0x017d, B:67:0x018c, B:68:0x01a9, B:70:0x01af, B:72:0x01c7, B:74:0x01d5, B:76:0x01e2, B:79:0x020b, B:80:0x0214, B:82:0x021c, B:84:0x0222, B:86:0x022d, B:87:0x0257, B:88:0x0262, B:90:0x0266, B:92:0x026a, B:93:0x0279, B:11:0x0031, B:35:0x00a1, B:37:0x00a9, B:39:0x00af, B:42:0x00b7, B:94:0x028f, B:96:0x0299, B:97:0x029d, B:14:0x0038, B:16:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0064, B:26:0x006c, B:28:0x0072, B:30:0x0078, B:32:0x0092, B:98:0x029e, B:99:0x02a2, B:100:0x02a3, B:101:0x02a7, B:19:0x004c, B:102:0x02a8, B:103:0x02ac), top: B:106:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01af A[Catch: Exception -> 0x02ad, TryCatch #0 {Exception -> 0x02ad, blocks: (B:6:0x001a, B:45:0x00cd, B:47:0x00d1, B:49:0x00db, B:51:0x0114, B:53:0x014a, B:55:0x0152, B:56:0x015e, B:57:0x0162, B:58:0x0163, B:60:0x016c, B:62:0x0174, B:63:0x0178, B:64:0x017c, B:65:0x017d, B:67:0x018c, B:68:0x01a9, B:70:0x01af, B:72:0x01c7, B:74:0x01d5, B:76:0x01e2, B:79:0x020b, B:80:0x0214, B:82:0x021c, B:84:0x0222, B:86:0x022d, B:87:0x0257, B:88:0x0262, B:90:0x0266, B:92:0x026a, B:93:0x0279, B:11:0x0031, B:35:0x00a1, B:37:0x00a9, B:39:0x00af, B:42:0x00b7, B:94:0x028f, B:96:0x0299, B:97:0x029d, B:14:0x0038, B:16:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0064, B:26:0x006c, B:28:0x0072, B:30:0x0078, B:32:0x0092, B:98:0x029e, B:99:0x02a2, B:100:0x02a3, B:101:0x02a7, B:19:0x004c, B:102:0x02a8, B:103:0x02ac), top: B:106:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01c7 A[Catch: Exception -> 0x02ad, TryCatch #0 {Exception -> 0x02ad, blocks: (B:6:0x001a, B:45:0x00cd, B:47:0x00d1, B:49:0x00db, B:51:0x0114, B:53:0x014a, B:55:0x0152, B:56:0x015e, B:57:0x0162, B:58:0x0163, B:60:0x016c, B:62:0x0174, B:63:0x0178, B:64:0x017c, B:65:0x017d, B:67:0x018c, B:68:0x01a9, B:70:0x01af, B:72:0x01c7, B:74:0x01d5, B:76:0x01e2, B:79:0x020b, B:80:0x0214, B:82:0x021c, B:84:0x0222, B:86:0x022d, B:87:0x0257, B:88:0x0262, B:90:0x0266, B:92:0x026a, B:93:0x0279, B:11:0x0031, B:35:0x00a1, B:37:0x00a9, B:39:0x00af, B:42:0x00b7, B:94:0x028f, B:96:0x0299, B:97:0x029d, B:14:0x0038, B:16:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0064, B:26:0x006c, B:28:0x0072, B:30:0x0078, B:32:0x0092, B:98:0x029e, B:99:0x02a2, B:100:0x02a3, B:101:0x02a7, B:19:0x004c, B:102:0x02a8, B:103:0x02ac), top: B:106:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x022d A[Catch: Exception -> 0x02ad, LOOP:1: B:85:0x022b->B:86:0x022d, LOOP_END, TryCatch #0 {Exception -> 0x02ad, blocks: (B:6:0x001a, B:45:0x00cd, B:47:0x00d1, B:49:0x00db, B:51:0x0114, B:53:0x014a, B:55:0x0152, B:56:0x015e, B:57:0x0162, B:58:0x0163, B:60:0x016c, B:62:0x0174, B:63:0x0178, B:64:0x017c, B:65:0x017d, B:67:0x018c, B:68:0x01a9, B:70:0x01af, B:72:0x01c7, B:74:0x01d5, B:76:0x01e2, B:79:0x020b, B:80:0x0214, B:82:0x021c, B:84:0x0222, B:86:0x022d, B:87:0x0257, B:88:0x0262, B:90:0x0266, B:92:0x026a, B:93:0x0279, B:11:0x0031, B:35:0x00a1, B:37:0x00a9, B:39:0x00af, B:42:0x00b7, B:94:0x028f, B:96:0x0299, B:97:0x029d, B:14:0x0038, B:16:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0064, B:26:0x006c, B:28:0x0072, B:30:0x0078, B:32:0x0092, B:98:0x029e, B:99:0x02a2, B:100:0x02a3, B:101:0x02a7, B:19:0x004c, B:102:0x02a8, B:103:0x02ac), top: B:106:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0279 A[Catch: Exception -> 0x02ad, TryCatch #0 {Exception -> 0x02ad, blocks: (B:6:0x001a, B:45:0x00cd, B:47:0x00d1, B:49:0x00db, B:51:0x0114, B:53:0x014a, B:55:0x0152, B:56:0x015e, B:57:0x0162, B:58:0x0163, B:60:0x016c, B:62:0x0174, B:63:0x0178, B:64:0x017c, B:65:0x017d, B:67:0x018c, B:68:0x01a9, B:70:0x01af, B:72:0x01c7, B:74:0x01d5, B:76:0x01e2, B:79:0x020b, B:80:0x0214, B:82:0x021c, B:84:0x0222, B:86:0x022d, B:87:0x0257, B:88:0x0262, B:90:0x0266, B:92:0x026a, B:93:0x0279, B:11:0x0031, B:35:0x00a1, B:37:0x00a9, B:39:0x00af, B:42:0x00b7, B:94:0x028f, B:96:0x0299, B:97:0x029d, B:14:0x0038, B:16:0x0040, B:20:0x0054, B:22:0x005a, B:24:0x0064, B:26:0x006c, B:28:0x0072, B:30:0x0078, B:32:0x0092, B:98:0x029e, B:99:0x02a2, B:100:0x02a3, B:101:0x02a7, B:19:0x004c, B:102:0x02a8, B:103:0x02ac), top: B:106:0x0014 }] */
    @Override // d4.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        String strQ0;
        Object objU;
        String str;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        JSONArray jSONArrayOptJSONArray;
        boolean z5;
        ArrayList arrayList;
        int length;
        MainActivity mainActivity;
        Iterator it;
        List listV0;
        s3 s3Var;
        s3 s3Var2;
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        int i5 = this.label;
        b4.m mVar = b4.m.f2622a;
        try {
            if (i5 != 0) {
                if (i5 == 1) {
                    strQ0 = (String) this.L$0;
                    i2.f.m0(obj);
                } else {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2.f.m0(obj);
                    objU = obj;
                }
                str = (String) objU;
                if (str == null) {
                    this.this$0.loadPlaylistWithDefaults(this.$isInitialLoad, this.$isUserTriggered);
                    return mVar;
                }
                JSONObject jSONObject = new JSONObject(str);
                strOptString = jSONObject.optString("playlist_url", "");
                strOptString2 = jSONObject.optString("key_part_b", "");
                strOptString3 = jSONObject.optString("key_version", "v1");
                strOptString4 = jSONObject.optString("drm_base_url", "");
                strOptString5 = jSONObject.optString("playlist_token", "");
                strOptString6 = jSONObject.optString("session_url", "");
                i4.b.m(strOptString);
                kotlin.text.y.i1(40, strOptString);
                if (strOptString.length() > 0) {
                    this.this$0.getSharedPreferences("playlist_cache", 0).edit().putString("cached_url", strOptString).putString("cached_key_b", strOptString2).putString("cached_key_v", strOptString3).putString("cached_drm_base", strOptString4).putString("cached_playlist_token", strOptString5).apply();
                    i4.b.m(strOptString4);
                    if (strOptString4.length() > 0) {
                        s3Var2 = this.this$0.sessionManager;
                        if (s3Var2 != null) {
                            i4.b.l0("sessionManager");
                            throw null;
                        }
                        s3Var2.l(kotlin.text.x.e1(strOptString4).concat("/view.php"));
                    }
                    i4.b.m(strOptString6);
                    if (strOptString6.length() > 0) {
                        s3Var = this.this$0.sessionManager;
                        if (s3Var != null) {
                            i4.b.l0("sessionManager");
                            throw null;
                        }
                        s3Var.l(strOptString6);
                    }
                }
                strOptString7 = jSONObject.optString("referer_map", "");
                i4.b.m(strOptString7);
                if (strOptString7.length() > 0) {
                    this.this$0.refererMap.clear();
                    List listV1 = kotlin.text.x.V0(strOptString7, new String[]{"|"}, 0, 6);
                    mainActivity = this.this$0;
                    it = listV1.iterator();
                    while (it.hasNext()) {
                        listV0 = kotlin.text.x.V0((String) it.next(), new String[]{"="}, 2, 2);
                        if (listV0.size() != 2) {
                            if (!(!kotlin.text.x.H0((CharSequence) listV0.get(0)))) {
                                if (!kotlin.text.x.H0((CharSequence) listV0.get(1))) {
                                    mainActivity.refererMap.put(kotlin.text.x.f1((String) listV0.get(0)).toString(), kotlin.text.x.f1((String) listV0.get(1)).toString());
                                }
                            }
                        }
                    }
                    this.this$0.refererMap.size();
                }
                jSONArrayOptJSONArray = jSONObject.optJSONArray("clearkey_auto");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    arrayList = new ArrayList();
                    length = jSONArrayOptJSONArray.length();
                    for (int i6 = 0; i6 < length; i6++) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i6);
                        String strOptString8 = jSONObject2.optString("match", "");
                        i4.b.o(strOptString8, "optString(...)");
                        String strOptString9 = jSONObject2.optString("replace_play", "");
                        i4.b.o(strOptString9, "optString(...)");
                        String strOptString10 = jSONObject2.optString("replace_key", "");
                        i4.b.o(strOptString10, "optString(...)");
                        arrayList.add(new e(strOptString8, strOptString9, strOptString10));
                    }
                    MainActivity.Companion.getClass();
                    MainActivity.clearKeyPatterns = arrayList;
                    arrayList.size();
                }
                z5 = this.$isInitialLoad;
                if (z5 || !j3.f4379a) {
                    MainActivity mainActivity2 = this.this$0;
                    i4.b.m(strOptString2);
                    i4.b.m(strOptString3);
                    mainActivity2.fetchAndDecryptPlaylist(strOptString, strOptString2, strOptString3, this.$isInitialLoad, false, this.$isUserTriggered);
                } else {
                    this.this$0.fetchAndDecryptPlaylist("", j3.f4380b, "v1", z5, true, this.$isUserTriggered);
                }
                return mVar;
            }
            i2.f.m0(obj);
            s3 s3Var3 = this.this$0.sessionManager;
            if (s3Var3 == null) {
                i4.b.l0("sessionManager");
                throw null;
            }
            String strF = s3Var3.f();
            strQ0 = strF.length() == 0 ? "" : kotlin.text.x.Q0(strF, "view.php", "style.php", false);
            if (strQ0.length() == 0) {
                this.this$0.loadPlaylistWithDefaults(this.$isInitialLoad, this.$isUserTriggered);
                return mVar;
            }
            s3 s3Var4 = this.this$0.sessionManager;
            if (s3Var4 == null) {
                i4.b.l0("sessionManager");
                throw null;
            }
            String strD = s3Var4.d();
            if (strD == null || strD.length() == 0) {
                MainActivity mainActivity3 = this.this$0;
                this.L$0 = strQ0;
                this.L$1 = mainActivity3;
                this.label = 1;
                kotlinx.coroutines.h hVar = new kotlinx.coroutines.h(1, i2.f.L(this));
                hVar.s();
                s3 s3Var5 = mainActivity3.sessionManager;
                if (s3Var5 == null) {
                    i4.b.l0("sessionManager");
                    throw null;
                }
                s3Var5.i(new w1(hVar));
                if (hVar.r() == aVar) {
                    return aVar;
                }
            }
            s3 s3Var6 = this.this$0.sessionManager;
            if (s3Var6 == null) {
                i4.b.l0("sessionManager");
                throw null;
            }
            String strD2 = s3Var6.d();
            if (strD2 != null && strD2.length() != 0) {
                s4.e eVar = kotlinx.coroutines.n0.f6144b;
                z1 z1Var = new z1(this.this$0, strQ0, null);
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                objU = kotlinx.coroutines.f0.u(this, eVar, z1Var);
                if (objU == aVar) {
                    return aVar;
                }
                str = (String) objU;
                if (str == null) {
                    this.this$0.loadPlaylistWithDefaults(this.$isInitialLoad, this.$isUserTriggered);
                    return mVar;
                }
                JSONObject jSONObject3 = new JSONObject(str);
                strOptString = jSONObject3.optString("playlist_url", "");
                strOptString2 = jSONObject3.optString("key_part_b", "");
                strOptString3 = jSONObject3.optString("key_version", "v1");
                strOptString4 = jSONObject3.optString("drm_base_url", "");
                strOptString5 = jSONObject3.optString("playlist_token", "");
                strOptString6 = jSONObject3.optString("session_url", "");
                i4.b.m(strOptString);
                kotlin.text.y.i1(40, strOptString);
                if (strOptString.length() > 0) {
                    this.this$0.getSharedPreferences("playlist_cache", 0).edit().putString("cached_url", strOptString).putString("cached_key_b", strOptString2).putString("cached_key_v", strOptString3).putString("cached_drm_base", strOptString4).putString("cached_playlist_token", strOptString5).apply();
                    i4.b.m(strOptString4);
                    if (strOptString4.length() > 0) {
                        s3Var2 = this.this$0.sessionManager;
                        if (s3Var2 != null) {
                            i4.b.l0("sessionManager");
                            throw null;
                        }
                        s3Var2.l(kotlin.text.x.e1(strOptString4).concat("/view.php"));
                    }
                    i4.b.m(strOptString6);
                    if (strOptString6.length() > 0) {
                        s3Var = this.this$0.sessionManager;
                        if (s3Var != null) {
                            i4.b.l0("sessionManager");
                            throw null;
                        }
                        s3Var.l(strOptString6);
                    }
                }
                strOptString7 = jSONObject3.optString("referer_map", "");
                i4.b.m(strOptString7);
                if (strOptString7.length() > 0) {
                    this.this$0.refererMap.clear();
                    List listV2 = kotlin.text.x.V0(strOptString7, new String[]{"|"}, 0, 6);
                    mainActivity = this.this$0;
                    it = listV2.iterator();
                    while (it.hasNext()) {
                        listV0 = kotlin.text.x.V0((String) it.next(), new String[]{"="}, 2, 2);
                        if (listV0.size() != 2) {
                            if (!(!kotlin.text.x.H0((CharSequence) listV0.get(0)))) {
                                if (!kotlin.text.x.H0((CharSequence) listV0.get(1))) {
                                    mainActivity.refererMap.put(kotlin.text.x.f1((String) listV0.get(0)).toString(), kotlin.text.x.f1((String) listV0.get(1)).toString());
                                }
                            }
                        }
                    }
                    this.this$0.refererMap.size();
                }
                jSONArrayOptJSONArray = jSONObject3.optJSONArray("clearkey_auto");
                if (jSONArrayOptJSONArray != null) {
                    arrayList = new ArrayList();
                    length = jSONArrayOptJSONArray.length();
                    while (i6 < length) {
                        JSONObject jSONObject4 = jSONArrayOptJSONArray.getJSONObject(i6);
                        String strOptString11 = jSONObject4.optString("match", "");
                        i4.b.o(strOptString11, "optString(...)");
                        String strOptString12 = jSONObject4.optString("replace_play", "");
                        i4.b.o(strOptString12, "optString(...)");
                        String strOptString13 = jSONObject4.optString("replace_key", "");
                        i4.b.o(strOptString13, "optString(...)");
                        arrayList.add(new e(strOptString11, strOptString12, strOptString13));
                    }
                    MainActivity.Companion.getClass();
                    MainActivity.clearKeyPatterns = arrayList;
                    arrayList.size();
                }
                z5 = this.$isInitialLoad;
                if (z5) {
                    MainActivity mainActivity4 = this.this$0;
                    i4.b.m(strOptString2);
                    i4.b.m(strOptString3);
                    mainActivity4.fetchAndDecryptPlaylist(strOptString, strOptString2, strOptString3, this.$isInitialLoad, false, this.$isUserTriggered);
                } else {
                    MainActivity mainActivity5 = this.this$0;
                    i4.b.m(strOptString2);
                    i4.b.m(strOptString3);
                    mainActivity5.fetchAndDecryptPlaylist(strOptString, strOptString2, strOptString3, this.$isInitialLoad, false, this.$isUserTriggered);
                }
                return mVar;
            }
            this.this$0.loadPlaylistWithDefaults(this.$isInitialLoad, this.$isUserTriggered);
            return mVar;
        } catch (Exception unused) {
            this.this$0.loadPlaylistWithDefaults(this.$isInitialLoad, this.$isUserTriggered);
        }
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((a2) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
