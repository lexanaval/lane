package p000;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC0102a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fy9 implements gc3, hc3 {

    /* JADX INFO: renamed from: e */
    public final AbstractC0102a f10241e;

    /* JADX INFO: renamed from: f */
    public final C0590pw f10242f;

    /* JADX INFO: renamed from: g */
    public final gm9 f10243g;

    /* JADX INFO: renamed from: j */
    public final int f10246j;

    /* JADX INFO: renamed from: k */
    public final ny9 f10247k;

    /* JADX INFO: renamed from: l */
    public boolean f10248l;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ic3 f10252p;

    /* JADX INFO: renamed from: d */
    public final LinkedList f10240d = new LinkedList();

    /* JADX INFO: renamed from: h */
    public final HashSet f10244h = new HashSet();

    /* JADX INFO: renamed from: i */
    public final HashMap f10245i = new HashMap();

    /* JADX INFO: renamed from: m */
    public final ArrayList f10249m = new ArrayList();

    /* JADX INFO: renamed from: n */
    public ok1 f10250n = null;

    /* JADX INFO: renamed from: o */
    public int f10251o = 0;

    public fy9(ic3 ic3Var, dc3 dc3Var) {
        this.f10252p = ic3Var;
        Looper looper = ic3Var.f14280m.getLooper();
        oa1 oa1VarM2329a = dc3Var.m2329a();
        dc1 dc1Var = new dc1((String) oa1VarM2329a.f25077k, (String) oa1VarM2329a.f25078l, (p00) oa1VarM2329a.f25076j);
        AbstractC0102a abstractC0102aM6479h = ((l14) dc3Var.f5835d.f8166j).m6479h(dc3Var.f5832a, looper, dc1Var, dc3Var.f5836e, this, this);
        j90 j90Var = dc3Var.f5834c;
        if (j90Var == null || !(abstractC0102aM6479h instanceof AbstractC0102a)) {
            String str = dc3Var.f5833b;
            if (str != null && (abstractC0102aM6479h instanceof AbstractC0102a)) {
                abstractC0102aM6479h.f4823r = str;
            }
        } else {
            abstractC0102aM6479h.f4824s = j90Var;
        }
        this.f10241e = abstractC0102aM6479h;
        this.f10242f = dc3Var.f5837f;
        this.f10243g = new gm9((byte) 1);
        this.f10246j = dc3Var.f5839h;
        if (!abstractC0102aM6479h.mo1949n()) {
            this.f10247k = null;
            return;
        }
        Context context = ic3Var.f14272e;
        gz9 gz9Var = ic3Var.f14280m;
        oa1 oa1VarM2329a2 = dc3Var.m2329a();
        this.f10247k = new ny9(context, gz9Var, new dc1((String) oa1VarM2329a2.f25077k, (String) oa1VarM2329a2.f25078l, (p00) oa1VarM2329a2.f25076j));
    }

    @Override // p000.gc3
    /* JADX INFO: renamed from: P */
    public final void mo3842P(int i) {
        ic3 ic3Var = this.f10252p;
        if (Looper.myLooper() == ic3Var.f14280m.getLooper()) {
            m3845b(i);
        } else {
            ic3Var.f14280m.post(new ey9(this, i));
        }
    }

    @Override // p000.gc3
    /* JADX INFO: renamed from: R */
    public final void mo3843R() {
        ic3 ic3Var = this.f10252p;
        if (Looper.myLooper() == ic3Var.f14280m.getLooper()) {
            m3844a();
        } else {
            ic3Var.f14280m.post(new RunnableC0318ij(this, (byte) 11));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3844a() {
        ic3 ic3Var = this.f10252p;
        tt4.m10384j(ic3Var.f14280m);
        this.f10250n = null;
        m3852i(ok1.f25696n);
        if (this.f10248l) {
            gz9 gz9Var = ic3Var.f14280m;
            C0590pw c0590pw = this.f10242f;
            gz9Var.removeMessages(11, c0590pw);
            ic3Var.f14280m.removeMessages(9, c0590pw);
            this.f10248l = false;
        }
        Iterator it = this.f10245i.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            px7.m8567c();
        } else {
            m3847d();
            m3851h();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3845b(int i) {
        tt4.m10384j(this.f10252p.f14280m);
        this.f10250n = null;
        this.f10248l = true;
        String str = this.f10241e.f4806a;
        gm9 gm9Var = this.f10243g;
        gm9Var.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        gm9Var.m4159a(true, new Status(20, sb.toString(), null, null));
        C0590pw c0590pw = this.f10242f;
        ic3 ic3Var = this.f10252p;
        gz9 gz9Var = ic3Var.f14280m;
        gz9Var.sendMessageDelayed(Message.obtain(gz9Var, 9, c0590pw), 5000L);
        gz9 gz9Var2 = ic3Var.f14280m;
        gz9Var2.sendMessageDelayed(Message.obtain(gz9Var2, 11, c0590pw), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) ic3Var.f14274g.f10284i;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        Iterator it = this.f10245i.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            px7.m8567c();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3846c(ok1 ok1Var) {
        synchronized (ic3.f14266q) {
            this.f10252p.getClass();
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m3847d() {
        LinkedList linkedList = this.f10240d;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zy9 zy9Var = (zy9) arrayList.get(i);
            if (!this.f10241e.m1947l()) {
                return;
            }
            if (m3848e(zy9Var)) {
                linkedList.remove(zy9Var);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3848e(zy9 zy9Var) {
        if (!(zy9Var instanceof ky9)) {
            gm9 gm9Var = this.f10243g;
            AbstractC0102a abstractC0102a = this.f10241e;
            zy9Var.mo9452c(gm9Var, abstractC0102a.mo1949n());
            try {
                zy9Var.mo9453d(this);
                return true;
            } catch (DeadObjectException unused) {
                mo3842P(1);
                abstractC0102a.m1943c("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        ky9 ky9Var = (ky9) zy9Var;
        kt2[] kt2VarArrMo6426f = ky9Var.mo6426f(this);
        kt2 kt2Var = null;
        if (kt2VarArrMo6426f != null && kt2VarArrMo6426f.length != 0) {
            j3a j3aVar = this.f10241e.f4827v;
            kt2[] kt2VarArr = j3aVar == null ? null : j3aVar.f15665j;
            if (kt2VarArr == null) {
                kt2VarArr = new kt2[0];
            }
            n00 n00Var = new n00(kt2VarArr.length);
            for (kt2 kt2Var2 : kt2VarArr) {
                n00Var.put(kt2Var2.f18563i, Long.valueOf(kt2Var2.m6387b()));
            }
            for (kt2 kt2Var3 : kt2VarArrMo6426f) {
                Long l = (Long) n00Var.get(kt2Var3.f18563i);
                if (l == null || l.longValue() < kt2Var3.m6387b()) {
                    kt2Var = kt2Var3;
                    break;
                }
            }
        }
        if (kt2Var == null) {
            gm9 gm9Var2 = this.f10243g;
            AbstractC0102a abstractC0102a2 = this.f10241e;
            zy9Var.mo9452c(gm9Var2, abstractC0102a2.mo1949n());
            try {
                zy9Var.mo9453d(this);
                return true;
            } catch (DeadObjectException unused2) {
                mo3842P(1);
                abstractC0102a2.m1943c("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.f10241e.getClass().getName();
        String str = kt2Var.f18563i;
        long jM6387b = kt2Var.m6387b();
        StringBuilder sb = new StringBuilder(name.length() + 53 + String.valueOf(str).length() + 2 + String.valueOf(jM6387b).length() + 2);
        ml1.m7235w(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(jM6387b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        ic3 ic3Var = this.f10252p;
        if (!ic3Var.f14281n || !ky9Var.mo6427g(this)) {
            ky9Var.mo9451b(new bm5(kt2Var));
            return true;
        }
        int iMo6428h = ky9Var.mo6428h(this);
        gy9 gy9Var = new gy9(this.f10242f, kt2Var);
        ArrayList arrayList = this.f10249m;
        int iIndexOf = arrayList.indexOf(gy9Var);
        if (iIndexOf >= 0) {
            gy9 gy9Var2 = (gy9) arrayList.get(iIndexOf);
            ic3Var.f14280m.removeMessages(15, gy9Var2);
            ic3Var.f14280m.sendMessageDelayed(Message.obtain(ic3Var.f14280m, 15, gy9Var2), 5000L);
        } else {
            arrayList.add(gy9Var);
            ic3Var.f14280m.sendMessageDelayed(Message.obtain(ic3Var.f14280m, 15, gy9Var), 5000L);
            ic3Var.f14280m.sendMessageDelayed(Message.obtain(ic3Var.f14280m, 16, gy9Var), 120000L);
            ok1 ok1Var = new ok1(1, 2, null, null, Integer.valueOf(iMo6428h));
            if (m3846c(ok1Var)) {
                String str2 = kt2Var.f18563i;
                long jM6387b2 = kt2Var.m6387b();
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 61 + String.valueOf(jM6387b2).length());
                sb2.append("A dialog should be displayed for missing feature: ");
                sb2.append(str2);
                sb2.append(", version: ");
                sb2.append(jM6387b2);
                Log.w("GoogleApiManager", sb2.toString());
            } else if (ic3Var.m4964f(ok1Var, this.f10246j)) {
                String str3 = kt2Var.f18563i;
                long jM6387b3 = kt2Var.m6387b();
                StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 55 + String.valueOf(jM6387b3).length());
                sb3.append("Notification displayed for missing feature: ");
                sb3.append(str3);
                sb3.append(", version: ");
                sb3.append(jM6387b3);
                Log.w("GoogleApiManager", sb3.toString());
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m3849f(Status status, RuntimeException runtimeException, boolean z) {
        tt4.m10384j(this.f10252p.f14280m);
        if ((status == null) == (runtimeException == null)) {
            fr2.m3618q("Status XOR exception should be null");
            return;
        }
        Iterator it = this.f10240d.iterator();
        while (it.hasNext()) {
            zy9 zy9Var = (zy9) it.next();
            if (!z || zy9Var.f44120a == 2) {
                if (status != null) {
                    zy9Var.mo9450a(status);
                } else {
                    zy9Var.mo9451b(runtimeException);
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m3850g(Status status) {
        tt4.m10384j(this.f10252p.f14280m);
        m3849f(status, null, false);
    }

    /* JADX INFO: renamed from: h */
    public final void m3851h() {
        ic3 ic3Var = this.f10252p;
        gz9 gz9Var = ic3Var.f14280m;
        C0590pw c0590pw = this.f10242f;
        gz9Var.removeMessages(12, c0590pw);
        gz9 gz9Var2 = ic3Var.f14280m;
        gz9Var2.sendMessageDelayed(gz9Var2.obtainMessage(12, c0590pw), ic3Var.f14268a);
    }

    /* JADX INFO: renamed from: i */
    public final void m3852i(ok1 ok1Var) {
        HashSet hashSet = this.f10244h;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        if (it.next() != null) {
            px7.m8567c();
            return;
        }
        if (sd5.m9716B(ok1Var, ok1.f25696n)) {
            AbstractC0102a abstractC0102a = this.f10241e;
            if (!abstractC0102a.m1947l() || abstractC0102a.f4807b == null) {
                throw new RuntimeException("Failed to connect when checking package");
            }
        }
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public final void m3853j(ok1 ok1Var) {
        tt4.m10384j(this.f10252p.f14280m);
        AbstractC0102a abstractC0102a = this.f10241e;
        String name = abstractC0102a.getClass().getName();
        String strValueOf = String.valueOf(ok1Var);
        abstractC0102a.m1943c(ml1.m7225m(new StringBuilder(name.length() + 25 + strValueOf.length()), "onSignInFailed for ", name, " with ", strValueOf));
        m3855l(ok1Var, null);
    }

    @Override // p000.hc3
    /* JADX INFO: renamed from: k */
    public final void mo3854k(ok1 ok1Var) {
        m3855l(ok1Var, null);
    }

    /* JADX INFO: renamed from: l */
    public final void m3855l(ok1 ok1Var, RuntimeException runtimeException) {
        w98 w98Var;
        ic3 ic3Var = this.f10252p;
        tt4.m10384j(ic3Var.f14280m);
        ny9 ny9Var = this.f10247k;
        if (ny9Var != null && (w98Var = ny9Var.f24584j) != null) {
            w98Var.m1942b();
        }
        tt4.m10384j(this.f10252p.f14280m);
        this.f10250n = null;
        SparseIntArray sparseIntArray = (SparseIntArray) ic3Var.f14274g.f10284i;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        m3852i(ok1Var);
        if ((this.f10241e instanceof iz9) && ok1Var.f25698j != 24) {
            ic3Var.f14269b = true;
            gz9 gz9Var = ic3Var.f14280m;
            gz9Var.sendMessageDelayed(gz9Var.obtainMessage(19), 300000L);
        }
        int i = ok1Var.f25698j;
        if (i == 4) {
            m3850g(ic3.f14265p);
            return;
        }
        if (i == 25) {
            m3850g(ic3.m4960c(this.f10242f, ok1Var));
            return;
        }
        LinkedList linkedList = this.f10240d;
        if (linkedList.isEmpty()) {
            this.f10250n = ok1Var;
            return;
        }
        if (runtimeException != null) {
            tt4.m10384j(ic3Var.f14280m);
            m3849f(null, runtimeException, false);
            return;
        }
        boolean z = ic3Var.f14281n;
        C0590pw c0590pw = this.f10242f;
        if (!z) {
            m3850g(ic3.m4960c(c0590pw, ok1Var));
            return;
        }
        m3849f(ic3.m4960c(c0590pw, ok1Var), null, true);
        if (linkedList.isEmpty() || m3846c(ok1Var) || ic3Var.m4964f(ok1Var, this.f10246j)) {
            return;
        }
        if (ok1Var.f25698j == 18) {
            this.f10248l = true;
        }
        if (!this.f10248l) {
            m3850g(ic3.m4960c(c0590pw, ok1Var));
        } else {
            gz9 gz9Var2 = ic3Var.f14280m;
            gz9Var2.sendMessageDelayed(Message.obtain(gz9Var2, 9, c0590pw), 5000L);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m3856m(zy9 zy9Var) {
        tt4.m10384j(this.f10252p.f14280m);
        boolean zM1947l = this.f10241e.m1947l();
        LinkedList linkedList = this.f10240d;
        if (zM1947l) {
            if (m3848e(zy9Var)) {
                m3851h();
                return;
            } else {
                linkedList.add(zy9Var);
                return;
            }
        }
        linkedList.add(zy9Var);
        ok1 ok1Var = this.f10250n;
        if (ok1Var == null || ok1Var.f25698j == 0 || ok1Var.f25699k == null) {
            m3858o();
        } else {
            m3855l(ok1Var, null);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m3857n() {
        ic3 ic3Var = this.f10252p;
        tt4.m10384j(ic3Var.f14280m);
        Status status = ic3.f14264o;
        m3850g(status);
        this.f10243g.m4159a(false, status);
        for (vp4 vp4Var : (vp4[]) this.f10245i.keySet().toArray(new vp4[0])) {
            m3856m(new xy9(new vq8()));
        }
        m3852i(new ok1(4, null, null));
        if (this.f10241e.m1947l()) {
            ic3Var.f14280m.post(new RunnableC0318ij(new vk1(this), (byte) 12));
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m3858o() {
        ic3 ic3Var = this.f10252p;
        tt4.m10384j(ic3Var.f14280m);
        AbstractC0102a abstractC0102a = this.f10241e;
        if (abstractC0102a.m1947l() || abstractC0102a.m1948m()) {
            return;
        }
        try {
            int iM3872a = ic3Var.f14274g.m3872a(ic3Var.f14272e, abstractC0102a);
            if (iM3872a != 0) {
                ok1 ok1Var = new ok1(iM3872a, null, null);
                String name = abstractC0102a.getClass().getName();
                String string = ok1Var.toString();
                StringBuilder sb = new StringBuilder(name.length() + 35 + string.length());
                sb.append("The service for ");
                sb.append(name);
                sb.append(" is not available: ");
                sb.append(string);
                Log.w("GoogleApiManager", sb.toString());
                m3855l(ok1Var, null);
                return;
            }
            vw5 vw5Var = new vw5(ic3Var, abstractC0102a, this.f10242f);
            if (abstractC0102a.mo1949n()) {
                ny9 ny9Var = this.f10247k;
                tt4.m10387m(ny9Var);
                w98 w98Var = ny9Var.f24584j;
                if (w98Var != null) {
                    w98Var.m1942b();
                }
                dc1 dc1Var = ny9Var.f24583i;
                dc1Var.f5827m = Integer.valueOf(System.identityHashCode(ny9Var));
                l14 l14Var = ny9Var.f24581g;
                Context context = ny9Var.f24579e;
                gz9 gz9Var = ny9Var.f24580f;
                ny9Var.f24584j = (w98) l14Var.m6479h(context, gz9Var.getLooper(), dc1Var, y98.f41570i, ny9Var, ny9Var);
                ny9Var.f24585k = vw5Var;
                Set set = ny9Var.f24582h;
                if (set == null || set.isEmpty()) {
                    gz9Var.post(new RunnableC0318ij(ny9Var));
                } else {
                    w98 w98Var2 = ny9Var.f24584j;
                    w98Var2.getClass();
                    w98Var2.f4814i = new ct7(w98Var2);
                    w98Var2.m1952q(2, null);
                }
            }
            try {
                abstractC0102a.f4814i = vw5Var;
                abstractC0102a.m1952q(2, null);
            } catch (SecurityException e) {
                m3855l(new ok1(10, null, null), e);
            }
        } catch (IllegalStateException e2) {
            m3855l(new ok1(10, null, null), e2);
        }
    }
}
