package p000;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h75 extends u55 {

    /* JADX INFO: renamed from: B */
    public static final int f12305B;

    /* JADX INFO: renamed from: A */
    public xb6 f12306A;

    /* JADX INFO: renamed from: f */
    public final oa1 f12307f;

    /* JADX INFO: renamed from: i */
    public final n65 f12310i;

    /* JADX INFO: renamed from: j */
    public final b0a f12311j;

    /* JADX INFO: renamed from: k */
    public final dt2 f12312k;

    /* JADX INFO: renamed from: l */
    public final i25 f12313l;

    /* JADX INFO: renamed from: m */
    public final boolean f12314m;

    /* JADX INFO: renamed from: n */
    public final C0464mh f12315n;

    /* JADX INFO: renamed from: o */
    public final d65 f12316o;

    /* JADX INFO: renamed from: p */
    public final C0427lh f12317p;

    /* JADX INFO: renamed from: q */
    public final ComponentName f12318q;

    /* JADX INFO: renamed from: r */
    public e75 f12319r;

    /* JADX INFO: renamed from: t */
    public volatile int f12321t;

    /* JADX INFO: renamed from: u */
    public dt2 f12322u;

    /* JADX INFO: renamed from: v */
    public byte f12323v;

    /* JADX INFO: renamed from: w */
    public final Bundle f12324w;

    /* JADX INFO: renamed from: x */
    public ms3 f12325x;

    /* JADX INFO: renamed from: y */
    public ms3 f12326y;

    /* JADX INFO: renamed from: z */
    public x58 f12327z;

    /* JADX INFO: renamed from: s */
    public final boolean f12320s = true;

    /* JADX INFO: renamed from: g */
    public final n00 f12308g = new n00(0);

    /* JADX INFO: renamed from: h */
    public final n00 f12309h = new n00(0);

    static {
        f12305B = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:42:0x0113  */
    /* JADX WARN: Code duplicated, block: B:44:0x012b  */
    /* JADX WARN: Code duplicated, block: B:45:0x012f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0149  */
    /* JADX WARN: Code duplicated, block: B:49:0x0150  */
    /* JADX WARN: Code duplicated, block: B:50:0x0155  */
    /* JADX WARN: Code duplicated, block: B:54:0x016f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0175  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b8  */
    public h75(n65 n65Var, Uri uri, Handler handler, Bundle bundle, PendingIntent pendingIntent, fl7 fl7Var, fl7 fl7Var2, x58 x58Var, xb6 xb6Var, Bundle bundle2) {
        boolean z;
        ComponentName componentName;
        ComponentName componentNameM4396I;
        Intent intent;
        int i;
        PendingIntent broadcast;
        d65 d65Var;
        ComponentName componentName2;
        PendingIntent pendingIntent2;
        C0427lh c0427lh;
        IntentFilter intentFilter;
        this.f12310i = n65Var;
        boolean z2 = true;
        this.f12325x = fl7Var;
        this.f12326y = fl7Var2;
        this.f12327z = x58Var;
        this.f12306A = xb6Var;
        this.f12324w = new Bundle(bundle2);
        Context context = n65Var.f23343f;
        this.f12311j = b0a.m791r(context);
        this.f12312k = new dt2(this);
        oa1 oa1Var = new oa1(n65Var);
        this.f12307f = oa1Var;
        this.f12321t = 300000;
        this.f12313l = new i25(n65Var.f23349l.getLooper(), oa1Var);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            String str = fh9.f9454a;
            if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                z = false;
            } else {
                String str2 = Build.MANUFACTURER;
                if (str2.equals("Google") || str2.equals("motorola") || str2.equals("vivo") || str2.equals("Sony") || str2.equals("Nothing") || str2.equals("unknown")) {
                    z = true;
                } else {
                    z = false;
                }
            }
        } else {
            z = false;
        }
        this.f12314m = z;
        if (!fl7Var2.isEmpty()) {
            m4408O();
        }
        PackageManager packageManager = context.getPackageManager();
        Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
        intent2.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers.size() == 1) {
            ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
            componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
        } else {
            if (!listQueryBroadcastReceivers.isEmpty()) {
                b85.m933a(listQueryBroadcastReceivers.size(), "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found ");
                throw null;
            }
            componentName = null;
        }
        this.f12318q = componentName;
        if (componentName == null || i2 < 31) {
            componentNameM4396I = m4396I(context, "androidx.media3.session.MediaLibraryService");
            componentNameM4396I = componentNameM4396I == null ? m4396I(context, "androidx.media3.session.MediaSessionService") : componentNameM4396I;
            if (componentNameM4396I == null || componentNameM4396I.equals(componentName)) {
            }
            intent = new Intent("android.intent.action.MEDIA_BUTTON", uri);
            if (componentNameM4396I == null) {
                c0427lh = new C0427lh(this, (byte) 4);
                this.f12317p = c0427lh;
                intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
                String scheme = uri.getScheme();
                String str3 = fh9.f9454a;
                intentFilter.addDataScheme(scheme);
                if (i2 < 33) {
                    context.registerReceiver(c0427lh, intentFilter);
                } else {
                    context.registerReceiver(c0427lh, intentFilter, 4);
                }
                intent.setPackage(context.getPackageName());
                broadcast = PendingIntent.getBroadcast(context, 0, intent, f12305B);
                componentNameM4396I = new ComponentName(context, context.getClass());
            } else {
                intent.setComponent(componentNameM4396I);
                i = f12305B;
                if (z2) {
                    broadcast = PendingIntent.getForegroundService(context, 0, intent, i);
                } else {
                    broadcast = PendingIntent.getBroadcast(context, 0, intent, i);
                }
                this.f12317p = null;
            }
            String strJoin = TextUtils.join(".", new String[]{"androidx.media3.session.id", n65Var.f23346i});
            if (i2 < 31) {
                pendingIntent2 = broadcast;
                componentName2 = componentNameM4396I;
            } else {
                componentName2 = null;
                pendingIntent2 = null;
            }
            d65Var = new d65(context, strJoin, componentName2, pendingIntent2, bundle);
            this.f12316o = d65Var;
            if (i2 >= 31 && componentName != null) {
                try {
                    MediaSession mediaSession = ((w55) d65Var.f5580j).f38235a;
                    mediaSession.getClass();
                    mediaSession.setMediaButtonBroadcastReceiver(componentName);
                } catch (IllegalArgumentException e) {
                    if (!Build.MANUFACTURER.equals("motorola")) {
                        throw e;
                    }
                    C0863x8.m11927B("MediaSessionLegacyStub", "caught IllegalArgumentException on a motorola device when attempting to set the media button broadcast receiver. See https://github.com/androidx/media/issues/1730 for details.", e);
                }
            }
            if (pendingIntent != null) {
                ((w55) this.f12316o.f5580j).f38235a.setSessionActivity(pendingIntent);
            }
            this.f12316o.m2267w(this, handler);
            this.f12315n = this.f12314m ? new C0464mh(context, new o65(this, (byte) 0)) : null;
        }
        componentNameM4396I = componentName;
        z2 = false;
        intent = new Intent("android.intent.action.MEDIA_BUTTON", uri);
        if (componentNameM4396I == null) {
            c0427lh = new C0427lh(this, (byte) 4);
            this.f12317p = c0427lh;
            intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
            String scheme2 = uri.getScheme();
            String str4 = fh9.f9454a;
            intentFilter.addDataScheme(scheme2);
            if (i2 < 33) {
                context.registerReceiver(c0427lh, intentFilter);
            } else {
                context.registerReceiver(c0427lh, intentFilter, 4);
            }
            intent.setPackage(context.getPackageName());
            broadcast = PendingIntent.getBroadcast(context, 0, intent, f12305B);
            componentNameM4396I = new ComponentName(context, context.getClass());
        } else {
            intent.setComponent(componentNameM4396I);
            i = f12305B;
            if (z2) {
                broadcast = PendingIntent.getForegroundService(context, 0, intent, i);
            } else {
                broadcast = PendingIntent.getBroadcast(context, 0, intent, i);
            }
            this.f12317p = null;
        }
        String strJoin2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", n65Var.f23346i});
        if (i2 < 31) {
            pendingIntent2 = broadcast;
            componentName2 = componentNameM4396I;
        } else {
            componentName2 = null;
            pendingIntent2 = null;
        }
        d65Var = new d65(context, strJoin2, componentName2, pendingIntent2, bundle);
        this.f12316o = d65Var;
        if (i2 >= 31) {
            MediaSession mediaSession2 = ((w55) d65Var.f5580j).f38235a;
            mediaSession2.getClass();
            mediaSession2.setMediaButtonBroadcastReceiver(componentName);
        }
        if (pendingIntent != null) {
            ((w55) this.f12316o.f5580j).f38235a.setSessionActivity(pendingIntent);
        }
        this.f12316o.m2267w(this, handler);
        this.f12315n = this.f12314m ? new C0464mh(context, new o65(this, (byte) 0)) : null;
    }

    /* JADX INFO: renamed from: E */
    public static s45 m4395E(String str, Uri uri, String str2, Bundle bundle) {
        xg1 xg1Var = new xg1();
        if (str == null) {
            str = "";
        }
        xg1Var.f40263j = str;
        j05 j05Var = new j05((byte) 1, false);
        j05Var.f15462j = uri;
        j05Var.f15463k = str2;
        j05Var.f15464l = bundle;
        xg1Var.f40269p = new o45(j05Var);
        return xg1Var.m12129h();
    }

    /* JADX INFO: renamed from: I */
    public static ComponentName m4396I(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            return null;
        }
        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
        return new ComponentName(serviceInfo.packageName, serviceInfo.name);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: A */
    public final void mo4397A() {
        n65 n65Var = this.f12310i;
        n65Var.m7445x();
        boolean zMo1079m0 = n65Var.f23357t.mo1079m0(7);
        d65 d65Var = this.f12316o;
        if (zMo1079m0) {
            m4401G(7, new r65(this, (byte) 3), ((w55) d65Var.f5580j).mo11393b(), true);
        } else {
            m4401G(6, new r65(this, (byte) 4), ((w55) d65Var.f5580j).mo11393b(), true);
        }
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: B */
    public final void mo4398B(long j) {
        if (j < 0) {
            return;
        }
        m4401G(10, new s65(this, j, (byte) 0), ((w55) this.f12316o.f5580j).mo11393b(), true);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: C */
    public final void mo4399C() {
        m4401G(3, new r65(this, (byte) 9), ((w55) this.f12316o.f5580j).mo11393b(), true);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX INFO: renamed from: F */
    public final ua6 m4400F(kh6 kh6Var) {
        int i;
        int i2;
        long j;
        long j2;
        ?? message;
        int i3;
        int i4;
        long j3;
        int i5;
        long j4;
        t86 t86VarMo1042P = kh6Var.mo1042P();
        boolean z = kh6Var.mo1079m0(16) && !kh6Var.mo1047R0();
        boolean z2 = t86VarMo1042P != null || fh9.m3533h(kh6Var, this.f12320s);
        ua6 ua6Var = null;
        if (t86VarMo1042P != null) {
            i2 = 7;
        } else {
            int i6 = mj4.f22315a;
            if (kh6Var.mo1042P() != null) {
                i = 7;
            } else {
                int iMo1056a0 = kh6Var.mo1056a0();
                if (iMo1056a0 == 1) {
                    i = 0;
                } else if (iMo1056a0 != 2) {
                    if (iMo1056a0 != 3) {
                        if (iMo1056a0 != 4) {
                            fr2.m3618q(ov6.m8185m(iMo1056a0, "Unrecognized State: "));
                            return null;
                        }
                        i = 1;
                    } else if (z2) {
                        i = 2;
                    } else {
                        i = 3;
                    }
                } else if (z2) {
                    i = 2;
                } else {
                    i = 6;
                }
            }
            i2 = i;
        }
        xb6 xb6VarM5464t = j15.m5464t(this.f12306A, kh6Var.mo1067g());
        long j5 = 128;
        int i7 = 0;
        while (i7 < xb6VarM5464t.f40069a.f22858a.size()) {
            int iM7341b = xb6VarM5464t.f40069a.m7341b(i7);
            ua6 ua6Var2 = ua6Var;
            if (iM7341b == 1) {
                j4 = z2 ? 516L : 514L;
            } else if (iM7341b == 2) {
                j4 = 16384;
            } else if (iM7341b == 3) {
                j4 = 1;
            } else if (iM7341b != 31) {
                switch (iM7341b) {
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        j4 = 256;
                        break;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        j4 = 16;
                        break;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    case 9:
                        j4 = 32;
                        break;
                    case 10:
                        j4 = 4096;
                        break;
                    case 11:
                        j4 = 8;
                        break;
                    case 12:
                        j4 = 64;
                        break;
                    case 13:
                        j4 = 4194304;
                        break;
                    case 14:
                        j4 = 2621440;
                        break;
                    case 15:
                        j4 = 262144;
                        break;
                    default:
                        j4 = 0;
                        break;
                }
            } else {
                j4 = 240640;
            }
            j5 |= j4;
            i7++;
            ua6Var = ua6Var2;
        }
        ua6 ua6Var3 = ua6Var;
        if (!this.f12326y.isEmpty() && kd1.m6173b(2, this.f12325x)) {
            j5 &= -17;
        }
        if (!this.f12326y.isEmpty() && kd1.m6173b(3, this.f12325x)) {
            j5 &= -33;
        }
        if (!z) {
            j5 &= -257;
        }
        long j6 = j5;
        long jMo1053X = -1;
        if (kh6Var.mo1079m0(17)) {
            int iMo1077l0 = kh6Var.mo1077l0();
            int i8 = mj4.f22315a;
            j = iMo1077l0 == -1 ? -1L : iMo1077l0;
        } else {
            j = -1;
        }
        float f = kh6Var.mo1013A0().f39959a;
        float f2 = (kh6Var.mo1064e0() && z) ? f : 0.0f;
        Bundle bundle = t86VarMo1042P != null ? new Bundle(t86VarMo1042P.f33542k) : new Bundle();
        bundle.putAll(this.f12324w);
        bundle.putFloat("EXO_SPEED", f);
        s45 s45VarM6312c1 = kh6Var.m6312c1();
        if (s45VarM6312c1 != null) {
            String str = s45VarM6312c1.f31564a;
            if (!"".equals(str)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str);
            }
        }
        if (z) {
            long jMo1043P0 = kh6Var.mo1043P0();
            jMo1053X = kh6Var.mo1053X();
            j2 = jMo1043P0;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i9 = 0;
        while (i9 < this.f12325x.size()) {
            kd1 kd1Var = (kd1) this.f12325x.get(i9);
            w58 w58Var = kd1Var.f17631a;
            Uri uri = kd1Var.f17635e;
            int i10 = kd1Var.f17633c;
            Bundle bundle2 = kd1Var.f17637g;
            if (w58Var != null) {
                Bundle bundle3 = w58Var.f38263c;
                String str2 = w58Var.f38262b;
                j3 = j2;
                if (kd1Var.f17639i && w58Var.f38261a == 0) {
                    x58 x58Var = this.f12327z;
                    if ((w58Var != null && x58Var.f39776a.contains(w58Var)) || (((i5 = kd1Var.f17632b) != -1 && xb6VarM5464t.m12077a(i5)) || kd1.m6180l(str2))) {
                        boolean z3 = i10 != 0;
                        boolean z4 = uri != null;
                        if (z3 || z4 || !bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (z3) {
                            bundle3.putInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", i10);
                        }
                        if (z4) {
                            uri.getClass();
                            bundle3.putString("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT", uri.toString());
                        }
                        CharSequence charSequence = kd1Var.f17636f;
                        int i11 = kd1Var.f17634d;
                        if (TextUtils.isEmpty(str2)) {
                            fr2.m3618q("You must specify an action to build a CustomAction");
                            return ua6Var3;
                        }
                        if (TextUtils.isEmpty(charSequence)) {
                            fr2.m3618q("You must specify a name to build a CustomAction");
                            return ua6Var3;
                        }
                        if (i11 == 0) {
                            fr2.m3618q("You must specify an icon resource id to build a CustomAction");
                            return ua6Var3;
                        }
                        arrayList.add(new ta6(str2, charSequence, i11, bundle3));
                    }
                }
            } else {
                j3 = j2;
            }
            i9++;
            j2 = j3;
        }
        long j7 = j2;
        if (t86VarMo1042P != null) {
            int i12 = mj4.f22315a;
            int i13 = t86VarMo1042P.f33540i;
            if (i13 == -110) {
                i4 = 8;
            } else if (i13 == -109) {
                i4 = 11;
            } else if (i13 == -6) {
                i4 = 2;
            } else if (i13 == -2) {
                i4 = 1;
            } else if (i13 != 1) {
                switch (i13) {
                    case -107:
                        i4 = 9;
                        break;
                    case -106:
                        i4 = 7;
                        break;
                    case -105:
                        i4 = 6;
                        break;
                    case -104:
                        i4 = 5;
                        break;
                    case -103:
                        i4 = 4;
                        break;
                    case -102:
                        i4 = 3;
                        break;
                    default:
                        i4 = 0;
                        break;
                }
            } else {
                i4 = 10;
            }
            i3 = i4;
            message = t86VarMo1042P.getMessage();
        } else {
            message = ua6Var3;
            i3 = 0;
        }
        return new ua6(i2, j7, jMo1053X, f2, j6, i3, message, jElapsedRealtime, arrayList, j, bundle);
    }

    /* JADX INFO: renamed from: G */
    public final void m4401G(final int i, final g75 g75Var, final i75 i75Var, final boolean z) {
        if (this.f12310i.m7434l()) {
            return;
        }
        if (i75Var != null) {
            m4406M(new Runnable() { // from class: b75
                @Override // java.lang.Runnable
                public final void run() {
                    final h75 h75Var = this.f2214i;
                    final int i2 = i;
                    final g75 g75Var2 = g75Var;
                    final boolean z2 = z;
                    h75Var.m4403J(i75Var, new g75() { // from class: w65
                        @Override // p000.g75
                        /* JADX INFO: renamed from: a */
                        public final void mo195a(o55 o55Var) {
                            g75 g75Var3 = g75Var2;
                            h75 h75Var2 = h75Var;
                            n65 n65Var = h75Var2.f12310i;
                            oa1 oa1Var = h75Var2.f12307f;
                            int i3 = i2;
                            if (!oa1Var.m7894K(o55Var, i3)) {
                                if (i3 == 1) {
                                    n65Var.m7445x();
                                    if (n65Var.f23357t.mo1071i()) {
                                        return;
                                    }
                                    C0863x8.m11952a0("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                    return;
                                }
                                return;
                            }
                            l55 l55Var = n65Var.f23342e;
                            n65Var.m7442u(o55Var);
                            l55Var.getClass();
                            try {
                                g75Var3.mo195a(o55Var);
                            } catch (RemoteException e) {
                                C0863x8.m11954b0("MediaSessionLegacyStub", "Exception in " + o55Var, e);
                            }
                            if (z2) {
                                wb6 wb6Var = new wb6();
                                wb6Var.f38472a.m11993a(i3);
                                wb6Var.m11452b();
                                n65Var.m7439r(o55Var);
                            }
                        }
                    });
                }
            });
            return;
        }
        C0863x8.m11978y("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    /* JADX INFO: renamed from: H */
    public final void m4402H(final w58 w58Var, final int i, final g75 g75Var, final i75 i75Var) {
        if (i75Var != null) {
            m4406M(new Runnable() { // from class: x65
                @Override // java.lang.Runnable
                public final void run() {
                    final h75 h75Var = this.f39825i;
                    final w58 w58Var2 = w58Var;
                    final char c = i;
                    final g75 g75Var2 = g75Var;
                    h75Var.m4403J(i75Var, new g75() { // from class: a75
                        @Override // p000.g75
                        /* JADX INFO: renamed from: a */
                        public final void mo195a(o55 o55Var) {
                            g75 g75Var3 = g75Var2;
                            oa1 oa1Var = h75Var.f12307f;
                            w58 w58Var3 = w58Var2;
                            if (w58Var3 == null) {
                                oa1Var.m7909a0();
                                hk1 hk1Var = (hk1) ((n00) oa1Var.f25077k).get(o55Var);
                                if (hk1Var == null || !hk1Var.f12942d.m11899a(c)) {
                                    return;
                                }
                            } else if (!oa1Var.m7895L(o55Var, w58Var3)) {
                                return;
                            }
                            try {
                                g75Var3.mo195a(o55Var);
                            } catch (RemoteException e) {
                                C0863x8.m11954b0("MediaSessionLegacyStub", "Exception in " + o55Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object objValueOf = w58Var;
        if (w58Var == null) {
            objValueOf = Integer.valueOf(i);
        }
        sb.append(objValueOf);
        C0863x8.m11978y("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX INFO: renamed from: J */
    public final void m4403J(i75 i75Var, g75 g75Var) {
        if (this.f12310i.m7434l()) {
            return;
        }
        if (!((w55) this.f12316o.f5580j).f38235a.isActive()) {
            C0863x8.m11952a0("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + i75Var.f13995a.f17394b);
            return;
        }
        o55 o55VarM7925x = this.f12307f.m7925x(i75Var);
        if (o55VarM7925x != null) {
            i25 i25Var = this.f12313l;
            long j = this.f12321t;
            i25Var.removeMessages(1001, o55VarM7925x);
            i25Var.sendMessageDelayed(i25Var.obtainMessage(1001, o55VarM7925x), j);
            try {
                g75Var.mo195a(o55VarM7925x);
                return;
            } catch (RemoteException e) {
                C0863x8.m11954b0("MediaSessionLegacyStub", "Exception in " + o55VarM7925x, e);
                return;
            }
        }
        if (this.f12308g.containsKey(i75Var)) {
            List list = (List) this.f12309h.get(i75Var);
            list.getClass();
            list.add(g75Var);
            return;
        }
        f75 f75Var = new f75(i75Var);
        o55 o55Var = new o55(i75Var, 0, 0, this.f12311j.m811t(i75Var), f75Var, Bundle.EMPTY);
        up4 up4VarM7436o = this.f12310i.m7436o(o55Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(g75Var);
        this.f12309h.put(i75Var, arrayList);
        up4VarM7436o.mo2098a(new a93(up4VarM7436o, new j05(this, i75Var, f75Var, o55Var), (byte) 0), new ExecutorC0060bj(this, (byte) 5));
    }

    /* JADX INFO: renamed from: K */
    public final void m4404K(final s45 s45Var, final boolean z, final boolean z2) {
        m4401G(31, new g75() { // from class: q65
            @Override // p000.g75
            /* JADX INFO: renamed from: a */
            public final void mo195a(o55 o55Var) {
                h75 h75Var = this.f28428a;
                r68 r68VarM7440s = h75Var.f12310i.m7440s(o55Var, ms3.m7323n(s45Var), -1, -9223372036854775807L);
                qk1 qk1Var = new qk1();
                qk1Var.f28919l = h75Var;
                qk1Var.f28918k = o55Var;
                qk1Var.f28916i = z;
                qk1Var.f28917j = z2;
                r68VarM7440s.mo2098a(new a93(r68VarM7440s, qk1Var, (byte) 0), new ExecutorC0060bj(h75Var, (byte) 5));
            }
        }, ((w55) this.f12316o.f5580j).mo11393b(), false);
    }

    /* JADX INFO: renamed from: L */
    public final boolean m4405L() {
        n65 n65Var = this.f12310i;
        n65Var.m7445x();
        return this.f12306A.m12077a(17) && n65Var.f23357t.mo1067g().m12077a(17);
    }

    /* JADX INFO: renamed from: M */
    public final void m4406M(Runnable runnable) {
        fh9.m3531f(this.f12310i.f23349l, runnable);
    }

    /* JADX INFO: renamed from: N */
    public final void m4407N() {
        int i = Build.VERSION.SDK_INT;
        n65 n65Var = this.f12310i;
        d65 d65Var = this.f12316o;
        if (i < 31) {
            ComponentName componentName = this.f12318q;
            if (componentName == null) {
                ((w55) d65Var.f5580j).f38235a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", n65Var.f23339b);
                intent.setComponent(componentName);
                ((w55) d65Var.f5580j).f38235a.setMediaButtonReceiver(PendingIntent.getBroadcast(n65Var.f23343f, 0, intent, f12305B));
            }
        }
        C0427lh c0427lh = this.f12317p;
        if (c0427lh != null) {
            n65Var.f23343f.unregisterReceiver(c0427lh);
        }
        C0464mh c0464mh = this.f12315n;
        if (c0464mh != null && !c0464mh.f22227f.getAndSet(true)) {
            c0464mh.f22224c.execute(new RunnableC0390kh(c0464mh, (byte) 0));
        }
        w55 w55Var = (w55) d65Var.f5580j;
        MediaSession mediaSession = w55Var.f38235a;
        w55Var.f38240f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                C0863x8.m11954b0("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        w55Var.f38236b.f36621d.clear();
        mediaSession.release();
        ((WeakReference) this.f12307f.f25078l).clear();
    }

    /* JADX INFO: renamed from: O */
    public final void m4408O() {
        C0464mh c0464mh;
        this.f12325x = kd1.m6177i(kd1.m6175f(this.f12326y, this.f12327z, this.f12306A), true, true, 10);
        boolean z = this.f12314m;
        Bundle bundle = this.f12324w;
        if (!z || ((c0464mh = this.f12315n) != null && c0464mh.f22226e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !kd1.m6173b(2, this.f12325x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !kd1.m6173b(3, this.f12325x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.f12325x.isEmpty() || kd1.m6173b(2, this.f12325x)) ? false : true);
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m4409P() {
        Bundle bundle = this.f12324w;
        boolean z = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
        boolean z2 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        m4408O();
        if (bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false) == z && bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false) == z2) {
            return;
        }
        ((w55) this.f12316o.f5580j).f38235a.setExtras(bundle);
    }

    /* JADX INFO: renamed from: Q */
    public final void m4410Q(kh6 kh6Var) {
        m4406M(new y65(this, kh6Var, (byte) 1));
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: c */
    public final void mo4411c(e45 e45Var) {
        if (e45Var != null) {
            m4401G(20, new t65(this, e45Var, -1), ((w55) this.f12316o.f5580j).mo11393b(), false);
        }
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: d */
    public final void mo4412d(e45 e45Var, int i) {
        if (e45Var != null) {
            if (i == -1 || i >= 0) {
                m4401G(20, new t65(this, e45Var, i), ((w55) this.f12316o.f5580j).mo11393b(), false);
            }
        }
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: e */
    public final void mo4413e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            resultReceiver.send(0, this.f12310i.f23347j.m1595a());
        } else {
            final w58 w58Var = new w58(str, Bundle.EMPTY);
            m4402H(w58Var, 0, new g75(w58Var, bundle, resultReceiver) { // from class: v65

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ Bundle f36659b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ ResultReceiver f36660c;

                {
                    this.f36659b = bundle;
                    this.f36660c = resultReceiver;
                }

                @Override // p000.g75
                /* JADX INFO: renamed from: a */
                public final void mo195a(o55 o55Var) {
                    n65 n65Var = this.f36658a.f12310i;
                    if (this.f36659b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    cs3 cs3VarM7437p = n65Var.m7437p(o55Var);
                    ResultReceiver resultReceiver2 = this.f36660c;
                    if (resultReceiver2 != null) {
                        cs3VarM7437p.mo2098a(new RunnableC0172ek(cs3VarM7437p, resultReceiver2, (byte) 24), y82.f41511i);
                    }
                }
            }, ((w55) this.f12316o.f5580j).mo11393b());
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    @Override // p000.u55
    /* JADX INFO: renamed from: f */
    public final void mo4414f(String str, Bundle bundle) {
        boolean zBooleanValue;
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        w58 w58Var = new w58(str, bundle);
        boolean zM6180l = kd1.m6180l(str);
        d65 d65Var = this.f12316o;
        if (!zM6180l) {
            m4402H(w58Var, 0, new r65(this, w58Var, bundle), ((w55) d65Var.f5580j).mo11393b());
            return;
        }
        try {
            kd1 kd1VarM6174c = kd1.m6174c(w58Var);
            int i = kd1VarM6174c.f17632b;
            Object obj = kd1VarM6174c.f17640j;
            if (!kd1VarM6174c.m6182a()) {
                C0863x8.m11952a0("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            w58 w58Var2 = kd1VarM6174c.f17631a;
            if (w58Var2 != null) {
                du4.m2560t(w58Var2.f38261a == 40010);
                obj.getClass();
                m4402H(null, 40010, new r65(this, (ee7) obj), ((w55) d65Var.f5580j).mo11393b());
                return;
            }
            n65 n65Var = this.f12310i;
            n65Var.m7445x();
            kh6 kh6Var = n65Var.f23357t;
            if (i != 1) {
                zBooleanValue = false;
            } else if (obj != null) {
                zBooleanValue = ((Boolean) obj).booleanValue();
            } else if (kh6Var.mo1071i()) {
                zBooleanValue = false;
            } else {
                zBooleanValue = true;
            }
            if (zBooleanValue) {
                m4401G(1, new r65(this, (byte) 7), ((w55) d65Var.f5580j).mo11393b(), false);
            } else if (i != 31) {
                m4401G(i, new z65(this, kd1VarM6174c, (byte) 0), ((w55) d65Var.f5580j).mo11393b(), true);
            } else {
                obj.getClass();
                m4404K((s45) obj, false, false);
            }
        } catch (RuntimeException e) {
            C0863x8.m11954b0("MediaSessionLegacyStub", "Failed to convert predefined custom command: " + w58Var.f38262b, e);
        }
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: g */
    public final void mo4415g() {
        m4401G(12, new r65(this, (byte) 11), ((w55) this.f12316o.f5580j).mo11393b(), true);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: h */
    public final boolean mo4416h(Intent intent) {
        i75 i75VarMo11393b = ((w55) this.f12316o.f5580j).mo11393b();
        i75VarMo11393b.getClass();
        return this.f12310i.m7438q(new o55(i75VarMo11393b, 0, 0, false, null, Bundle.EMPTY), intent);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: i */
    public final void mo4417i() {
        m4401G(1, new r65(this, (byte) 12), ((w55) this.f12316o.f5580j).mo11393b(), true);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: j */
    public final void mo4418j() {
        m4401G(1, new r65(this, (byte) 7), ((w55) this.f12316o.f5580j).mo11393b(), false);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: k */
    public final void mo4419k(String str, Bundle bundle) {
        m4404K(m4395E(str, null, null, bundle), true, true);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: l */
    public final void mo4420l(String str, Bundle bundle) {
        m4404K(m4395E(null, null, str, bundle), true, true);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: m */
    public final void mo4421m(Uri uri, Bundle bundle) {
        m4404K(m4395E(null, uri, null, bundle), true, true);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: n */
    public final void mo4422n() {
        m4401G(2, new r65(this, (byte) 8), ((w55) this.f12316o.f5580j).mo11393b(), true);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: o */
    public final void mo4423o(String str, Bundle bundle) {
        m4404K(m4395E(str, null, null, bundle), true, false);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: p */
    public final void mo4424p(String str, Bundle bundle) {
        m4404K(m4395E(null, null, str, bundle), true, false);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: q */
    public final void mo4425q(Uri uri, Bundle bundle) {
        m4404K(m4395E(null, uri, null, bundle), true, false);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: r */
    public final void mo4426r(e45 e45Var) {
        if (e45Var == null) {
            return;
        }
        m4401G(20, new z65(this, e45Var, (byte) 1), ((w55) this.f12316o.f5580j).mo11393b(), true);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: s */
    public final void mo4427s() {
        m4401G(11, new r65(this, (byte) 6), ((w55) this.f12316o.f5580j).mo11393b(), true);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: t */
    public final void mo4428t(long j) {
        m4401G(5, new s65(this, j, (byte) 1), ((w55) this.f12316o.f5580j).mo11393b(), true);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: u */
    public final void mo4429u(final float f) {
        if (f <= 0.0f) {
            return;
        }
        m4401G(13, new g75() { // from class: p65
            @Override // p000.g75
            /* JADX INFO: renamed from: a */
            public final void mo195a(o55 o55Var) {
                n65 n65Var = this.f26875a.f12310i;
                n65Var.m7445x();
                n65Var.f23357t.mo1040O(f);
            }
        }, ((w55) this.f12316o.f5580j).mo11393b(), true);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: v */
    public final void mo4430v(fe7 fe7Var) {
        mo4431w(fe7Var);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: w */
    public final void mo4431w(fe7 fe7Var) {
        ee7 ee7VarM7200c = mj4.m7200c(fe7Var);
        if (ee7VarM7200c != null) {
            m4402H(null, 40010, new r65(this, ee7VarM7200c), ((w55) this.f12316o.f5580j).mo11393b());
            return;
        }
        C0863x8.m11952a0("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + fe7Var);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: x */
    public final void mo4432x(int i) {
        m4401G(15, new u65(this, i, (byte) 0), ((w55) this.f12316o.f5580j).mo11393b(), true);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: y */
    public final void mo4433y(int i) {
        m4401G(14, new u65(this, i, (byte) 1), ((w55) this.f12316o.f5580j).mo11393b(), true);
    }

    @Override // p000.u55
    /* JADX INFO: renamed from: z */
    public final void mo4434z() {
        n65 n65Var = this.f12310i;
        n65Var.m7445x();
        boolean zMo1079m0 = n65Var.f23357t.mo1079m0(9);
        d65 d65Var = this.f12316o;
        if (zMo1079m0) {
            m4401G(9, new r65(this, (byte) 5), ((w55) d65Var.f5580j).mo11393b(), true);
        } else {
            m4401G(8, new r65(this, (byte) 10), ((w55) d65Var.f5580j).mo11393b(), true);
        }
    }
}
