package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class or0 {
    public static final nr0 Companion = new nr0();

    /* JADX INFO: renamed from: d */
    public static final kf4[] f26094d = {o99.m7840K(hj4.f12910j, new gp0((byte) 6)), null, null};

    /* JADX INFO: renamed from: a */
    public final List f26095a;

    /* JADX INFO: renamed from: b */
    public final int f26096b;

    /* JADX INFO: renamed from: c */
    public final String f26097c;

    public /* synthetic */ or0(int i, int i2, String str, List list) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, mr0.f22657a.mo24e());
            throw null;
        }
        this.f26095a = list;
        this.f26096b = i2;
        if ((i & 4) == 0) {
            this.f26097c = null;
        } else {
            this.f26097c = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof or0)) {
            return false;
        }
        or0 or0Var = (or0) obj;
        return z14.m12812k(this.f26095a, or0Var.f26095a) && this.f26096b == or0Var.f26096b && z14.m12812k(this.f26097c, or0Var.f26097c);
    }

    public final int hashCode() {
        int iM10160c = tc5.m10160c(this.f26096b, this.f26095a.hashCode() * 31, 31);
        String str = this.f26097c;
        return iM10160c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BadgeOwnersPage(items=");
        sb.append(this.f26095a);
        sb.append(", totalCount=");
        sb.append(this.f26096b);
        sb.append(", nextCursor=");
        return ov6.m8187o(sb, this.f26097c, ")");
    }
}
