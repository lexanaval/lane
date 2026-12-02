package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tb8 {

    /* JADX INFO: renamed from: a */
    public final long f33648a;

    /* JADX INFO: renamed from: b */
    public final long f33649b;

    /* JADX INFO: renamed from: c */
    public final long f33650c;

    /* JADX INFO: renamed from: d */
    public final long f33651d;

    /* JADX INFO: renamed from: e */
    public final long f33652e;

    /* JADX INFO: renamed from: f */
    public final long f33653f;

    /* JADX INFO: renamed from: g */
    public final long f33654g;

    /* JADX INFO: renamed from: h */
    public final long f33655h;

    /* JADX INFO: renamed from: i */
    public final long f33656i;

    /* JADX INFO: renamed from: j */
    public final long f33657j;

    public tb8(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        this.f33648a = j;
        this.f33649b = j2;
        this.f33650c = j3;
        this.f33651d = j4;
        this.f33652e = j5;
        this.f33653f = j6;
        this.f33654g = j7;
        this.f33655h = j8;
        this.f33656i = j9;
        this.f33657j = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof tb8)) {
            return false;
        }
        tb8 tb8Var = (tb8) obj;
        long j = tb8Var.f33648a;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f33648a, j) && ua9.m10669a(this.f33649b, tb8Var.f33649b) && ua9.m10669a(this.f33650c, tb8Var.f33650c) && ua9.m10669a(this.f33651d, tb8Var.f33651d) && ua9.m10669a(this.f33652e, tb8Var.f33652e) && ua9.m10669a(this.f33653f, tb8Var.f33653f) && ua9.m10669a(this.f33654g, tb8Var.f33654g) && ua9.m10669a(this.f33655h, tb8Var.f33655h) && ua9.m10669a(this.f33656i, tb8Var.f33656i) && ua9.m10669a(this.f33657j, tb8Var.f33657j);
    }

    public final int hashCode() {
        int i = bc1.f2456j;
        return Long.hashCode(this.f33657j) + tc5.m10161d(tc5.m10161d(tc5.m10161d(tc5.m10161d(tc5.m10161d(tc5.m10161d(tc5.m10161d(tc5.m10161d(Long.hashCode(this.f33648a) * 31, 31, this.f33649b), 31, this.f33650c), 31, this.f33651d), 31, this.f33652e), 31, this.f33653f), 31, this.f33654g), 31, this.f33655h), 31, this.f33656i);
    }
}
