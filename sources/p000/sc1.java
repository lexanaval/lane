package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sc1 {

    /* JADX INFO: renamed from: a */
    public static final float[] f32077a;

    /* JADX INFO: renamed from: b */
    public static final float[] f32078b;

    /* JADX INFO: renamed from: c */
    public static final i79 f32079c;

    /* JADX INFO: renamed from: d */
    public static final i79 f32080d;

    /* JADX INFO: renamed from: e */
    public static final ir7 f32081e;

    /* JADX INFO: renamed from: f */
    public static final ir7 f32082f;

    /* JADX INFO: renamed from: g */
    public static final ir7 f32083g;

    /* JADX INFO: renamed from: h */
    public static final ir7 f32084h;

    /* JADX INFO: renamed from: i */
    public static final ir7 f32085i;

    /* JADX INFO: renamed from: j */
    public static final ir7 f32086j;

    /* JADX INFO: renamed from: k */
    public static final ir7 f32087k;

    /* JADX INFO: renamed from: l */
    public static final ir7 f32088l;

    /* JADX INFO: renamed from: m */
    public static final ir7 f32089m;

    /* JADX INFO: renamed from: n */
    public static final ir7 f32090n;

    /* JADX INFO: renamed from: o */
    public static final ir7 f32091o;

    /* JADX INFO: renamed from: p */
    public static final ir7 f32092p;

    /* JADX INFO: renamed from: q */
    public static final ir7 f32093q;

    /* JADX INFO: renamed from: r */
    public static final ir7 f32094r;

    /* JADX INFO: renamed from: s */
    public static final oa4 f32095s;

    /* JADX INFO: renamed from: t */
    public static final oa4 f32096t;

    /* JADX INFO: renamed from: u */
    public static final ir7 f32097u;

    /* JADX INFO: renamed from: v */
    public static final ir7 f32098v;

    /* JADX INFO: renamed from: w */
    public static final ir7 f32099w;

    /* JADX INFO: renamed from: x */
    public static final lr5 f32100x;

    /* JADX INFO: renamed from: y */
    public static final qc1[] f32101y;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f32077a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f32078b = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        i79 i79Var = new i79(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        i79 i79Var2 = new i79(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        i79 i79Var3 = new i79(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        f32079c = i79Var3;
        i79 i79Var4 = new i79(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        f32080d = i79Var4;
        zl9 zl9Var = zl5.f43559t;
        ir7 ir7Var = new ir7("sRGB IEC61966-2.1", fArr, zl9Var, i79Var, 0);
        f32081e = ir7Var;
        ir7 ir7Var2 = new ir7("sRGB IEC61966-2.1 (Linear)", fArr, zl9Var, 1.0d, 0.0f, 1.0f, 1);
        f32082f = ir7Var2;
        ir7 ir7Var3 = new ir7("scRGB-nl IEC 61966-2-2:2003", fArr, zl9Var, null, new fr2((byte) 12), new fr2((byte) 13), -0.799f, 2.399f, i79Var, 2);
        f32083g = ir7Var3;
        ir7 ir7Var4 = new ir7("scRGB IEC 61966-2-2:2003", fArr, zl9Var, 1.0d, -0.5f, 7.499f, 3);
        f32084h = ir7Var4;
        ir7 ir7Var5 = new ir7("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, zl9Var, new i79(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        f32085i = ir7Var5;
        ir7 ir7Var6 = new ir7("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, zl9Var, new i79(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        f32086j = ir7Var6;
        ir7 ir7Var7 = new ir7("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new zl9(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        f32087k = ir7Var7;
        ir7 ir7Var8 = new ir7("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, zl9Var, i79Var, 7);
        f32088l = ir7Var8;
        ir7 ir7Var9 = new ir7("NTSC (1953)", fArr2, zl5.f43556q, new i79(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        f32089m = ir7Var9;
        ir7 ir7Var10 = new ir7("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, zl9Var, new i79(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        f32090n = ir7Var10;
        ir7 ir7Var11 = new ir7("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, zl9Var, 2.2d, 0.0f, 1.0f, 10);
        f32091o = ir7Var11;
        ir7 ir7Var12 = new ir7("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, zl5.f43557r, new i79(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        f32092p = ir7Var12;
        zl9 zl9Var2 = zl5.f43558s;
        ir7 ir7Var13 = new ir7("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, zl9Var2, 1.0d, -65504.0f, 65504.0f, 12);
        f32093q = ir7Var13;
        ir7 ir7Var14 = new ir7("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, zl9Var2, 1.0d, -65504.0f, 65504.0f, 13);
        f32094r = ir7Var14;
        oa4 oa4Var = new oa4("Generic XYZ", 12884901889L, 14, (byte) 1);
        f32095s = oa4Var;
        oa4 oa4Var2 = new oa4("Generic L*a*b*", 12884901890L, 15, (byte) 0);
        f32096t = oa4Var2;
        ir7 ir7Var15 = new ir7("None", fArr, zl9Var, i79Var2, 16);
        f32097u = ir7Var15;
        ir7 ir7Var16 = new ir7("Hybrid Log Gamma encoding", fArr3, zl9Var, null, new fr2((byte) 14), new fr2((byte) 15), 0.0f, 1.0f, i79Var3, 17);
        f32098v = ir7Var16;
        ir7 ir7Var17 = new ir7("Perceptual Quantizer encoding", fArr3, zl9Var, null, new fr2((byte) 16), new fr2((byte) 17), 0.0f, 1.0f, i79Var4, 18);
        f32099w = ir7Var17;
        lr5 lr5Var = new lr5(12884901890L, 19, "Oklab");
        f32100x = lr5Var;
        f32101y = new qc1[]{ir7Var, ir7Var2, ir7Var3, ir7Var4, ir7Var5, ir7Var6, ir7Var7, ir7Var8, ir7Var9, ir7Var10, ir7Var11, ir7Var12, ir7Var13, ir7Var14, oa4Var, oa4Var2, ir7Var15, ir7Var16, ir7Var17, lr5Var};
    }

    /* JADX INFO: renamed from: a */
    public static double m9711a(i79 i79Var, double d) {
        double d2 = d < 0.0d ? -1.0d : 1.0d;
        double d3 = d * d2;
        double d4 = i79Var.f14033b;
        double d5 = i79Var.f14034c;
        double d6 = i79Var.f14035d;
        double d7 = i79Var.f14036e;
        double d8 = i79Var.f14037f;
        double d9 = d4 * d3;
        return (i79Var.f14038g + 1.0d) * d2 * (d9 <= 1.0d ? Math.pow(d9, d5) : Math.exp((d3 - d8) * d6) + d7);
    }

    /* JADX INFO: renamed from: b */
    public static double m9712b(i79 i79Var, double d) {
        double d2 = d < 0.0d ? -1.0d : 1.0d;
        double d3 = 1.0d / i79Var.f14033b;
        double d4 = 1.0d / i79Var.f14034c;
        double d5 = 1.0d / i79Var.f14035d;
        double d6 = i79Var.f14036e;
        double d7 = i79Var.f14037f;
        double d8 = (d * d2) / (i79Var.f14038g + 1.0d);
        return d2 * (d8 <= 1.0d ? Math.pow(d8, d4) * d3 : (Math.log(d8 - d6) * d5) + d7);
    }

    /* JADX INFO: renamed from: c */
    public static double m9713c(i79 i79Var, double d) {
        double d2 = d < 0.0d ? -1.0d : 1.0d;
        double d3 = d * d2;
        double d4 = i79Var.f14033b;
        double d5 = i79Var.f14035d;
        double dPow = (Math.pow(d3, d5) * i79Var.f14034c) + d4;
        return Math.pow((dPow >= 0.0d ? dPow : 0.0d) / ((Math.pow(d3, d5) * i79Var.f14037f) + i79Var.f14036e), i79Var.f14038g) * d2;
    }

    /* JADX INFO: renamed from: d */
    public static double m9714d(i79 i79Var, double d) {
        double d2 = d < 0.0d ? -1.0d : 1.0d;
        double d3 = d * d2;
        double d4 = -i79Var.f14033b;
        double d5 = i79Var.f14036e;
        double d6 = 1.0d / i79Var.f14038g;
        return Math.pow(Math.max((Math.pow(d3, d6) * d5) + d4, 0.0d) / ((Math.pow(d3, d6) * (-i79Var.f14037f)) + i79Var.f14034c), 1.0d / i79Var.f14035d) * d2;
    }
}
