package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class je1 implements oe1 {

    /* JADX INFO: renamed from: a */
    public final pd4 f16094a;

    /* JADX INFO: renamed from: b */
    public final boolean f16095b;

    /* JADX INFO: renamed from: c */
    public final String f16096c;

    /* JADX INFO: renamed from: d */
    public final String f16097d;

    static {
        od4 od4Var = pd4.Companion;
    }

    public je1(pd4 pd4Var, boolean z, String str) {
        pd4Var.getClass();
        str.getClass();
        this.f16094a = pd4Var;
        this.f16095b = z;
        this.f16096c = str;
        this.f16097d = wv8.m11687f("comment:", str, ":", pd4Var.f27138a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof je1)) {
            return false;
        }
        je1 je1Var = (je1) obj;
        return z14.m12812k(this.f16094a, je1Var.f16094a) && this.f16095b == je1Var.f16095b && z14.m12812k(this.f16096c, je1Var.f16096c);
    }

    @Override // p000.oe1
    public final String getKey() {
        return this.f16097d;
    }

    public final int hashCode() {
        return this.f16096c.hashCode() + wv8.m11683b(this.f16094a.hashCode() * 31, 31, this.f16095b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Comment(value=");
        sb.append(this.f16094a);
        sb.append(", isReply=");
        sb.append(this.f16095b);
        sb.append(", parentId=");
        return ov6.m8187o(sb, this.f16096c, ")");
    }
}
