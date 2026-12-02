package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x13 {

    /* JADX INFO: renamed from: a */
    public final Object f39578a;

    /* JADX INFO: renamed from: b */
    public final ff3 f39579b;

    public x13(Object obj, ff3 ff3Var) {
        obj.getClass();
        this.f39578a = obj;
        this.f39579b = ff3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x13)) {
            return false;
        }
        x13 x13Var = (x13) obj;
        return z14.m12812k(this.f39578a, x13Var.f39578a) && this.f39579b.equals(x13Var.f39579b);
    }

    public final int hashCode() {
        return this.f39579b.hashCode() + ((this.f39578a.hashCode() + 97434116) * 31);
    }

    public final String toString() {
        return "FormPart(key=file, value=" + this.f39578a + ", headers=" + this.f39579b + ')';
    }
}
