package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class in1 {

    /* JADX INFO: renamed from: a */
    public final long f14882a;

    /* JADX INFO: renamed from: b */
    public final long f14883b;

    /* JADX INFO: renamed from: c */
    public final long f14884c;

    /* JADX INFO: renamed from: d */
    public final long f14885d;

    /* JADX INFO: renamed from: e */
    public final long f14886e;

    public in1(long j, long j2, long j3, long j4, long j5) {
        this.f14882a = j;
        this.f14883b = j2;
        this.f14884c = j3;
        this.f14885d = j4;
        this.f14886e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof in1)) {
            return false;
        }
        in1 in1Var = (in1) obj;
        long j = in1Var.f14882a;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f14882a, j) && ua9.m10669a(this.f14883b, in1Var.f14883b) && ua9.m10669a(this.f14884c, in1Var.f14884c) && ua9.m10669a(this.f14885d, in1Var.f14885d) && ua9.m10669a(this.f14886e, in1Var.f14886e);
    }

    public final int hashCode() {
        int i = bc1.f2456j;
        return Long.hashCode(this.f14886e) + tc5.m10161d(tc5.m10161d(tc5.m10161d(Long.hashCode(this.f14882a) * 31, 31, this.f14883b), 31, this.f14884c), 31, this.f14885d);
    }

    public final String toString() {
        String strM1011i = bc1.m1011i(this.f14882a);
        String strM1011i2 = bc1.m1011i(this.f14883b);
        String strM1011i3 = bc1.m1011i(this.f14884c);
        String strM1011i4 = bc1.m1011i(this.f14885d);
        String strM1011i5 = bc1.m1011i(this.f14886e);
        StringBuilder sbM7228p = ml1.m7228p("ContextMenuColors(backgroundColor=", strM1011i, ", textColor=", strM1011i2, ", iconColor=");
        ml1.m7235w(sbM7228p, strM1011i3, ", disabledTextColor=", strM1011i4, ", disabledIconColor=");
        return ov6.m8187o(sbM7228p, strM1011i5, ")");
    }
}
