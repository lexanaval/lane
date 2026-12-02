package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cn6 {

    /* JADX INFO: renamed from: a */
    public final wr6 f4672a;

    /* JADX INFO: renamed from: b */
    public final String f4673b;

    /* JADX INFO: renamed from: c */
    public final List f4674c;

    /* JADX INFO: renamed from: d */
    public boolean f4675d = false;

    public cn6(wr6 wr6Var, String str, List list) {
        this.f4672a = wr6Var;
        this.f4673b = str;
        this.f4674c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cn6)) {
            return false;
        }
        cn6 cn6Var = (cn6) obj;
        return this.f4672a.equals(cn6Var.f4672a) && this.f4673b.equals(cn6Var.f4673b) && this.f4674c.equals(cn6Var.f4674c) && this.f4675d == cn6Var.f4675d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4675d) + wv8.m11682a(wv8.m11684c(this.f4672a.hashCode() * 31, this.f4673b, 31), 31, this.f4674c);
    }

    public final String toString() {
        return "FrozenTrackEdit(request=" + this.f4672a + ", logicalBody=" + this.f4673b + ", previewTrackIds=" + this.f4674c + ", uncertain=" + this.f4675d + ")";
    }
}
