package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sa6 {

    /* JADX INFO: renamed from: v */
    public static final int f32006v;

    /* JADX INFO: renamed from: a */
    public final List f32007a;

    /* JADX INFO: renamed from: b */
    public final int f32008b;

    /* JADX INFO: renamed from: c */
    public final xa6 f32009c;

    /* JADX INFO: renamed from: d */
    public final boolean f32010d;

    /* JADX INFO: renamed from: e */
    public final boolean f32011e;

    /* JADX INFO: renamed from: f */
    public final long f32012f;

    /* JADX INFO: renamed from: g */
    public final long f32013g;

    /* JADX INFO: renamed from: h */
    public final String f32014h;

    /* JADX INFO: renamed from: i */
    public final s96 f32015i;

    /* JADX INFO: renamed from: j */
    public final boolean f32016j;

    /* JADX INFO: renamed from: k */
    public final t96 f32017k;

    /* JADX INFO: renamed from: l */
    public final String f32018l;

    /* JADX INFO: renamed from: m */
    public final String f32019m;

    /* JADX INFO: renamed from: n */
    public final List f32020n;

    /* JADX INFO: renamed from: o */
    public final e19 f32021o;

    /* JADX INFO: renamed from: p */
    public final e19 f32022p;

    /* JADX INFO: renamed from: q */
    public final String f32023q;

    /* JADX INFO: renamed from: r */
    public final e19 f32024r;

    /* JADX INFO: renamed from: s */
    public final s86 f32025s;

    /* JADX INFO: renamed from: t */
    public final r86 f32026t;

    /* JADX INFO: renamed from: u */
    public final boolean f32027u;

    static {
        byte b = r86.f30129c;
        List list = s86.f31793b;
        f32006v = 8;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public sa6(ArrayList arrayList, int i, xa6 xa6Var, long j, long j2, s96 s96Var, boolean z, t96 t96Var, String str, int i2) {
        int i3 = i2 & 1;
        wn2 wn2Var = wn2.f38991i;
        this(i3 != 0 ? wn2Var : arrayList, (i2 & 2) != 0 ? -1 : i, (i2 & 4) != 0 ? xa6.f40016i : xa6Var, false, false, (i2 & 32) != 0 ? 0L : j, (i2 & 64) != 0 ? 0L : j2, null, (i2 & 256) != 0 ? null : s96Var, (i2 & 512) != 0 ? false : z, (i2 & 1024) != 0 ? t96.f33582i : t96Var, null, (i2 & 4096) != 0 ? null : str, wn2Var, e19.f7035j, null, null, null, new s86(), r86.f30130d, false);
    }

    /* JADX INFO: renamed from: a */
    public static sa6 m9707a(sa6 sa6Var, ArrayList arrayList, int i, xa6 xa6Var, boolean z, boolean z2, long j, long j2, String str, s96 s96Var, boolean z3, t96 t96Var, String str2, String str3, ArrayList arrayList2, e19 e19Var, e19 e19Var2, String str4, e19 e19Var3, s86 s86Var, r86 r86Var, boolean z4, int i2) {
        List list = (i2 & 1) != 0 ? sa6Var.f32007a : arrayList;
        int i3 = (i2 & 2) != 0 ? sa6Var.f32008b : i;
        xa6 xa6Var2 = (i2 & 4) != 0 ? sa6Var.f32009c : xa6Var;
        boolean z5 = (i2 & 8) != 0 ? sa6Var.f32010d : z;
        boolean z6 = (i2 & 16) != 0 ? sa6Var.f32011e : z2;
        long j3 = (i2 & 32) != 0 ? sa6Var.f32012f : j;
        long j4 = (i2 & 64) != 0 ? sa6Var.f32013g : j2;
        String str5 = (i2 & 128) != 0 ? sa6Var.f32014h : str;
        s96 s96Var2 = (i2 & 256) != 0 ? sa6Var.f32015i : s96Var;
        boolean z7 = (i2 & 512) != 0 ? sa6Var.f32016j : z3;
        t96 t96Var2 = (i2 & 1024) != 0 ? sa6Var.f32017k : t96Var;
        String str6 = (i2 & 2048) != 0 ? sa6Var.f32018l : str2;
        List list2 = list;
        String str7 = (i2 & 4096) != 0 ? sa6Var.f32019m : str3;
        List list3 = (i2 & 8192) != 0 ? sa6Var.f32020n : arrayList2;
        e19 e19Var4 = (i2 & 16384) != 0 ? sa6Var.f32021o : e19Var;
        e19 e19Var5 = (i2 & 32768) != 0 ? sa6Var.f32022p : e19Var2;
        String str8 = (i2 & 65536) != 0 ? sa6Var.f32023q : str4;
        e19 e19Var6 = (i2 & 131072) != 0 ? sa6Var.f32024r : e19Var3;
        s86 s86Var2 = (i2 & 262144) != 0 ? sa6Var.f32025s : s86Var;
        r86 r86Var2 = (i2 & 524288) != 0 ? sa6Var.f32026t : r86Var;
        boolean z8 = (i2 & 1048576) != 0 ? sa6Var.f32027u : z4;
        sa6Var.getClass();
        list2.getClass();
        xa6Var2.getClass();
        t96Var2.getClass();
        list3.getClass();
        e19Var4.getClass();
        s86Var2.getClass();
        return new sa6(list2, i3, xa6Var2, z5, z6, j3, j4, str5, s96Var2, z7, t96Var2, str6, str7, list3, e19Var4, e19Var5, str8, e19Var6, s86Var2, r86Var2, z8);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m9708b() {
        int i = this.f32008b;
        return i >= 0 && i < zl5.m13046y(this.f32007a);
    }

    /* JADX INFO: renamed from: c */
    public final j39 m9709c() {
        return (j39) xb1.m12061l0(this.f32008b, this.f32007a);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m9710d() {
        return this.f32017k == t96.f33583j && this.f32019m == null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sa6)) {
            return false;
        }
        sa6 sa6Var = (sa6) obj;
        return z14.m12812k(this.f32007a, sa6Var.f32007a) && this.f32008b == sa6Var.f32008b && this.f32009c == sa6Var.f32009c && this.f32010d == sa6Var.f32010d && this.f32011e == sa6Var.f32011e && this.f32012f == sa6Var.f32012f && this.f32013g == sa6Var.f32013g && z14.m12812k(this.f32014h, sa6Var.f32014h) && z14.m12812k(this.f32015i, sa6Var.f32015i) && this.f32016j == sa6Var.f32016j && this.f32017k == sa6Var.f32017k && z14.m12812k(this.f32018l, sa6Var.f32018l) && z14.m12812k(this.f32019m, sa6Var.f32019m) && z14.m12812k(this.f32020n, sa6Var.f32020n) && this.f32021o == sa6Var.f32021o && this.f32022p == sa6Var.f32022p && z14.m12812k(this.f32023q, sa6Var.f32023q) && this.f32024r == sa6Var.f32024r && z14.m12812k(this.f32025s, sa6Var.f32025s) && z14.m12812k(this.f32026t, sa6Var.f32026t) && this.f32027u == sa6Var.f32027u;
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(tc5.m10161d(wv8.m11683b(wv8.m11683b((this.f32009c.hashCode() + tc5.m10160c(this.f32008b, this.f32007a.hashCode() * 31, 31)) * 31, 31, this.f32010d), 31, this.f32011e), 31, this.f32012f), 31, this.f32013g);
        String str = this.f32014h;
        int iHashCode = (iM10161d + (str == null ? 0 : str.hashCode())) * 31;
        s96 s96Var = this.f32015i;
        int iHashCode2 = (this.f32017k.hashCode() + wv8.m11683b((iHashCode + (s96Var == null ? 0 : s96Var.hashCode())) * 31, 31, this.f32016j)) * 31;
        String str2 = this.f32018l;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f32019m;
        int iHashCode4 = (this.f32021o.hashCode() + wv8.m11682a((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f32020n)) * 31;
        e19 e19Var = this.f32022p;
        int iHashCode5 = (iHashCode4 + (e19Var == null ? 0 : e19Var.hashCode())) * 31;
        String str4 = this.f32023q;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        e19 e19Var2 = this.f32024r;
        int iHashCode7 = (this.f32025s.f31794a.hashCode() + ((iHashCode6 + (e19Var2 == null ? 0 : e19Var2.hashCode())) * 31)) * 31;
        r86 r86Var = this.f32026t;
        return Boolean.hashCode(this.f32027u) + ((iHashCode7 + (r86Var != null ? r86Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState(queue=");
        sb.append(this.f32007a);
        sb.append(", currentIndex=");
        sb.append(this.f32008b);
        sb.append(", status=");
        sb.append(this.f32009c);
        sb.append(", isPlaying=");
        sb.append(this.f32010d);
        sb.append(", playWhenReady=");
        sb.append(this.f32011e);
        sb.append(", positionMs=");
        sb.append(this.f32012f);
        tc5.m10182y(sb, ", durationMs=", this.f32013g, ", errorMessage=");
        sb.append(this.f32014h);
        sb.append(", queueSource=");
        sb.append(this.f32015i);
        sb.append(", shuffleEnabled=");
        sb.append(this.f32016j);
        sb.append(", repeatMode=");
        sb.append(this.f32017k);
        sb.append(", personalWaveLoadingId=");
        ml1.m7235w(sb, this.f32018l, ", activePersonalWaveId=", this.f32019m, ", queueEntryKeys=");
        sb.append(this.f32020n);
        sb.append(", trackEffect=");
        sb.append(this.f32021o);
        sb.append(", pendingTrackEffect=");
        sb.append(this.f32022p);
        sb.append(", trackEffectError=");
        sb.append(this.f32023q);
        sb.append(", trackEffectLimitReached=");
        sb.append(this.f32024r);
        sb.append(", equalizer=");
        sb.append(this.f32025s);
        sb.append(", equalizerPreset=");
        sb.append(this.f32026t);
        sb.append(", isLossless=");
        sb.append(this.f32027u);
        sb.append(")");
        return sb.toString();
    }

    public sa6(List list, int i, xa6 xa6Var, boolean z, boolean z2, long j, long j2, String str, s96 s96Var, boolean z3, t96 t96Var, String str2, String str3, List list2, e19 e19Var, e19 e19Var2, String str4, e19 e19Var3, s86 s86Var, r86 r86Var, boolean z4) {
        t96Var.getClass();
        this.f32007a = list;
        this.f32008b = i;
        this.f32009c = xa6Var;
        this.f32010d = z;
        this.f32011e = z2;
        this.f32012f = j;
        this.f32013g = j2;
        this.f32014h = str;
        this.f32015i = s96Var;
        this.f32016j = z3;
        this.f32017k = t96Var;
        this.f32018l = str2;
        this.f32019m = str3;
        this.f32020n = list2;
        this.f32021o = e19Var;
        this.f32022p = e19Var2;
        this.f32023q = str4;
        this.f32024r = e19Var3;
        this.f32025s = s86Var;
        this.f32026t = r86Var;
        this.f32027u = z4;
    }
}
