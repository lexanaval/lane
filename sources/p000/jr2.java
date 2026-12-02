package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jr2 implements Runnable, Comparable, z92 {
    private volatile Object _heap;

    /* JADX INFO: renamed from: i */
    public long f16702i;

    /* JADX INFO: renamed from: j */
    public int f16703j = -1;

    public jr2(long j) {
        this.f16702i = j;
    }

    @Override // p000.z92
    /* JADX INFO: renamed from: a */
    public final void mo1627a() {
        synchronized (this) {
            Object obj = this._heap;
            jl9 jl9Var = x11.f39561j;
            if (obj != jl9Var) {
                kr2 kr2Var = obj instanceof kr2 ? (kr2) obj : null;
                if (kr2Var != null) {
                    synchronized (kr2Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof cy8 ? (cy8) obj2 : null) != null) {
                            kr2Var.m2172c(this.f16703j);
                        }
                    }
                }
                this._heap = jl9Var;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m5836c(long j, kr2 kr2Var, lr2 lr2Var) {
        synchronized (this) {
            if (this._heap == x11.f39561j) {
                return 2;
            }
            synchronized (kr2Var) {
                jr2[] jr2VarArr = kr2Var.f5278a;
                jr2 jr2Var = jr2VarArr != null ? jr2VarArr[0] : null;
                int i = lr2.f20263r;
                if (t00.f33165a.getIntVolatile(lr2Var, lr2.f20261p) == 1) {
                    return 1;
                }
                if (jr2Var == null) {
                    kr2Var.f18504c = j;
                } else {
                    long j2 = jr2Var.f16702i;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = kr2Var.f18504c;
                    if (j - j3 > 0) {
                        kr2Var.f18504c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.f16702i - j < 0) {
                    this.f16702i = j;
                }
                kr2Var.m2170a(this);
                return 0;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.f16702i - ((jr2) obj).f16702i;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m5837d(kr2 kr2Var) {
        if (this._heap != x11.f39561j) {
            this._heap = kr2Var;
        } else {
            fr2.m3618q("Failed requirement.");
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.f16702i + ']';
    }
}
