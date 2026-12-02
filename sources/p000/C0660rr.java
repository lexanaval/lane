package p000;

/* JADX INFO: renamed from: rr */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0660rr extends qa4 implements y73 {

    /* JADX INFO: renamed from: k */
    public static final C0660rr f31028k = new C0660rr(1, (byte) 0);

    /* JADX INFO: renamed from: l */
    public static final C0660rr f31029l = new C0660rr(1, (byte) 1);

    /* JADX INFO: renamed from: m */
    public static final C0660rr f31030m = new C0660rr(1, (byte) 2);

    /* JADX INFO: renamed from: n */
    public static final C0660rr f31031n = new C0660rr(1, (byte) 3);

    /* JADX INFO: renamed from: o */
    public static final C0660rr f31032o = new C0660rr(1, (byte) 4);

    /* JADX INFO: renamed from: p */
    public static final C0660rr f31033p = new C0660rr(1, (byte) 5);

    /* JADX INFO: renamed from: q */
    public static final C0660rr f31034q = new C0660rr(1, (byte) 6);

    /* JADX INFO: renamed from: r */
    public static final C0660rr f31035r = new C0660rr(1, (byte) 7);

    /* JADX INFO: renamed from: s */
    public static final C0660rr f31036s = new C0660rr(1, (byte) 8);

    /* JADX INFO: renamed from: t */
    public static final C0660rr f31037t = new C0660rr(1, (byte) 9);

    /* JADX INFO: renamed from: u */
    public static final C0660rr f31038u = new C0660rr(1, (byte) 10);

    /* JADX INFO: renamed from: v */
    public static final C0660rr f31039v = new C0660rr(1, (byte) 11);

    /* JADX INFO: renamed from: w */
    public static final C0660rr f31040w = new C0660rr(1, (byte) 12);

    /* JADX INFO: renamed from: x */
    public static final C0660rr f31041x = new C0660rr(1, (byte) 13);

    /* JADX INFO: renamed from: y */
    public static final C0660rr f31042y = new C0660rr(1, (byte) 14);

    /* JADX INFO: renamed from: z */
    public static final C0660rr f31043z = new C0660rr(1, (byte) 15);

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f31044j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0660rr(int i, byte b) {
        super(i);
        this.f31044j = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f31044j;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
            case 1:
                return obj;
            case 2:
                return null;
            case 3:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 4:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return bool2;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                return bool3;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                long jM1004b = bc1.m1004b(((bc1) obj).f2457a, sc1.f32100x);
                return new C0439lt(bc1.m1006d(jM1004b), bc1.m1010h(jM1004b), bc1.m1009g(jM1004b), bc1.m1007e(jM1004b));
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return obj;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                long j = ((j79) obj).f15877a;
                return new C0365jt(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
            case 9:
                C0365jt c0365jt = (C0365jt) obj;
                return new j79(yy4.m12756i(c0365jt.f16753a, c0365jt.f16754b));
            case 10:
                return x11.m11775L(0.0f, 0.0f, null, 7);
            case 11:
                long j2 = ((x04) obj).f39501a;
                return new p04(0L);
            case 12:
                x04 x04Var = (x04) obj;
                long j3 = x04Var.f39501a;
                return x04Var;
            case 13:
                return op2.f26037d;
            case 14:
                return dc9Var;
            case 15:
                md2.m7146Y((md2) obj, bc1.f2454h, 0L, 0L, 0.0f, null, null, 126);
                return dc9Var;
            case 16:
                return new x04((((long) 0) << 32) | (((long) ((int) (((x04) obj).f39501a & 4294967295L))) & 4294967295L));
            case 17:
                return new x04((((long) ((int) (((x04) obj).f39501a >> 32))) << 32) | (((long) 0) & 4294967295L));
            case 18:
                return new x04((((long) 0) << 32) | (((long) ((int) (((x04) obj).f39501a & 4294967295L))) & 4294967295L));
            default:
                return new x04((((long) ((int) (((x04) obj).f39501a >> 32))) << 32) | (((long) 0) & 4294967295L));
        }
    }
}
