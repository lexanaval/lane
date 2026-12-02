package p000;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ye7 implements Cloneable {

    /* JADX INFO: renamed from: A */
    public final CopyOnWriteArrayList f41762A;

    /* JADX INFO: renamed from: i */
    public final er5 f41763i;

    /* JADX INFO: renamed from: j */
    public final C0953zo f41764j;

    /* JADX INFO: renamed from: k */
    public final boolean f41765k;

    /* JADX INFO: renamed from: l */
    public final om2 f41766l;

    /* JADX INFO: renamed from: m */
    public final xe7 f41767m;

    /* JADX INFO: renamed from: n */
    public final AtomicBoolean f41768n;

    /* JADX INFO: renamed from: o */
    public Object f41769o;

    /* JADX INFO: renamed from: p */
    public tr2 f41770p;

    /* JADX INFO: renamed from: q */
    public ze7 f41771q;

    /* JADX INFO: renamed from: r */
    public boolean f41772r;

    /* JADX INFO: renamed from: s */
    public qr2 f41773s;

    /* JADX INFO: renamed from: t */
    public boolean f41774t;

    /* JADX INFO: renamed from: u */
    public boolean f41775u;

    /* JADX INFO: renamed from: v */
    public boolean f41776v;

    /* JADX INFO: renamed from: w */
    public boolean f41777w;

    /* JADX INFO: renamed from: x */
    public boolean f41778x;

    /* JADX INFO: renamed from: y */
    public volatile boolean f41779y;

    /* JADX INFO: renamed from: z */
    public volatile qr2 f41780z;

    public ye7(er5 er5Var, C0953zo c0953zo, boolean z) {
        er5Var.getClass();
        c0953zo.getClass();
        this.f41763i = er5Var;
        this.f41764j = c0953zo;
        this.f41765k = z;
        this.f41766l = (om2) er5Var.f8283C.f1944i;
        er5Var.f8287d.getClass();
        xe7 xe7Var = new xe7(this);
        xe7Var.mo2742g(0L, TimeUnit.MILLISECONDS);
        this.f41767m = xe7Var;
        this.f41768n = new AtomicBoolean();
        this.f41778x = true;
        this.f41762A = new CopyOnWriteArrayList();
        new AtomicReference((ko3) c0953zo.f43665f);
    }

    /* JADX INFO: renamed from: a */
    public final void m12623a(ze7 ze7Var) {
        ze7Var.getClass();
        TimeZone timeZone = wx9.f39436a;
        if (this.f41771q != null) {
            fr2.m3619r("Check failed.");
        } else {
            this.f41771q = ze7Var;
            ze7Var.f43264p.add(new we7(this, this.f41769o));
        }
    }

    /* JADX INFO: renamed from: b */
    public final IOException m12624b(IOException iOException) {
        IOException interruptedIOException;
        Socket socketM12630h;
        TimeZone timeZone = wx9.f39436a;
        ze7 ze7Var = this.f41771q;
        if (ze7Var != null) {
            synchronized (ze7Var) {
                socketM12630h = m12630h();
            }
            if (this.f41771q == null) {
                if (socketM12630h != null) {
                    wx9.m11717c(socketM12630h);
                }
            } else if (socketM12630h != null) {
                fr2.m3619r("Check failed.");
                return null;
            }
        }
        if (this.f41772r || !this.f41767m.m8335i()) {
            interruptedIOException = iOException;
        } else {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        }
        if (iOException != null) {
            interruptedIOException.getClass();
        }
        return interruptedIOException;
    }

    /* JADX INFO: renamed from: c */
    public final void m12625c() {
        if (this.f41779y) {
            return;
        }
        this.f41779y = true;
        qr2 qr2Var = this.f41780z;
        if (qr2Var != null) {
            qr2Var.f29254c.cancel();
        }
        Iterator it = this.f41762A.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((wt7) it.next()).cancel();
        }
    }

    public final Object clone() {
        return new ye7(this.f41763i, this.f41764j, this.f41765k);
    }

    /* JADX INFO: renamed from: d */
    public final void m12626d(boolean z) {
        qr2 qr2Var;
        synchronized (this) {
            if (!this.f41778x) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (qr2Var = this.f41780z) != null) {
            qr2Var.f29254c.cancel();
            qr2Var.f29252a.m12628f(qr2Var, true, true, true, true, null);
        }
        this.f41773s = null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007f  */
    /* JADX INFO: renamed from: e */
    public final dq7 m12627e() {
        ArrayList arrayList = new ArrayList();
        xb1.m12045Y(arrayList, this.f41763i.f8285b);
        arrayList.add(new xz0(this.f41763i));
        arrayList.add(new xz0(this.f41763i.f8293j));
        this.f41763i.getClass();
        arrayList.add(new w51((byte) 2));
        arrayList.add(w51.f38227c);
        if (!this.f41765k) {
            xb1.m12045Y(arrayList, this.f41763i.f8286c);
        }
        arrayList.add(w51.f38226b);
        C0953zo c0953zo = this.f41764j;
        er5 er5Var = this.f41763i;
        ig4 ig4Var = new ig4(this, arrayList, 0, null, c0953zo, er5Var.f8305v, er5Var.f8306w, er5Var.f8307x);
        boolean z = false;
        try {
            try {
                dq7 dq7VarM5068f = ig4Var.m5068f(this.f41764j);
                if (this.f41779y) {
                    ux9.m10819b(dq7VarM5068f);
                    throw new IOException("Canceled");
                }
                m12629g(null);
                return dq7VarM5068f;
            } catch (IOException e) {
                z = true;
                IOException iOExceptionM12629g = m12629g(e);
                iOExceptionM12629g.getClass();
                throw iOExceptionM12629g;
            }
        } catch (Throwable th) {
            if (!z) {
                m12629g(null);
            }
            throw th;
        }
        if (!z) {
            m12629g(null);
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0026 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0028 A[Catch: all -> 0x0054, TryCatch #0 {, blocks: (B:7:0x0010, B:19:0x0028, B:21:0x002c, B:23:0x0030, B:25:0x0034, B:26:0x0036, B:28:0x003a, B:30:0x003e, B:32:0x0042, B:37:0x004b, B:10:0x0016, B:13:0x001c, B:16:0x0022), top: B:60:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x002c A[Catch: all -> 0x0054, TryCatch #0 {, blocks: (B:7:0x0010, B:19:0x0028, B:21:0x002c, B:23:0x0030, B:25:0x0034, B:26:0x0036, B:28:0x003a, B:30:0x003e, B:32:0x0042, B:37:0x004b, B:10:0x0016, B:13:0x001c, B:16:0x0022), top: B:60:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0030 A[Catch: all -> 0x0054, TryCatch #0 {, blocks: (B:7:0x0010, B:19:0x0028, B:21:0x002c, B:23:0x0030, B:25:0x0034, B:26:0x0036, B:28:0x003a, B:30:0x003e, B:32:0x0042, B:37:0x004b, B:10:0x0016, B:13:0x001c, B:16:0x0022), top: B:60:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0034 A[Catch: all -> 0x0054, TryCatch #0 {, blocks: (B:7:0x0010, B:19:0x0028, B:21:0x002c, B:23:0x0030, B:25:0x0034, B:26:0x0036, B:28:0x003a, B:30:0x003e, B:32:0x0042, B:37:0x004b, B:10:0x0016, B:13:0x001c, B:16:0x0022), top: B:60:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0048  */
    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    /* JADX INFO: renamed from: f */
    public final IOException m12628f(qr2 qr2Var, boolean z, boolean z2, boolean z3, boolean z4, IOException iOException) {
        boolean z5;
        boolean z6;
        boolean z7;
        qr2Var.getClass();
        if (qr2Var.equals(this.f41780z)) {
            synchronized (this) {
                z5 = false;
                if (!z) {
                    z6 = !z2 ? false : false;
                } else if (this.f41774t) {
                    if (z) {
                        this.f41774t = false;
                    }
                    if (z2) {
                        this.f41775u = false;
                    }
                    if (z4) {
                        this.f41776v = false;
                    }
                    if (z3) {
                        this.f41777w = false;
                    }
                    if (this.f41774t) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        z5 = true;
                    }
                    boolean z8 = z5;
                    z5 = z7;
                    z6 = z8;
                } else if ((!z2 && this.f41775u) || ((z4 && this.f41776v) || (z3 && this.f41777w))) {
                    if (z) {
                        this.f41774t = false;
                    }
                    if (z2) {
                        this.f41775u = false;
                    }
                    if (z4) {
                        this.f41776v = false;
                    }
                    if (z3) {
                        this.f41777w = false;
                    }
                    if (this.f41774t || this.f41775u || this.f41776v || this.f41777w) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7 && !this.f41778x) {
                        z5 = true;
                    }
                    boolean z9 = z5;
                    z5 = z7;
                    z6 = z9;
                }
            }
            if (z5) {
                this.f41780z = null;
                ze7 ze7Var = this.f41771q;
                if (ze7Var != null) {
                    synchronized (ze7Var) {
                        ze7Var.f43261m++;
                    }
                }
            }
            if (z6) {
                return m12624b(iOException);
            }
        }
        return iOException;
    }

    /* JADX INFO: renamed from: g */
    public final IOException m12629g(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.f41778x) {
                this.f41778x = false;
                if (!this.f41774t && !this.f41775u && !this.f41776v && !this.f41777w) {
                    z = true;
                }
            }
        }
        return z ? m12624b(iOException) : iOException;
    }

    /* JADX INFO: renamed from: h */
    public final Socket m12630h() {
        ze7 ze7Var = this.f41771q;
        ze7Var.getClass();
        TimeZone timeZone = wx9.f39436a;
        ArrayList arrayList = ze7Var.f43264p;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = -1;
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            if (z14.m12812k(((Reference) obj).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            fr2.m3619r("Check failed.");
            return null;
        }
        arrayList.remove(i);
        this.f41771q = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        ze7Var.f43265q = System.nanoTime();
        om2 om2Var = this.f41766l;
        yq8 yq8Var = (yq8) om2Var.f25884b;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) om2Var.f25886d;
        TimeZone timeZone2 = wx9.f39436a;
        if (!ze7Var.f43258j) {
            yq8Var.m12714d((af7) om2Var.f25885c, 0L);
            return null;
        }
        ze7Var.f43258j = true;
        concurrentLinkedQueue.remove(ze7Var);
        if (concurrentLinkedQueue.isEmpty()) {
            yq8Var.m12712a();
        }
        return ze7Var.f43253e;
    }
}
