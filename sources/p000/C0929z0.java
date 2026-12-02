package p000;

/* JADX INFO: renamed from: z0 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0929z0 extends hz0 {

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ byte f42554F = 1;

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ a64 f42555G;

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ String f42556H;

    /* JADX INFO: renamed from: I */
    public final Object f42557I;

    public C0929z0(a64 a64Var, String str) {
        this.f42555G = a64Var;
        this.f42556H = str;
        this.f42557I = a64Var.f245j.f7102b;
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: A */
    public final void mo133A(int i) {
        switch (this.f42554F) {
            case 1:
                m12778K0(Integer.toUnsignedString(i));
                break;
            default:
                super.mo133A(i);
                break;
        }
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: C */
    public final void mo135C(long j) {
        switch (this.f42554F) {
            case 1:
                m12778K0(Long.toUnsignedString(j));
                break;
            default:
                super.mo135C(j);
                break;
        }
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: F */
    public final void mo138F(String str) {
        switch (this.f42554F) {
            case 0:
                str.getClass();
                this.f42555G.mo145M(new o54(str, false, (g48) this.f42557I), this.f42556H);
                break;
            default:
                super.mo138F(str);
                break;
        }
    }

    /* JADX INFO: renamed from: K0 */
    public final void m12778K0(String str) {
        str.getClass();
        this.f42555G.mo145M(new o54(str, false, null), this.f42556H);
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: b */
    public final de7 mo147b() {
        switch (this.f42554F) {
            case 0:
                return this.f42555G.f245j.f7102b;
            default:
                return (de7) this.f42557I;
        }
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: i */
    public final void mo154i(short s) {
        switch (this.f42554F) {
            case 1:
                m12778K0(String.valueOf(s & 65535));
                break;
            default:
                super.mo154i(s);
                break;
        }
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: k */
    public final void mo156k(byte b) {
        switch (this.f42554F) {
            case 1:
                m12778K0(String.valueOf(b & 255));
                break;
            default:
                super.mo156k(b);
                break;
        }
    }

    public C0929z0(a64 a64Var, String str, g48 g48Var) {
        this.f42555G = a64Var;
        this.f42556H = str;
        this.f42557I = g48Var;
    }
}
