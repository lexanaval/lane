package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yp9 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final Context f42210a;

    /* JADX INFO: renamed from: b */
    public final Intent f42211b;

    /* JADX INFO: renamed from: c */
    public final ScheduledThreadPoolExecutor f42212c;

    /* JADX INFO: renamed from: d */
    public final ArrayDeque f42213d;

    /* JADX INFO: renamed from: e */
    public wp9 f42214e;

    /* JADX INFO: renamed from: f */
    public boolean f42215f;

    public yp9(Context context) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new cg5("Firebase-FirebaseInstanceIdServiceConnection"));
        scheduledThreadPoolExecutor.setKeepAliveTime(40L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f42213d = new ArrayDeque();
        this.f42215f = false;
        Context applicationContext = context.getApplicationContext();
        this.f42210a = applicationContext;
        this.f42211b = new Intent("com.google.firebase.MESSAGING_EVENT").setPackage(applicationContext.getPackageName());
        this.f42212c = scheduledThreadPoolExecutor;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m12702a() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "flush queue called");
        }
        while (!this.f42213d.isEmpty()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "found intent to be delivered");
            }
            wp9 wp9Var = this.f42214e;
            if (wp9Var == null || !wp9Var.isBinderAlive()) {
                m12704c();
                return;
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
            }
            this.f42214e.m11668a((xp9) this.f42213d.poll());
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized z3a m12703b(Intent intent) {
        xp9 xp9Var;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
        }
        xp9Var = new xp9(intent);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f42212c;
        xp9Var.f40755b.f37466a.m12873a(scheduledThreadPoolExecutor, new C0161e9((Object) scheduledThreadPoolExecutor.schedule(new RunnableC0001a0(xp9Var, (byte) 24), 20L, TimeUnit.SECONDS), (byte) 25));
        this.f42213d.add(xp9Var);
        m12702a();
        return xp9Var.f40755b.f37466a;
    }

    /* JADX INFO: renamed from: c */
    public final void m12704c() {
        yp9 yp9Var;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb = new StringBuilder("binder is dead. start connection? ");
            sb.append(!this.f42215f);
            Log.d("FirebaseMessaging", sb.toString());
        }
        if (this.f42215f) {
            return;
        }
        this.f42215f = true;
        try {
            vk1 vk1VarM11046z = vk1.m11046z();
            Context context = this.f42210a;
            yp9Var = this;
            try {
                if (vk1VarM11046z.m11062P(context, context.getClass().getName(), this.f42211b, yp9Var, 65)) {
                    return;
                } else {
                    Log.e("FirebaseMessaging", "binding to the service failed");
                }
                while (true) {
                    ArrayDeque arrayDeque = yp9Var.f42213d;
                    if (arrayDeque.isEmpty()) {
                        return;
                    } else {
                        ((xp9) arrayDeque.poll()).f40755b.m11096d(null);
                    }
                }
            } catch (SecurityException e) {
                e = e;
                Log.e("FirebaseMessaging", "Exception while binding the service", e);
            }
        } catch (SecurityException e2) {
            e = e2;
            yp9Var = this;
        }
        yp9Var.f42215f = false;
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
        }
        this.f42215f = false;
        if (iBinder instanceof wp9) {
            this.f42214e = (wp9) iBinder;
            m12702a();
            return;
        }
        Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
        ArrayDeque arrayDeque = this.f42213d;
        while (!arrayDeque.isEmpty()) {
            ((xp9) arrayDeque.poll()).f40755b.m11096d(null);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceDisconnected: " + componentName);
        }
        m12702a();
    }
}
