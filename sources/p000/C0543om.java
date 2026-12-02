package p000;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.service.notification.StatusBarNotification;
import com.skiy.lane.player.NativeLaneMediaSessionService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: renamed from: om */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0543om {

    /* JADX INFO: renamed from: a */
    public final wh5 f25857a;

    /* JADX INFO: renamed from: b */
    public final C0433ln f25858b;

    /* JADX INFO: renamed from: c */
    public final boolean f25859c;

    /* JADX INFO: renamed from: d */
    public final Context f25860d;

    /* JADX INFO: renamed from: e */
    public final AudioManager f25861e;

    /* JADX INFO: renamed from: f */
    public final Handler f25862f;

    /* JADX INFO: renamed from: g */
    public final Object f25863g;

    /* JADX INFO: renamed from: h */
    public C0506nm f25864h;

    /* JADX INFO: renamed from: i */
    public boolean f25865i;

    /* JADX INFO: renamed from: j */
    public boolean f25866j;

    /* JADX INFO: renamed from: k */
    public volatile boolean f25867k;

    /* JADX INFO: renamed from: l */
    public boolean f25868l;

    /* JADX INFO: renamed from: m */
    public boolean f25869m;

    /* JADX INFO: renamed from: n */
    public final C0427lh f25870n;

    public C0543om(Context context, wh5 wh5Var, C0433ln c0433ln, int i) {
        c0433ln = (i & 4) != 0 ? null : c0433ln;
        byte b = 1;
        boolean z = (i & 8) == 0;
        this.f25857a = wh5Var;
        this.f25858b = c0433ln;
        this.f25859c = z;
        Context applicationContext = context.getApplicationContext();
        this.f25860d = applicationContext;
        Object systemService = applicationContext.getSystemService("audio");
        systemService.getClass();
        this.f25861e = (AudioManager) systemService;
        this.f25862f = new Handler(Looper.getMainLooper());
        this.f25863g = new Object();
        this.f25870n = new C0427lh(this, b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (r0.startService(new android.content.Intent(r0, (java.lang.Class<?>) com.skiy.lane.player.NativeLaneMediaSessionService.class)) == null) goto L9;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m8086a() {
        /*
            r6 = this;
            boolean r0 = r6.f25867k
            r1 = 0
            if (r0 != 0) goto L18
            boolean r0 = r6.f25859c
            if (r0 != 0) goto L19
            android.content.Context r0 = r6.f25860d
            android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Throwable -> L18
            java.lang.Class<com.skiy.lane.player.NativeLaneMediaSessionService> r3 = com.skiy.lane.player.NativeLaneMediaSessionService.class
            r2.<init>(r0, r3)     // Catch: java.lang.Throwable -> L18
            android.content.ComponentName r0 = r0.startService(r2)     // Catch: java.lang.Throwable -> L18
            if (r0 != 0) goto L19
        L18:
            return r1
        L19:
            java.lang.Object r0 = r6.f25863g
            monitor-enter(r0)
            nm r2 = r6.f25864h     // Catch: java.lang.Throwable -> L5c
            r3 = 1
            if (r2 != 0) goto L3b
            nm r2 = new nm     // Catch: java.lang.Throwable -> L5c
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L5c
            android.media.AudioManager r4 = r6.f25861e     // Catch: java.lang.Throwable -> L5c
            android.media.AudioFocusRequest r5 = r2.f24043a     // Catch: java.lang.Throwable -> L5c
            int r4 = r4.requestAudioFocus(r5)     // Catch: java.lang.Throwable -> L5c
            if (r4 == r3) goto L39
            android.media.AudioManager r6 = r6.f25861e     // Catch: java.lang.Throwable -> L5c
            android.media.AudioFocusRequest r2 = r2.f24043a     // Catch: java.lang.Throwable -> L5c
            r6.abandonAudioFocusRequest(r2)     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r0)
            return r1
        L39:
            r6.f25864h = r2     // Catch: java.lang.Throwable -> L5c
        L3b:
            monitor-exit(r0)
            boolean r0 = r6.f25866j
            if (r0 != 0) goto L5b
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "android.media.AUDIO_BECOMING_NOISY"
            r0.<init>(r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            android.content.Context r2 = r6.f25860d
            lh r4 = r6.f25870n
            r5 = 33
            if (r1 < r5) goto L56
            r1 = 4
            r2.registerReceiver(r4, r0, r1)
            goto L59
        L56:
            r2.registerReceiver(r4, r0)
        L59:
            r6.f25866j = r3
        L5b:
            return r3
        L5c:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0543om.m8086a():boolean");
    }

    /* JADX INFO: renamed from: b */
    public final void m8087b() {
        synchronized (this.f25863g) {
            C0506nm c0506nm = this.f25864h;
            if (c0506nm != null) {
                this.f25864h = null;
                this.f25861e.abandonAudioFocusRequest(c0506nm.f24043a);
            }
            m8090e(false);
        }
        if (this.f25866j) {
            this.f25860d.unregisterReceiver(this.f25870n);
            this.f25866j = false;
        }
        if (this.f25859c) {
            return;
        }
        this.f25862f.post(new RunnableC0469mm(this, (byte) 1));
    }

    /* JADX INFO: renamed from: c */
    public final void m8088c(long j, String str, String str2) {
        C0433ln c0433ln = this.f25858b;
        if (c0433ln != null) {
            u62 u62Var = (u62) c0433ln.f20070b.f3847c.mo240b();
            c0433ln.f20072d.m7180l((str == null || str2 == null || u62Var == null) ? null : new C0396kn(str, str2, u62Var, j));
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX INFO: renamed from: d */
    public final void m8089d() {
        Context context;
        StatusBarNotification[] activeNotifications;
        if (this.f25859c || this.f25867k || !this.f25868l || this.f25869m || ((Boolean) this.f25857a.f38756o.getValue()).booleanValue() || this.f25857a.f38751j.getValue() == null) {
            return;
        }
        int iOrdinal = ((q86) this.f25857a.f38750i.getValue()).f28512a.ordinal();
        if (iOrdinal == 2 || iOrdinal == 3) {
            WeakReference weakReference = NativeLaneMediaSessionService.f4875B;
            wh5 wh5Var = this.f25857a;
            NativeLaneMediaSessionService nativeLaneMediaSessionService = (NativeLaneMediaSessionService) NativeLaneMediaSessionService.f4875B.get();
            boolean z = false;
            if (nativeLaneMediaSessionService == null) {
                context = this.f25860d;
                try {
                    if (context.startService(new Intent(context, (Class<?>) NativeLaneMediaSessionService.class)) != null) {
                        z = true;
                    }
                } catch (IllegalStateException | SecurityException unused) {
                }
            } else {
                if (nativeLaneMediaSessionService.m1984o() != wh5Var) {
                    nativeLaneMediaSessionService = null;
                }
                if (nativeLaneMediaSessionService == null) {
                    context = this.f25860d;
                    if (context.startService(new Intent(context, (Class<?>) NativeLaneMediaSessionService.class)) != null) {
                        break;
                    }
                } else {
                    NotificationManager notificationManager = (NotificationManager) nativeLaneMediaSessionService.getSystemService(NotificationManager.class);
                    if (notificationManager != null && (activeNotifications = notificationManager.getActiveNotifications()) != null) {
                        int length = activeNotifications.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                ArrayList arrayListM7817e = nativeLaneMediaSessionService.m7817e();
                                for (int i2 = 0; i2 < arrayListM7817e.size(); i2++) {
                                    nativeLaneMediaSessionService.m7822l((q55) arrayListM7817e.get(i2), false);
                                }
                                break;
                            }
                            if (activeNotifications[i].getId() == 1001) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                z = true;
            }
            this.f25869m = z;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m8090e(boolean z) {
        if (this.f25865i != z) {
            this.f25865i = z;
            wh5 wh5Var = this.f25857a;
            if (((Boolean) wh5Var.f38753l.getValue()).booleanValue()) {
                return;
            }
            wh5Var.f38764w.mo3253d(new aw0((Object) wh5Var, z, (byte) 5));
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m8091f() {
        if (this.f25859c) {
            return;
        }
        WeakReference weakReference = NativeLaneMediaSessionService.f4875B;
        NativeLaneMediaSessionService nativeLaneMediaSessionService = (NativeLaneMediaSessionService) NativeLaneMediaSessionService.f4875B.get();
        if (nativeLaneMediaSessionService != null) {
            nativeLaneMediaSessionService.f4882w.post(new RunnableC0172ek((Object) nativeLaneMediaSessionService, (Object) this.f25857a, (byte) 26));
        }
    }
}
