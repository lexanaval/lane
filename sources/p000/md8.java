package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class md8 implements se2 {

    /* JADX INFO: renamed from: a */
    public final byte f22093a;

    /* JADX WARN: Multi-variable type inference failed */
    public md8(int i) {
        this.f22093a = i;
    }

    @Override // p000.InterfaceC0181et
    /* JADX INFO: renamed from: a */
    public final ni9 mo704a(l99 l99Var) {
        vx8 vx8Var = new vx8();
        vx8Var.f37802i = this.f22093a;
        return vx8Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof md8) && ((md8) obj).f22093a == this.f22093a;
    }

    public final int hashCode() {
        return this.f22093a;
    }
}
