package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ff2 {
    public static final ef2 Companion = new ef2();

    /* JADX INFO: renamed from: g */
    public static final kf4[] f9299g = {null, null, o99.m7840K(hj4.f12910j, new td2((byte) 7)), null, null, null};

    /* JADX INFO: renamed from: a */
    public final String f9300a;

    /* JADX INFO: renamed from: b */
    public final String f9301b;

    /* JADX INFO: renamed from: c */
    public final List f9302c;

    /* JADX INFO: renamed from: d */
    public final ng2 f9303d;

    /* JADX INFO: renamed from: e */
    public final Long f9304e;

    /* JADX INFO: renamed from: f */
    public final Long f9305f;

    public /* synthetic */ ff2(int i, String str, String str2, List list, ng2 ng2Var, Long l, Long l2) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, df2.f6035a.mo24e());
            throw null;
        }
        this.f9300a = str;
        this.f9301b = str2;
        this.f9302c = list;
        if ((i & 8) == 0) {
            this.f9303d = null;
        } else {
            this.f9303d = ng2Var;
        }
        if ((i & 16) == 0) {
            this.f9304e = null;
        } else {
            this.f9304e = l;
        }
        if ((i & 32) == 0) {
            this.f9305f = null;
        } else {
            this.f9305f = l2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ff2)) {
            return false;
        }
        ff2 ff2Var = (ff2) obj;
        return z14.m12812k(this.f9300a, ff2Var.f9300a) && z14.m12812k(this.f9301b, ff2Var.f9301b) && z14.m12812k(this.f9302c, ff2Var.f9302c) && z14.m12812k(this.f9303d, ff2Var.f9303d) && z14.m12812k(this.f9304e, ff2Var.f9304e) && z14.m12812k(this.f9305f, ff2Var.f9305f);
    }

    public final int hashCode() {
        int iM11682a = wv8.m11682a(wv8.m11684c(this.f9300a.hashCode() * 31, this.f9301b, 31), 31, this.f9302c);
        ng2 ng2Var = this.f9303d;
        int iHashCode = (iM11682a + (ng2Var == null ? 0 : ng2Var.hashCode())) * 31;
        Long l = this.f9304e;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f9305f;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("EchoAlbumData(id=", this.f9300a, ", title=", this.f9301b, ", artistIds=");
        sbM7228p.append(this.f9302c);
        sbM7228p.append(", cover=");
        sbM7228p.append(this.f9303d);
        sbM7228p.append(", plays=");
        sbM7228p.append(this.f9304e);
        sbM7228p.append(", listeningSeconds=");
        sbM7228p.append(this.f9305f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public ff2(String str, String str2, List list, ng2 ng2Var, Long l, Long l2) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.f9300a = str;
        this.f9301b = str2;
        this.f9302c = list;
        this.f9303d = ng2Var;
        this.f9304e = l;
        this.f9305f = l2;
    }
}
