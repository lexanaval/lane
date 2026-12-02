package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jc7 {

    /* JADX INFO: renamed from: a */
    public final C0066bp f16014a;

    /* JADX INFO: renamed from: b */
    public final long f16015b;

    /* JADX INFO: renamed from: c */
    public final long f16016c;

    /* JADX INFO: renamed from: d */
    public final long f16017d;

    /* JADX INFO: renamed from: e */
    public final long f16018e;

    /* JADX INFO: renamed from: f */
    public final Long f16019f;

    /* JADX INFO: renamed from: g */
    public final bd7 f16020g;

    /* JADX INFO: renamed from: h */
    public final boolean f16021h;

    /* JADX INFO: renamed from: i */
    public final t07 f16022i;

    /* JADX INFO: renamed from: j */
    public final String f16023j;

    /* JADX INFO: renamed from: k */
    public final List f16024k;

    /* JADX INFO: renamed from: l */
    public final pc7 f16025l;

    /* JADX INFO: renamed from: m */
    public final List f16026m;

    /* JADX INFO: renamed from: n */
    public final List f16027n;

    /* JADX INFO: renamed from: o */
    public final List f16028o;

    /* JADX INFO: renamed from: p */
    public final long f16029p;

    public jc7(C0066bp c0066bp, long j, long j2, long j3, long j4, Long l, bd7 bd7Var, boolean z, t07 t07Var, String str, List list, pc7 pc7Var, List list2, List list3, List list4, long j5) {
        this.f16014a = c0066bp;
        this.f16015b = j;
        this.f16016c = j2;
        this.f16017d = j3;
        this.f16018e = j4;
        this.f16019f = l;
        this.f16020g = bd7Var;
        this.f16021h = z;
        this.f16022i = t07Var;
        this.f16023j = str;
        this.f16024k = list;
        this.f16025l = pc7Var;
        this.f16026m = list2;
        this.f16027n = list3;
        this.f16028o = list4;
        this.f16029p = j5;
    }

    /* JADX INFO: renamed from: a */
    public static jc7 m5560a(jc7 jc7Var, C0066bp c0066bp, long j, long j2, long j3, long j4, Long l, bd7 bd7Var, t07 t07Var, String str, List list, pc7 pc7Var, List list2, List list3, List list4, long j5, int i) {
        C0066bp c0066bp2 = (i & 1) != 0 ? jc7Var.f16014a : c0066bp;
        long j6 = (i & 2) != 0 ? jc7Var.f16015b : j;
        long j7 = (i & 4) != 0 ? jc7Var.f16016c : j2;
        long j8 = (i & 8) != 0 ? jc7Var.f16017d : j3;
        long j9 = (i & 16) != 0 ? jc7Var.f16018e : j4;
        Long l2 = (i & 32) != 0 ? jc7Var.f16019f : l;
        bd7 bd7Var2 = (i & 64) != 0 ? jc7Var.f16020g : bd7Var;
        boolean z = (i & 128) != 0 ? jc7Var.f16021h : true;
        t07 t07Var2 = (i & 256) != 0 ? jc7Var.f16022i : t07Var;
        String str2 = (i & 512) != 0 ? jc7Var.f16023j : str;
        C0066bp c0066bp3 = c0066bp2;
        List list5 = (i & 1024) != 0 ? jc7Var.f16024k : list;
        pc7 pc7Var2 = (i & 2048) != 0 ? jc7Var.f16025l : pc7Var;
        List list6 = (i & 4096) != 0 ? jc7Var.f16026m : list2;
        List list7 = (i & 8192) != 0 ? jc7Var.f16027n : list3;
        List list8 = (i & 16384) != 0 ? jc7Var.f16028o : list4;
        long j10 = (i & 32768) != 0 ? jc7Var.f16029p : j5;
        jc7Var.getClass();
        return new jc7(c0066bp3, j6, j7, j8, j9, l2, bd7Var2, z, t07Var2, str2, list5, pc7Var2, list6, list7, list8, j10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jc7)) {
            return false;
        }
        jc7 jc7Var = (jc7) obj;
        return z14.m12812k(this.f16014a, jc7Var.f16014a) && this.f16015b == jc7Var.f16015b && this.f16016c == jc7Var.f16016c && this.f16017d == jc7Var.f16017d && this.f16018e == jc7Var.f16018e && z14.m12812k(this.f16019f, jc7Var.f16019f) && z14.m12812k(this.f16020g, jc7Var.f16020g) && this.f16021h == jc7Var.f16021h && z14.m12812k(this.f16022i, jc7Var.f16022i) && z14.m12812k(this.f16023j, jc7Var.f16023j) && this.f16024k.equals(jc7Var.f16024k) && z14.m12812k(this.f16025l, jc7Var.f16025l) && this.f16026m.equals(jc7Var.f16026m) && this.f16027n.equals(jc7Var.f16027n) && this.f16028o.equals(jc7Var.f16028o) && this.f16029p == jc7Var.f16029p;
    }

    public final int hashCode() {
        C0066bp c0066bp = this.f16014a;
        int iM10161d = tc5.m10161d(tc5.m10161d(tc5.m10161d(tc5.m10161d((c0066bp == null ? 0 : c0066bp.hashCode()) * 31, 31, this.f16015b), 31, this.f16016c), 31, this.f16017d), 31, this.f16018e);
        Long l = this.f16019f;
        int iHashCode = (iM10161d + (l == null ? 0 : l.hashCode())) * 31;
        bd7 bd7Var = this.f16020g;
        int iM11683b = wv8.m11683b((iHashCode + (bd7Var == null ? 0 : bd7Var.hashCode())) * 31, 31, this.f16021h);
        t07 t07Var = this.f16022i;
        int iHashCode2 = (iM11683b + (t07Var == null ? 0 : t07Var.hashCode())) * 31;
        String str = this.f16023j;
        int iM11682a = wv8.m11682a((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.f16024k);
        pc7 pc7Var = this.f16025l;
        return Long.hashCode(this.f16029p) + wv8.m11682a(wv8.m11682a(wv8.m11682a((iM11682a + (pc7Var != null ? pc7Var.hashCode() : 0)) * 31, 31, this.f16026m), 31, this.f16027n), 31, this.f16028o);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PushBridgeState(platform=");
        sb.append(this.f16014a);
        sb.append(", sequence=");
        sb.append(this.f16015b);
        tc5.m10182y(sb, ", invalidation=", this.f16016c, ", historyInvalidation=");
        sb.append(this.f16017d);
        tc5.m10182y(sb, ", historyInvalidationBaseline=", this.f16018e, ", expectedRequestId=");
        sb.append(this.f16019f);
        sb.append(", registration=");
        sb.append(this.f16020g);
        sb.append(", authorizationResolved=");
        sb.append(this.f16021h);
        sb.append(", identity=");
        sb.append(this.f16022i);
        sb.append(", recipientLaneId=");
        sb.append(this.f16023j);
        sb.append(", opened=");
        sb.append(this.f16024k);
        sb.append(", received=");
        sb.append(this.f16025l);
        sb.append(", openedHistory=");
        sb.append(this.f16026m);
        sb.append(", receivedHistory=");
        sb.append(this.f16027n);
        sb.append(", systemNotificationHistory=");
        sb.append(this.f16028o);
        sb.append(", systemNotificationGeneration=");
        return ml1.m7223k(this.f16029p, ")", sb);
    }
}
