package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.AttributionSource;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p000.b2a;
import p000.d2a;
import p000.dc1;
import p000.ec3;
import p000.f2a;
import p000.fc3;
import p000.fr2;
import p000.g0a;
import p000.gc3;
import p000.gv0;
import p000.h0a;
import p000.hc3;
import p000.j3a;
import p000.j90;
import p000.jl9;
import p000.jq7;
import p000.js7;
import p000.kt2;
import p000.la3;
import p000.o3a;
import p000.ok1;
import p000.rg2;
import p000.rp3;
import p000.s0a;
import p000.sp3;
import p000.t3a;
import p000.tp3;
import p000.tt4;
import p000.up3;
import p000.x1a;
import p000.x3a;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.a */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0102a {

    /* JADX INFO: renamed from: y */
    public static final kt2[] f4805y = new kt2[0];

    /* JADX INFO: renamed from: a */
    public volatile String f4806a;

    /* JADX INFO: renamed from: b */
    public js7 f4807b;

    /* JADX INFO: renamed from: c */
    public final Context f4808c;

    /* JADX INFO: renamed from: d */
    public final t3a f4809d;

    /* JADX INFO: renamed from: e */
    public final s0a f4810e;

    /* JADX INFO: renamed from: f */
    public final Object f4811f;

    /* JADX INFO: renamed from: g */
    public final Object f4812g;

    /* JADX INFO: renamed from: h */
    public h0a f4813h;

    /* JADX INFO: renamed from: i */
    public gv0 f4814i;

    /* JADX INFO: renamed from: j */
    public IInterface f4815j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f4816k;

    /* JADX INFO: renamed from: l */
    public b2a f4817l;

    /* JADX INFO: renamed from: m */
    public byte f4818m;

    /* JADX INFO: renamed from: n */
    public final rg2 f4819n;

    /* JADX INFO: renamed from: o */
    public final jl9 f4820o;

    /* JADX INFO: renamed from: p */
    public final short f4821p;

    /* JADX INFO: renamed from: q */
    public final String f4822q;

    /* JADX INFO: renamed from: r */
    public volatile String f4823r;

    /* JADX INFO: renamed from: s */
    public volatile j90 f4824s;

    /* JADX INFO: renamed from: t */
    public ok1 f4825t;

    /* JADX INFO: renamed from: u */
    public boolean f4826u;

    /* JADX INFO: renamed from: v */
    public volatile j3a f4827v;

    /* JADX INFO: renamed from: w */
    public final AtomicInteger f4828w;

    /* JADX INFO: renamed from: x */
    public final Set f4829x;

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC0102a(Context context, Looper looper, int i, dc1 dc1Var, gc3 gc3Var, hc3 hc3Var) {
        t3a t3aVar;
        synchronized (t3a.f33313g) {
            t3aVar = t3a.f33314h;
            if (t3aVar == null) {
                t3aVar = new t3a(context.getApplicationContext(), context.getMainLooper());
                t3a.f33314h = t3aVar;
            }
        }
        Object obj = ec3.f7503c;
        tt4.m10387m(gc3Var);
        tt4.m10387m(hc3Var);
        rg2 rg2Var = new rg2(gc3Var, (byte) 27);
        jl9 jl9Var = new jl9(hc3Var, (byte) 27);
        String str = (String) dc1Var.f5826l;
        this.f4806a = null;
        this.f4811f = new Object();
        this.f4812g = new Object();
        this.f4816k = new ArrayList();
        this.f4818m = (byte) 1;
        this.f4825t = null;
        this.f4826u = false;
        this.f4827v = null;
        this.f4828w = new AtomicInteger(0);
        tt4.m10388n(context, "Context must not be null");
        this.f4808c = context;
        tt4.m10388n(looper, "Looper must not be null");
        this.f4809d = t3aVar;
        this.f4810e = new s0a(this, looper);
        this.f4821p = i;
        this.f4819n = rg2Var;
        this.f4820o = jl9Var;
        this.f4822q = str;
        Set set = (Set) dc1Var.f5824j;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                fr2.m3619r("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.f4829x = set;
    }

    /* JADX INFO: renamed from: a */
    public IInterface mo1375a(IBinder iBinder) {
        iBinder.getClass();
        int i = tp3.f34484e;
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
        return iInterfaceQueryLocalInterface instanceof up3 ? (up3) iInterfaceQueryLocalInterface : new sp3(iBinder);
    }

    /* JADX INFO: renamed from: b */
    public final void m1942b() {
        this.f4828w.incrementAndGet();
        ArrayList arrayList = this.f4816k;
        synchronized (arrayList) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                g0a g0aVar = (g0a) arrayList.get(i);
                synchronized (g0aVar) {
                    try {
                        g0aVar.f10330a = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            arrayList.clear();
        }
        synchronized (this.f4812g) {
            this.f4813h = null;
        }
        m1952q(1, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m1943c(String str) {
        this.f4806a = str;
        m1942b();
    }

    /* JADX INFO: renamed from: d */
    public kt2[] mo1376d() {
        return f4805y;
    }

    /* JADX INFO: renamed from: e */
    public Bundle mo1944e() {
        return new Bundle();
    }

    /* JADX INFO: renamed from: f */
    public int mo1377f() {
        return 17895000;
    }

    /* JADX INFO: renamed from: g */
    public final void m1945g(rp3 rp3Var, Set set) {
        AttributionSource attributionSource;
        Bundle bundleMo1944e = mo1944e();
        String attributionTag = (Build.VERSION.SDK_INT < 31 || this.f4824s == null || (attributionSource = this.f4824s.f15910a) == null || attributionSource.getAttributionTag() == null) ? this.f4823r : attributionSource.getAttributionTag();
        String str = attributionTag;
        short s = this.f4821p;
        int i = fc3.f9188a;
        Scope[] scopeArr = la3.f19442w;
        Bundle bundle = new Bundle();
        kt2[] kt2VarArr = la3.f19443x;
        la3 la3Var = new la3(6, s, i, null, null, scopeArr, bundle, null, kt2VarArr, kt2VarArr, true, 0, false, str);
        la3Var.f19447l = this.f4808c.getPackageName();
        la3Var.f19450o = bundleMo1944e;
        if (set != null) {
            la3Var.f19449n = (Scope[]) set.toArray(new Scope[0]);
        }
        if (mo1949n()) {
            la3Var.f19451p = new Account("<<default account>>", "com.google");
            if (rp3Var != null) {
                la3Var.f19448m = ((x3a) rp3Var).f39688d;
            }
        }
        la3Var.f19452q = f4805y;
        la3Var.f19453r = mo1376d();
        if (mo1950o()) {
            la3Var.f19456u = true;
        }
        try {
            synchronized (this.f4812g) {
                h0a h0aVar = this.f4813h;
                if (h0aVar != null) {
                    h0aVar.m4346k(new x1a(this, this.f4828w.get()), la3Var);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i2 = this.f4828w.get();
            s0a s0aVar = this.f4810e;
            s0aVar.sendMessage(s0aVar.obtainMessage(6, i2, 3));
        } catch (RemoteException e2) {
            e = e2;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i3 = this.f4828w.get();
            d2a d2aVar = new d2a(this, 8, null, null);
            s0a s0aVar2 = this.f4810e;
            s0aVar2.sendMessage(s0aVar2.obtainMessage(1, i3, -1, d2aVar));
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            e = e4;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i4 = this.f4828w.get();
            d2a d2aVar2 = new d2a(this, 8, null, null);
            s0a s0aVar3 = this.f4810e;
            s0aVar3.sendMessage(s0aVar3.obtainMessage(1, i4, -1, d2aVar2));
        }
    }

    /* JADX INFO: renamed from: h */
    public final IInterface m1946h() {
        IInterface iInterface;
        synchronized (this.f4811f) {
            if (this.f4818m == 5) {
                throw new DeadObjectException();
            }
            if (!m1947l()) {
                throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
            }
            iInterface = this.f4815j;
            tt4.m10388n(iInterface, "Client is connected but service is null");
        }
        return iInterface;
    }

    /* JADX INFO: renamed from: i */
    public String mo1378i() {
        return "com.google.android.gms.identitycredentials.internal.IIdentityCredentialService";
    }

    /* JADX INFO: renamed from: j */
    public String mo1379j() {
        return "com.google.android.gms.identitycredentials.service.START";
    }

    /* JADX INFO: renamed from: k */
    public boolean mo1380k() {
        return mo1377f() >= 211700000;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m1947l() {
        boolean z;
        synchronized (this.f4811f) {
            z = this.f4818m == 4;
        }
        return z;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m1948m() {
        boolean z;
        synchronized (this.f4811f) {
            byte b = this.f4818m;
            z = true;
            if (b != 2 && b != 3) {
                z = false;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: n */
    public boolean mo1949n() {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public boolean mo1950o() {
        return this instanceof jq7;
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean m1951p(int i, int i2, IInterface iInterface) {
        synchronized (this.f4811f) {
            if (this.f4818m != i) {
                return false;
            }
            m1952q(i2, iInterface);
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public final void m1952q(int i, IInterface iInterface) {
        js7 js7Var;
        tt4.m10383i((i == 4) == (iInterface != null));
        synchronized (this.f4811f) {
            this.f4818m = i;
            this.f4815j = iInterface;
            Bundle bundle = null;
            if (i == 1) {
                b2a b2aVar = this.f4817l;
                if (b2aVar != null) {
                    t3a t3aVar = this.f4809d;
                    String str = this.f4807b.f16745a;
                    tt4.m10387m(str);
                    this.f4807b.getClass();
                    if (this.f4822q == null) {
                        this.f4808c.getClass();
                    }
                    t3aVar.m10057b(str, b2aVar, this.f4807b.f16746b);
                    this.f4817l = null;
                }
            } else if (i == 2 || i == 3) {
                b2a b2aVar2 = this.f4817l;
                if (b2aVar2 != null && (js7Var = this.f4807b) != null) {
                    String str2 = js7Var.f16745a;
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 92);
                    sb.append("Calling connect() while still connected, missing disconnect() for ");
                    sb.append(str2);
                    sb.append(" on com.google.android.gms");
                    Log.e("GmsClient", sb.toString());
                    t3a t3aVar2 = this.f4809d;
                    String str3 = this.f4807b.f16745a;
                    tt4.m10387m(str3);
                    this.f4807b.getClass();
                    if (this.f4822q == null) {
                        this.f4808c.getClass();
                    }
                    t3aVar2.m10057b(str3, b2aVar2, this.f4807b.f16746b);
                    this.f4828w.incrementAndGet();
                }
                b2a b2aVar3 = new b2a(this, this.f4828w.get());
                this.f4817l = b2aVar3;
                String strMo1379j = mo1379j();
                boolean zMo1380k = mo1380k();
                this.f4807b = new js7(strMo1379j, zMo1380k);
                if (zMo1380k && mo1377f() < 17895000) {
                    throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f4807b.f16745a)));
                }
                t3a t3aVar3 = this.f4809d;
                String str4 = this.f4807b.f16745a;
                tt4.m10387m(str4);
                this.f4807b.getClass();
                String name = this.f4822q;
                if (name == null) {
                    name = this.f4808c.getClass().getName();
                }
                ok1 ok1VarM10056a = t3aVar3.m10056a(new o3a(str4, this.f4807b.f16746b), b2aVar3, name);
                if (!(ok1VarM10056a.f25698j == 0)) {
                    String str5 = this.f4807b.f16745a;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 56);
                    sb2.append("unable to connect to service: ");
                    sb2.append(str5);
                    sb2.append(" on com.google.android.gms");
                    Log.w("GmsClient", sb2.toString());
                    int i2 = ok1VarM10056a.f25698j;
                    if (i2 == -1) {
                        i2 = 16;
                    }
                    if (ok1VarM10056a.f25699k != null) {
                        bundle = new Bundle();
                        bundle.putParcelable("pendingIntent", ok1VarM10056a.f25699k);
                    }
                    int i3 = this.f4828w.get();
                    f2a f2aVar = new f2a(this, i2, bundle);
                    s0a s0aVar = this.f4810e;
                    s0aVar.sendMessage(s0aVar.obtainMessage(7, i3, -1, f2aVar));
                }
            } else if (i == 4) {
                tt4.m10387m(iInterface);
                System.currentTimeMillis();
            }
        }
    }
}
