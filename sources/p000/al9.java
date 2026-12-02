package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.WorkSource;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class al9 {

    /* JADX INFO: renamed from: n */
    public static volatile ScheduledExecutorService f1035n;

    /* JADX INFO: renamed from: o */
    public static final Object f1036o = new Object();

    /* JADX INFO: renamed from: a */
    public final Object f1037a;

    /* JADX INFO: renamed from: b */
    public final PowerManager.WakeLock f1038b;

    /* JADX INFO: renamed from: c */
    public int f1039c;

    /* JADX INFO: renamed from: d */
    public ScheduledFuture f1040d;

    /* JADX INFO: renamed from: e */
    public long f1041e;

    /* JADX INFO: renamed from: f */
    public final HashSet f1042f;

    /* JADX INFO: renamed from: g */
    public boolean f1043g;

    /* JADX INFO: renamed from: h */
    public t0a f1044h;

    /* JADX INFO: renamed from: i */
    public final fv7 f1045i;

    /* JADX INFO: renamed from: j */
    public final String f1046j;

    /* JADX INFO: renamed from: k */
    public final HashMap f1047k;

    /* JADX INFO: renamed from: l */
    public final AtomicInteger f1048l;

    /* JADX INFO: renamed from: m */
    public final ScheduledExecutorService f1049m;

    public al9(Context context) {
        boolean zBooleanValue;
        String packageName = context.getPackageName();
        this.f1037a = new Object();
        this.f1039c = 0;
        this.f1042f = new HashSet();
        this.f1043g = true;
        this.f1045i = fv7.f10079J;
        this.f1047k = new HashMap();
        this.f1048l = new AtomicInteger(0);
        tt4.m10386l("wake:com.google.firebase.iid.WakeLockHolder", "WakeLock: wakeLockName must not be empty");
        context.getApplicationContext();
        WorkSource workSource = null;
        this.f1044h = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f1046j = "wake:com.google.firebase.iid.WakeLockHolder";
        } else {
            this.f1046j = "*gcore*:wake:com.google.firebase.iid.WakeLockHolder";
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb = new StringBuilder(29);
            sb.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new sf1(sb.toString());
        }
        this.f1038b = powerManager.newWakeLock(1, "wake:com.google.firebase.iid.WakeLockHolder");
        Method method = cq9.f4975a;
        synchronized (cq9.class) {
            Boolean bool = cq9.f4977c;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = r00.m9091i(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
                cq9.f4977c = Boolean.valueOf(zBooleanValue);
            }
        }
        if (zBooleanValue) {
            int i = ml8.f22420a;
            packageName = (packageName == null || packageName.trim().isEmpty()) ? context.getPackageName() : packageName;
            if (context.getPackageManager() != null && packageName != null) {
                try {
                    ApplicationInfo applicationInfo = lq9.m6968a(context).f36134a.getPackageManager().getApplicationInfo(packageName, 0);
                    if (applicationInfo == null) {
                        Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(packageName));
                    } else {
                        int i2 = applicationInfo.uid;
                        workSource = new WorkSource();
                        Method method2 = cq9.f4976b;
                        if (method2 != null) {
                            try {
                                method2.invoke(workSource, Integer.valueOf(i2), packageName);
                            } catch (Exception e) {
                                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
                            }
                        } else {
                            Method method3 = cq9.f4975a;
                            if (method3 != null) {
                                try {
                                    method3.invoke(workSource, Integer.valueOf(i2));
                                } catch (Exception e2) {
                                    Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e2);
                                }
                            }
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    Log.e("WorkSourceUtil", "Could not find package: ".concat(packageName));
                }
            }
            if (workSource != null) {
                try {
                    this.f1038b.setWorkSource(workSource);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e3) {
                    Log.wtf("WakeLock", e3.toString());
                }
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f1035n;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f1036o) {
                scheduledExecutorServiceUnconfigurableScheduledExecutorService = f1035n;
                if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                    f1035n = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                }
            }
        }
        this.f1049m = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    /* JADX INFO: renamed from: a */
    public final void m387a() {
        this.f1048l.incrementAndGet();
        synchronized (this.f1037a) {
            if (!m388b()) {
                this.f1044h = t0a.f33201i;
                this.f1038b.acquire();
                this.f1045i.getClass();
                SystemClock.elapsedRealtime();
            }
            this.f1039c++;
            c1a c1aVar = (c1a) this.f1047k.get(null);
            if (c1aVar == null) {
                c1aVar = new c1a();
                this.f1047k.put(null, c1aVar);
            }
            c1aVar.f3540a++;
            this.f1045i.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = Long.MAX_VALUE - jElapsedRealtime > 60000 ? jElapsedRealtime + 60000 : Long.MAX_VALUE;
            if (j > this.f1041e) {
                this.f1041e = j;
                ScheduledFuture scheduledFuture = this.f1040d;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.f1040d = this.f1049m.schedule(new RunnableC0318ij((Object) this, (byte) 15), 60000L, TimeUnit.MILLISECONDS);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m388b() {
        boolean z;
        synchronized (this.f1037a) {
            z = this.f1039c > 0;
        }
        return z;
    }

    /* JADX INFO: renamed from: c */
    public final void m389c() {
        if (this.f1048l.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f1046j).concat(" release without a matched acquire!"));
        }
        synchronized (this.f1037a) {
            if (this.f1047k.containsKey(null)) {
                c1a c1aVar = (c1a) this.f1047k.get(null);
                if (c1aVar != null) {
                    int i = c1aVar.f3540a - 1;
                    c1aVar.f3540a = i;
                    if (i == 0) {
                        this.f1047k.remove(null);
                    }
                }
            } else {
                Log.w("WakeLock", String.valueOf(this.f1046j).concat(" counter does not exist"));
            }
            m391e();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m390d() {
        HashSet hashSet = this.f1042f;
        if (hashSet.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        hashSet.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        px7.m8567c();
    }

    /* JADX INFO: renamed from: e */
    public final void m391e() {
        synchronized (this.f1037a) {
            if (m388b()) {
                if (this.f1043g) {
                    int i = this.f1039c - 1;
                    this.f1039c = i;
                    if (i > 0) {
                        return;
                    }
                } else {
                    this.f1039c = 0;
                }
                m390d();
                Iterator it = this.f1047k.values().iterator();
                while (it.hasNext()) {
                    ((c1a) it.next()).f3540a = 0;
                }
                this.f1047k.clear();
                ScheduledFuture scheduledFuture = this.f1040d;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    this.f1040d = null;
                    this.f1041e = 0L;
                }
                try {
                    if (this.f1038b.isHeld()) {
                        try {
                            this.f1038b.release();
                            if (this.f1044h != null) {
                                this.f1044h = null;
                            }
                        } catch (RuntimeException e) {
                            if (!e.getClass().equals(RuntimeException.class)) {
                                throw e;
                            }
                            Log.e("WakeLock", String.valueOf(this.f1046j).concat(" failed to release!"), e);
                            if (this.f1044h != null) {
                                this.f1044h = null;
                            }
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.f1046j).concat(" should be held!"));
                    }
                } catch (Throwable th) {
                    if (this.f1044h != null) {
                        this.f1044h = null;
                    }
                    throw th;
                }
            }
        }
    }
}
