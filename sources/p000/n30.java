package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n30 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f23162i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ m83 f23163j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f23164k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f23165l;

    public n30(kz2 kz2Var, m83 m83Var, int i) {
        this.f23162i = (byte) 1;
        this.f23165l = kz2Var;
        this.f23163j = m83Var;
        this.f23164k = i;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f23162i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f23164k;
        Object obj = this.f23165l;
        m83 m83Var = this.f23163j;
        switch (b) {
            case 0:
                m83Var.mo5o((List) obj, Integer.valueOf(i));
                break;
            case 1:
                kz2.m6429a((kz2) obj);
                m83Var.mo5o(Integer.valueOf(i), Boolean.FALSE);
                break;
            default:
                m83Var.mo5o(((wb4) obj).m11450a(), Integer.valueOf(i));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ n30(m83 m83Var, Object obj, int i, byte b) {
        this.f23162i = b;
        this.f23163j = m83Var;
        this.f23165l = obj;
        this.f23164k = i;
    }
}
