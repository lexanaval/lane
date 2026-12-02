package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yt6 extends AbstractC0411l1 {

    /* JADX INFO: renamed from: a */
    public final p91 f42335a;

    /* JADX INFO: renamed from: b */
    public final kf4 f42336b = o99.m7840K(hj4.f12910j, new zj5(this, (byte) 17));

    public yt6(p91 p91Var) {
        this.f42335a = p91Var;
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return (g48) this.f42336b.getValue();
    }

    @Override // p000.AbstractC0411l1
    /* JADX INFO: renamed from: h */
    public final p91 mo3871h() {
        return this.f42335a;
    }

    public final String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + this.f42335a + ')';
    }
}
