package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class r11 {
    public static final q11 Companion = new q11();

    /* JADX INFO: renamed from: d */
    public static final kf4[] f29715d;

    /* JADX INFO: renamed from: a */
    public final List f29716a;

    /* JADX INFO: renamed from: b */
    public final Map f29717b;

    /* JADX INFO: renamed from: c */
    public final List f29718c;

    static {
        gp0 gp0Var = new gp0((byte) 14);
        hj4 hj4Var = hj4.f12910j;
        f29715d = new kf4[]{o99.m7840K(hj4Var, gp0Var), o99.m7840K(hj4Var, new gp0((byte) 15)), o99.m7840K(hj4Var, new gp0((byte) 16))};
    }

    public /* synthetic */ r11(int i, List list, Map map, List list2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, p11.f26590a.mo24e());
            throw null;
        }
        this.f29716a = list;
        this.f29717b = map;
        if ((i & 4) == 0) {
            this.f29718c = wn2.f38991i;
        } else {
            this.f29718c = list2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r11)) {
            return false;
        }
        r11 r11Var = (r11) obj;
        return z14.m12812k(this.f29716a, r11Var.f29716a) && z14.m12812k(this.f29717b, r11Var.f29717b) && z14.m12812k(this.f29718c, r11Var.f29718c);
    }

    public final int hashCode() {
        return this.f29718c.hashCode() + tc5.m10162e(this.f29717b, this.f29716a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "BulkInvitationResponse(successful=" + this.f29716a + ", failed=" + this.f29717b + ", invitations=" + this.f29718c + ")";
    }
}
