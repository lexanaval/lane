package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q67 {

    /* JADX INFO: renamed from: a */
    public final String f28434a;

    /* JADX INFO: renamed from: b */
    public final boolean f28435b;

    /* JADX INFO: renamed from: c */
    public final String f28436c;

    public q67(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        this.f28434a = str;
        this.f28435b = z;
        this.f28436c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q67)) {
            return false;
        }
        q67 q67Var = (q67) obj;
        return z14.m12812k(this.f28434a, q67Var.f28434a) && this.f28435b == q67Var.f28435b && z14.m12812k(this.f28436c, q67Var.f28436c);
    }

    public final int hashCode() {
        return this.f28436c.hashCode() + wv8.m11683b(this.f28434a.hashCode() * 31, 31, this.f28435b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Target(laneId=");
        sb.append(this.f28434a);
        sb.append(", isSelf=");
        sb.append(this.f28435b);
        sb.append(", ownerName=");
        return ov6.m8187o(sb, this.f28436c, ")");
    }
}
