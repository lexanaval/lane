package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class r26 {
    public static final q26 Companion = new q26();

    /* JADX INFO: renamed from: s */
    public static final kf4[] f29804s;

    /* JADX INFO: renamed from: a */
    public final String f29805a;

    /* JADX INFO: renamed from: b */
    public final String f29806b;

    /* JADX INFO: renamed from: c */
    public final ti7 f29807c;

    /* JADX INFO: renamed from: d */
    public final String f29808d;

    /* JADX INFO: renamed from: e */
    public final String f29809e;

    /* JADX INFO: renamed from: f */
    public final Long f29810f;

    /* JADX INFO: renamed from: g */
    public final long f29811g;

    /* JADX INFO: renamed from: h */
    public final String f29812h;

    /* JADX INFO: renamed from: i */
    public final boolean f29813i;

    /* JADX INFO: renamed from: j */
    public final List f29814j;

    /* JADX INFO: renamed from: k */
    public final List f29815k;

    /* JADX INFO: renamed from: l */
    public final int f29816l;

    /* JADX INFO: renamed from: m */
    public final long f29817m;

    /* JADX INFO: renamed from: n */
    public final long f29818n;

    /* JADX INFO: renamed from: o */
    public final boolean f29819o;

    /* JADX INFO: renamed from: p */
    public final String f29820p;

    /* JADX INFO: renamed from: q */
    public final boolean f29821q;

    /* JADX INFO: renamed from: r */
    public final List f29822r;

    static {
        ci5 ci5Var = new ci5((byte) 12);
        hj4 hj4Var = hj4.f12910j;
        f29804s = new kf4[]{null, null, o99.m7840K(hj4Var, ci5Var), null, null, null, null, null, null, o99.m7840K(hj4Var, new ci5((byte) 13)), o99.m7840K(hj4Var, new ci5((byte) 14)), null, null, null, null, null, null, o99.m7840K(hj4Var, new ci5((byte) 15))};
    }

    public /* synthetic */ r26(int i, String str, String str2, ti7 ti7Var, String str3, String str4, Long l, long j, String str5, boolean z, List list, List list2, int i2, long j2, long j3, boolean z2, String str6, boolean z3, List list3) {
        if (79 != (i & 79)) {
            s85.m9651F(i, 79, p26.f26688a.mo24e());
            throw null;
        }
        this.f29805a = str;
        this.f29806b = str2;
        this.f29807c = ti7Var;
        this.f29808d = str3;
        if ((i & 16) == 0) {
            this.f29809e = null;
        } else {
            this.f29809e = str4;
        }
        if ((i & 32) == 0) {
            this.f29810f = null;
        } else {
            this.f29810f = l;
        }
        this.f29811g = j;
        if ((i & 128) == 0) {
            this.f29812h = "0";
        } else {
            this.f29812h = str5;
        }
        if ((i & 256) == 0) {
            this.f29813i = false;
        } else {
            this.f29813i = z;
        }
        int i3 = i & 512;
        wn2 wn2Var = wn2.f38991i;
        if (i3 == 0) {
            this.f29814j = wn2Var;
        } else {
            this.f29814j = list;
        }
        if ((i & 1024) == 0) {
            this.f29815k = wn2Var;
        } else {
            this.f29815k = list2;
        }
        this.f29816l = (i & 2048) == 0 ? -1 : i2;
        if ((i & 4096) == 0) {
            this.f29817m = 0L;
        } else {
            this.f29817m = j2;
        }
        this.f29818n = (i & 8192) != 0 ? j3 : 0L;
        if ((i & 16384) == 0) {
            this.f29819o = false;
        } else {
            this.f29819o = z2;
        }
        this.f29820p = (32768 & i) == 0 ? "Off" : str6;
        if ((65536 & i) == 0) {
            this.f29821q = false;
        } else {
            this.f29821q = z3;
        }
        if ((i & 131072) == 0) {
            this.f29822r = wn2Var;
        } else {
            this.f29822r = list3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static r26 m9143a(r26 r26Var, String str, String str2, ti7 ti7Var, String str3, String str4, Long l, long j, String str5, boolean z, List list, List list2, int i, long j2, long j3, boolean z2, String str6, boolean z3, List list3, int i2) {
        String str7 = (i2 & 1) != 0 ? r26Var.f29805a : str;
        String str8 = (i2 & 2) != 0 ? r26Var.f29806b : str2;
        ti7 ti7Var2 = (i2 & 4) != 0 ? r26Var.f29807c : ti7Var;
        String str9 = (i2 & 8) != 0 ? r26Var.f29808d : str3;
        String str10 = (i2 & 16) != 0 ? r26Var.f29809e : str4;
        Long l2 = (i2 & 32) != 0 ? r26Var.f29810f : l;
        long j4 = (i2 & 64) != 0 ? r26Var.f29811g : j;
        String str11 = (i2 & 128) != 0 ? r26Var.f29812h : str5;
        boolean z4 = (i2 & 256) != 0 ? r26Var.f29813i : z;
        List list4 = (i2 & 512) != 0 ? r26Var.f29814j : list;
        List list5 = (i2 & 1024) != 0 ? r26Var.f29815k : list2;
        int i3 = (i2 & 2048) != 0 ? r26Var.f29816l : i;
        String str12 = str7;
        String str13 = str8;
        long j5 = (i2 & 4096) != 0 ? r26Var.f29817m : j2;
        long j6 = (i2 & 8192) != 0 ? r26Var.f29818n : j3;
        boolean z5 = (i2 & 16384) != 0 ? r26Var.f29819o : z2;
        String str14 = (i2 & 32768) != 0 ? r26Var.f29820p : str6;
        boolean z6 = (i2 & 65536) != 0 ? r26Var.f29821q : z3;
        List list6 = (i2 & 131072) != 0 ? r26Var.f29822r : list3;
        r26Var.getClass();
        str12.getClass();
        str13.getClass();
        ti7Var2.getClass();
        str9.getClass();
        str11.getClass();
        list4.getClass();
        list5.getClass();
        str14.getClass();
        list6.getClass();
        return new r26(str12, str13, ti7Var2, str9, str10, l2, j4, str11, z4, list4, list5, i3, j5, j6, z5, str14, z6, list6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r26)) {
            return false;
        }
        r26 r26Var = (r26) obj;
        return z14.m12812k(this.f29805a, r26Var.f29805a) && z14.m12812k(this.f29806b, r26Var.f29806b) && this.f29807c == r26Var.f29807c && z14.m12812k(this.f29808d, r26Var.f29808d) && z14.m12812k(this.f29809e, r26Var.f29809e) && z14.m12812k(this.f29810f, r26Var.f29810f) && this.f29811g == r26Var.f29811g && z14.m12812k(this.f29812h, r26Var.f29812h) && this.f29813i == r26Var.f29813i && z14.m12812k(this.f29814j, r26Var.f29814j) && z14.m12812k(this.f29815k, r26Var.f29815k) && this.f29816l == r26Var.f29816l && this.f29817m == r26Var.f29817m && this.f29818n == r26Var.f29818n && this.f29819o == r26Var.f29819o && z14.m12812k(this.f29820p, r26Var.f29820p) && this.f29821q == r26Var.f29821q && z14.m12812k(this.f29822r, r26Var.f29822r);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c((this.f29807c.hashCode() + wv8.m11684c(this.f29805a.hashCode() * 31, this.f29806b, 31)) * 31, this.f29808d, 31);
        String str = this.f29809e;
        int iHashCode = (iM11684c + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.f29810f;
        return this.f29822r.hashCode() + wv8.m11683b(wv8.m11684c(wv8.m11683b(tc5.m10161d(tc5.m10161d(tc5.m10160c(this.f29816l, wv8.m11682a(wv8.m11682a(wv8.m11683b(wv8.m11684c(tc5.m10161d((iHashCode + (l != null ? l.hashCode() : 0)) * 31, 31, this.f29811g), this.f29812h, 31), 31, this.f29813i), 31, this.f29814j), 31, this.f29815k), 31), 31, this.f29817m), 31, this.f29818n), 31, this.f29819o), this.f29820p, 31), 31, this.f29821q);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PersonalWaveSession(sourceId=", this.f29805a, ", timezone=", this.f29806b, ", mode=");
        sbM7228p.append(this.f29807c);
        sbM7228p.append(", requestId=");
        sbM7228p.append(this.f29808d);
        sbM7228p.append(", waveId=");
        sbM7228p.append(this.f29809e);
        sbM7228p.append(", expiresAt=");
        sbM7228p.append(this.f29810f);
        sbM7228p.append(", createdAt=");
        tc5.m10181x(sbM7228p, this.f29811g, ", nextCursor=", this.f29812h);
        sbM7228p.append(", exhausted=");
        sbM7228p.append(this.f29813i);
        sbM7228p.append(", items=");
        sbM7228p.append(this.f29814j);
        sbM7228p.append(", queueOrder=");
        sbM7228p.append(this.f29815k);
        sbM7228p.append(", currentIndex=");
        sbM7228p.append(this.f29816l);
        tc5.m10182y(sbM7228p, ", positionMs=", this.f29817m, ", durationMs=");
        sbM7228p.append(this.f29818n);
        sbM7228p.append(", shuffleEnabled=");
        sbM7228p.append(this.f29819o);
        sbM7228p.append(", repeatMode=");
        sbM7228p.append(this.f29820p);
        sbM7228p.append(", ended=");
        sbM7228p.append(this.f29821q);
        sbM7228p.append(", batches=");
        sbM7228p.append(this.f29822r);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public r26(String str, String str2, ti7 ti7Var, String str3, String str4, Long l, long j, String str5, boolean z, List list, List list2, int i, long j2, long j3, boolean z2, String str6, boolean z3, List list3) {
        str.getClass();
        str2.getClass();
        ti7Var.getClass();
        this.f29805a = str;
        this.f29806b = str2;
        this.f29807c = ti7Var;
        this.f29808d = str3;
        this.f29809e = str4;
        this.f29810f = l;
        this.f29811g = j;
        this.f29812h = str5;
        this.f29813i = z;
        this.f29814j = list;
        this.f29815k = list2;
        this.f29816l = i;
        this.f29817m = j2;
        this.f29818n = j3;
        this.f29819o = z2;
        this.f29820p = str6;
        this.f29821q = z3;
        this.f29822r = list3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ r26(String str, String str2, ti7 ti7Var, String str3, long j) {
        wn2 wn2Var = wn2.f38991i;
        this(str, str2, ti7Var, str3, null, null, j, "0", false, wn2Var, wn2Var, -1, 0L, 0L, false, "Off", false, wn2Var);
    }
}
