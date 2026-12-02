package p000;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wl3 implements je8 {

    /* JADX INFO: renamed from: i */
    public final int f38920i;

    /* JADX INFO: renamed from: j */
    public final pl3 f38921j;

    /* JADX INFO: renamed from: k */
    public final cm9 f38922k;

    /* JADX INFO: renamed from: l */
    public long f38923l;

    /* JADX INFO: renamed from: m */
    public long f38924m;

    /* JADX INFO: renamed from: n */
    public final ArrayDeque f38925n;

    /* JADX INFO: renamed from: o */
    public boolean f38926o;

    /* JADX INFO: renamed from: p */
    public final ul3 f38927p;

    /* JADX INFO: renamed from: q */
    public final tl3 f38928q;

    /* JADX INFO: renamed from: r */
    public final vl3 f38929r;

    /* JADX INFO: renamed from: s */
    public final vl3 f38930s;

    /* JADX INFO: renamed from: t */
    public zq2 f38931t;

    /* JADX INFO: renamed from: u */
    public IOException f38932u;

    public wl3(int i, pl3 pl3Var, boolean z, boolean z2, af3 af3Var) {
        pl3Var.getClass();
        this.f38920i = i;
        this.f38921j = pl3Var;
        this.f38922k = new cm9(i);
        this.f38924m = pl3Var.f27450z.m9638a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f38925n = arrayDeque;
        this.f38927p = new ul3(this, pl3Var.f27449y.m9638a(), z2);
        this.f38928q = new tl3(this, z);
        this.f38929r = new vl3(this);
        this.f38930s = new vl3(this);
        if (af3Var == null) {
            if (m11583i()) {
                return;
            }
            fr2.m3619r("remotely-initiated streams should have headers");
            throw null;
        }
        if (m11583i()) {
            fr2.m3619r("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(af3Var);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0019  */
    /* JADX INFO: renamed from: a */
    public final void m11577a() {
        boolean z;
        boolean zM11584j;
        TimeZone timeZone = wx9.f39436a;
        synchronized (this) {
            ul3 ul3Var = this.f38927p;
            if (ul3Var.f35835j || !ul3Var.f35838m) {
                z = false;
            } else {
                tl3 tl3Var = this.f38928q;
                if (tl3Var.f34341i || tl3Var.f34343k) {
                    z = true;
                } else {
                    z = false;
                }
            }
            zM11584j = m11584j();
        }
        if (z) {
            m11579d(zq2.f43751p, null);
        } else {
            if (zM11584j) {
                return;
            }
            this.f38921j.m8444i(this.f38920i);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11578b() throws IOException {
        tl3 tl3Var = this.f38928q;
        if (tl3Var.f34343k) {
            bf2.m1141l("stream closed");
            return;
        }
        if (tl3Var.f34341i) {
            bf2.m1141l("stream finished");
            return;
        }
        if (m11582h() != null) {
            IOException iOException = this.f38932u;
            if (iOException != null) {
                throw iOException;
            }
            zq2 zq2VarM11582h = m11582h();
            zq2VarM11582h.getClass();
            throw new ti8(zq2VarM11582h);
        }
    }

    @Override // p000.je8
    /* JADX INFO: renamed from: c */
    public final fb8 mo5681c() {
        return this.f38928q;
    }

    @Override // p000.je8
    public final void cancel() {
        m11581g(zq2.f43751p);
    }

    /* JADX INFO: renamed from: d */
    public final void m11579d(zq2 zq2Var, IOException iOException) {
        if (m11580f(zq2Var, iOException)) {
            pl3 pl3Var = this.f38921j;
            pl3Var.getClass();
            pl3Var.f27430E.m12230t(this.f38920i, zq2Var);
        }
    }

    @Override // p000.je8
    /* JADX INFO: renamed from: e */
    public final ze8 mo5682e() {
        return this.f38927p;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m11580f(zq2 zq2Var, IOException iOException) {
        TimeZone timeZone = wx9.f39436a;
        synchronized (this) {
            if (m11582h() == null) {
                this.f38931t = zq2Var;
                this.f38932u = iOException;
                notifyAll();
                if (!this.f38927p.f35835j || !this.f38928q.f34341i) {
                    this.f38921j.m8444i(this.f38920i);
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m11581g(zq2 zq2Var) {
        if (m11580f(zq2Var, null)) {
            this.f38921j.m8448t(this.f38920i, zq2Var);
        }
    }

    /* JADX INFO: renamed from: h */
    public final zq2 m11582h() {
        zq2 zq2Var;
        synchronized (this) {
            zq2Var = this.f38931t;
        }
        return zq2Var;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m11583i() {
        boolean z = (this.f38920i & 1) == 1;
        this.f38921j.getClass();
        return true == z;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001c A[Catch: all -> 0x0025, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x000e, B:9:0x0012, B:11:0x0018, B:13:0x001c), top: B:23:0x0001 }] */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
    
        if (r3.f38926o == false) goto L17;
     */
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m11584j() {
        /*
            r3 = this;
            monitor-enter(r3)
            zq2 r0 = r3.m11582h()     // Catch: java.lang.Throwable -> L25
            r1 = 0
            if (r0 != 0) goto L20
            ul3 r0 = r3.f38927p     // Catch: java.lang.Throwable -> L25
            boolean r2 = r0.f35835j     // Catch: java.lang.Throwable -> L25
            if (r2 != 0) goto L12
            boolean r0 = r0.f35838m     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L22
        L12:
            tl3 r0 = r3.f38928q     // Catch: java.lang.Throwable -> L25
            boolean r2 = r0.f34341i     // Catch: java.lang.Throwable -> L25
            if (r2 != 0) goto L1c
            boolean r0 = r0.f34343k     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L22
        L1c:
            boolean r0 = r3.f38926o     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L22
        L20:
            monitor-exit(r3)
            return r1
        L22:
            monitor-exit(r3)
            r3 = 1
            return r3
        L25:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wl3.m11584j():boolean");
    }

    /* JADX INFO: renamed from: k */
    public final void m11585k(af3 af3Var, boolean z) {
        boolean zM11584j;
        af3Var.getClass();
        TimeZone timeZone = wx9.f39436a;
        synchronized (this) {
            if (this.f38926o && af3Var.m274a(":status") == null && af3Var.m274a(":method") == null) {
                this.f38927p.getClass();
            } else {
                this.f38926o = true;
                this.f38925n.add(af3Var);
            }
            if (z) {
                this.f38927p.f35835j = true;
            }
            zM11584j = m11584j();
            notifyAll();
        }
        if (zM11584j) {
            return;
        }
        this.f38921j.m8444i(this.f38920i);
    }
}
