package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class wr6 {
    public static final vr6 Companion = new vr6();

    /* JADX INFO: renamed from: d */
    public static final kf4[] f39168d = {null, null, o99.m7840K(hj4.f12910j, new v96((byte) 23))};

    /* JADX INFO: renamed from: a */
    public final String f39169a;

    /* JADX INFO: renamed from: b */
    public final long f39170b;

    /* JADX INFO: renamed from: c */
    public final List f39171c;

    public /* synthetic */ wr6(int i, String str, long j, List list) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, ur6.f36053a.mo24e());
            throw null;
        }
        this.f39169a = str;
        this.f39170b = j;
        this.f39171c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wr6)) {
            return false;
        }
        wr6 wr6Var = (wr6) obj;
        return z14.m12812k(this.f39169a, wr6Var.f39169a) && this.f39170b == wr6Var.f39170b && z14.m12812k(this.f39171c, wr6Var.f39171c);
    }

    public final int hashCode() {
        return this.f39171c.hashCode() + tc5.m10161d(this.f39169a.hashCode() * 31, 31, this.f39170b);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f39170b, "PlaylistTrackEditsRequest(requestId=", this.f39169a, ", expectedVersion=");
        sbM10177t.append(", operations=");
        sbM10177t.append(this.f39171c);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }

    public wr6(String str, long j, List list) {
        this.f39169a = str;
        this.f39170b = j;
        this.f39171c = list;
    }
}
