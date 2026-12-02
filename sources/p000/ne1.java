package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ne1 implements oe1 {

    /* JADX INFO: renamed from: a */
    public final String f23713a;

    /* JADX INFO: renamed from: b */
    public final long f23714b;

    /* JADX INFO: renamed from: c */
    public final boolean f23715c;

    /* JADX INFO: renamed from: d */
    public final String f23716d;

    public ne1(long j, String str, boolean z) {
        str.getClass();
        this.f23713a = str;
        this.f23714b = j;
        this.f23715c = z;
        this.f23716d = "toggle:".concat(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ne1)) {
            return false;
        }
        ne1 ne1Var = (ne1) obj;
        return z14.m12812k(this.f23713a, ne1Var.f23713a) && this.f23714b == ne1Var.f23714b && this.f23715c == ne1Var.f23715c;
    }

    @Override // p000.oe1
    public final String getKey() {
        return this.f23716d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f23715c) + tc5.m10161d(this.f23713a.hashCode() * 31, 31, this.f23714b);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f23714b, "Toggle(parentId=", this.f23713a, ", count=");
        sbM10177t.append(", expanded=");
        sbM10177t.append(this.f23715c);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
