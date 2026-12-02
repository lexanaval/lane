package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z54 extends AbstractC0892y0 {

    /* JADX INFO: renamed from: f */
    public final b54 f42929f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z54(e44 e44Var, b54 b54Var, String str) {
        super(e44Var, str);
        b54Var.getClass();
        this.f42929f = b54Var;
        this.f41091a.add("primitive");
    }

    @Override // p000.AbstractC0892y0
    /* JADX INFO: renamed from: F */
    public final b54 mo3313F(String str) {
        str.getClass();
        if (str == "primitive") {
            return this.f42929f;
        }
        fr2.m3618q("This input can only handle primitives with 'primitive' tag");
        return null;
    }

    @Override // p000.AbstractC0892y0
    /* JADX INFO: renamed from: T */
    public final b54 mo3315T() {
        return this.f42929f;
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: j */
    public final int mo3317j(g48 g48Var) {
        g48Var.getClass();
        return 0;
    }
}
