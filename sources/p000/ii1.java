package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ii1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f14610m = 1;

    /* JADX INFO: renamed from: n */
    public boolean f14611n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ float f14612o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f14613p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii1(float f, ta5 ta5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f14612o = f;
        this.f14613p = ta5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f14610m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((ii1) mo6u((nn1) obj2, Float.valueOf(((Number) obj).floatValue()))).mo7w(dc9Var);
            default:
                return ((ii1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f14610m;
        Object obj2 = this.f14613p;
        switch (b) {
            case 0:
                ii1 ii1Var = new ii1((ji1) obj2, nn1Var);
                ii1Var.f14612o = ((Number) obj).floatValue();
                return ii1Var;
            default:
                return new ii1(this.f14612o, (ta5) obj2, nn1Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f14610m;
        ap1 ap1Var = ap1.f1423i;
        Object obj2 = this.f14613p;
        switch (b) {
            case 0:
                ji1 ji1Var = (ji1) obj2;
                boolean z = this.f14611n;
                if (!z) {
                    yy4.m12769w(obj);
                    float f = this.f14612o;
                    Object objM12116g = ji1Var.f16258a.f12124d.f3627i.m12116g(b38.f2019e);
                    m83 m83Var = (m83) (objM12116g != null ? objM12116g : null);
                    if (m83Var == null) {
                        throw ov6.m8177e("Required value was null.");
                    }
                    nq5 nq5Var = new nq5(((long) Float.floatToRawIntBits(f)) & 4294967295L);
                    this.f14611n = true;
                    obj = m83Var.mo5o(nq5Var, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return new Float(Float.intBitsToFloat((int) (((nq5) obj).f24231a & 4294967295L)));
            default:
                ta5 ta5Var = (ta5) obj2;
                boolean z2 = this.f14611n;
                if (!z2) {
                    yy4.m12769w(obj);
                    float f2 = this.f14612o;
                    tf8 tf8Var = new tf8(1.0f, 400.0f, new Float(0.1f));
                    pt3 pt3Var = new pt3(ta5Var, (byte) 11);
                    this.f14611n = true;
                    if (cp4.m2032o(f2, 0.0f, tf8Var, pt3Var, this, 4) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                ta5Var.f33614b.m4325i(0.0f);
                ta5Var.f33615c = null;
                return dc9.f5870a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii1(ji1 ji1Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f14613p = ji1Var;
    }
}
