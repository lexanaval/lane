package p000;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import com.skiy.lane.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g55 implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public final o75 f10522a;

    /* JADX INFO: renamed from: b */
    public final yz1 f10523b;

    /* JADX INFO: renamed from: c */
    public final NotificationManager f10524c;

    /* JADX INFO: renamed from: d */
    public final Handler f10525d;

    /* JADX INFO: renamed from: e */
    public final ExecutorC0060bj f10526e;

    /* JADX INFO: renamed from: f */
    public final Intent f10527f;

    /* JADX INFO: renamed from: g */
    public final String f10528g;

    /* JADX INFO: renamed from: h */
    public final HashMap f10529h;

    /* JADX INFO: renamed from: i */
    public final i12 f10530i;

    /* JADX INFO: renamed from: j */
    public int f10531j;

    /* JADX INFO: renamed from: k */
    public b0a f10532k;

    /* JADX INFO: renamed from: l */
    public boolean f10533l;

    /* JADX INFO: renamed from: m */
    public boolean f10534m;

    /* JADX INFO: renamed from: n */
    public boolean f10535n;

    /* JADX INFO: renamed from: o */
    public final int f10536o;

    /* JADX INFO: renamed from: p */
    public final byte f10537p;

    public g55(o75 o75Var, i12 i12Var, yz1 yz1Var) {
        this.f10522a = o75Var;
        this.f10530i = i12Var;
        this.f10523b = yz1Var;
        NotificationManager notificationManager = (NotificationManager) o75Var.getSystemService("notification");
        notificationManager.getClass();
        this.f10524c = notificationManager;
        Looper mainLooper = Looper.getMainLooper();
        String str = fh9.f9454a;
        this.f10525d = new Handler(mainLooper, this);
        this.f10526e = new ExecutorC0060bj(this, (byte) 3);
        Intent intent = new Intent(o75Var, o75Var.getClass());
        this.f10527f = intent;
        String string = UUID.randomUUID().toString();
        this.f10528g = string;
        intent.putExtra("androidx.media3.session.intent.uid", string);
        this.f10529h = new HashMap();
        this.f10533l = false;
        this.f10535n = true;
        this.f10536o = 600000;
        this.f10537p = (byte) 3;
    }

    /* JADX INFO: renamed from: a */
    public final Pair m3933a(o75 o75Var) {
        String string = this.f10530i.f13597a.getString(R.string.default_notification_channel_name);
        String str = fh9.f9454a;
        NotificationManager notificationManager = this.f10524c;
        if (notificationManager.getNotificationChannel("default_channel_id") == null) {
            NotificationChannel notificationChannel = new NotificationChannel("default_channel_id", string, 2);
            if (Build.VERSION.SDK_INT <= 27) {
                notificationChannel.setShowBadge(false);
            }
            notificationManager.createNotificationChannel(notificationChannel);
        }
        fn5 fn5Var = new fn5(o75Var, "default_channel_id");
        if (Build.VERSION.SDK_INT >= 31) {
            fn5Var.f9661u = (byte) 2;
        }
        fn5Var.m3589c(8, true);
        fn5Var.f9663w.icon = R.drawable.media3_notification_small_icon;
        fn5Var.f9659s = -1;
        fn5Var.m3589c(2, false);
        return new Pair(20938, fn5Var.m3588a());
    }

    /* JADX INFO: renamed from: b */
    public final void m3934b() {
        this.f10535n = false;
        Handler handler = this.f10525d;
        if (handler.hasMessages(1)) {
            handler.removeMessages(1);
            o75 o75Var = this.f10522a;
            ArrayList arrayListM7817e = o75Var.m7817e();
            for (int i = 0; i < arrayListM7817e.size(); i++) {
                o75Var.m7822l((q55) arrayListM7817e.get(i), false);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final l25 m3935c(q55 q55Var) {
        e55 e55Var = (e55) this.f10529h.get(q55Var);
        if (e55Var == null) {
            return null;
        }
        p25 p25Var = e55Var.f7147a;
        if (!p25Var.isDone()) {
            return null;
        }
        try {
            return (l25) AbstractC0021ak.m347p(p25Var);
        } catch (ExecutionException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3936d(boolean z) {
        boolean z2;
        long j = this.f10536o;
        ArrayList arrayListM7817e = this.f10522a.m7817e();
        int i = 0;
        while (true) {
            if (i >= arrayListM7817e.size()) {
                z2 = false;
                break;
            }
            l25 l25VarM3935c = m3935c((q55) arrayListM7817e.get(i));
            if (l25VarM3935c != null && ((l25VarM3935c.mo1071i() || z) && (l25VarM3935c.mo1056a0() == 3 || l25VarM3935c.mo1056a0() == 2))) {
                z2 = true;
                break;
            }
            i++;
        }
        boolean z3 = this.f10535n && j > 0;
        boolean z4 = this.f10534m;
        Handler handler = this.f10525d;
        if (z4 && !z2 && z3) {
            handler.sendEmptyMessageDelayed(1, j);
        } else if (z2) {
            handler.removeMessages(1);
        }
        this.f10534m = z2;
        return z2 || handler.hasMessages(1);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3937e(q55 q55Var) {
        l25 l25VarM3935c = m3935c(q55Var);
        if (l25VarM3935c != null && !l25VarM3935c.mo1101x0().m6432l()) {
            e55 e55Var = (e55) this.f10529h.get(q55Var);
            e55Var.getClass();
            if (l25VarM3935c.mo1056a0() != 1) {
                e55Var.f7148b = false;
                e55Var.f7149c = true;
                return true;
            }
            byte b = this.f10537p;
            if (b == 1) {
                return !e55Var.f7148b;
            }
            if (b != 2) {
                if (b != 3) {
                    throw new IllegalStateException();
                }
                if (!e55Var.f7148b && e55Var.f7149c) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m3938f(q55 q55Var, b0a b0aVar, boolean z) {
        MediaSession.Token token = ((w55) q55Var.f28379a.f23345h.f12316o.f5580j).f38237c.f3763j;
        Notification notification = (Notification) b0aVar.f1944i;
        notification.extras.putParcelable("android.mediaSession", token);
        this.f10532k = b0aVar;
        o75 o75Var = this.f10522a;
        if (z) {
            o75Var.startForegroundService(this.f10527f);
            fh9.m3532g(o75Var, 1001, notification);
            this.f10533l = true;
        } else {
            this.f10524c.notify(1001, notification);
            String str = fh9.f9454a;
            o75Var.stopForeground(2);
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        o75 o75Var = this.f10522a;
        ArrayList arrayListM7817e = o75Var.m7817e();
        for (int i = 0; i < arrayListM7817e.size(); i++) {
            o75Var.m7822l((q55) arrayListM7817e.get(i), false);
        }
        return true;
    }
}
