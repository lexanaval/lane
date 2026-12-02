package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qn7 extends rn7 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ t85 f29091b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f29092c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ byte[] f29093d;

    public qn7(t85 t85Var, int i, byte[] bArr) {
        this.f29091b = t85Var;
        this.f29092c = i;
        this.f29093d = bArr;
    }

    @Override // p000.rn7
    /* JADX INFO: renamed from: a */
    public final long mo8808a() {
        return this.f29092c;
    }

    @Override // p000.rn7
    /* JADX INFO: renamed from: b */
    public final t85 mo8809b() {
        return this.f29091b;
    }

    @Override // p000.rn7
    /* JADX INFO: renamed from: d */
    public final void mo8810d(te7 te7Var) {
        if (te7Var.f33867k) {
            fr2.m3619r("closed");
        } else {
            te7Var.f33866j.write(this.f29093d, 0, this.f29092c);
            te7Var.m10267f();
        }
    }
}
