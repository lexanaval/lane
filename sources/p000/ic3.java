package p000;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ic3 implements Handler.Callback {

    /* JADX INFO: renamed from: o */
    public static final Status f14264o = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* JADX INFO: renamed from: p */
    public static final Status f14265p = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* JADX INFO: renamed from: q */
    public static final Object f14266q = new Object();

    /* JADX INFO: renamed from: r */
    public static ic3 f14267r;

    /* JADX INFO: renamed from: a */
    public int f14268a;

    /* JADX INFO: renamed from: b */
    public boolean f14269b;

    /* JADX INFO: renamed from: c */
    public er8 f14270c;

    /* JADX INFO: renamed from: d */
    public n14 f14271d;

    /* JADX INFO: renamed from: e */
    public final Context f14272e;

    /* JADX INFO: renamed from: f */
    public final ec3 f14273f;

    /* JADX INFO: renamed from: g */
    public final fz9 f14274g;

    /* JADX INFO: renamed from: h */
    public final AtomicInteger f14275h;

    /* JADX INFO: renamed from: i */
    public final AtomicInteger f14276i;

    /* JADX INFO: renamed from: j */
    public final ConcurrentHashMap f14277j;

    /* JADX INFO: renamed from: k */
    public final p00 f14278k;

    /* JADX INFO: renamed from: l */
    public final p00 f14279l;

    /* JADX INFO: renamed from: m */
    public final gz9 f14280m;

    /* JADX INFO: renamed from: n */
    public volatile boolean f14281n;

    public ic3(Context context, Looper looper) {
        ec3 ec3Var = ec3.f7504d;
        this.f14268a = 10000;
        this.f14269b = false;
        this.f14275h = new AtomicInteger(1);
        this.f14276i = new AtomicInteger(0);
        this.f14277j = new ConcurrentHashMap(5, 0.75f, 1);
        this.f14278k = new p00(0);
        this.f14279l = new p00(0);
        this.f14281n = true;
        this.f14272e = context;
        gz9 gz9Var = new gz9(looper, this);
        Looper.getMainLooper();
        this.f14280m = gz9Var;
        this.f14273f = ec3Var;
        this.f14274g = new fz9((byte) 0);
        PackageManager packageManager = context.getPackageManager();
        Boolean boolValueOf = b04.f1902C;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
            b04.f1902C = boolValueOf;
        }
        if (boolValueOf.booleanValue()) {
            this.f14281n = false;
        }
        gz9Var.sendMessage(gz9Var.obtainMessage(6));
    }

    /* JADX INFO: renamed from: a */
    public static void m4959a() {
        synchronized (f14266q) {
            ic3 ic3Var = f14267r;
            if (ic3Var != null) {
                ic3Var.f14276i.incrementAndGet();
                gz9 gz9Var = ic3Var.f14280m;
                gz9Var.sendMessageAtFrontOfQueue(gz9Var.obtainMessage(10));
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static Status m4960c(C0590pw c0590pw, ok1 ok1Var) {
        String str = (String) c0590pw.f27995b.f8167k;
        String strValueOf = String.valueOf(ok1Var);
        return new Status(17, ml1.m7225m(new StringBuilder(str.length() + 63 + strValueOf.length()), "API: ", str, " is not available on this device. Connection failed with: ", strValueOf), ok1Var.f25699k, ok1Var);
    }

    /* JADX INFO: renamed from: d */
    public static ic3 m4961d(Context context) {
        ic3 ic3Var;
        HandlerThread handlerThread;
        synchronized (f14266q) {
            ic3Var = f14267r;
            if (ic3Var == null) {
                synchronized (t3a.f33313g) {
                    try {
                        handlerThread = t3a.f33315i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            t3a.f33315i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = t3a.f33315i;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = ec3.f7503c;
                ic3 ic3Var2 = new ic3(applicationContext, looper);
                f14267r = ic3Var2;
                ic3Var = ic3Var2;
            }
        }
        return ic3Var;
    }

    /* JADX INFO: renamed from: b */
    public final fy9 m4962b(dc3 dc3Var) {
        C0590pw c0590pw = dc3Var.f5837f;
        ConcurrentHashMap concurrentHashMap = this.f14277j;
        fy9 fy9Var = (fy9) concurrentHashMap.get(c0590pw);
        if (fy9Var == null) {
            fy9Var = new fy9(this, dc3Var);
            concurrentHashMap.put(c0590pw, fy9Var);
        }
        if (fy9Var.f10241e.mo1949n()) {
            this.f14279l.add(c0590pw);
        }
        fy9Var.m3858o();
        return fy9Var;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m4963e() {
        int i;
        if (this.f14269b) {
            return false;
        }
        dt7 dt7Var = (dt7) ct7.m2110o().f5083j;
        if (dt7Var != null && !dt7Var.f6682j) {
            return false;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.f14274g.f10284i;
        synchronized (sparseIntArray) {
            i = sparseIntArray.get(203400000, -1);
        }
        return i == -1 || i == 0;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m4964f(ok1 ok1Var, int i) {
        boolean zBooleanValue;
        PendingIntent activity;
        Boolean bool;
        ec3 ec3Var = this.f14273f;
        Context context = this.f14272e;
        ec3Var.getClass();
        synchronized (b04.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = b04.f1903a;
            if (context2 == null || (bool = b04.f1904b) == null || context2 != applicationContext) {
                b04.f1904b = null;
                boolean zIsInstantApp = applicationContext.getPackageManager().isInstantApp();
                b04.f1904b = Boolean.valueOf(zIsInstantApp);
                b04.f1903a = applicationContext;
                zBooleanValue = zIsInstantApp;
            } else {
                zBooleanValue = bool.booleanValue();
            }
        }
        if (!zBooleanValue) {
            int i2 = ok1Var.f25698j;
            if (i2 == 0 || (activity = ok1Var.f25699k) == null) {
                Intent intentMo2876a = ec3Var.mo2876a(i2, context, null);
                activity = intentMo2876a != null ? PendingIntent.getActivity(context, 0, intentMo2876a, 201326592) : null;
            }
            if (activity != null) {
                int i3 = ok1Var.f25698j;
                int i4 = GoogleApiActivity.f4782j;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", activity);
                intent.putExtra("failing_client_id", i);
                intent.putExtra("notify_manager", true);
                ec3Var.m2879f(context, i3, PendingIntent.getActivity(context, 0, intent, dz9.f6957a | 134217728));
                Integer num = ok1Var.f25701m;
                ay9 ay9Var = new ay9(num == null ? -1 : num.intValue(), context.getPackageName(), System.currentTimeMillis(), ok1Var.f25698j, false);
                n14 n14Var = ec3Var.f7505b;
                if (n14Var == null) {
                    n14Var = new n14(context, n14.f23109m, InterfaceC0921yt.f42317a, cc3.f4063c);
                    ec3Var.f7505b = n14Var;
                }
                uq8 uq8VarM10788b = uq8.m10788b();
                uq8VarM10788b.f36030a = new kt2[]{zl5.f43565z};
                uq8VarM10788b.f36031b = false;
                uq8VarM10788b.f36033d = new ct7(ay9Var, (byte) 27);
                n14Var.m2330b(2, uq8VarM10788b.m10789a());
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m4965g(ok1 ok1Var, int i) {
        if (m4964f(ok1Var, i)) {
            return;
        }
        gz9 gz9Var = this.f14280m;
        gz9Var.sendMessage(gz9Var.obtainMessage(5, i, 0, ok1Var));
    }

    /* JADX WARN: Code duplicated, block: B:177:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:179:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:181:0x0409  */
    /* JADX WARN: Code duplicated, block: B:183:0x0415  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v8 fy9, still in use, count: 2, list:
          (r5v8 fy9) from 0x03c7: IGET (r5v8 fy9) A[WRAPPED] (LINE:968) fy9.j int
          (r5v8 fy9) from 0x03cd: PHI (r5 I:??) = (r5v5 fy9), (r5v8 fy9) binds: [B:175:0x03cc, B:232:0x03cd] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r18) {
        /*
            Method dump skipped, instruction units count: 1284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ic3.handleMessage(android.os.Message):boolean");
    }
}
