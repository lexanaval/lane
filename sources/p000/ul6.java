package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ul6 {
    public static final tl6 Companion = new tl6();

    /* JADX INFO: renamed from: e */
    public static final kf4[] f35862e = {null, null, o99.m7840K(hj4.f12910j, new v96((byte) 15))};

    /* JADX INFO: renamed from: a */
    public final String f35863a;

    /* JADX INFO: renamed from: b */
    public final long f35864b;

    /* JADX INFO: renamed from: c */
    public final List f35865c;

    /* JADX INFO: renamed from: d */
    public Long f35866d;

    public /* synthetic */ ul6(int i, String str, long j, List list) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, sl6.f32518a.mo24e());
            throw null;
        }
        this.f35863a = str;
        this.f35864b = j;
        this.f35865c = list;
        this.f35866d = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ul6)) {
            return false;
        }
        ul6 ul6Var = (ul6) obj;
        return z14.m12812k(this.f35863a, ul6Var.f35863a) && this.f35864b == ul6Var.f35864b && z14.m12812k(this.f35865c, ul6Var.f35865c);
    }

    public final int hashCode() {
        return this.f35865c.hashCode() + tc5.m10161d(this.f35863a.hashCode() * 31, 31, this.f35864b);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f35864b, "PlaylistOrderSnapshot(playlistId=", this.f35863a, ", version=");
        sbM10177t.append(", trackIds=");
        sbM10177t.append(this.f35865c);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }

    public ul6(String str, long j, List list) {
        str.getClass();
        this.f35863a = str;
        this.f35864b = j;
        this.f35865c = list;
    }
}
