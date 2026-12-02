package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class wi7 {
    public static final vi7 Companion = new vi7();

    /* JADX INFO: renamed from: j */
    public static final kf4[] f38818j;

    /* JADX INFO: renamed from: a */
    public final String f38819a;

    /* JADX INFO: renamed from: b */
    public final dj7 f38820b;

    /* JADX INFO: renamed from: c */
    public final String f38821c;

    /* JADX INFO: renamed from: d */
    public final String f38822d;

    /* JADX INFO: renamed from: e */
    public final String f38823e;

    /* JADX INFO: renamed from: f */
    public final List f38824f;

    /* JADX INFO: renamed from: g */
    public final String f38825g;

    /* JADX INFO: renamed from: h */
    public final long f38826h;

    /* JADX INFO: renamed from: i */
    public final Long f38827i;

    static {
        gf7 gf7Var = new gf7((byte) 19);
        hj4 hj4Var = hj4.f12910j;
        f38818j = new kf4[]{null, o99.m7840K(hj4Var, gf7Var), null, null, null, o99.m7840K(hj4Var, new gf7((byte) 20)), null, null, null};
    }

    public /* synthetic */ wi7(int i, String str, dj7 dj7Var, String str2, String str3, String str4, List list, String str5, long j, Long l) {
        if (135 != (i & 135)) {
            s85.m9651F(i, 135, ui7.f35738a.mo24e());
            throw null;
        }
        this.f38819a = str;
        this.f38820b = dj7Var;
        this.f38821c = str2;
        if ((i & 8) == 0) {
            this.f38822d = null;
        } else {
            this.f38822d = str3;
        }
        if ((i & 16) == 0) {
            this.f38823e = null;
        } else {
            this.f38823e = str4;
        }
        if ((i & 32) == 0) {
            this.f38824f = wn2.f38991i;
        } else {
            this.f38824f = list;
        }
        if ((i & 64) == 0) {
            this.f38825g = null;
        } else {
            this.f38825g = str5;
        }
        this.f38826h = j;
        if ((i & 256) == 0) {
            this.f38827i = null;
        } else {
            this.f38827i = l;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wi7)) {
            return false;
        }
        wi7 wi7Var = (wi7) obj;
        return z14.m12812k(this.f38819a, wi7Var.f38819a) && this.f38820b == wi7Var.f38820b && z14.m12812k(this.f38821c, wi7Var.f38821c) && z14.m12812k(this.f38822d, wi7Var.f38822d) && z14.m12812k(this.f38823e, wi7Var.f38823e) && z14.m12812k(this.f38824f, wi7Var.f38824f) && z14.m12812k(this.f38825g, wi7Var.f38825g) && this.f38826h == wi7Var.f38826h && z14.m12812k(this.f38827i, wi7Var.f38827i);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c((this.f38820b.hashCode() + (this.f38819a.hashCode() * 31)) * 31, this.f38821c, 31);
        String str = this.f38822d;
        int iHashCode = (iM11684c + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f38823e;
        int iM11682a = wv8.m11682a((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f38824f);
        String str3 = this.f38825g;
        int iM10161d = tc5.m10161d((iM11682a + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f38826h);
        Long l = this.f38827i;
        return iM10161d + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecommendationWaveResponse(waveId=");
        sb.append(this.f38819a);
        sb.append(", status=");
        sb.append(this.f38820b);
        sb.append(", cursor=");
        ml1.m7235w(sb, this.f38821c, ", nextCursor=", this.f38822d, ", playlistId=");
        sb.append(this.f38823e);
        sb.append(", tracks=");
        sb.append(this.f38824f);
        sb.append(", modelVersion=");
        sb.append(this.f38825g);
        sb.append(", expiresAt=");
        sb.append(this.f38826h);
        sb.append(", retryAfterMs=");
        sb.append(this.f38827i);
        sb.append(")");
        return sb.toString();
    }
}
