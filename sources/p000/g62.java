package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class g62 {
    public static final f62 Companion = new f62();

    /* JADX INFO: renamed from: a */
    public final String f10590a;

    /* JADX INFO: renamed from: b */
    public final int f10591b;

    public /* synthetic */ g62(int i, String str, int i2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, e62.f7186a.mo24e());
            throw null;
        }
        this.f10590a = str;
        this.f10591b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g62)) {
            return false;
        }
        g62 g62Var = (g62) obj;
        return z14.m12812k(this.f10590a, g62Var.f10590a) && this.f10591b == g62Var.f10591b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f10591b) + (this.f10590a.hashCode() * 31);
    }

    public final String toString() {
        return "DiagnosticBatchAck(batchId=" + this.f10590a + ", accepted=" + this.f10591b + ")";
    }
}
