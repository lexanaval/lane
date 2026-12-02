package p000;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x08 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ dd4 f39520i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ wc4 f39521j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ n83 f39522k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f39523l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ e18 f39524m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ m83 f39525n;

    public x08(dd4 dd4Var, wc4 wc4Var, n83 n83Var, String str, e18 e18Var, m83 m83Var) {
        this.f39520i = dd4Var;
        this.f39521j = wc4Var;
        this.f39522k = n83Var;
        this.f39523l = str;
        this.f39524m = e18Var;
        this.f39525n = m83Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0010  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        String str = this.f39520i.f5919d;
        if (str == null) {
            str = this.f39521j.f38520h;
        } else {
            if (nl8.m7654p0(str)) {
                str = null;
            }
            if (str == null) {
                str = this.f39521j.f38520h;
            }
        }
        e18 e18Var = this.f39524m;
        String str2 = e18Var.f7024a;
        String str3 = e18Var.f7031h;
        n83 n83Var = this.f39522k;
        String str4 = this.f39523l;
        if (((Boolean) n83Var.mo25g(str4, str2, str3)).booleanValue()) {
            String lowerCase = nl8.m7639L0(str).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            this.f39525n.mo5o(str4, nl8.m7654p0(lowerCase) ? null : lowerCase);
        }
        return dc9.f5870a;
    }
}
