package p000;

import java.util.ArrayList;
import java.util.TimeZone;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zq8 {

    /* JADX INFO: renamed from: k */
    public static final Logger f43772k;

    /* JADX INFO: renamed from: l */
    public static final zq8 f43773l;

    /* JADX INFO: renamed from: a */
    public final ct7 f43774a;

    /* JADX INFO: renamed from: b */
    public final Logger f43775b;

    /* JADX INFO: renamed from: c */
    public int f43776c;

    /* JADX INFO: renamed from: d */
    public boolean f43777d;

    /* JADX INFO: renamed from: e */
    public long f43778e;

    /* JADX INFO: renamed from: f */
    public int f43779f;

    /* JADX INFO: renamed from: g */
    public int f43780g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f43781h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f43782i;

    /* JADX INFO: renamed from: j */
    public final RunnableC0318ij f43783j;

    static {
        Logger logger = Logger.getLogger(zq8.class.getName());
        logger.getClass();
        f43772k = logger;
        f43773l = new zq8(new ct7(new vx9(ov6.m8187o(new StringBuilder(), wx9.f39437b, " TaskRunner"), true)));
    }

    public zq8(ct7 ct7Var) {
        Logger logger = f43772k;
        logger.getClass();
        this.f43774a = ct7Var;
        this.f43775b = logger;
        this.f43776c = 10000;
        this.f43781h = new ArrayList();
        this.f43782i = new ArrayList();
        this.f43783j = new RunnableC0318ij(this, (byte) 9);
    }

    /* JADX INFO: renamed from: a */
    public final void m13090a(sq8 sq8Var, long j, boolean z) {
        TimeZone timeZone = wx9.f39436a;
        yq8 yq8Var = sq8Var.f32743c;
        yq8Var.getClass();
        if (yq8Var.f42255d != sq8Var) {
            fr2.m3619r("Check failed.");
            return;
        }
        boolean z2 = yq8Var.f42257f;
        yq8Var.f42257f = false;
        yq8Var.f42255d = null;
        this.f43781h.remove(yq8Var);
        if (j != -1 && !z2 && !yq8Var.f42254c) {
            yq8Var.m12715e(sq8Var, j, true);
        }
        if (yq8Var.f42256e.isEmpty()) {
            return;
        }
        this.f43782i.add(yq8Var);
        if (z) {
            return;
        }
        m13094e();
    }

    /* JADX INFO: renamed from: b */
    public final sq8 m13091b() {
        long j;
        sq8 sq8Var;
        boolean z;
        TimeZone timeZone = wx9.f39436a;
        while (true) {
            ArrayList arrayList = this.f43782i;
            if (arrayList.isEmpty()) {
                return null;
            }
            long jNanoTime = System.nanoTime();
            int size = arrayList.size();
            long jMin = Long.MAX_VALUE;
            int i = 0;
            sq8 sq8Var2 = null;
            while (true) {
                if (i >= size) {
                    j = jNanoTime;
                    sq8Var = null;
                    z = false;
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                sq8 sq8Var3 = (sq8) ((yq8) obj).f42256e.get(0);
                j = jNanoTime;
                sq8Var = null;
                long jMax = Math.max(0L, sq8Var3.f32744d - j);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (sq8Var2 != null) {
                        z = true;
                        break;
                    }
                    sq8Var2 = sq8Var3;
                }
                jNanoTime = j;
            }
            ArrayList arrayList2 = this.f43781h;
            if (sq8Var2 != null) {
                TimeZone timeZone2 = wx9.f39436a;
                sq8Var2.f32744d = -1L;
                yq8 yq8Var = sq8Var2.f32743c;
                yq8Var.getClass();
                yq8Var.f42256e.remove(sq8Var2);
                arrayList.remove(yq8Var);
                yq8Var.f42255d = sq8Var2;
                arrayList2.add(yq8Var);
                if (z || (!this.f43777d && !arrayList.isEmpty())) {
                    m13094e();
                }
                return sq8Var2;
            }
            if (this.f43777d) {
                if (jMin >= this.f43778e - j) {
                    return sq8Var;
                }
                notify();
                return sq8Var;
            }
            this.f43777d = true;
            this.f43778e = j + jMin;
            try {
                try {
                    TimeZone timeZone3 = wx9.f39436a;
                    if (jMin > 0) {
                        long j2 = jMin / 1000000;
                        long j3 = jMin - (1000000 * j2);
                        if (j2 > 0 || jMin > 0) {
                            wait(j2, (int) j3);
                        }
                    }
                } catch (InterruptedException unused) {
                    TimeZone timeZone4 = wx9.f39436a;
                    for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
                        ((yq8) arrayList2.get(size2)).m12713b();
                    }
                    for (int size3 = arrayList.size() - 1; -1 < size3; size3--) {
                        yq8 yq8Var2 = (yq8) arrayList.get(size3);
                        yq8Var2.m12713b();
                        if (yq8Var2.f42256e.isEmpty()) {
                            arrayList.remove(size3);
                        }
                    }
                }
                this.f43777d = false;
            } catch (Throwable th) {
                this.f43777d = false;
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m13092c(yq8 yq8Var) {
        yq8Var.getClass();
        TimeZone timeZone = wx9.f39436a;
        if (yq8Var.f42255d == null) {
            boolean zIsEmpty = yq8Var.f42256e.isEmpty();
            ArrayList arrayList = this.f43782i;
            if (zIsEmpty) {
                arrayList.remove(yq8Var);
            } else {
                byte[] bArr = ux9.f36267a;
                if (!arrayList.contains(yq8Var)) {
                    arrayList.add(yq8Var);
                }
            }
        }
        if (this.f43777d) {
            notify();
        } else {
            m13094e();
        }
    }

    /* JADX INFO: renamed from: d */
    public final yq8 m13093d() {
        int i;
        synchronized (this) {
            i = this.f43776c;
            this.f43776c = i + 1;
        }
        return new yq8(this, ov6.m8185m(i, "Q"));
    }

    /* JADX INFO: renamed from: e */
    public final void m13094e() {
        TimeZone timeZone = wx9.f39436a;
        int i = this.f43779f;
        if (i > this.f43780g) {
            return;
        }
        this.f43779f = i + 1;
        ((ThreadPoolExecutor) this.f43774a.f5083j).execute(this.f43783j);
    }
}
