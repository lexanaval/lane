package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ak2 {
    public static final zj2 Companion = new zj2();

    /* JADX INFO: renamed from: j */
    public static final kf4[] f958j;

    /* JADX INFO: renamed from: a */
    public final Long f959a;

    /* JADX INFO: renamed from: b */
    public final long f960b;

    /* JADX INFO: renamed from: c */
    public final Integer f961c;

    /* JADX INFO: renamed from: d */
    public final List f962d;

    /* JADX INFO: renamed from: e */
    public final Map f963e;

    /* JADX INFO: renamed from: f */
    public final Map f964f;

    /* JADX INFO: renamed from: g */
    public final long f965g;

    /* JADX INFO: renamed from: h */
    public final long f966h;

    /* JADX INFO: renamed from: i */
    public final String f967i;

    static {
        td2 td2Var = new td2((byte) 28);
        hj4 hj4Var = hj4.f12910j;
        f958j = new kf4[]{null, null, null, o99.m7840K(hj4Var, td2Var), o99.m7840K(hj4Var, new td2((byte) 29)), o99.m7840K(hj4Var, new xj2((byte) 0)), null, null, null};
    }

    public /* synthetic */ ak2(int i, Long l, long j, Integer num, List list, Map map, Map map2, long j2, long j3, String str) {
        if (506 != (i & 506)) {
            s85.m9651F(i, 506, yj2.f41959a.mo24e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.f959a = null;
        } else {
            this.f959a = l;
        }
        this.f960b = j;
        if ((i & 4) == 0) {
            this.f961c = null;
        } else {
            this.f961c = num;
        }
        this.f962d = list;
        this.f963e = map;
        this.f964f = map2;
        this.f965g = j2;
        this.f966h = j3;
        this.f967i = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ak2)) {
            return false;
        }
        ak2 ak2Var = (ak2) obj;
        return z14.m12812k(this.f959a, ak2Var.f959a) && this.f960b == ak2Var.f960b && z14.m12812k(this.f961c, ak2Var.f961c) && z14.m12812k(this.f962d, ak2Var.f962d) && z14.m12812k(this.f963e, ak2Var.f963e) && z14.m12812k(this.f964f, ak2Var.f964f) && this.f965g == ak2Var.f965g && this.f966h == ak2Var.f966h && z14.m12812k(this.f967i, ak2Var.f967i);
    }

    public final int hashCode() {
        Long l = this.f959a;
        int iM10161d = tc5.m10161d((l == null ? 0 : l.hashCode()) * 31, 31, this.f960b);
        Integer num = this.f961c;
        return this.f967i.hashCode() + tc5.m10161d(tc5.m10161d(tc5.m10162e(this.f964f, tc5.m10162e(this.f963e, wv8.m11682a((iM10161d + (num != null ? num.hashCode() : 0)) * 31, 31, this.f962d), 31), 31), 31, this.f965g), 31, this.f966h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EchoSummary(estimatedListeningSeconds=");
        sb.append(this.f959a);
        sb.append(", durationCoveredPlays=");
        sb.append(this.f960b);
        sb.append(", peakMonth=");
        sb.append(this.f961c);
        sb.append(", months=");
        sb.append(this.f962d);
        sb.append(", artistEstimatedListeningSeconds=");
        sb.append(this.f963e);
        sb.append(", albumEstimatedListeningSeconds=");
        sb.append(this.f964f);
        tc5.m10182y(sb, ", periodStart=", this.f965g, ", periodEndExclusive=");
        tc5.m10181x(sb, this.f966h, ", timezone=", this.f967i);
        sb.append(")");
        return sb.toString();
    }
}
