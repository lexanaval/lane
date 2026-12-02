package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class vk2 {
    public static final uk2 Companion = new uk2();

    /* JADX INFO: renamed from: g */
    public static final kf4[] f37209g = {null, null, o99.m7840K(hj4.f12910j, new xj2((byte) 2)), null, null, null};

    /* JADX INFO: renamed from: a */
    public final String f37210a;

    /* JADX INFO: renamed from: b */
    public final String f37211b;

    /* JADX INFO: renamed from: c */
    public final List f37212c;

    /* JADX INFO: renamed from: d */
    public final ng2 f37213d;

    /* JADX INFO: renamed from: e */
    public final String f37214e;

    /* JADX INFO: renamed from: f */
    public final Long f37215f;

    public /* synthetic */ vk2(int i, String str, String str2, List list, ng2 ng2Var, String str3, Long l) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, tk2.f34213a.mo24e());
            throw null;
        }
        this.f37210a = str;
        this.f37211b = str2;
        this.f37212c = list;
        if ((i & 8) == 0) {
            this.f37213d = null;
        } else {
            this.f37213d = ng2Var;
        }
        if ((i & 16) == 0) {
            this.f37214e = null;
        } else {
            this.f37214e = str3;
        }
        if ((i & 32) == 0) {
            this.f37215f = null;
        } else {
            this.f37215f = l;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vk2)) {
            return false;
        }
        vk2 vk2Var = (vk2) obj;
        return z14.m12812k(this.f37210a, vk2Var.f37210a) && z14.m12812k(this.f37211b, vk2Var.f37211b) && z14.m12812k(this.f37212c, vk2Var.f37212c) && z14.m12812k(this.f37213d, vk2Var.f37213d) && z14.m12812k(this.f37214e, vk2Var.f37214e) && z14.m12812k(this.f37215f, vk2Var.f37215f);
    }

    public final int hashCode() {
        int iM11682a = wv8.m11682a(wv8.m11684c(this.f37210a.hashCode() * 31, this.f37211b, 31), 31, this.f37212c);
        ng2 ng2Var = this.f37213d;
        int iHashCode = (iM11682a + (ng2Var == null ? 0 : ng2Var.hashCode())) * 31;
        String str = this.f37214e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.f37215f;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("EchoTrackData(id=", this.f37210a, ", title=", this.f37211b, ", artistIds=");
        sbM7228p.append(this.f37212c);
        sbM7228p.append(", cover=");
        sbM7228p.append(this.f37213d);
        sbM7228p.append(", albumId=");
        sbM7228p.append(this.f37214e);
        sbM7228p.append(", plays=");
        sbM7228p.append(this.f37215f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public vk2(String str, String str2, List list, ng2 ng2Var, String str3, Long l) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.f37210a = str;
        this.f37211b = str2;
        this.f37212c = list;
        this.f37213d = ng2Var;
        this.f37214e = str3;
        this.f37215f = l;
    }
}
