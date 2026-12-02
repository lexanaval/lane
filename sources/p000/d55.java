package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d55 implements z83, vo5 {

    /* JADX INFO: renamed from: i */
    public String f5536i;

    public d55(String str, byte b) {
        switch (b) {
            case 1:
                str.getClass();
                this.f5536i = str;
                break;
            default:
                this.f5536i = str;
                break;
        }
    }

    @Override // p000.z83
    /* JADX INFO: renamed from: b */
    public final void mo2232b(Object obj) {
    }

    @Override // p000.vo5
    /* JADX INFO: renamed from: d */
    public final String mo798d() {
        return tc5.m10172o(new StringBuilder("expected '"), this.f5536i, '\'');
    }

    @Override // p000.z83
    /* JADX INFO: renamed from: j */
    public final void mo2233j(Throwable th) {
        C0863x8.m11954b0("MediaNtfMng", "custom command " + this.f5536i + " produced an error: " + th.getMessage(), th);
    }
}
