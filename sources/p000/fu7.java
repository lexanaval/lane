package p000;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fu7 {

    /* JADX INFO: renamed from: h */
    public static int f10034h;

    /* JADX INFO: renamed from: i */
    public static PendingIntent f10035i;

    /* JADX INFO: renamed from: j */
    public static final Pattern f10036j = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* JADX INFO: renamed from: b */
    public final Context f10038b;

    /* JADX INFO: renamed from: c */
    public final a4a f10039c;

    /* JADX INFO: renamed from: d */
    public final ScheduledThreadPoolExecutor f10040d;

    /* JADX INFO: renamed from: f */
    public Messenger f10042f;

    /* JADX INFO: renamed from: g */
    public a2a f10043g;

    /* JADX INFO: renamed from: a */
    public final fa8 f10037a = new fa8(0);

    /* JADX INFO: renamed from: e */
    public final Messenger f10041e = new Messenger(new b4a(this, Looper.getMainLooper()));

    public fu7(Context context) {
        this.f10038b = context;
        this.f10039c = new a4a(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new cg5("fcm-rpc-timeout-executor"));
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f10040d = scheduledThreadPoolExecutor;
    }

    /* JADX INFO: renamed from: a */
    public final void m3670a(String str, Bundle bundle) {
        fa8 fa8Var = this.f10037a;
        synchronized (fa8Var) {
            vq8 vq8Var = (vq8) fa8Var.remove(str);
            if (vq8Var != null) {
                vq8Var.m11094b(bundle);
                return;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21);
            sb.append("Missing callback for ");
            sb.append(str);
            Log.w("Rpc", sb.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    /* JADX WARN: Code duplicated, block: B:43:0x00eb  */
    /* JADX INFO: renamed from: b */
    public final z3a m3671b(Bundle bundle) {
        String string;
        int iM120a;
        Context context;
        synchronized (fu7.class) {
            int i = f10034h;
            f10034h = i + 1;
            string = Integer.toString(i);
        }
        vq8 vq8Var = new vq8();
        fa8 fa8Var = this.f10037a;
        synchronized (fa8Var) {
            fa8Var.put(string, vq8Var);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f10039c.m120a() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        Context context2 = this.f10038b;
        synchronized (fu7.class) {
            PendingIntent broadcast = f10035i;
            if (broadcast == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                broadcast = PendingIntent.getBroadcast(context2, 0, intent2, v3a.f36514a);
                f10035i = broadcast;
            }
            intent.putExtra("app", broadcast);
        }
        intent.putExtra("kid", tc5.m10173p(new StringBuilder(String.valueOf(string).length() + 5), "|ID|", string, "|"));
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Sending ".concat(String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.f10041e);
        if (this.f10042f == null && this.f10043g == null) {
            iM120a = this.f10039c.m120a();
            context = this.f10038b;
            if (iM120a == 2) {
                context.startService(intent);
            } else if (Build.VERSION.SDK_INT < 34) {
                context.sendBroadcast(intent);
            } else {
                context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
            }
        } else {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f10042f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.f10043g.f93i.send(messageObtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
                iM120a = this.f10039c.m120a();
                context = this.f10038b;
                if (iM120a == 2) {
                    context.startService(intent);
                } else if (Build.VERSION.SDK_INT < 34) {
                    context.sendBroadcast(intent);
                } else {
                    context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                }
            }
        }
        vq8Var.f37466a.m12873a(m0a.f20652j, new j05(this, string, this.f10040d.schedule(new RunnableC0318ij(vq8Var, (byte) 16), 30L, TimeUnit.SECONDS), (byte) 25));
        return vq8Var.f37466a;
    }
}
