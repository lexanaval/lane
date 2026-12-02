package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yk0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f41977i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ m83 f41978j;

    public /* synthetic */ yk0(m83 m83Var, byte b) {
        this.f41977i = b;
        this.f41978j = m83Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f41977i;
        dc9 dc9Var = dc9.f5870a;
        m83 m83Var = this.f41978j;
        switch (b) {
            case 0:
                m83Var.mo5o(0, (g80) obj);
                break;
            case 1:
                m83Var.mo5o(1, (g80) obj);
                break;
            case 2:
                m83Var.mo5o(0, (g80) obj);
                break;
            case 3:
                nt6 nt6Var = (nt6) obj;
                m83Var.mo5o(nt6Var, Float.valueOf(Float.intBitsToFloat((int) (cp4.m2003J(nt6Var, false) & 4294967295L))));
                nt6Var.m7707a();
                break;
            case 4:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m559B(((Number) m83Var.mo5o(ar7Var, Float.valueOf(Float.intBitsToFloat((int) (ar7Var.f1570z >> 32))))).floatValue());
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                eb2 eb2Var = (eb2) obj;
                eb2Var.getClass();
                jk4 jk4Var = eb2Var.f7411a;
                String str = jk4Var.f16351a;
                if (str != null) {
                    m83Var.mo5o(str, jk4Var.f16358h);
                }
                break;
            default:
                C0144dt c0144dt = (C0144dt) obj;
                m83Var.mo5o(c0144dt.f6650e.getValue(), kg3.f17821B.f19431b.mo37c(c0144dt.f6651f));
                break;
        }
        return dc9Var;
    }
}
