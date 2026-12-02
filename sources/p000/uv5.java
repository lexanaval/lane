package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uv5 {

    /* JADX INFO: renamed from: a */
    public final long f36186a;

    /* JADX INFO: renamed from: b */
    public final iw5 f36187b;

    public uv5() {
        long jM5801h = jo7.m5801h(4284900966L);
        iw5 iw5VarM7564o = ni0.m7564o(3, 0.0f);
        this.f36186a = jM5801h;
        this.f36187b = iw5VarM7564o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!uv5.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        uv5 uv5Var = (uv5) obj;
        long j = uv5Var.f36186a;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f36186a, j) && this.f36187b.equals(uv5Var.f36187b);
    }

    public final int hashCode() {
        int i = bc1.f2456j;
        return this.f36187b.hashCode() + (Long.hashCode(this.f36186a) * 31);
    }

    public final String toString() {
        return "OverscrollConfiguration(glowColor=" + bc1.m1011i(this.f36186a) + ", drawPadding=" + this.f36187b + ")";
    }
}
