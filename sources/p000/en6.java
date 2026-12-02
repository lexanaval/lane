package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class en6 {

    /* JADX INFO: renamed from: a */
    public final ul6 f8030a;

    /* JADX INFO: renamed from: b */
    public final List f8031b;

    /* JADX INFO: renamed from: c */
    public ul6 f8032c;

    /* JADX INFO: renamed from: d */
    public List f8033d;

    /* JADX INFO: renamed from: e */
    public cn6 f8034e;

    /* JADX INFO: renamed from: f */
    public boolean f8035f;

    /* JADX INFO: renamed from: g */
    public String f8036g;

    public en6(ul6 ul6Var, List list, ul6 ul6Var2, List list2) {
        ul6Var.getClass();
        ul6Var2.getClass();
        this.f8030a = ul6Var;
        this.f8031b = list;
        this.f8032c = ul6Var2;
        this.f8033d = list2;
        this.f8034e = null;
        this.f8035f = false;
        this.f8036g = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof en6)) {
            return false;
        }
        en6 en6Var = (en6) obj;
        return z14.m12812k(this.f8030a, en6Var.f8030a) && this.f8031b.equals(en6Var.f8031b) && z14.m12812k(this.f8032c, en6Var.f8032c) && this.f8033d.equals(en6Var.f8033d) && z14.m12812k(this.f8034e, en6Var.f8034e) && this.f8035f == en6Var.f8035f && z14.m12812k(this.f8036g, en6Var.f8036g);
    }

    public final int hashCode() {
        int iM11682a = wv8.m11682a((this.f8032c.hashCode() + wv8.m11682a(this.f8030a.hashCode() * 31, 31, this.f8031b)) * 31, 31, this.f8033d);
        cn6 cn6Var = this.f8034e;
        int iM11683b = wv8.m11683b((iM11682a + (cn6Var == null ? 0 : cn6Var.hashCode())) * 31, 31, this.f8035f);
        String str = this.f8036g;
        return iM11683b + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        ul6 ul6Var = this.f8032c;
        List list = this.f8033d;
        cn6 cn6Var = this.f8034e;
        boolean z = this.f8035f;
        String str = this.f8036g;
        StringBuilder sb = new StringBuilder("PendingTrackEdits(initialOrder=");
        sb.append(this.f8030a);
        sb.append(", initialOperations=");
        sb.append(this.f8031b);
        sb.append(", confirmedOrder=");
        sb.append(ul6Var);
        sb.append(", remainingOperations=");
        sb.append(list);
        sb.append(", frozen=");
        sb.append(cn6Var);
        sb.append(", needsFreshOrder=");
        sb.append(z);
        sb.append(", reusedRequestId=");
        return ov6.m8187o(sb, str, ")");
    }
}
