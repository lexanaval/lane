package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rw8 {

    /* JADX INFO: renamed from: a */
    public final C0699st f31251a;

    /* JADX INFO: renamed from: b */
    public final lx8 f31252b;

    /* JADX INFO: renamed from: c */
    public final List f31253c;

    /* JADX INFO: renamed from: d */
    public final int f31254d;

    /* JADX INFO: renamed from: e */
    public final boolean f31255e;

    /* JADX INFO: renamed from: f */
    public final int f31256f;

    /* JADX INFO: renamed from: g */
    public final e42 f31257g;

    /* JADX INFO: renamed from: h */
    public final ce4 f31258h;

    /* JADX INFO: renamed from: i */
    public final j03 f31259i;

    /* JADX INFO: renamed from: j */
    public final long f31260j;

    public rw8(C0699st c0699st, lx8 lx8Var, List list, int i, boolean z, int i2, e42 e42Var, ce4 ce4Var, j03 j03Var, long j) {
        this.f31251a = c0699st;
        this.f31252b = lx8Var;
        this.f31253c = list;
        this.f31254d = i;
        this.f31255e = z;
        this.f31256f = i2;
        this.f31257g = e42Var;
        this.f31258h = ce4Var;
        this.f31259i = j03Var;
        this.f31260j = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rw8)) {
            return false;
        }
        rw8 rw8Var = (rw8) obj;
        return z14.m12812k(this.f31251a, rw8Var.f31251a) && z14.m12812k(this.f31252b, rw8Var.f31252b) && z14.m12812k(this.f31253c, rw8Var.f31253c) && this.f31254d == rw8Var.f31254d && this.f31255e == rw8Var.f31255e && this.f31256f == rw8Var.f31256f && z14.m12812k(this.f31257g, rw8Var.f31257g) && this.f31258h == rw8Var.f31258h && z14.m12812k(this.f31259i, rw8Var.f31259i) && nl1.m7597b(this.f31260j, rw8Var.f31260j);
    }

    public final int hashCode() {
        return Long.hashCode(this.f31260j) + ((this.f31259i.hashCode() + ((this.f31258h.hashCode() + ((this.f31257g.hashCode() + tc5.m10160c(this.f31256f, wv8.m11683b((wv8.m11682a(wv8.m11685d(this.f31252b, this.f31251a.hashCode() * 31, 31), 31, this.f31253c) + this.f31254d) * 31, 31, this.f31255e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String strM8838G = qp4.m8838G(this.f31256f);
        String strM7607l = nl1.m7607l(this.f31260j);
        StringBuilder sb = new StringBuilder("TextLayoutInput(text=");
        sb.append((Object) this.f31251a);
        sb.append(", style=");
        sb.append(this.f31252b);
        sb.append(", placeholders=");
        sb.append(this.f31253c);
        sb.append(", maxLines=");
        sb.append(this.f31254d);
        sb.append(", softWrap=");
        tc5.m10156A(sb, this.f31255e, ", overflow=", strM8838G, ", density=");
        sb.append(this.f31257g);
        sb.append(", layoutDirection=");
        sb.append(this.f31258h);
        sb.append(", fontFamilyResolver=");
        sb.append(this.f31259i);
        sb.append(", constraints=");
        sb.append(strM7607l);
        sb.append(")");
        return sb.toString();
    }
}
