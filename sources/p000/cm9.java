package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cm9 {

    /* JADX INFO: renamed from: a */
    public final int f4660a;

    /* JADX INFO: renamed from: b */
    public long f4661b;

    /* JADX INFO: renamed from: c */
    public long f4662c;

    public cm9(int i) {
        this.f4660a = i;
    }

    /* JADX INFO: renamed from: b */
    public static void m1816b(cm9 cm9Var, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 2) != 0) {
            j2 = 0;
        }
        synchronized (cm9Var) {
            try {
                if (j < 0) {
                    throw new IllegalStateException("Check failed.");
                }
                if (j2 < 0) {
                    throw new IllegalStateException("Check failed.");
                }
                long j3 = cm9Var.f4661b + j;
                cm9Var.f4661b = j3;
                long j4 = cm9Var.f4662c + j2;
                cm9Var.f4662c = j4;
                if (j4 > j3) {
                    throw new IllegalStateException("Check failed.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m1817a() {
        return this.f4661b - this.f4662c;
    }

    public final String toString() {
        return "WindowCounter(streamId=" + this.f4660a + ", total=" + this.f4661b + ", acknowledged=" + this.f4662c + ", unacknowledged=" + m1817a() + ')';
    }
}
