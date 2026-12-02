package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class br7 implements wt7 {

    /* JADX INFO: renamed from: a */
    public final ze7 f3186a;

    public br7(ze7 ze7Var) {
        ze7Var.getClass();
        this.f3186a = ze7Var;
    }

    @Override // p000.wt7
    /* JADX INFO: renamed from: a */
    public final wt7 mo584a() {
        throw new IllegalStateException("unexpected retry");
    }

    @Override // p000.wt7
    /* JADX INFO: renamed from: b */
    public final ze7 mo585b() {
        return this.f3186a;
    }

    @Override // p000.wt7
    /* JADX INFO: renamed from: c */
    public final boolean mo586c() {
        return true;
    }

    @Override // p000.wt7
    public final void cancel() {
        throw new IllegalStateException("unexpected cancel");
    }

    @Override // p000.wt7
    /* JADX INFO: renamed from: d */
    public final vt7 mo587d() {
        throw new IllegalStateException("already connected");
    }

    @Override // p000.wt7
    /* JADX INFO: renamed from: g */
    public final vt7 mo588g() {
        throw new IllegalStateException("already connected");
    }
}
