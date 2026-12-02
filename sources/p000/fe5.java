package p000;

import android.os.Looper;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class fe5 {

    /* JADX INFO: renamed from: k */
    public static final Object f9272k = new Object();

    /* JADX INFO: renamed from: a */
    public final Object f9273a = new Object();

    /* JADX INFO: renamed from: b */
    public final av7 f9274b = new av7();

    /* JADX INFO: renamed from: c */
    public int f9275c = 0;

    /* JADX INFO: renamed from: d */
    public boolean f9276d;

    /* JADX INFO: renamed from: e */
    public volatile Object f9277e;

    /* JADX INFO: renamed from: f */
    public volatile Object f9278f;

    /* JADX INFO: renamed from: g */
    public int f9279g;

    /* JADX INFO: renamed from: h */
    public boolean f9280h;

    /* JADX INFO: renamed from: i */
    public boolean f9281i;

    /* JADX INFO: renamed from: j */
    public final RunnableC0318ij f9282j;

    public fe5() {
        Object obj = f9272k;
        this.f9278f = obj;
        this.f9282j = new RunnableC0318ij(this, (byte) 6);
        this.f9277e = obj;
        this.f9279g = -1;
    }

    /* JADX INFO: renamed from: a */
    public static void m3471a(String str) {
        C0816vz.m11162N().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        fr2.m3619r(ml1.m7224l("Cannot invoke ", str, " on a background thread"));
    }

    /* JADX INFO: renamed from: b */
    public final void m3472b(lr4 lr4Var) {
        if (lr4Var.f20265j) {
            if (!lr4Var.mo6380d()) {
                lr4Var.m6986a(false);
                return;
            }
            int i = lr4Var.f20266k;
            int i2 = this.f9279g;
            if (i >= i2) {
                return;
            }
            lr4Var.f20266k = i2;
            lr4Var.f20264i.mo801g(this.f9277e);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3473c(lr4 lr4Var) {
        if (this.f9280h) {
            this.f9281i = true;
            return;
        }
        this.f9280h = true;
        do {
            this.f9281i = false;
            if (lr4Var != null) {
                m3472b(lr4Var);
                lr4Var = null;
            } else {
                av7 av7Var = this.f9274b;
                yu7 yu7Var = new yu7(av7Var);
                av7Var.f1725k.put(yu7Var, Boolean.FALSE);
                while (yu7Var.hasNext()) {
                    m3472b((lr4) ((Map.Entry) yu7Var.next()).getValue());
                    if (this.f9281i) {
                        break;
                    }
                }
            }
        } while (this.f9281i);
        this.f9280h = false;
    }

    /* JADX INFO: renamed from: d */
    public final void m3474d(mn4 mn4Var, hp5 hp5Var) {
        m3471a("observe");
        if (mn4Var.mo1185g().f29073h != en4.f8023i) {
            kr4 kr4Var = new kr4(this, mn4Var, hp5Var);
            lr4 lr4Var = (lr4) this.f9274b.m647a(hp5Var, kr4Var);
            if (lr4Var == null) {
                mn4Var.mo1185g().m8800a(kr4Var);
            } else {
                if (lr4Var.mo6379c(mn4Var)) {
                    return;
                }
                fr2.m3618q("Cannot add the same observer with different lifecycles");
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void mo3477g(hp5 hp5Var) {
        lr4 lr4Var;
        m3471a("removeObserver");
        av7 av7Var = this.f9274b;
        WeakHashMap weakHashMap = av7Var.f1725k;
        xu7 xu7Var = av7Var.f1723i;
        while (true) {
            lr4Var = null;
            if (xu7Var == null) {
                break;
            }
            if (xu7Var.f40916i.equals(hp5Var)) {
                av7Var.f1726l--;
                if (!weakHashMap.isEmpty()) {
                    Iterator it = weakHashMap.keySet().iterator();
                    while (it.hasNext()) {
                        ((zu7) it.next()).mo11677a(xu7Var);
                    }
                }
                xu7 xu7Var2 = xu7Var.f40919l;
                xu7 xu7Var3 = xu7Var.f40918k;
                if (xu7Var2 != null) {
                    xu7Var2.f40918k = xu7Var3;
                } else {
                    av7Var.f1723i = xu7Var3;
                }
                xu7 xu7Var4 = xu7Var.f40918k;
                if (xu7Var4 != null) {
                    xu7Var4.f40919l = xu7Var2;
                } else {
                    av7Var.f1724j = xu7Var2;
                }
                xu7Var.f40918k = null;
                xu7Var.f40919l = null;
                lr4Var = xu7Var.f40917j;
                break;
            }
            xu7Var = xu7Var.f40918k;
        }
        if (lr4Var == null) {
            return;
        }
        lr4Var.mo6378b();
        lr4Var.m6986a(false);
    }

    /* JADX INFO: renamed from: h */
    public final void m3478h(Object obj) {
        m3471a("setValue");
        this.f9279g++;
        this.f9277e = obj;
        m3473c(null);
    }

    /* JADX INFO: renamed from: e */
    public void mo3475e() {
    }

    /* JADX INFO: renamed from: f */
    public void mo3476f() {
    }
}
