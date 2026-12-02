package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s50 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31589i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f31590j;

    public /* synthetic */ s50(float f, byte b) {
        this.f31589i = b;
        this.f31590j = f;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f31589i;
        dc9 dc9Var = dc9.f5870a;
        float f = this.f31590j;
        switch (b) {
            case 0:
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                mi4Var.m7190R("hero", "hero", b04.f1905c);
                mi4Var.m7190R("top_tracks_title", "title", b04.f1906d);
                mi4Var.m7191T(5, new C0099cm((byte) 29), new x50((byte) 0), b04.f1907e);
                mi4Var.m7190R("bottom_spacing", "spacing", new bh1(1059025851, true, new y50(f, (byte) 0)));
                break;
            case 1:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m571n(f);
                break;
            case 2:
                ar7 ar7Var2 = (ar7) obj;
                ar7Var2.getClass();
                ar7Var2.m562c(f);
                break;
            case 3:
                ve4 ve4Var = (ve4) obj;
                ve4Var.getClass();
                ve4Var.m11009a();
                float fMo859r0 = ve4Var.mo859r0(130.0f) + f;
                float fMo859r1 = ve4Var.mo859r0(40.0f);
                if (fMo859r0 < fMo859r1) {
                    fMo859r0 = fMo859r1;
                }
                md2.m7144Q0(ve4Var, new oo4(zl5.m13005E(new bc1(bc1.f2454h), new bc1(bc1.f2448b)), null, 0L, ((long) Float.floatToRawIntBits(fMo859r0)) & 4294967295L, 0), 0L, 0L, 0.0f, null, null, 6, 62);
                break;
            case 4:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
                for (int i = 0; i < 20; i++) {
                    float f2 = ((i * 3.1415927f) / 10.0f) - 1.5707964f;
                    float fM4954c = ib8.m4954c(md2Var.mo7155h()) * (i % 2 == 0 ? 0.48f : 0.4f);
                    double d = f2;
                    float fCos = (((float) Math.cos(d)) * fM4954c) + Float.intBitsToFloat((int) (md2Var.mo7154K0() >> 32));
                    float fSin = (((float) Math.sin(d)) * fM4954c) + Float.intBitsToFloat((int) (md2Var.mo7154K0() & 4294967295L));
                    if (i == 0) {
                        c0951zmM1818a.m13056h(fCos, fSin);
                    } else {
                        c0951zmM1818a.m13055g(fCos, fSin);
                    }
                }
                c0951zmM1818a.m13052d();
                long j = d07.f5327a;
                md2.m7147Z0(md2Var, c0951zmM1818a, j, 0.0f, new vl8(md2Var.mo859r0(0.9f) * f, 0.0f, 0, 0, null, 30), 52);
                md2.m7139F0(md2Var, j, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) * 0.3f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) * 0.52f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) * 0.45f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) * 0.66f)) & 4294967295L), md2Var.mo859r0(0.9f) * f, 1, 480);
                md2.m7139F0(md2Var, j, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) * 0.45f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) * 0.66f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) * 0.72f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) * 0.35f)) & 4294967295L), md2Var.mo859r0(0.9f) * f, 1, 480);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ar7 ar7Var3 = (ar7) obj;
                ar7Var3.getClass();
                ar7Var3.m571n(f);
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                md2 md2Var2 = (md2) obj;
                md2Var2.getClass();
                List listM13005E = zl5.m13005E(Float.valueOf(0.0f), Float.valueOf(60.0f), Float.valueOf(120.0f), Float.valueOf(180.0f), Float.valueOf(240.0f), Float.valueOf(300.0f), Float.valueOf(359.999f));
                ArrayList arrayList = new ArrayList(yb1.m12566V(listM13005E, 10));
                Iterator it = listM13005E.iterator();
                while (it.hasNext()) {
                    float fFloatValue = ((Number) it.next()).floatValue();
                    int i2 = bc1.f2456j;
                    arrayList.add(new bc1(C0958zt.m13119y(fFloatValue, 1.0f, 1.0f)));
                }
                md2.m7148a1(md2Var2, new oo4(arrayList, null, 0L, 9187343239835811840L, 0), ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var2.mo7154K0() & 4294967295L)))) & 4294967295L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var2.mo7154K0() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32)))) << 32), md2Var2.mo859r0(5.0f), 0.0f, 496);
                md2.m7150h0(md2Var2, bc1.f2451e, md2Var2.mo859r0(6.0f), (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32)) * f) / 360.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var2.mo7154K0() & 4294967295L)))) & 4294967295L), 0.0f, null, 120);
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ar7 ar7Var4 = (ar7) obj;
                float fM12903d = z88.m12903d(ar7Var4, f);
                float fM12904e = z88.m12904e(ar7Var4, f);
                ar7Var4.m573r(fM12904e != 0.0f ? fM12903d / fM12904e : 1.0f);
                ar7Var4.m577z(z88.f43025d);
                break;
            default:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7096n(o38Var, new da7(f, new fb1(0.0f, 1.0f), 0));
                break;
        }
        return dc9Var;
    }
}
