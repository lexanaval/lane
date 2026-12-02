package p000;

import android.graphics.PathMeasure;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j50 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15704i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f15705j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f15706k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f15707l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f15708m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f15709n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f15710o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f15711p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f15712q;

    public /* synthetic */ j50(zo1 zo1Var, ef5 ef5Var, ef5 ef5Var2, v78 v78Var, fb4 fb4Var, Object obj, ef5 ef5Var3, y73 y73Var) {
        this.f15704i = (byte) 0;
        this.f15705j = zo1Var;
        this.f15706k = ef5Var;
        this.f15707l = ef5Var2;
        this.f15709n = v78Var;
        this.f15710o = fb4Var;
        this.f15711p = obj;
        this.f15708m = ef5Var3;
        this.f15712q = y73Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f15704i;
        Object obj2 = this.f15711p;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f15712q;
        Object obj4 = this.f15710o;
        Object obj5 = this.f15709n;
        Object obj6 = this.f15708m;
        Object obj7 = this.f15707l;
        Object obj8 = this.f15706k;
        Object obj9 = this.f15705j;
        switch (b) {
            case 0:
                zo1 zo1Var = (zo1) obj9;
                ef5 ef5Var = (ef5) obj8;
                ef5 ef5Var2 = (ef5) obj7;
                v78 v78Var = (v78) obj5;
                fb4 fb4Var = (fb4) obj4;
                ef5 ef5Var3 = (ef5) obj6;
                y73 y73Var = (y73) obj3;
                y73 y73Var2 = (y73) obj;
                y73Var2.getClass();
                if (!((Boolean) ef5Var.getValue()).booleanValue()) {
                    ef5Var.setValue(Boolean.TRUE);
                    ef5Var2.setValue(null);
                    e65.m2776G(zo1Var, null, null, new h60(v78Var, fb4Var, this.f15711p, y73Var2, ef5Var3, y73Var, ef5Var2, ef5Var, (nn1) null), 3);
                }
                break;
            case 1:
                vl8 vl8Var = (vl8) obj7;
                jg8 jg8Var = (jg8) obj6;
                y79 y79Var = (y79) obj5;
                y79 y79Var2 = (y79) obj4;
                vl8 vl8Var2 = (vl8) obj2;
                a91 a91Var = (a91) obj3;
                md2 md2Var = (md2) obj;
                long j = ((bc1) ((jg8) obj9).getValue()).f2457a;
                long j2 = ((bc1) ((jg8) obj8).getValue()).f2457a;
                float fMo859r0 = md2Var.mo859r0(2.0f);
                float f = vl8Var.f37252a;
                float f2 = f / 2.0f;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32));
                int i = bc1.f2456j;
                boolean zM10669a = ua9.m10669a(j, j2);
                uu2 uu2Var = uu2.f36135a;
                if (zM10669a) {
                    md2.m7142N0(md2Var, j, 0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(fMo859r0)) << 32) | (((long) Float.floatToRawIntBits(fMo859r0)) & 4294967295L), uu2Var, 226);
                } else {
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
                    float f3 = fIntBitsToFloat - (f * 2.0f);
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L);
                    float fMax = Math.max(0.0f, fMo859r0 - f);
                    md2.m7142N0(md2Var, j, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L), uu2Var, 224);
                    float f4 = fIntBitsToFloat - f;
                    float f5 = fMo859r0 - f2;
                    md2.m7142N0(md2Var, j2, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L), vl8Var, 224);
                }
                long j3 = ((bc1) jg8Var.getValue()).f2457a;
                float fFloatValue = ((Number) y79Var.f41490r.getValue()).floatValue();
                float fFloatValue2 = ((Number) y79Var2.f41490r.getValue()).floatValue();
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32));
                float fM4843m = i15.m4843m(0.4f, 0.5f, fFloatValue2);
                float fM4843m2 = i15.m4843m(0.7f, 0.5f, fFloatValue2);
                float fM4843m3 = i15.m4843m(0.5f, 0.5f, fFloatValue2);
                float fM4843m4 = i15.m4843m(0.3f, 0.5f, fFloatValue2);
                C0951zm c0951zm = a91Var.f380a;
                C0951zm c0951zm2 = a91Var.f382c;
                c0951zm.m13059k();
                C0951zm c0951zm3 = a91Var.f380a;
                c0951zm3.m13056h(0.2f * fIntBitsToFloat2, fM4843m3 * fIntBitsToFloat2);
                c0951zm3.m13055g(fM4843m * fIntBitsToFloat2, fM4843m2 * fIntBitsToFloat2);
                c0951zm3.m13055g(0.8f * fIntBitsToFloat2, fIntBitsToFloat2 * fM4843m4);
                C0064bn c0064bn = a91Var.f381b;
                PathMeasure pathMeasure = c0064bn.f2956a;
                pathMeasure.setPath(c0951zm3.f43576a, false);
                c0951zm2.m13059k();
                c0064bn.m1223a(0.0f, pathMeasure.getLength() * fFloatValue, c0951zm2);
                md2.m7147Z0(md2Var, c0951zm2, j3, 0.0f, vl8Var2, 52);
                break;
            default:
                C0552ov c0552ov = (C0552ov) obj9;
                r42 r42Var = (r42) obj8;
                C0813vw c0813vw = (C0813vw) obj7;
                qx7 qx7Var = (qx7) obj6;
                C0331ix c0331ix = (C0331ix) obj5;
                C0249gn c0249gn = (C0249gn) obj4;
                l94 l94Var = (l94) obj2;
                ph0 ph0Var = (ph0) obj3;
                pm3 pm3Var = (pm3) obj;
                pm3Var.getClass();
                pm3Var.f27499e = false;
                if (c0552ov != null) {
                    pm3Var.m8451a(C0147dw.f6759d, new kf3((Object) c0552ov, (Object) c0813vw, (Object) qx7Var, (byte) 4));
                }
                pm3Var.m8451a(qm1.f28985d, new q24((byte) 10));
                pm3Var.m8451a(n58.f23297d, new kf3(r42Var, c0331ix, c0249gn, qx7Var, (byte) 5));
                pm3Var.m8451a(sh0.f32264d, new kf3(r42Var, c0331ix, l94Var, ph0Var, (byte) 6));
                pm3Var.m8451a(kp3.f18408b, new q24(r42Var));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ j50(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.f15704i = b;
        this.f15705j = obj;
        this.f15706k = obj2;
        this.f15707l = obj3;
        this.f15708m = obj4;
        this.f15709n = obj5;
        this.f15710o = obj6;
        this.f15711p = obj7;
        this.f15712q = obj8;
    }
}
