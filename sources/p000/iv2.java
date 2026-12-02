package p000;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import android.os.UserManager;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iv2 {

    /* JADX INFO: renamed from: j */
    public static final Object f15251j = new Object();

    /* JADX INFO: renamed from: k */
    public static final n00 f15252k = new n00(0);

    /* JADX INFO: renamed from: a */
    public final Context f15253a;

    /* JADX INFO: renamed from: b */
    public final String f15254b;

    /* JADX INFO: renamed from: c */
    public final bw2 f15255c;

    /* JADX INFO: renamed from: d */
    public final xg1 f15256d;

    /* JADX INFO: renamed from: g */
    public final lf4 f15259g;

    /* JADX INFO: renamed from: h */
    public final gb7 f15260h;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f15257e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f15258f = new AtomicBoolean();

    /* JADX INFO: renamed from: i */
    public final CopyOnWriteArrayList f15261i = new CopyOnWriteArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    public iv2(Context context, String str, bw2 bw2Var) {
        ?? arrayList;
        byte b = 0;
        this.f15253a = context;
        tt4.m10385k(str);
        this.f15254b = str;
        this.f15255c = bw2Var;
        dg0 dg0Var = FirebaseInitProvider.f4861i;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", ComponentDiscoveryService.class + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str2 : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str2)) && str2.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str2.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new pg1((String) it.next(), b));
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        mb9 mb9Var = mb9.f21164i;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList2);
        byte b2 = 1;
        arrayList3.add(new pg1(new FirebaseCommonRegistrar(), b2));
        arrayList3.add(new pg1(new ExecutorsRegistrar(), b2));
        arrayList4.add(zf1.m12927b(context, Context.class, new Class[0]));
        arrayList4.add(zf1.m12927b(this, iv2.class, new Class[0]));
        arrayList4.add(zf1.m12927b(bw2Var, bw2.class, new Class[0]));
        C0431ll c0431ll = new C0431ll((byte) 7);
        if (((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked() && FirebaseInitProvider.f4862j.get()) {
            arrayList4.add(zf1.m12927b(dg0Var, dg0.class, new Class[0]));
        }
        xg1 xg1Var = new xg1(arrayList3, arrayList4, c0431ll);
        this.f15256d = xg1Var;
        Trace.endSection();
        this.f15259g = new lf4(new wg1(this, context, (byte) 2));
        this.f15260h = xg1Var.mo2306c(s02.class);
        fv2 fv2Var = new fv2(this);
        m5318a();
        if (this.f15257e.get()) {
            li0.f19781m.f19782i.get();
        }
        this.f15261i.add(fv2Var);
        Trace.endSection();
    }

    /* JADX INFO: renamed from: b */
    public static iv2 m5315b() {
        iv2 iv2Var;
        synchronized (f15251j) {
            iv2Var = (iv2) f15252k.get("[DEFAULT]");
            if (iv2Var == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + du4.m2530A() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
            ((s02) iv2Var.f15260h.get()).m9485b();
        }
        return iv2Var;
    }

    /* JADX INFO: renamed from: e */
    public static iv2 m5316e(Context context) {
        synchronized (f15251j) {
            if (f15252k.containsKey("[DEFAULT]")) {
                return m5315b();
            }
            bw2 bw2VarM1359a = bw2.m1359a(context);
            if (bw2VarM1359a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return m5317f(context, bw2VarM1359a);
        }
    }

    /* JADX INFO: renamed from: f */
    public static iv2 m5317f(Context context, bw2 bw2Var) {
        iv2 iv2Var;
        AtomicReference atomicReference = gv2.f11846a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = gv2.f11846a;
            if (atomicReference2.get() == null) {
                gv2 gv2Var = new gv2();
                do {
                    if (atomicReference2.compareAndSet(null, gv2Var)) {
                        li0.m6823a(application);
                        li0 li0Var = li0.f19781m;
                        li0Var.getClass();
                        synchronized (li0Var) {
                            li0Var.f19784k.add(gv2Var);
                        }
                        break;
                    }
                } while (atomicReference2.get() == null);
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f15251j) {
            n00 n00Var = f15252k;
            tt4.m10389o("FirebaseApp name [DEFAULT] already exists!", !n00Var.containsKey("[DEFAULT]"));
            tt4.m10388n(context, "Application context cannot be null.");
            iv2Var = new iv2(context, "[DEFAULT]", bw2Var);
            n00Var.put("[DEFAULT]", iv2Var);
        }
        iv2Var.m5320d();
        return iv2Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m5318a() {
        tt4.m10389o("FirebaseApp was deleted", !this.f15258f.get());
    }

    /* JADX INFO: renamed from: c */
    public final String m5319c() {
        StringBuilder sb = new StringBuilder();
        m5318a();
        sb.append(ds7.m2505x(this.f15254b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        m5318a();
        sb.append(ds7.m2505x(this.f15255c.f3331b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public final void m5320d() {
        HashMap map;
        if (!((UserManager) this.f15253a.getSystemService(UserManager.class)).isUserUnlocked()) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            m5318a();
            sb.append(this.f15254b);
            Log.i("FirebaseApp", sb.toString());
            Context context = this.f15253a;
            AtomicReference atomicReference = hv2.f13370b;
            if (atomicReference.get() == null) {
                hv2 hv2Var = new hv2(context);
                while (!atomicReference.compareAndSet(null, hv2Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(hv2Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        m5318a();
        sb2.append(this.f15254b);
        Log.i("FirebaseApp", sb2.toString());
        xg1 xg1Var = this.f15256d;
        m5318a();
        boolean zEquals = "[DEFAULT]".equals(this.f15254b);
        AtomicReference atomicReference2 = (AtomicReference) xg1Var.f40268o;
        Boolean boolValueOf = Boolean.valueOf(zEquals);
        while (!atomicReference2.compareAndSet(null, boolValueOf)) {
            if (atomicReference2.get() != null) {
                ((s02) this.f15260h.get()).m9485b();
            }
        }
        synchronized (xg1Var) {
            map = new HashMap((HashMap) xg1Var.f40263j);
        }
        xg1Var.m12131j(map, zEquals);
        ((s02) this.f15260h.get()).m9485b();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof iv2)) {
            return false;
        }
        iv2 iv2Var = (iv2) obj;
        iv2Var.m5318a();
        return this.f15254b.equals(iv2Var.f15254b);
    }

    public final int hashCode() {
        return this.f15254b.hashCode();
    }

    public final String toString() {
        ep3 ep3Var = new ep3(this);
        ep3Var.m3121k(this.f15254b, "name");
        ep3Var.m3121k(this.f15255c, "options");
        return ep3Var.toString();
    }
}
