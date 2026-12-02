package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mu4 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22791i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ rs8 f22792j;

    public /* synthetic */ mu4(rs8 rs8Var, byte b) {
        this.f22791i = b;
        this.f22792j = rs8Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f22791i;
        dc9 dc9Var = dc9.f5870a;
        rs8 rs8Var = this.f22792j;
        switch (b) {
            case 0:
                rs8Var.mo4306a(((nq5) obj).f24231a, fv7.f10094Y);
                break;
            case 1:
                nt6 nt6Var = (nt6) obj;
                rs8Var.mo4310e(cp4.m2003J(nt6Var, false));
                nt6Var.m7707a();
                break;
            default:
                nt6 nt6Var2 = (nt6) obj;
                rs8Var.mo4310e(cp4.m2003J(nt6Var2, false));
                nt6Var2.m7707a();
                break;
        }
        return dc9Var;
    }
}
