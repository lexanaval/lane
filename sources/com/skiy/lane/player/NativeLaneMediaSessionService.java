package com.skiy.lane.player;

import android.app.KeyguardManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.Display;
import android.view.WindowManager;
import com.skiy.lane.player.NativeLaneMediaSessionService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p000.C0158e6;
import p000.C0358jn;
import p000.C0396kn;
import p000.C0427lh;
import p000.C0431ll;
import p000.C0432lm;
import p000.C0433ln;
import p000.ExecutorC0060bj;
import p000.RunnableC0001a0;
import p000.cs3;
import p000.du4;
import p000.dy4;
import p000.ep3;
import p000.ev1;
import p000.hj4;
import p000.hs3;
import p000.j55;
import p000.jz8;
import p000.kf4;
import p000.n65;
import p000.na8;
import p000.o75;
import p000.o99;
import p000.oa8;
import p000.pa8;
import p000.q55;
import p000.q86;
import p000.qn1;
import p000.rp8;
import p000.tf1;
import p000.tx0;
import p000.v84;
import p000.vk1;
import p000.vo2;
import p000.w73;
import p000.wh5;
import p000.xb1;
import p000.xh5;
import p000.xr4;
import p000.z14;
import p000.z75;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class NativeLaneMediaSessionService extends o75 {

    /* JADX INFO: renamed from: B */
    public static WeakReference f4875B = new WeakReference(null);

    /* JADX INFO: renamed from: u */
    public final rp8 f4880u;

    /* JADX INFO: renamed from: v */
    public final rp8 f4881v;

    /* JADX INFO: renamed from: x */
    public q55 f4883x;

    /* JADX INFO: renamed from: y */
    public xh5 f4884y;

    /* JADX INFO: renamed from: z */
    public PowerManager.WakeLock f4885z;

    /* JADX INFO: renamed from: r */
    public final kf4 f4877r = o99.m7840K(hj4.f12909i, new C0158e6(this));

    /* JADX INFO: renamed from: s */
    public final rp8 f4878s = new rp8(new xr4(this, (byte) 25));

    /* JADX INFO: renamed from: t */
    public final rp8 f4879t = new rp8(new xr4(this, (byte) 26));

    /* JADX INFO: renamed from: w */
    public final Handler f4882w = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: A */
    public final C0427lh f4876A = new C0427lh(this, (byte) 5);

    public NativeLaneMediaSessionService() {
        final byte b = 0;
        this.f4880u = new rp8(new w73(this) { // from class: lh5

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ NativeLaneMediaSessionService f19766j;

            {
                this.f19766j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b2 = b;
                NativeLaneMediaSessionService nativeLaneMediaSessionService = this.f19766j;
                switch (b2) {
                    case 0:
                        WeakReference weakReference = NativeLaneMediaSessionService.f4875B;
                        return (PowerManager) nativeLaneMediaSessionService.getSystemService(PowerManager.class);
                    default:
                        WeakReference weakReference2 = NativeLaneMediaSessionService.f4875B;
                        return (KeyguardManager) nativeLaneMediaSessionService.getSystemService(KeyguardManager.class);
                }
            }
        });
        final byte b2 = 1;
        this.f4881v = new rp8(new w73(this) { // from class: lh5

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ NativeLaneMediaSessionService f19766j;

            {
                this.f19766j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b3 = b2;
                NativeLaneMediaSessionService nativeLaneMediaSessionService = this.f19766j;
                switch (b3) {
                    case 0:
                        WeakReference weakReference = NativeLaneMediaSessionService.f4875B;
                        return (PowerManager) nativeLaneMediaSessionService.getSystemService(PowerManager.class);
                    default:
                        WeakReference weakReference2 = NativeLaneMediaSessionService.f4875B;
                        return (KeyguardManager) nativeLaneMediaSessionService.getSystemService(KeyguardManager.class);
                }
            }
        });
    }

    /* JADX INFO: renamed from: o */
    public final wh5 m1984o() {
        return (wh5) this.f4877r.getValue();
    }

    @Override // p000.o75, android.app.Service
    public final void onCreate() {
        super.onCreate();
        f4875B = new WeakReference(this);
        xh5 xh5Var = new xh5(m1984o());
        this.f4884y = xh5Var;
        j55 j55Var = new j55(this, new qn1(xh5Var, new dy4(0, m1984o(), wh5.class, "sessionPlay", "sessionPlay$Lane_shared()V", 0, (byte) 5), new dy4(0, m1984o(), wh5.class, "sessionPause", "sessionPause$Lane_shared()V", 0, (byte) 6), new dy4(0, m1984o(), wh5.class, "sessionStop", "sessionStop$Lane_shared()V", 0, (byte) 7), new v84(1, m1984o(), wh5.class, "sessionSeek", "sessionSeek$Lane_shared(J)V", 0, (byte) 21), new dy4(0, m1984o(), wh5.class, "sessionPrevious", "sessionPrevious$Lane_shared()V", 0, (byte) 8), new dy4(0, m1984o(), wh5.class, "sessionNext", "sessionNext$Lane_shared()V", 0, (byte) 9)));
        tf1 tf1Var = new tf1(this);
        Object obj = q55.f28377c;
        tf1Var.f33880j = (n65.m7423f(this) << 1) - 1;
        j55Var.f15730g = new vk1(new ev1(tf1Var));
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        if (launchIntentForPackage != null) {
            PendingIntent activity = PendingIntent.getActivity(this, 0, launchIntentForPackage, 67108864);
            if (Build.VERSION.SDK_INT >= 31) {
                du4.m2555o(activity.isActivity());
            }
            activity.getClass();
            j55Var.f15727d = activity;
        }
        j55Var.f15726c = new C0431ll((byte) 23);
        du4.m2560t(!j55Var.f15734k);
        j55Var.f15734k = true;
        Context context = j55Var.f15724a;
        int iM7423f = n65.m7423f(context);
        tx0 tx0Var = j55Var.f15730g;
        if (tx0Var == null) {
            tf1 tf1Var2 = new tf1(context);
            tf1Var2.f33880j = (iM7423f << 1) - 1;
            ev1 ev1Var = new ev1(tf1Var2);
            j55Var.f15730g = ev1Var;
            tx0Var = ev1Var;
        }
        tx0 tf1Var3 = new tf1(tx0Var, iM7423f, (byte) 12);
        j55Var.f15730g = tf1Var3;
        int i = Build.VERSION.SDK_INT;
        if (i == 29) {
            AtomicReference atomicReference = j55.f15723l;
            hs3 hs3Var = (hs3) atomicReference.get();
            if (hs3Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                hs3 hs3Var2 = new hs3(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)});
                atomicReference.set(hs3Var2);
                hs3Var = hs3Var2;
            }
            tx0 ep3Var = new ep3(tf1Var3, hs3Var, (byte) 27);
            j55Var.f15730g = ep3Var;
            tf1Var3 = ep3Var;
        }
        j55Var.f15730g = new ep3(tf1Var3, (byte) 5);
        q55 q55Var = new q55(context, j55Var.f15725b, j55Var.f15727d, j55Var.f15731h, j55Var.f15732i, j55Var.f15733j, j55Var.f15726c, j55Var.f15728e, j55Var.f15729f, j55Var.f15730g);
        this.f4883x = q55Var;
        rp8 rp8Var = this.f4879t;
        C0432lm c0432lm = (C0432lm) rp8Var.getValue();
        rp8 rp8Var2 = this.f4878s;
        if (c0432lm != null || ((C0433ln) rp8Var2.getValue()) != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            if (((C0432lm) rp8Var.getValue()) != null) {
                intentFilter.addAction("android.intent.action.USER_PRESENT");
            }
            if (((C0433ln) rp8Var2.getValue()) != null) {
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
                if (i >= 33) {
                    intentFilter.addAction("android.os.action.LIGHT_DEVICE_IDLE_MODE_CHANGED");
                }
            }
            C0427lh c0427lh = this.f4876A;
            if (i >= 33) {
                registerReceiver(c0427lh, intentFilter, 4);
            } else {
                registerReceiver(c0427lh, intentFilter);
            }
            m1987r();
        }
        m7815a(q55Var);
        m1985p();
    }

    @Override // p000.o75, android.app.Service
    public final void onDestroy() {
        if (f4875B.get() == this) {
            f4875B.clear();
            C0432lm c0432lm = (C0432lm) this.f4879t.getValue();
            if (c0432lm != null) {
                C0358jn c0358jn = c0432lm.f20034i;
                c0358jn.getClass();
                c0358jn.f16459i = false;
            }
        }
        if (((C0432lm) this.f4879t.getValue()) != null || ((C0433ln) this.f4878s.getValue()) != null) {
            unregisterReceiver(this.f4876A);
        }
        C0433ln c0433ln = (C0433ln) this.f4878s.getValue();
        if (c0433ln != null) {
            c0433ln.f20074f = false;
            c0433ln.f20075g = null;
            c0433ln.f20076h = null;
            c0433ln.f20077i = 0L;
            c0433ln.f20078j = 0L;
            c0433ln.f20079k = 0L;
            c0433ln.f20080l = 0L;
        }
        m1988s(false);
        if (((q86) m1984o().f38750i.getValue()).f28513b) {
            m1984o().f38732A.mo240b();
        }
        q55 q55Var = this.f4883x;
        if (q55Var != null) {
            try {
                synchronized (q55.f28377c) {
                    q55.f28378d.remove(q55Var.f28379a.f23346i);
                }
                q55Var.f28379a.m7441t();
            } catch (Exception unused) {
            }
        }
        this.f4883x = null;
        xh5 xh5Var = this.f4884y;
        if (xh5Var != null) {
            xh5Var.m12156R1();
            pa8 pa8Var = xh5Var.f40309o;
            if (xh5Var.m12153O1(32)) {
                cs3 cs3Var = cs3.f5035j;
                Set set = xh5Var.f40307m;
                if (set.isEmpty()) {
                    xh5Var.m12154P1(xh5Var.m12151L1(), false, false);
                } else {
                    set.add(cs3Var);
                    xh5Var.m12154P1(pa8Var, false, false);
                    cs3Var.mo2098a(new RunnableC0001a0(xh5Var), new ExecutorC0060bj(xh5Var, (byte) 7));
                }
                xh5Var.f40310p = true;
                xh5Var.f40304j.m542d();
                oa8 oa8VarM8345a = xh5Var.f40309o.m8345a();
                oa8VarM8345a.f25101d = (byte) 1;
                oa8VarM8345a.f25096I = na8.f23488f;
                oa8VarM8345a.f25094G = new z75(xh5.m12149K1(pa8Var.f27017C.get(), pa8Var, (jz8) xh5Var.f15247i));
                oa8VarM8345a.f25095H = pa8Var.f27018D;
                oa8VarM8345a.f25104g = false;
                xh5Var.f40309o = new pa8(oa8VarM8345a);
            }
        }
        this.f4884y = null;
        super.onDestroy();
    }

    /* JADX INFO: renamed from: p */
    public final void m1985p() {
        vo2 vo2Var;
        q86 q86Var = (q86) m1984o().f38750i.getValue();
        m1988s(m1984o().f38751j.getValue() != null && ((Boolean) m1984o().f38756o.getValue()).booleanValue() && !q86Var.f28518g && ((vo2Var = q86Var.f28512a) == vo2.f37350j || vo2Var == vo2.f37351k));
        m1986q(q86Var, false);
        xh5 xh5Var = this.f4884y;
        if (xh5Var != null) {
            xh5Var.m12156R1();
            if (!xh5Var.f40307m.isEmpty() || xh5Var.f40310p) {
                return;
            }
            xh5Var.m12154P1(xh5Var.m12151L1(), false, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:171:0x0264  */
    /* JADX WARN: Code duplicated, block: B:172:0x0267  */
    /* JADX WARN: Code duplicated, block: B:173:0x026a  */
    /* JADX WARN: Code duplicated, block: B:181:0x0286  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c1  */
    /* JADX INFO: renamed from: q */
    public final void m1986q(q86 q86Var, boolean z) {
        long j;
        long j2;
        Set set;
        boolean z2;
        boolean z3;
        long j3;
        int i;
        AudioDeviceInfo audioDeviceInfo;
        long j4;
        vo2 vo2Var;
        C0433ln c0433ln = (C0433ln) this.f4878s.getValue();
        if (c0433ln != null) {
            boolean zBooleanValue = ((Boolean) m1984o().f38756o.getValue()).booleanValue();
            vo2 vo2Var2 = vo2.f37351k;
            boolean z4 = zBooleanValue && ((vo2Var = q86Var.f28512a) == vo2.f37350j || vo2Var == vo2Var2);
            boolean z5 = q86Var.f28512a == vo2Var2 && !q86Var.f28518g;
            PowerManager.WakeLock wakeLock = this.f4885z;
            boolean z6 = wakeLock != null && wakeLock.isHeld();
            Set set2 = C0433ln.f20068m;
            Context context = c0433ln.f20069a;
            C0396kn c0396kn = (C0396kn) c0433ln.f20072d.getValue();
            if (!z14.m12812k(c0396kn, c0433ln.f20073e) || !z4) {
                c0433ln.f20074f = false;
                c0433ln.f20075g = null;
                c0433ln.f20076h = null;
                c0433ln.f20077i = 0L;
                c0433ln.f20078j = 0L;
                c0433ln.f20079k = 0L;
                c0433ln.f20080l = 0L;
                c0433ln.f20073e = c0396kn;
            }
            if (c0396kn == null || !z4) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean z7 = z || jElapsedRealtime >= c0433ln.f20077i;
            if (z7) {
                c0433ln.f20074f = c0433ln.f20070b.m1609h(c0396kn.f18288c);
                c0433ln.f20077i = jElapsedRealtime + 1000;
            }
            if (!c0433ln.f20074f) {
                c0433ln.f20075g = null;
                c0433ln.f20076h = null;
                c0433ln.f20078j = 0L;
                c0433ln.f20079k = 0L;
                return;
            }
            if (z) {
                j = 0;
                jElapsedRealtime = jElapsedRealtime;
                j2 = 0;
            } else {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (z5) {
                    long j5 = c0433ln.f20078j;
                    if (j5 != 0) {
                        j4 = jElapsedRealtime - j5;
                        j2 = j4 - (jUptimeMillis - c0433ln.f20079k);
                    } else {
                        j4 = 0;
                        j2 = 0;
                    }
                } else {
                    j4 = 0;
                    j2 = 0;
                }
                c0433ln.f20078j = z5 ? jElapsedRealtime : 0L;
                c0433ln.f20079k = jUptimeMillis;
                j = j4;
            }
            boolean z8 = j >= 750 && jElapsedRealtime >= c0433ln.f20080l;
            if (z7 || z8 || (z5 && c0433ln.f20076h == null)) {
                AudioManager audioManager = (AudioManager) context.getSystemService(AudioManager.class);
                AudioDeviceInfo[] devices = audioManager != null ? audioManager.getDevices(2) : null;
                if (devices == null) {
                    devices = new AudioDeviceInfo[0];
                }
                AudioDeviceInfo[] audioDeviceInfoArr = devices;
                int length = audioDeviceInfoArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        set = set2;
                        z2 = false;
                        break;
                    }
                    set = set2;
                    if (set.contains(Integer.valueOf(audioDeviceInfoArr[i2].getType()))) {
                        z2 = true;
                        break;
                    } else {
                        i2++;
                        set2 = set;
                    }
                }
                PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
                int i3 = (powerManager == null || !powerManager.isInteractive()) ? 512 : 513;
                if (z6) {
                    i3 += 2;
                }
                if (powerManager != null) {
                    z3 = true;
                    if (powerManager.isPowerSaveMode()) {
                        i3 += 4;
                    }
                } else {
                    z3 = true;
                }
                if (powerManager != null && powerManager.isDeviceIdleMode() == z3) {
                    i3 += 8;
                }
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 33 && powerManager != null && powerManager.isLowPowerStandbyEnabled()) {
                    i3 += 16;
                }
                if (powerManager != null && powerManager.isIgnoringBatteryOptimizations(context.getPackageName())) {
                    i3 += 32;
                }
                if (z2) {
                    i3 += 64;
                }
                if (i4 >= 33 && powerManager != null && powerManager.isDeviceLightIdleMode()) {
                    i3 += 128;
                }
                int i5 = i3;
                Integer num = c0433ln.f20075g;
                boolean z9 = num == null || i5 != num.intValue();
                if (z9 || z8) {
                    c0433ln.m6921a(c0396kn, i5, null, 1);
                    c0433ln.f20075g = Integer.valueOf(i5);
                }
                if (z5) {
                    j3 = j2;
                    int[] iArr = (int[]) c0433ln.f20071c.mo37c(Long.valueOf(c0396kn.f18289d));
                    ArrayList arrayList = new ArrayList(iArr.length);
                    for (int i6 : iArr) {
                        int length2 = audioDeviceInfoArr.length;
                        int i7 = 0;
                        while (true) {
                            if (i7 >= length2) {
                                audioDeviceInfo = null;
                                break;
                            }
                            audioDeviceInfo = audioDeviceInfoArr[i7];
                            if (audioDeviceInfo.getId() == i6) {
                                break;
                            } else {
                                i7++;
                            }
                        }
                        arrayList.add(Integer.valueOf(audioDeviceInfo != null ? audioDeviceInfo.getType() : 0));
                    }
                    if (arrayList.size() > 1 && !arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size) {
                                Object obj = arrayList.get(i8);
                                i8++;
                                if (set.contains(Integer.valueOf(((Number) obj).intValue()))) {
                                    i = 236;
                                }
                            } else if (arrayList.isEmpty()) {
                                i = 230;
                            } else {
                                i = 230;
                            }
                        }
                    } else if (arrayList.isEmpty() || arrayList.contains(0)) {
                        i = 230;
                    } else if (arrayList.size() > 1) {
                        i = 237;
                    } else {
                        int iIntValue = ((Number) xb1.m12029I0(arrayList)).intValue();
                        if (iIntValue == 2) {
                            i = 231;
                        } else if (iIntValue == 30) {
                            i = 233;
                        } else if (iIntValue == 7) {
                            i = 234;
                        } else if (iIntValue == 8) {
                            i = 232;
                        } else if (iIntValue == 23) {
                            i = 238;
                        } else if (iIntValue == 24) {
                            i = 231;
                        } else if (iIntValue == 26 || iIntValue == 27) {
                            i = 233;
                        } else {
                            i = 235;
                        }
                    }
                    Integer num2 = c0433ln.f20076h;
                    if (num2 == null || i != num2.intValue() || z9 || z8) {
                        c0433ln.m6921a(c0396kn, i, null, 1);
                        c0433ln.f20076h = Integer.valueOf(i);
                    }
                } else {
                    j3 = j2;
                }
            } else {
                j3 = j2;
            }
            if (z8) {
                c0433ln.f20080l = jElapsedRealtime + 5000;
                c0433ln.m6921a(c0396kn, 227, Long.valueOf(j), 3);
                if (j3 >= 250) {
                    c0433ln.m6921a(c0396kn, 228, Long.valueOf(j3), 1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m1987r() {
        C0432lm c0432lm = (C0432lm) this.f4879t.getValue();
        if (c0432lm != null) {
            PowerManager powerManager = (PowerManager) this.f4880u.getValue();
            boolean z = (powerManager == null || powerManager.isInteractive()) ? false : true;
            KeyguardManager keyguardManager = (KeyguardManager) this.f4881v.getValue();
            boolean z2 = keyguardManager != null && keyguardManager.isKeyguardLocked();
            C0358jn c0358jn = c0432lm.f20034i;
            c0358jn.getClass();
            c0358jn.f16459i = z || z2;
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m1988s(boolean z) {
        PowerManager.WakeLock wakeLockNewWakeLock;
        PowerManager.WakeLock wakeLock = this.f4885z;
        if (!z) {
            if (wakeLock != null) {
                if (!wakeLock.isHeld()) {
                    wakeLock = null;
                }
                if (wakeLock != null) {
                    wakeLock.release();
                    return;
                }
                return;
            }
            return;
        }
        if (wakeLock == null) {
            PowerManager powerManager = (PowerManager) this.f4880u.getValue();
            if (powerManager == null || (wakeLockNewWakeLock = powerManager.newWakeLock(1, "Lane:Playback")) == null) {
                wakeLock = null;
            } else {
                wakeLockNewWakeLock.setReferenceCounted(false);
                this.f4885z = wakeLockNewWakeLock;
                wakeLock = wakeLockNewWakeLock;
            }
            if (wakeLock == null) {
                return;
            }
        }
        if (wakeLock.isHeld()) {
            return;
        }
        wakeLock.acquire();
    }
}
