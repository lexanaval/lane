package p000;

import java.util.ArrayList;
import java.util.TimeZone;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yq8 {

    /* JADX INFO: renamed from: a */
    public final zq8 f42252a;

    /* JADX INFO: renamed from: b */
    public final String f42253b;

    /* JADX INFO: renamed from: c */
    public boolean f42254c;

    /* JADX INFO: renamed from: d */
    public sq8 f42255d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f42256e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public boolean f42257f;

    public yq8(zq8 zq8Var, String str) {
        this.f42252a = zq8Var;
        this.f42253b = str;
    }

    /* JADX INFO: renamed from: c */
    public static void m12711c(yq8 yq8Var, String str, long j, w73 w73Var, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        boolean z = (i & 4) != 0;
        yq8Var.getClass();
        str.getClass();
        w73Var.getClass();
        yq8Var.m12714d(new af7(str, z, w73Var), j);
    }

    /* JADX INFO: renamed from: a */
    public final void m12712a() {
        zq8 zq8Var = this.f42252a;
        TimeZone timeZone = wx9.f39436a;
        synchronized (zq8Var) {
            if (m12713b()) {
                this.f42252a.m13092c(this);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12713b() {
        sq8 sq8Var = this.f42255d;
        if (sq8Var != null && sq8Var.f32742b) {
            this.f42257f = true;
        }
        ArrayList arrayList = this.f42256e;
        boolean z = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((sq8) arrayList.get(size)).f32742b) {
                Logger logger = this.f42252a.f43775b;
                sq8 sq8Var2 = (sq8) arrayList.get(size);
                if (logger.isLoggable(Level.FINE)) {
                    jt4.m5867o(logger, sq8Var2, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: d */
    public final void m12714d(sq8 sq8Var, long j) {
        sq8Var.getClass();
        synchronized (this.f42252a) {
            if (this.f42254c) {
                boolean z = sq8Var.f32742b;
                Logger logger = this.f42252a.f43775b;
                if (!z) {
                    if (logger.isLoggable(Level.FINE)) {
                        jt4.m5867o(logger, sq8Var, this, "schedule failed (queue is shutdown)");
                    }
                    throw new RejectedExecutionException();
                }
                if (logger.isLoggable(Level.FINE)) {
                    jt4.m5867o(logger, sq8Var, this, "schedule canceled (queue is shutdown)");
                }
            } else if (m12715e(sq8Var, j, false)) {
                this.f42252a.m13092c(this);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072 A[LOOP:0: B:23:0x0061->B:26:0x0072, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0076 A[EDGE_INSN: B:38:0x0076->B:28:0x0076 BREAK  A[LOOP:0: B:23:0x0061->B:26:0x0072], SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public final boolean m12715e(sq8 sq8Var, long j, boolean z) {
        int size;
        int size2;
        int i;
        Object obj;
        long j2;
        String strConcat;
        Logger logger = this.f42252a.f43775b;
        sq8Var.getClass();
        yq8 yq8Var = sq8Var.f32743c;
        if (yq8Var != this) {
            if (yq8Var != null) {
                fr2.m3619r("task is in multiple queues");
                return false;
            }
            sq8Var.f32743c = this;
        }
        long jNanoTime = System.nanoTime();
        long j3 = jNanoTime + j;
        ArrayList arrayList = this.f42256e;
        int iIndexOf = arrayList.indexOf(sq8Var);
        if (iIndexOf == -1) {
            sq8Var.f32744d = j3;
            if (logger.isLoggable(Level.FINE)) {
                j2 = j3 - jNanoTime;
                if (z) {
                    strConcat = "run again after ".concat(jt4.m5860h(j2));
                } else {
                    strConcat = "scheduled after ".concat(jt4.m5860h(j2));
                }
                jt4.m5867o(logger, sq8Var, this, strConcat);
            }
            size = arrayList.size();
            size2 = 0;
            i = 0;
            while (true) {
                if (i < size) {
                    size2 = -1;
                    break;
                }
                obj = arrayList.get(i);
                i++;
                if (((sq8) obj).f32744d - jNanoTime <= j) {
                    break;
                }
                size2++;
            }
            if (size2 == -1) {
                size2 = arrayList.size();
            }
            arrayList.add(size2, sq8Var);
            if (size2 == 0) {
                return true;
            }
        } else if (sq8Var.f32744d > j3) {
            arrayList.remove(iIndexOf);
            sq8Var.f32744d = j3;
            if (logger.isLoggable(Level.FINE)) {
                j2 = j3 - jNanoTime;
                if (z) {
                    strConcat = "run again after ".concat(jt4.m5860h(j2));
                } else {
                    strConcat = "scheduled after ".concat(jt4.m5860h(j2));
                }
                jt4.m5867o(logger, sq8Var, this, strConcat);
            }
            size = arrayList.size();
            size2 = 0;
            i = 0;
            while (true) {
                if (i < size) {
                    size2 = -1;
                    break;
                }
                obj = arrayList.get(i);
                i++;
                if (((sq8) obj).f32744d - jNanoTime <= j) {
                    break;
                    break;
                }
                size2++;
            }
            if (size2 == -1) {
                size2 = arrayList.size();
            }
            arrayList.add(size2, sq8Var);
            if (size2 == 0) {
                return true;
            }
        } else if (logger.isLoggable(Level.FINE)) {
            jt4.m5867o(logger, sq8Var, this, "already scheduled");
            return false;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m12716f() {
        zq8 zq8Var = this.f42252a;
        TimeZone timeZone = wx9.f39436a;
        synchronized (zq8Var) {
            this.f42254c = true;
            if (m12713b()) {
                this.f42252a.m13092c(this);
            }
        }
    }

    public final String toString() {
        return this.f42253b;
    }
}
