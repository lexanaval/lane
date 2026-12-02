package p000;

/* JADX INFO: renamed from: ik */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0319ik {

    /* JADX INFO: renamed from: a */
    public final byte f14698a;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0319ik(int i) {
        this.f14698a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0319ik) {
            return this.f14698a == ((C0319ik) obj).f14698a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f14698a);
    }

    public final String toString() {
        return tc5.m10168k(this.f14698a, "AndroidContentDataType(androidAutofillType=", ")");
    }
}
