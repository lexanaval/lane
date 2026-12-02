package p000;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.view.Surface;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rg1 implements qg1, yr5, xr5, p35, xp4, z35, tl1, n85, t98, on1, do8, qp8 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f30428i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f30429j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f30430k;

    public /* synthetic */ rg1(d65 d65Var, String str) {
        this.f30428i = (byte) 19;
        this.f30430k = d65Var;
        this.f30429j = str;
    }

    @Override // p000.z35
    /* JADX INFO: renamed from: a */
    public final void mo2860a(r35 r35Var) {
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.f30428i;
        Object obj = this.f30430k;
        Object obj2 = this.f30429j;
        switch (b) {
            case 10:
                r35Var.m9182x((de6) obj2, (be6) obj);
                break;
            default:
                x58 x58Var = (x58) obj2;
                xb6 xb6Var = (xb6) obj;
                l25 l25Var = r35Var.f29892a;
                if (r35Var.m9178p()) {
                    boolean zEquals = Objects.equals(r35Var.f29914w, xb6Var);
                    boolean zEquals2 = Objects.equals(r35Var.f29913v, x58Var);
                    if (!zEquals || !zEquals2) {
                        r35Var.f29913v = x58Var;
                        if (zEquals) {
                            z = false;
                        } else {
                            r35Var.f29914w = xb6Var;
                            xb6 xb6Var2 = r35Var.f29916y;
                            xb6 xb6VarM9167c = r35Var.m9167c(xb6Var, r35Var.f29915x);
                            r35Var.f29916y = xb6VarM9167c;
                            z = !xb6VarM9167c.equals(xb6Var2);
                        }
                        if (!zEquals2 || z) {
                            fl7 fl7Var = r35Var.f29911t;
                            fl7 fl7Var2 = r35Var.f29912u;
                            fl7 fl7VarM9147E = r35.m9147E(r35Var.f29910s, r35Var.f29909r, x58Var, r35Var.f29916y, r35Var.f29891H);
                            r35Var.f29911t = fl7VarM9147E;
                            r35Var.f29912u = r35.m9146D(fl7VarM9147E, r35Var.f29909r, r35Var.f29891H, x58Var, r35Var.f29916y, r35Var.m9177o());
                            z2 = !r35Var.f29911t.equals(fl7Var);
                            z3 = !r35Var.f29912u.equals(fl7Var2);
                        } else {
                            z2 = false;
                            z3 = false;
                        }
                        if (z) {
                            aq4 aq4Var = r35Var.f29900i;
                            aq4Var.m541c(13, new r25(r35Var, (byte) 1));
                            aq4Var.m540b();
                        }
                        if (!zEquals2) {
                            l25Var.getClass();
                            du4.m2560t(Looper.myLooper() == l25Var.f18998m.getLooper());
                            f55 f55Var = l25Var.f18997l;
                            f55Var.f8845a.m7822l(f55Var.f8846b, false);
                        }
                        if (z3) {
                            l25Var.getClass();
                            du4.m2560t(Looper.myLooper() == l25Var.f18998m.getLooper());
                            l25Var.f18997l.getClass();
                        }
                        if (z2) {
                            l25Var.getClass();
                            du4.m2560t(Looper.myLooper() == l25Var.f18998m.getLooper());
                            l25Var.f18997l.m3310J();
                        }
                    }
                }
                break;
        }
    }

    @Override // p000.tl1
    public final void accept(Object obj) {
        byte b = this.f30428i;
        Object obj2 = this.f30430k;
        q85 q85Var = (q85) this.f30429j;
        switch (b) {
            case 13:
                i69 i69Var = (i69) obj2;
                kh6 kh6Var = (kh6) obj;
                os3 os3Var = i69Var.f13898H;
                if (!os3Var.isEmpty()) {
                    h69 h69VarM4890a = i69Var.m4890a();
                    h69VarM4890a.f12259H.clear();
                    kc9 it = os3Var.values().iterator();
                    while (it.hasNext()) {
                        e69 e69Var = (e69) it.next();
                        v39 v39Var = e69Var.f7227a;
                        v39 v39Var2 = (v39) q85Var.f28503g.f7956p.get(v39Var.f36511b);
                        if (v39Var2 == null || v39Var.f36510a != v39Var2.f36510a) {
                            h69VarM4890a.f12259H.put(v39Var, e69Var);
                        } else {
                            e69 e69Var2 = new e69(v39Var2, e69Var.f7228b);
                            h69VarM4890a.f12259H.put(e69Var2.f7227a, e69Var2);
                        }
                    }
                    i69Var = new i69(h69VarM4890a);
                }
                kh6Var.mo1024G(i69Var);
                break;
            case 14:
                Surface surface = (Surface) obj2;
                kh6 kh6Var2 = (kh6) obj;
                ((n65) q85Var.f28500d.get()).getClass();
                if (surface != null) {
                    o85 o85Var = new o85(surface);
                    q85Var.f28511o = o85Var;
                    kh6Var2.mo1078m(o85Var);
                } else {
                    kh6Var2.mo1078m(null);
                    q85Var.f28511o = null;
                }
                break;
            default:
                o55 o55Var = (o55) obj2;
                n65 n65Var = (n65) q85Var.f28500d.get();
                if (n65Var != null && !n65Var.m7434l()) {
                    n65Var.m7431i(o55Var, false);
                    break;
                }
                break;
        }
    }

    @Override // p000.p35
    /* JADX INFO: renamed from: b */
    public final void mo92b(dq3 dq3Var, int i) {
        byte b = this.f30428i;
        Object obj = this.f30430k;
        r35 r35Var = (r35) this.f30429j;
        switch (b) {
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                dq3Var.mo1270e0(r35Var.f29894c, i, (Surface) obj);
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                dq3Var.mo1285n0(r35Var.f29894c, i, ((w45) obj).m11337b(r35Var.m9177o()));
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                dq3Var.mo1302x(r35Var.f29894c, i, ((i69) obj).m4891c());
                break;
            default:
                x86 x86Var = (x86) obj;
                a45 a45Var = r35Var.f29894c;
                Bundle bundle = new Bundle();
                bundle.putFloat(x86.f39957d, x86Var.f39959a);
                bundle.putFloat(x86.f39958e, x86Var.f39960b);
                dq3Var.mo1279j0(a45Var, i, bundle);
                break;
        }
    }

    @Override // p000.xp4
    /* JADX INFO: renamed from: c */
    public final void mo843c(Object obj) {
        ((zb6) obj).mo1469l(((Integer) this.f30430k).intValue(), (s45) this.f30429j);
    }

    @Override // p000.t98
    /* JADX INFO: renamed from: d */
    public final boolean mo1148d() {
        rv6 rv6Var = (rv6) this.f30429j;
        gh0 gh0Var = (gh0) this.f30430k;
        boolean z = rv6Var.f31216q;
        if (z) {
            return z;
        }
        rv6Var.m9436h();
        long jM4090a = gh0.m4090a(rv6Var.f31214o, gh0Var.f11096a);
        gh0Var.f11096a = jM4090a;
        boolean z2 = !rv6Var.m9435g(rv6Var.f31213n, jM4090a + gh0Var.f11097b);
        rv6Var.f31216q = z2;
        return z2;
    }

    @Override // p000.xr5
    /* JADX INFO: renamed from: e */
    public final void mo2695e(z3a z3aVar) {
        ((FirebaseMessagingService) this.f30429j).m1969a((Intent) this.f30430k);
    }

    @Override // p000.qg1
    /* JADX INFO: renamed from: f */
    public final Object mo1149f(dc1 dc1Var) {
        byte b = this.f30428i;
        Object obj = this.f30430k;
        String str = (String) this.f30429j;
        switch (b) {
            case 0:
                zf1 zf1Var = (zf1) obj;
                try {
                    Trace.beginSection(str);
                    return zf1Var.f43281f.mo1149f(dc1Var);
                } finally {
                    Trace.endSection();
                }
            default:
                Context context = (Context) dc1Var.mo2304a(Context.class);
                byte b2 = ((bf2) obj).f2579i;
                String strValueOf = "";
                switch (b2) {
                    case 9:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo != null) {
                            strValueOf = String.valueOf(applicationInfo.targetSdkVersion);
                        }
                        break;
                    case 10:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 != null) {
                            strValueOf = String.valueOf(applicationInfo2.minSdkVersion);
                        }
                        break;
                    case 11:
                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            strValueOf = "tv";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                            strValueOf = "watch";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            strValueOf = "auto";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                            strValueOf = "embedded";
                        }
                        break;
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        if (installerPackageName != null) {
                            strValueOf = FirebaseCommonRegistrar.m1953a(installerPackageName);
                        }
                        break;
                }
                return new rf0(str, strValueOf);
        }
    }

    @Override // p000.do8
    public final Object get() {
        xh5 xh5Var = (xh5) this.f30429j;
        pa8 pa8Var = (pa8) this.f30430k;
        oa8 oa8VarM8345a = pa8Var.m8345a();
        oa8VarM8345a.f25101d = (byte) 1;
        oa8VarM8345a.f25096I = na8.f23488f;
        oa8VarM8345a.f25094G = new z75(xh5.m12149K1(pa8Var.f27017C.get(), pa8Var, (jz8) xh5Var.f15247i));
        oa8VarM8345a.f25095H = pa8Var.f27018D;
        oa8VarM8345a.f25104g = false;
        return new pa8(oa8VarM8345a);
    }

    @Override // p000.qp8
    /* JADX INFO: renamed from: i */
    public final Object mo2735i() {
        byte b = this.f30428i;
        Object obj = this.f30430k;
        sf0 sf0Var = (sf0) this.f30429j;
        switch (b) {
            case 22:
                ArrayList arrayList = (ArrayList) obj;
                pu7 pu7Var = (pu7) sf0Var.f32192c;
                pu7Var.getClass();
                if (arrayList.iterator().hasNext()) {
                    pu7Var.m8504f().compileStatement("DELETE FROM events WHERE _id in ".concat(pu7.m8502t(arrayList))).execute();
                }
                break;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((pu7) sf0Var.f32198i).m8507l(((Integer) entry.getValue()).intValue(), lt4.f20376o, (String) entry.getKey());
                }
                break;
        }
        return null;
    }

    @Override // p000.on1
    /* JADX INFO: renamed from: j */
    public final Object mo127j(z3a z3aVar) {
        d65 d65Var = (d65) this.f30430k;
        String str = (String) this.f30429j;
        synchronized (d65Var) {
            ((n00) d65Var.f5581k).remove(str);
        }
        return z3aVar;
    }

    @Override // p000.n85
    /* JADX INFO: renamed from: k */
    public final Object mo955k(final n65 n65Var, final o55 o55Var, int i) {
        byte b = this.f30428i;
        Object obj = this.f30430k;
        n85 n85Var = (n85) this.f30429j;
        switch (b) {
            case 16:
                final b85 b85Var = (b85) obj;
                if (n65Var.m7434l()) {
                    return AbstractC0021ak.m351t(new b68(-100));
                }
                final byte b2 = 0;
                return fh9.m3534i((up4) n85Var.mo955k(n65Var, o55Var, i), new z70() { // from class: f85
                    @Override // p000.z70
                    public final up4 apply(Object obj2) {
                        byte b3 = b2;
                        Object obj3 = b85Var;
                        switch (b3) {
                            case 0:
                                n65 n65Var2 = n65Var;
                                Handler handler = n65Var2.f23349l;
                                RunnableC0172ek runnableC0172ek = new RunnableC0172ek(n65Var2, o55Var, new RunnableC0065bo(n65Var2, (b85) obj3, (p55) obj2, (byte) 9));
                                b68 b68Var = new b68(0);
                                String str = fh9.f9454a;
                                r68 r68Var = new r68();
                                fh9.m3531f(handler, new RunnableC0065bo(r68Var, runnableC0172ek, b68Var, (byte) 11));
                                return r68Var;
                            default:
                                List list = (List) obj2;
                                n65 n65Var3 = n65Var;
                                Handler handler2 = n65Var3.f23349l;
                                o55 o55Var2 = o55Var;
                                RunnableC0172ek runnableC0172ek2 = new RunnableC0172ek(n65Var3, o55Var2, new z45(n65Var3, (l85) obj3, o55Var2, list, (byte) 7));
                                b68 b68Var2 = new b68(0);
                                String str2 = fh9.f9454a;
                                r68 r68Var2 = new r68();
                                fh9.m3531f(handler2, new RunnableC0065bo(r68Var2, runnableC0172ek2, b68Var2, (byte) 11));
                                return r68Var2;
                        }
                    }
                });
            default:
                final l85 l85Var = (l85) obj;
                if (n65Var.m7434l()) {
                    return AbstractC0021ak.m351t(new b68(-100));
                }
                final byte b3 = 1;
                return fh9.m3534i((up4) n85Var.mo955k(n65Var, o55Var, i), new z70() { // from class: f85
                    @Override // p000.z70
                    public final up4 apply(Object obj2) {
                        byte b4 = b3;
                        Object obj3 = l85Var;
                        switch (b4) {
                            case 0:
                                n65 n65Var2 = n65Var;
                                Handler handler = n65Var2.f23349l;
                                RunnableC0172ek runnableC0172ek = new RunnableC0172ek(n65Var2, o55Var, new RunnableC0065bo(n65Var2, (b85) obj3, (p55) obj2, (byte) 9));
                                b68 b68Var = new b68(0);
                                String str = fh9.f9454a;
                                r68 r68Var = new r68();
                                fh9.m3531f(handler, new RunnableC0065bo(r68Var, runnableC0172ek, b68Var, (byte) 11));
                                return r68Var;
                            default:
                                List list = (List) obj2;
                                n65 n65Var3 = n65Var;
                                Handler handler2 = n65Var3.f23349l;
                                o55 o55Var2 = o55Var;
                                RunnableC0172ek runnableC0172ek2 = new RunnableC0172ek(n65Var3, o55Var2, new z45(n65Var3, (l85) obj3, o55Var2, list, (byte) 7));
                                b68 b68Var2 = new b68(0);
                                String str2 = fh9.f9454a;
                                r68 r68Var2 = new r68();
                                fh9.m3531f(handler2, new RunnableC0065bo(r68Var2, runnableC0172ek2, b68Var2, (byte) 11));
                                return r68Var2;
                        }
                    }
                });
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f5  */
    @Override // p000.yr5
    /* JADX INFO: renamed from: p */
    public final void mo1647p(Exception exc) {
        fa3 ba3Var;
        fa3 ba3Var2;
        byte b = this.f30428i;
        Object obj = this.f30430k;
        Object obj2 = this.f30429j;
        switch (b) {
            case 1:
                qr1 qr1Var = (qr1) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                String str = ((exc instanceof C0442lw) && rr1.f31051a.contains(Integer.valueOf(((C0442lw) exc).f20456i.f4791i))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                String str2 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int iHashCode = str.hashCode();
                if (iHashCode != -1567968963) {
                    if (iHashCode != -154594663) {
                        if (iHashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                            ba3Var = new ea3(str2, (byte) 4);
                        } else {
                            ba3Var = new ea3(str2, (byte) 3);
                        }
                    } else if (str.equals("GET_INTERRUPTED")) {
                        ba3Var = new ea3(str2, (byte) 1);
                    } else {
                        ba3Var = new ea3(str2, (byte) 3);
                    }
                } else if (str.equals("GET_CANCELED_TAG")) {
                    ba3Var = new ba3(str2);
                } else {
                    ba3Var = new ea3(str2, (byte) 3);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!as1.m580a(cancellationSignal)) {
                    qr1Var.m8877d().execute(new or1(qr1Var, ba3Var, (byte) 0));
                }
                break;
            default:
                vr1 vr1Var = (vr1) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                String str3 = ((exc instanceof C0442lw) && rr1.f31051a.contains(Integer.valueOf(((C0442lw) exc).f20456i.f4791i))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                String str4 = "During get sign-in intent, failure response from one tap: " + exc.getMessage();
                int iHashCode2 = str3.hashCode();
                if (iHashCode2 != -1567968963) {
                    if (iHashCode2 != -154594663) {
                        if (iHashCode2 == 1996705159 && str3.equals("GET_NO_CREDENTIALS")) {
                            ba3Var2 = new ea3(str4, (byte) 4);
                        } else {
                            ba3Var2 = new ea3(str4, (byte) 3);
                        }
                    } else if (str3.equals("GET_INTERRUPTED")) {
                        ba3Var2 = new ea3(str4, (byte) 1);
                    } else {
                        ba3Var2 = new ea3(str4, (byte) 3);
                    }
                } else if (str3.equals("GET_CANCELED_TAG")) {
                    ba3Var2 = new ba3(str4);
                } else {
                    ba3Var2 = new ea3(str4, (byte) 3);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!as1.m580a(cancellationSignal2)) {
                    vr1Var.m11099d().execute(new ur1(vr1Var, ba3Var2, (byte) 0));
                }
                break;
        }
    }

    public /* synthetic */ rg1(Object obj, Object obj2, byte b) {
        this.f30428i = b;
        this.f30429j = obj;
        this.f30430k = obj2;
    }
}
