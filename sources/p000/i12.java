package p000;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.core.graphics.drawable.IconCompat;
import com.skiy.lane.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i12 {

    /* JADX INFO: renamed from: g */
    public static final do8 f13596g = xo4.m12287v(new fr2((byte) 22));

    /* JADX INFO: renamed from: a */
    public final Context f13597a;

    /* JADX INFO: renamed from: b */
    public final NotificationManager f13598b;

    /* JADX INFO: renamed from: c */
    public h12 f13599c;

    /* JADX INFO: renamed from: d */
    public final int f13600d;

    /* JADX INFO: renamed from: e */
    public tx0 f13601e;

    /* JADX INFO: renamed from: f */
    public ep3 f13602f;

    public i12(h12 h12Var) {
        Context context = (Context) h12Var.f12038k;
        this.f13597a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        notificationManager.getClass();
        this.f13598b = notificationManager;
        this.f13600d = R.drawable.media3_notification_small_icon;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:111:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:114:0x031f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0323  */
    /* JADX WARN: Code duplicated, block: B:125:0x0351  */
    /* JADX WARN: Code duplicated, block: B:126:0x036f  */
    /* JADX WARN: Code duplicated, block: B:136:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:139:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:140:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:142:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:145:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:148:0x032c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final b0a m4820a(q55 q55Var, fl7 fl7Var, yz1 yz1Var, t25 t25Var) {
        int i;
        i12 i12Var;
        fn5 fn5Var;
        long jCurrentTimeMillis;
        boolean z;
        tx0 tx0Var;
        up4 up4VarMo3122l;
        h12 h12Var;
        int i2;
        Context context = this.f13597a;
        String string = context.getString(R.string.default_notification_channel_name);
        String str = fh9.f9454a;
        NotificationManager notificationManager = this.f13598b;
        if (notificationManager.getNotificationChannel("default_channel_id") == null) {
            NotificationChannel notificationChannel = new NotificationChannel("default_channel_id", string, 2);
            if (Build.VERSION.SDK_INT <= 27) {
                notificationChannel.setShowBadge(false);
            }
            notificationManager.createNotificationChannel(notificationChannel);
        }
        n65 n65Var = q55Var.f28379a;
        n65 n65Var2 = q55Var.f28379a;
        n65Var.m7445x();
        bc6 bc6Var = (bc6) n65Var.f23357t.f17149j;
        fn5 fn5Var2 = new fn5(context, "default_channel_id");
        r85 r85Var = new r85(q55Var);
        xb6 xb6VarMo1067g = bc6Var.mo1067g();
        boolean z2 = n65Var2.f23353p;
        String str2 = n65Var2.f23346i;
        boolean zM3533h = fh9.m3533h(bc6Var, z2);
        fl7 fl7VarM6177i = kd1.m6177i(fl7Var, true, true, 10);
        boolean zM6173b = kd1.m6173b(2, fl7VarM6177i);
        boolean zM6173b2 = kd1.m6173b(3, fl7VarM6177i);
        is3 is3Var = new is3();
        if (zM6173b) {
            is3Var.m5259a((kd1) fl7VarM6177i.get(0));
            i = 1;
        } else {
            if (xb6VarMo1067g.f40069a.m7340a(7, 6)) {
                jd1 jd1Var = new jd1(57413);
                jd1Var.m5608b(6);
                jd1Var.f16067f = context.getString(R.string.media3_controls_seek_to_previous_description);
                is3Var.m5259a(jd1Var.m5607a());
            }
            i = 0;
        }
        if (xb6VarMo1067g.m12077a(1)) {
            if (zM3533h) {
                jd1 jd1Var2 = new jd1(57399);
                jd1Var2.m5608b(1);
                jd1Var2.f16067f = context.getString(R.string.media3_controls_play_description);
                is3Var.m5259a(jd1Var2.m5607a());
            } else {
                jd1 jd1Var3 = new jd1(57396);
                jd1Var3.m5608b(1);
                jd1Var3.f16067f = context.getString(R.string.media3_controls_pause_description);
                is3Var.m5259a(jd1Var3.m5607a());
            }
        }
        if (zM6173b2) {
            is3Var.m5259a((kd1) fl7VarM6177i.get(i));
            i++;
        } else if (xb6VarMo1067g.f40069a.m7340a(9, 8)) {
            jd1 jd1Var4 = new jd1(57412);
            jd1Var4.m5608b(8);
            jd1Var4.f16067f = context.getString(R.string.media3_controls_seek_to_next_description);
            is3Var.m5259a(jd1Var4.m5607a());
        }
        while (i < fl7VarM6177i.f9572l) {
            is3Var.m5259a((kd1) fl7VarM6177i.get(i));
            i++;
        }
        fl7 fl7VarM5261c = is3Var.m5261c();
        int[] iArrCopyOf = new int[3];
        int[] iArr = new int[3];
        Arrays.fill(iArrCopyOf, -1);
        Arrays.fill(iArr, -1);
        int i3 = 0;
        boolean z3 = false;
        while (i3 < fl7VarM5261c.f9572l) {
            kd1 kd1Var = (kd1) fl7VarM5261c.get(i3);
            w58 w58Var = kd1Var.f17631a;
            int i4 = kd1Var.f17632b;
            fl7 fl7Var2 = fl7VarM5261c;
            CharSequence charSequence = kd1Var.f17636f;
            Context context2 = context;
            int i5 = kd1Var.f17634d;
            int[] iArr2 = iArr;
            hs3 hs3Var = kd1Var.f17638h;
            int i6 = i3;
            ArrayList arrayList = fn5Var2.f9642b;
            if (w58Var != null) {
                int i7 = w58Var.f38261a;
                o75 o75Var = yz1Var.f42539a;
                du4.m2555o(i7 == 0);
                PorterDuff.Mode mode = IconCompat.f1308k;
                IconCompat iconCompatM477a = IconCompat.m477a(o75Var.getResources(), o75Var.getPackageName(), i5);
                Class<?> cls = o75Var.getClass();
                du4.m2555o(i7 == 0);
                int iNextInt = ThreadLocalRandom.current().nextInt();
                du4.m2555o(i7 == 0);
                Intent intent = new Intent("androidx.media3.session.CUSTOM_NOTIFICATION_ACTION");
                intent.setData(n65.m7422b(str2));
                intent.setComponent(new ComponentName(o75Var, cls));
                intent.putExtra("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION", w58Var.f38262b);
                intent.putExtra("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS", w58Var.f38263c);
                arrayList.add(new bn5(iconCompatM477a, charSequence, PendingIntent.getService(o75Var, iNextInt, intent, 201326592)));
            } else {
                du4.m2560t(i4 != -1);
                PorterDuff.Mode mode2 = IconCompat.f1308k;
                IconCompat iconCompatM477a2 = IconCompat.m477a(context2.getResources(), context2.getPackageName(), i5);
                o75 o75Var2 = yz1Var.f42539a;
                Class<?> cls2 = o75Var2.getClass();
                if (i4 == 1) {
                    i2 = 85;
                } else if (i4 == 3) {
                    i2 = 86;
                } else if (i4 == 11) {
                    i2 = 89;
                } else if (i4 != 12) {
                    switch (i4) {
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            i2 = 88;
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        case 9:
                            i2 = 87;
                            break;
                        default:
                            i2 = 0;
                            break;
                    }
                } else {
                    i2 = 90;
                }
                du4.m2555o(cr4.m2080q(i2));
                Bundle bundle = Bundle.EMPTY;
                n65Var2.m7445x();
                arrayList.add(new bn5(iconCompatM477a2, charSequence, (((bc6) n65Var2.f23357t.f17149j).mo1071i() || i4 != 1) ? PendingIntent.getService(o75Var2, i2, cr4.m2071g(o75Var2, i2, bundle, str2, cls2), 201326592) : PendingIntent.getForegroundService(o75Var2, i2, cr4.m2071g(o75Var2, i2, bundle, str2, cls2), 201326592)));
            }
            int i8 = kd1Var.f17637g.getInt("androidx.media3.session.command.COMPACT_VIEW_INDEX", -1);
            if (i8 < 0 || i8 >= 3) {
                if (hs3Var.m4702b(0) == 2) {
                    iArr2[0] = i6;
                } else if (hs3Var.m4702b(0) == 1) {
                    iArr2[1] = i6;
                } else if (hs3Var.m4702b(0) == 3) {
                    iArr2[2] = i6;
                }
                z3 = z3;
            } else {
                iArrCopyOf[i8] = i6;
                z3 = true;
            }
            i3 = i6 + 1;
            fl7VarM5261c = fl7Var2;
            context = context2;
            iArr = iArr2;
            fn5Var2 = fn5Var2;
            bc6Var = bc6Var;
            r85Var = r85Var;
        }
        bc6 bc6Var2 = bc6Var;
        r85 r85Var2 = r85Var;
        fn5 fn5Var3 = fn5Var2;
        int[] iArr3 = iArr;
        if (!z3) {
            int i9 = 0;
            int i10 = 0;
            for (int i11 = 3; i9 < i11; i11 = 3) {
                int i12 = iArr3[i9];
                if (i12 != -1) {
                    iArrCopyOf[i10] = i12;
                    i10++;
                }
                i9++;
            }
        }
        for (int i13 = 0; i13 < 3; i13++) {
            if (iArrCopyOf[i13] == -1) {
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i13);
                r85Var2.f30128k = iArrCopyOf;
                if (bc6Var2.mo1079m0(18)) {
                    w45 w45VarMo1039N0 = bc6Var2.mo1039N0();
                    fn5Var = fn5Var3;
                    fn5Var.f9645e = fn5.m3587b(w45VarMo1039N0.f38163a);
                    fn5Var.f9646f = fn5.m3587b(w45VarMo1039N0.f38164b);
                    tx0Var = n65Var2.f23350m;
                    i12Var = this;
                    if (i12Var.f13602f != null || !tx0Var.equals(i12Var.f13601e)) {
                        i12Var.f13601e = tx0Var;
                        i12Var.f13602f = new ep3(new tf1(tx0Var, ((Integer) f13596g.get()).intValue(), (byte) 12), (byte) 5);
                    }
                    up4VarMo3122l = i12Var.f13602f.mo3122l(w45VarMo1039N0);
                    if (up4VarMo3122l != null) {
                        h12Var = i12Var.f13599c;
                        if (h12Var != null) {
                            h12Var.f12037j = true;
                        }
                        if (up4VarMo3122l.isDone()) {
                            try {
                                fn5Var.m3590d((Bitmap) AbstractC0021ak.m347p(up4VarMo3122l));
                            } catch (CancellationException | ExecutionException e) {
                                C0863x8.m11952a0("NotificationProvider", "Failed to load bitmap: " + e.getMessage());
                            }
                        } else {
                            h12 h12Var2 = new h12(fn5Var, t25Var, (byte) 1);
                            i12Var.f13599c = h12Var2;
                            Handler handler = n65Var2.f23349l;
                            Objects.requireNonNull(handler);
                            up4VarMo3122l.mo2098a(new a93(up4VarMo3122l, h12Var2, (byte) 0), new ExecutorC0060bj(handler, (byte) 1));
                        }
                    }
                } else {
                    i12Var = this;
                    fn5Var = fn5Var3;
                }
                if (bc6Var2.mo1064e0() || bc6Var2.mo1059c() || bc6Var2.mo1093t0() || bc6Var2.mo1013A0().f39959a != 1.0f) {
                    jCurrentTimeMillis = -9223372036854775807L;
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis() - bc6Var2.mo1050U();
                }
                if (jCurrentTimeMillis != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    jCurrentTimeMillis = 0;
                }
                Notification notification = fn5Var.f9663w;
                notification.when = jCurrentTimeMillis;
                fn5Var.f9651k = z;
                fn5Var.f9652l = z;
                if (Build.VERSION.SDK_INT >= 31) {
                    fn5Var.f9661u = (byte) 1;
                }
                n65Var2.m7445x();
                fn5Var.f9647g = n65Var2.f23358u;
                yz1Var.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", true);
                o75 o75Var3 = yz1Var.f42539a;
                Class<?> cls3 = o75Var3.getClass();
                du4.m2555o(cr4.m2080q(86));
                Bundle bundle3 = Bundle.EMPTY;
                notification.deleteIntent = PendingIntent.getService(o75Var3, 86, cr4.m2071g(o75Var3, 86, bundle2, str2, cls3), 201326592);
                fn5Var.m3589c(8, true);
                notification.icon = i12Var.f13600d;
                fn5Var.m3591e(r85Var2);
                fn5Var.f9659s = 1;
                fn5Var.m3589c(2, false);
                fn5Var.f9654n = "media3_group_key";
                return new b0a(fn5Var.m3588a());
            }
        }
        r85Var2.f30128k = iArrCopyOf;
        if (bc6Var2.mo1079m0(18)) {
            w45 w45VarMo1039N1 = bc6Var2.mo1039N0();
            fn5Var = fn5Var3;
            fn5Var.f9645e = fn5.m3587b(w45VarMo1039N1.f38163a);
            fn5Var.f9646f = fn5.m3587b(w45VarMo1039N1.f38164b);
            tx0Var = n65Var2.f23350m;
            i12Var = this;
            if (i12Var.f13602f != null) {
                i12Var.f13601e = tx0Var;
                i12Var.f13602f = new ep3(new tf1(tx0Var, ((Integer) f13596g.get()).intValue(), (byte) 12), (byte) 5);
            } else {
                i12Var.f13601e = tx0Var;
                i12Var.f13602f = new ep3(new tf1(tx0Var, ((Integer) f13596g.get()).intValue(), (byte) 12), (byte) 5);
            }
            up4VarMo3122l = i12Var.f13602f.mo3122l(w45VarMo1039N1);
            if (up4VarMo3122l != null) {
                h12Var = i12Var.f13599c;
                if (h12Var != null) {
                    h12Var.f12037j = true;
                }
                if (up4VarMo3122l.isDone()) {
                    fn5Var.m3590d((Bitmap) AbstractC0021ak.m347p(up4VarMo3122l));
                } else {
                    h12 h12Var3 = new h12(fn5Var, t25Var, (byte) 1);
                    i12Var.f13599c = h12Var3;
                    Handler handler2 = n65Var2.f23349l;
                    Objects.requireNonNull(handler2);
                    up4VarMo3122l.mo2098a(new a93(up4VarMo3122l, h12Var3, (byte) 0), new ExecutorC0060bj(handler2, (byte) 1));
                }
            }
        } else {
            i12Var = this;
            fn5Var = fn5Var3;
        }
        if (bc6Var2.mo1064e0()) {
            jCurrentTimeMillis = -9223372036854775807L;
        } else {
            jCurrentTimeMillis = -9223372036854775807L;
        }
        if (jCurrentTimeMillis != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            jCurrentTimeMillis = 0;
        }
        Notification notification2 = fn5Var.f9663w;
        notification2.when = jCurrentTimeMillis;
        fn5Var.f9651k = z;
        fn5Var.f9652l = z;
        if (Build.VERSION.SDK_INT >= 31) {
            fn5Var.f9661u = (byte) 1;
        }
        n65Var2.m7445x();
        fn5Var.f9647g = n65Var2.f23358u;
        yz1Var.getClass();
        Bundle bundle4 = new Bundle();
        bundle4.putBoolean("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", true);
        o75 o75Var4 = yz1Var.f42539a;
        Class<?> cls4 = o75Var4.getClass();
        du4.m2555o(cr4.m2080q(86));
        Bundle bundle5 = Bundle.EMPTY;
        notification2.deleteIntent = PendingIntent.getService(o75Var4, 86, cr4.m2071g(o75Var4, 86, bundle4, str2, cls4), 201326592);
        fn5Var.m3589c(8, true);
        notification2.icon = i12Var.f13600d;
        fn5Var.m3591e(r85Var2);
        fn5Var.f9659s = 1;
        fn5Var.m3589c(2, false);
        fn5Var.f9654n = "media3_group_key";
        return new b0a(fn5Var.m3588a());
    }
}
