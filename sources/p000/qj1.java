package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qj1 implements ai9 {

    /* JADX INFO: renamed from: a */
    public final y73 f28881a;

    public qj1(y73 y73Var) {
        this.f28881a = y73Var;
    }

    @Override // p000.ai9
    /* JADX INFO: renamed from: a */
    public final Object mo305a(n16 n16Var) {
        return this.f28881a.mo37c(n16Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qj1) && z14.m12812k(this.f28881a, ((qj1) obj).f28881a);
    }

    public final int hashCode() {
        return this.f28881a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.f28881a + ")";
    }
}
