package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ah8 implements ai9 {

    /* JADX INFO: renamed from: a */
    public final Object f814a;

    public ah8(Object obj) {
        this.f814a = obj;
    }

    @Override // p000.ai9
    /* JADX INFO: renamed from: a */
    public final Object mo305a(n16 n16Var) {
        return this.f814a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ah8) && z14.m12812k(this.f814a, ((ah8) obj).f814a);
    }

    public final int hashCode() {
        Object obj = this.f814a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.f814a + ")";
    }
}
