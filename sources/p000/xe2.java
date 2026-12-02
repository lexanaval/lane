package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xe2 implements ai9 {

    /* JADX INFO: renamed from: a */
    public final ky5 f40180a;

    public xe2(ky5 ky5Var) {
        this.f40180a = ky5Var;
    }

    @Override // p000.ai9
    /* JADX INFO: renamed from: a */
    public final Object mo305a(n16 n16Var) {
        return this.f40180a.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xe2) && this.f40180a == ((xe2) obj).f40180a;
    }

    public final int hashCode() {
        return this.f40180a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.f40180a + ")";
    }
}
