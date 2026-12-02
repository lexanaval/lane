package p000;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zd3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ short f43180A;

    /* JADX INFO: renamed from: m */
    public ef5 f43181m;

    /* JADX INFO: renamed from: n */
    public byte f43182n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f43183o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ j03 f43184p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ k03 f43185q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ float f43186r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ float f43187s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ p13 f43188t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ zw8 f43189u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ ce4 f43190v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ f22 f43191w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ ef5 f43192x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ ef5 f43193y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ float f43194z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public zd3(String str, j03 j03Var, k03 k03Var, float f, float f2, p13 p13Var, zw8 zw8Var, ce4 ce4Var, f22 f22Var, ef5 ef5Var, ef5 ef5Var2, float f3, int i, nn1 nn1Var) {
        super(2, nn1Var);
        this.f43183o = str;
        this.f43184p = j03Var;
        this.f43185q = k03Var;
        this.f43186r = f;
        this.f43187s = f2;
        this.f43188t = p13Var;
        this.f43189u = zw8Var;
        this.f43190v = ce4Var;
        this.f43191w = f22Var;
        this.f43192x = ef5Var;
        this.f43193y = ef5Var2;
        this.f43194z = f3;
        this.f43180A = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((zd3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new zd3(this.f43183o, this.f43184p, this.f43185q, this.f43186r, this.f43187s, this.f43188t, this.f43189u, this.f43190v, this.f43191w, this.f43192x, this.f43193y, this.f43194z, this.f43180A, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        Object objM2782O;
        ef5 ef5Var;
        long j;
        byte b = this.f43182n;
        dc9 dc9Var = dc9.f5870a;
        k03 k03Var = this.f43185q;
        String str = this.f43183o;
        ef5 ef5Var2 = this.f43192x;
        ap1 ap1Var = ap1.f1423i;
        if (b != 0) {
            if (b == 1) {
                yy4.m12769w(obj);
            } else {
                if (b != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ef5Var = this.f43181m;
                yy4.m12769w(obj);
                objM2782O = obj;
            }
            ef5Var.setValue((ja2) objM2782O);
            return dc9Var;
        }
        yy4.m12769w(obj);
        ef5Var2.setValue(null);
        ef5 ef5Var3 = this.f43193y;
        if (((int) (((x04) ef5Var3.getValue()).f39501a >> 32)) <= 0 || ((int) (((x04) ef5Var3.getValue()).f39501a & 4294967295L)) <= 0 || nl8.m7654p0(str)) {
            return dc9Var;
        }
        this.f43182n = (byte) 1;
        if (((n03) this.f43184p).m7392a(k03Var, this) == ap1Var) {
            return ap1Var;
        }
        str.getClass();
        p13 p13Var = this.f43188t;
        p13Var.getClass();
        zw8 zw8Var = this.f43189u;
        zw8Var.getClass();
        ce4 ce4Var = this.f43190v;
        ce4Var.getClass();
        float f = this.f43186r;
        float f2 = this.f43187s;
        float fMin = Math.min(1.0f, (float) Math.sqrt(1000000.0f / (f * f2)));
        int iMax = Math.max(1, j15.m5435C(f * fMin));
        int iMax2 = Math.max(1, j15.m5435C(f2 * fMin));
        lx8 lx8Var = new lx8(bc1.f2451e, qu4.m8959o(100), p13Var, null, k03Var, 0L, null, null, 0, 0, 0L, null, 16777176);
        sw8 sw8VarM13149a = zw8.m13149a(zw8Var, str, lx8Var, 0L, ce4Var, kf2.m6223c(), 804);
        long j2 = sw8VarM13149a.f32984c;
        float f3 = ((int) (j2 >> 32)) * ((int) (j2 & 4294967295L));
        if (f3 < 1.0f) {
            f3 = 1.0f;
        }
        float fMin2 = Math.min(1.0f, (float) Math.sqrt(1000000.0f / f3));
        sw8 sw8VarM13149a2 = fMin2 == 1.0f ? sw8VarM13149a : zw8.m13149a(zw8Var, str, lx8.m7011a(lx8Var, 0L, qu4.m8963s(fMin2 * 100.0f, 4294967296L), null, null, 0L, 0L, null, 16777213), 0L, ce4Var, kf2.m6223c(), 804);
        long j3 = sw8VarM13149a2.f32984c;
        int i = (int) (j3 >> 32);
        if (i < 1) {
            i = 1;
        }
        int i2 = (int) (j3 & 4294967295L);
        C0765ul c0765ulM13025d = zl5.m13025d(i, i2 >= 1 ? i2 : 1, 0, 28);
        a71 a71Var = new a71();
        h42 h42VarM6223c = kf2.m6223c();
        C0725ti c0725tiM10713a = AbstractC0762ui.m10713a(c0765ulM13025d);
        Bitmap bitmap = c0765ulM13025d.f35826a;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(bitmap.getWidth())) << 32) | (((long) Float.floatToRawIntBits(bitmap.getHeight())) & 4294967295L);
        z61 z61Var = a71Var.f300i;
        e42 e42Var = z61Var.f42957a;
        ce4 ce4Var2 = z61Var.f42958b;
        x61 x61Var = z61Var.f42959c;
        long j4 = z61Var.f42960d;
        z61Var.f42957a = h42VarM6223c;
        z61Var.f42958b = 
        /*  JADX ERROR: Method code generation error
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01a1: IPUT (r16v3 ?? I:??[OBJECT, ARRAY]), (r9v12 'z61Var' z61) (LINE:418) z61.b ce4 in method: zd3.w(java.lang.Object):java.lang.Object, file: classes.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r16v3 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            */
        /*
            Method dump skipped, instruction units count: 813
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.zd3.mo7w(java.lang.Object):java.lang.Object");
    }
}
