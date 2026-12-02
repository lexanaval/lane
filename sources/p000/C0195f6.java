package p000;

/* JADX INFO: renamed from: f6 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0195f6 implements InterfaceC0379k6 {

    /* JADX INFO: renamed from: a */
    public final String f8873a;

    public C0195f6(String str) {
        this.f8873a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof C0195f6) && this.f8873a.equals(((C0195f6) obj).f8873a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f8873a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Invalid(code=", this.f8873a, ")");
    }
}
