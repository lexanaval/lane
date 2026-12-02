package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qo8 implements qu7 {

    /* JADX INFO: renamed from: i */
    public final m33 f29158i;

    /* JADX INFO: renamed from: j */
    public final String f29159j;

    /* JADX INFO: renamed from: k */
    public boolean f29160k;

    public qo8(m33 m33Var, String str) {
        this.f29158i = m33Var;
        this.f29159j = str;
    }

    /* JADX INFO: renamed from: f */
    public final void m8822f() {
        if (this.f29160k) {
            rq4.m9407y(21, "statement is closed");
            throw null;
        }
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: h */
    public void mo2570h() {
        m8822f();
    }

    @Override // p000.qu7
    public void reset() {
        m8822f();
    }
}
