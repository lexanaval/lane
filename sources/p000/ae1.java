package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ae1 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f615i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jy7 f616j;

    public /* synthetic */ ae1(jy7 jy7Var, byte b) {
        this.f615i = b;
        this.f616j = jy7Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        float fM7751j;
        byte b = this.f615i;
        jy7 jy7Var = this.f616j;
        switch (b) {
            case 0:
                ve4 ve4Var = (ve4) obj;
                ve4Var.getClass();
                a71 a71Var = ve4Var.f36969i;
                ve4Var.m11009a();
                float fMo859r0 = ve4Var.mo859r0(18.0f);
                if (jy7Var.mo2592c()) {
                    md2.m7144Q0(ve4Var, new oo4(zl5.m13005E(new bc1(bc1.f2454h), new bc1(bc1.f2448b)), null, 0L, ((long) Float.floatToRawIntBits(fMo859r0)) & 4294967295L, 0), 0L, 0L, 0.0f, null, null, 6, 62);
                }
                if (jy7Var.mo2593d()) {
                    List listM13005E = zl5.m13005E(new bc1(bc1.f2448b), new bc1(bc1.f2454h));
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (a71Var.mo7155h() & 4294967295L)) - fMo859r0;
                    md2.m7144Q0(ve4Var, new oo4(listM13005E, null, ((long) Float.floatToRawIntBits(fIntBitsToFloat >= 0.0f ? fIntBitsToFloat : 0.0f)) & 4294967295L, ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (a71Var.mo7155h() & 4294967295L)))) & 4294967295L, 0), 0L, 0L, 0.0f, null, null, 6, 62);
                }
                return dc9.f5870a;
            case 1:
                float fFloatValue = ((Float) obj).floatValue();
                float fM4727h = jy7Var.f17010a.m4727h();
                if (fFloatValue < 1.0f) {
                    fFloatValue = 1.0f;
                }
                fM7751j = nv4.m7751j(fM4727h / fFloatValue, 0.0f, 1.0f);
                break;
            case 2:
                fM7751j = jy7Var.f17010a.m4727h() / ((Float) obj).floatValue();
                break;
            default:
                float fFloatValue2 = ((Float) obj).floatValue();
                hy5 hy5Var = jy7Var.f17010a;
                float fM4727h2 = hy5Var.m4727h() + fFloatValue2 + jy7Var.f17016g;
                float fM7751j2 = nv4.m7751j(fM4727h2, 0.0f, jy7Var.f17015f.m4727h());
                boolean z = fM4727h2 == fM7751j2;
                float fM4727h3 = fM7751j2 - hy5Var.m4727h();
                int iRound = Math.round(fM4727h3);
                hy5Var.m4728i(hy5Var.m4727h() + iRound);
                jy7Var.f17016g = fM4727h3 - iRound;
                if (!z) {
                    fFloatValue2 = fM4727h3;
                }
                return Float.valueOf(fFloatValue2);
        }
        return Float.valueOf(fM7751j);
    }
}
