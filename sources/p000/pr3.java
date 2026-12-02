package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pr3 {

    /* JADX INFO: renamed from: k */
    public static int f27721k;

    /* JADX INFO: renamed from: l */
    public static final C0769up f27722l = new C0769up(18);

    /* JADX INFO: renamed from: a */
    public final String f27723a;

    /* JADX INFO: renamed from: b */
    public final float f27724b;

    /* JADX INFO: renamed from: c */
    public final float f27725c;

    /* JADX INFO: renamed from: d */
    public final float f27726d;

    /* JADX INFO: renamed from: e */
    public final float f27727e;

    /* JADX INFO: renamed from: f */
    public final gi9 f27728f;

    /* JADX INFO: renamed from: g */
    public final long f27729g;

    /* JADX INFO: renamed from: h */
    public final int f27730h;

    /* JADX INFO: renamed from: i */
    public final boolean f27731i;

    /* JADX INFO: renamed from: j */
    public final int f27732j;

    public pr3(String str, float f, float f2, float f3, float f4, gi9 gi9Var, long j, int i, boolean z) {
        int i2;
        synchronized (f27722l) {
            i2 = f27721k;
            f27721k = i2 + 1;
        }
        this.f27723a = str;
        this.f27724b = f;
        this.f27725c = f2;
        this.f27726d = f3;
        this.f27727e = f4;
        this.f27728f = gi9Var;
        this.f27729g = j;
        this.f27730h = i;
        this.f27731i = z;
        this.f27732j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pr3)) {
            return false;
        }
        pr3 pr3Var = (pr3) obj;
        if (!z14.m12812k(this.f27723a, pr3Var.f27723a) || !gb2.m3991c(this.f27724b, pr3Var.f27724b) || !gb2.m3991c(this.f27725c, pr3Var.f27725c) || this.f27726d != pr3Var.f27726d || this.f27727e != pr3Var.f27727e || !this.f27728f.equals(pr3Var.f27728f)) {
            return false;
        }
        long j = pr3Var.f27729g;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f27729g, j) && this.f27730h == pr3Var.f27730h && this.f27731i == pr3Var.f27731i;
    }

    public final int hashCode() {
        int iHashCode = (this.f27728f.hashCode() + ml1.m7213a(this.f27727e, ml1.m7213a(this.f27726d, ml1.m7213a(this.f27725c, ml1.m7213a(this.f27724b, this.f27723a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i = bc1.f2456j;
        return Boolean.hashCode(this.f27731i) + tc5.m10160c(this.f27730h, tc5.m10161d(iHashCode, 31, this.f27729g), 31);
    }
}
