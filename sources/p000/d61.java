package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d61 extends AbstractC0708t1 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ e61 f5561p;

    public d61(e61 e61Var) {
        this.f5561p = e61Var;
    }

    @Override // p000.AbstractC0708t1
    /* JADX INFO: renamed from: h */
    public final String mo2242h() {
        c61 c61Var = (c61) this.f5561p.f7184i.get();
        if (c61Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + c61Var.f3752a + "]";
    }
}
