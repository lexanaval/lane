package com.google.firebase.messaging;

import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p000.C0161e9;
import p000.C0917yp;
import p000.C0953zo;
import p000.InterfaceC0057bg;
import p000.InterfaceC0921yt;
import p000.b0a;
import p000.cc3;
import p000.cg5;
import p000.cn8;
import p000.d65;
import p000.dc1;
import p000.du4;
import p000.e22;
import p000.fa5;
import p000.fu7;
import p000.gb7;
import p000.gp4;
import p000.ht2;
import p000.hv4;
import p000.iv2;
import p000.kj7;
import p000.m0a;
import p000.n00;
import p000.n14;
import p000.op8;
import p000.rg1;
import p000.s2a;
import p000.tt4;
import p000.tv2;
import p000.uv2;
import p000.vg1;
import p000.w3a;
import p000.xv2;
import p000.y3a;
import p000.y95;
import p000.z3a;
import p000.zv2;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessaging {

    /* JADX INFO: renamed from: l */
    public static b0a f4840l;

    /* JADX INFO: renamed from: m */
    public static gb7 f4841m = new vg1((byte) 5);

    /* JADX INFO: renamed from: n */
    public static ScheduledThreadPoolExecutor f4842n;

    /* JADX INFO: renamed from: a */
    public final iv2 f4843a;

    /* JADX INFO: renamed from: b */
    public final Context f4844b;

    /* JADX INFO: renamed from: c */
    public final C0953zo f4845c;

    /* JADX INFO: renamed from: d */
    public final dc1 f4846d;

    /* JADX INFO: renamed from: e */
    public final d65 f4847e;

    /* JADX INFO: renamed from: f */
    public final C0917yp f4848f;

    /* JADX INFO: renamed from: g */
    public final ScheduledThreadPoolExecutor f4849g;

    /* JADX INFO: renamed from: h */
    public final ThreadPoolExecutor f4850h;

    /* JADX INFO: renamed from: i */
    public final fa5 f4851i;

    /* JADX INFO: renamed from: j */
    public final uv2 f4852j;

    /* JADX INFO: renamed from: k */
    public boolean f4853k;

    public FirebaseMessaging(final iv2 iv2Var, gb7 gb7Var, gb7 gb7Var2, final uv2 uv2Var, gb7 gb7Var3, cn8 cn8Var) {
        iv2Var.m5318a();
        final fa5 fa5Var = new fa5(iv2Var.f15253a);
        C0953zo c0953zo = new C0953zo(iv2Var, fa5Var, gb7Var, gb7Var2, uv2Var);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new cg5("Firebase-Messaging-Task"));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new cg5("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new cg5("Firebase-Messaging-File-Io"));
        final byte b = 0;
        this.f4853k = false;
        f4841m = gb7Var3;
        this.f4843a = iv2Var;
        C0917yp c0917yp = new C0917yp();
        c0917yp.f42174e = this;
        c0917yp.f42171b = cn8Var;
        this.f4848f = c0917yp;
        iv2Var.m5318a();
        final Context context = iv2Var.f15253a;
        this.f4844b = context;
        ht2 ht2Var = new ht2();
        this.f4851i = fa5Var;
        this.f4845c = c0953zo;
        this.f4852j = uv2Var;
        n14 n14Var = new n14(context, n14.f23111o, InterfaceC0921yt.f42317a, cc3.f4063c);
        dc1 dc1Var = new dc1();
        dc1Var.f5823i = n14Var;
        dc1Var.f5824j = iv2Var;
        dc1Var.f5825k = uv2Var;
        dc1Var.f5826l = c0953zo;
        dc1Var.f5827m = fa5Var;
        this.f4846d = dc1Var;
        this.f4847e = new d65(executorServiceNewSingleThreadExecutor);
        this.f4849g = scheduledThreadPoolExecutor;
        this.f4850h = threadPoolExecutor;
        iv2Var.m5318a();
        Context context2 = iv2Var.f15253a;
        if (context2 instanceof Application) {
            ((Application) context2).registerActivityLifecycleCallbacks(ht2Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (dc1Var.m2326x()) {
            xv2 xv2Var = new xv2(this);
            tv2 tv2Var = (tv2) uv2Var;
            synchronized (tv2Var) {
                tv2Var.f34731j.add(xv2Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: yv2

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FirebaseMessaging f42425j;

            {
                this.f42425j = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                z3a z3aVarM2561u;
                int i;
                byte b2 = b;
                FirebaseMessaging firebaseMessaging = this.f42425j;
                switch (b2) {
                    case 0:
                        if (firebaseMessaging.f4848f.m12698e() && firebaseMessaging.m1967i(firebaseMessaging.m1963e())) {
                            synchronized (firebaseMessaging) {
                                if (!firebaseMessaging.f4853k) {
                                    firebaseMessaging.m1966h(0L);
                                }
                                break;
                            }
                            return;
                        }
                        return;
                    default:
                        Context context3 = firebaseMessaging.f4844b;
                        gp4.m4248q(context3);
                        C0953zo c0953zo2 = firebaseMessaging.f4845c;
                        boolean zM1965g = firebaseMessaging.m1965g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences sharedPreferencesM8858q = qp4.m8858q(context3);
                            if (!sharedPreferencesM8858q.contains("proxy_retention") || sharedPreferencesM8858q.getBoolean("proxy_retention", false) != zM1965g) {
                                fu7 fu7Var = (fu7) c0953zo2.f43663d;
                                if (fu7Var.f10039c.m121b() >= 241100000) {
                                    Bundle bundle = new Bundle();
                                    bundle.putBoolean("proxy_retention", zM1965g);
                                    y3a y3aVarM12429g = y3a.m12429g(fu7Var.f10038b);
                                    synchronized (y3aVarM12429g) {
                                        i = y3aVarM12429g.f41258b;
                                        y3aVarM12429g.f41258b = i + 1;
                                    }
                                    z3aVarM2561u = y3aVarM12429g.m12433h(new w3a(i, 4, bundle, (byte) 0));
                                } else {
                                    z3aVarM2561u = du4.m2561u(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                z3aVarM2561u.m12875c(new ExecutorC0779uz((byte) 1), new w75(context3, zM1965g, (byte) 3));
                            }
                        }
                        if (firebaseMessaging.m1965g()) {
                            firebaseMessaging.m1964f();
                            return;
                        }
                        return;
                }
            }
        });
        final byte b2 = 1;
        final ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new cg5("Firebase-Messaging-Topics-Io"));
        du4.m2553m(scheduledThreadPoolExecutor2, new Callable() { // from class: w09
            @Override // java.util.concurrent.Callable
            public final Object call() {
                v09 v09Var;
                Context context3 = context;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor3 = scheduledThreadPoolExecutor2;
                fa5 fa5Var2 = fa5Var;
                iv2 iv2Var2 = iv2Var;
                FirebaseMessaging firebaseMessaging = this;
                uv2 uv2Var2 = uv2Var;
                synchronized (v09.class) {
                    WeakReference weakReference = v09.f36375b;
                    v09Var = weakReference != null ? (v09) weakReference.get() : null;
                    if (v09Var == null) {
                        SharedPreferences sharedPreferences = context3.getSharedPreferences("com.google.android.gms.appid", 0);
                        v09 v09Var2 = new v09();
                        synchronized (v09Var2) {
                            v09Var2.f36376a = j05.m5394d(sharedPreferences, scheduledThreadPoolExecutor3);
                        }
                        v09.f36375b = new WeakReference(v09Var2);
                        v09Var = v09Var2;
                    }
                }
                return new x09(fa5Var2, v09Var, new j05(iv2Var2, firebaseMessaging, uv2Var2), context3, scheduledThreadPoolExecutor3);
            }
        }).m12875c(scheduledThreadPoolExecutor, new zv2(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: yv2

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FirebaseMessaging f42425j;

            {
                this.f42425j = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                z3a z3aVarM2561u;
                int i;
                byte b3 = b2;
                FirebaseMessaging firebaseMessaging = this.f42425j;
                switch (b3) {
                    case 0:
                        if (firebaseMessaging.f4848f.m12698e() && firebaseMessaging.m1967i(firebaseMessaging.m1963e())) {
                            synchronized (firebaseMessaging) {
                                if (!firebaseMessaging.f4853k) {
                                    firebaseMessaging.m1966h(0L);
                                }
                                break;
                            }
                            return;
                        }
                        return;
                    default:
                        Context context3 = firebaseMessaging.f4844b;
                        gp4.m4248q(context3);
                        C0953zo c0953zo2 = firebaseMessaging.f4845c;
                        boolean zM1965g = firebaseMessaging.m1965g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences sharedPreferencesM8858q = qp4.m8858q(context3);
                            if (!sharedPreferencesM8858q.contains("proxy_retention") || sharedPreferencesM8858q.getBoolean("proxy_retention", false) != zM1965g) {
                                fu7 fu7Var = (fu7) c0953zo2.f43663d;
                                if (fu7Var.f10039c.m121b() >= 241100000) {
                                    Bundle bundle = new Bundle();
                                    bundle.putBoolean("proxy_retention", zM1965g);
                                    y3a y3aVarM12429g = y3a.m12429g(fu7Var.f10038b);
                                    synchronized (y3aVarM12429g) {
                                        i = y3aVarM12429g.f41258b;
                                        y3aVarM12429g.f41258b = i + 1;
                                    }
                                    z3aVarM2561u = y3aVarM12429g.m12433h(new w3a(i, 4, bundle, (byte) 0));
                                } else {
                                    z3aVarM2561u = du4.m2561u(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                z3aVarM2561u.m12875c(new ExecutorC0779uz((byte) 1), new w75(context3, zM1965g, (byte) 3));
                            }
                        }
                        if (firebaseMessaging.m1965g()) {
                            firebaseMessaging.m1964f();
                            return;
                        }
                        return;
                }
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static void m1959b(long j, Runnable runnable) {
        synchronized (FirebaseMessaging.class) {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = f4842n;
            if (scheduledThreadPoolExecutor == null) {
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new cg5("TAG"));
                f4842n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    /* JADX INFO: renamed from: c */
    public static synchronized b0a m1960c(Context context) {
        b0a b0aVar;
        b0aVar = f4840l;
        if (b0aVar == null) {
            b0aVar = new b0a(context, (byte) 24);
            f4840l = b0aVar;
        }
        return b0aVar;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(iv2 iv2Var) {
        FirebaseMessaging firebaseMessaging;
        iv2Var.m5318a();
        firebaseMessaging = (FirebaseMessaging) iv2Var.f15256d.mo2304a(FirebaseMessaging.class);
        tt4.m10388n(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    /* JADX INFO: renamed from: a */
    public final String m1961a() {
        z3a z3aVarM12877e;
        hv4 hv4VarM1963e = m1963e();
        if (!m1967i(hv4VarM1963e)) {
            return (String) hv4VarM1963e.f13376b;
        }
        String strM3367b = fa5.m3367b(this.f4843a);
        d65 d65Var = this.f4847e;
        synchronized (d65Var) {
            z3aVarM12877e = (z3a) ((n00) d65Var.f5581k).get(strM3367b);
            if (z3aVarM12877e == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + strM3367b);
                }
                dc1 dc1Var = this.f4846d;
                z3a z3aVarM12877e2 = dc1Var.m2299B().m12877e(Executors.newSingleThreadExecutor(new cg5("Firebase-Messaging-Task")), new C0161e9((Object) dc1Var, (byte) 8));
                ThreadPoolExecutor threadPoolExecutor = this.f4850h;
                e22 e22Var = new e22((Object) this, (Object) strM3367b, (Object) hv4VarM1963e, (byte) 1);
                z3a z3aVar = new z3a();
                z3aVarM12877e2.f42806b.m4351l(new s2a(threadPoolExecutor, e22Var, z3aVar));
                z3aVarM12877e2.m12886n();
                z3aVarM12877e = z3aVar.m12877e((ExecutorService) d65Var.f5580j, new rg1(d65Var, strM3367b));
                ((n00) d65Var.f5581k).put(strM3367b, z3aVarM12877e);
            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + strM3367b);
            }
        }
        try {
            return (String) du4.m2550j(z3aVarM12877e);
        } catch (InterruptedException | ExecutionException e) {
            throw new IOException("FCM Registration failed!", e);
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m1962d() {
        iv2 iv2Var = this.f4843a;
        iv2Var.m5318a();
        return "[DEFAULT]".equals(iv2Var.f15254b) ? "" : iv2Var.m5319c();
    }

    /* JADX INFO: renamed from: e */
    public final hv4 m1963e() {
        hv4 hv4VarM4716c;
        b0a b0aVarM1960c = m1960c(this.f4844b);
        String strM1962d = m1962d();
        String strM3367b = fa5.m3367b(this.f4843a);
        synchronized (b0aVarM1960c) {
            hv4VarM4716c = hv4.m4716c(((SharedPreferences) b0aVarM1960c.f1944i).getString(b0a.m790j(strM1962d, strM3367b), null));
        }
        return hv4VarM4716c;
    }

    /* JADX INFO: renamed from: f */
    public final void m1964f() {
        z3a z3aVarM2561u;
        int i;
        fu7 fu7Var = (fu7) this.f4845c.f43663d;
        byte b = 1;
        if (fu7Var.f10039c.m121b() >= 241100000) {
            y3a y3aVarM12429g = y3a.m12429g(fu7Var.f10038b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (y3aVarM12429g) {
                i = y3aVarM12429g.f41258b;
                y3aVarM12429g.f41258b = i + 1;
            }
            z3aVarM2561u = y3aVarM12429g.m12433h(new w3a(i, 5, bundle, (byte) 1)).m12876d(m0a.f20652j, kj7.f18002j);
        } else {
            z3aVarM2561u = du4.m2561u(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        z3aVarM2561u.m12875c(this.f4849g, new zv2(this, b));
    }

    /* JADX INFO: renamed from: g */
    public final boolean m1965g() {
        Context context = this.f4844b;
        gp4.m4248q(context);
        if (Build.VERSION.SDK_INT >= 29) {
            if (Binder.getCallingUid() != context.getApplicationInfo().uid) {
                Log.e("FirebaseMessaging", "error retrieving notification delegate for package " + context.getPackageName());
                return false;
            }
            if ("com.google.android.gms".equals(((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationDelegate())) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "GMS core is set for proxying");
                }
                iv2 iv2Var = this.f4843a;
                iv2Var.m5318a();
                if (iv2Var.f15256d.mo2304a(InterfaceC0057bg.class) != null) {
                    return true;
                }
                if (y95.m12545w() && f4841m != null) {
                    return true;
                }
            }
        } else if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Platform doesn't support proxying.");
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m1966h(long j) {
        m1959b(j, new op8(this, Math.min(Math.max(30L, j << 1), 28800L)));
        this.f4853k = true;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m1967i(hv4 hv4Var) {
        String str;
        if (hv4Var != null) {
            String str2 = (String) hv4Var.f13376b;
            String strM3368a = this.f4851i.m3368a();
            if (System.currentTimeMillis() <= hv4Var.f13375a + 604800000 && strM3368a.equals((String) hv4Var.f13377c)) {
                if (this.f4846d.m2326x()) {
                    try {
                        str = (String) du4.m2550j(((tv2) this.f4852j).m10414c());
                    } catch (InterruptedException | ExecutionException unused) {
                        str = null;
                    }
                    return !str2.equalsIgnoreCase(str);
                }
                if (str2.length() > 22) {
                    return false;
                }
            }
        }
        return true;
    }
}
