package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class at2 implements wt7 {

    /* JADX INFO: renamed from: a */
    public final vt7 f1634a;

    public at2(Throwable th) {
        this.f1634a = new vt7(this, th, 2);
    }

    @Override // p000.wt7
    /* JADX INFO: renamed from: a */
    public final wt7 mo584a() {
        throw new IllegalStateException("unexpected retry");
    }

    @Override // p000.wt7
    /* JADX INFO: renamed from: b */
    public final ze7 mo585b() {
        throw new IllegalStateException("unexpected call");
    }

    @Override // p000.wt7
    /* JADX INFO: renamed from: c */
    public final boolean mo586c() {
        return false;
    }

    @Override // p000.wt7
    public final void cancel() {
        throw new IllegalStateException("unexpected cancel");
    }

    @Override // p000.wt7
    /* JADX INFO: renamed from: d */
    public final vt7 mo587d() {
        return this.f1634a;
    }

    @Override // p000.wt7
    /* JADX INFO: renamed from: g */
    public final vt7 mo588g() {
        return this.f1634a;
    }
}
