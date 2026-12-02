package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pv6 extends t93 {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final pv6 DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile sy5 PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        pv6 pv6Var = new pv6();
        DEFAULT_INSTANCE = pv6Var;
        t93.m10121j(pv6.class, pv6Var);
    }

    /* JADX INFO: renamed from: n */
    public static pv6 m8515n() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: v */
    public static nv6 m8516v() {
        return (nv6) ((r93) DEFAULT_INSTANCE.mo6406c(5));
    }

    /* JADX INFO: renamed from: A */
    public final void m8517A(int i) {
        this.valueCase_ = 3;
        this.value_ = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: B */
    public final void m8518B(long j) {
        this.valueCase_ = 4;
        this.value_ = Long.valueOf(j);
    }

    /* JADX INFO: renamed from: C */
    public final void m8519C(String str) {
        this.valueCase_ = 5;
        this.value_ = str;
    }

    /* JADX INFO: renamed from: D */
    public final void m8520D(mv6 mv6Var) {
        this.value_ = mv6Var;
        this.valueCase_ = 6;
    }

    @Override // p000.t93
    /* JADX INFO: renamed from: c */
    public final Object mo6406c(int i) {
        sy5 s93Var;
        switch (ov6.m8171B(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new he7(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", mv6.class});
            case 3:
                return new pv6();
            case 4:
                return new nv6(DEFAULT_INSTANCE);
            case STRING_FIELD_NUMBER /* 5 */:
                return DEFAULT_INSTANCE;
            case STRING_SET_FIELD_NUMBER /* 6 */:
                sy5 sy5Var = PARSER;
                if (sy5Var != null) {
                    return sy5Var;
                }
                synchronized (pv6.class) {
                    s93Var = PARSER;
                    if (s93Var == null) {
                        s93Var = new s93();
                        PARSER = s93Var;
                    }
                    break;
                }
                return s93Var;
            default:
                fr2.m3607c();
                return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m8521l() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final i41 m8522m() {
        return this.valueCase_ == 8 ? (i41) this.value_ : i41.f13703k;
    }

    /* JADX INFO: renamed from: o */
    public final double m8523o() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: p */
    public final float m8524p() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: q */
    public final int m8525q() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: r */
    public final long m8526r() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: s */
    public final String m8527s() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    /* JADX INFO: renamed from: t */
    public final mv6 m8528t() {
        return this.valueCase_ == 6 ? (mv6) this.value_ : mv6.m7336m();
    }

    /* JADX INFO: renamed from: u */
    public final int m8529u() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case STRING_FIELD_NUMBER /* 5 */:
                return 5;
            case STRING_SET_FIELD_NUMBER /* 6 */:
                return 6;
            case DOUBLE_FIELD_NUMBER /* 7 */:
                return 7;
            case BYTES_FIELD_NUMBER /* 8 */:
                return 8;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m8530w(boolean z) {
        this.valueCase_ = 1;
        this.value_ = Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: x */
    public final void m8531x(i41 i41Var) {
        this.valueCase_ = 8;
        this.value_ = i41Var;
    }

    /* JADX INFO: renamed from: y */
    public final void m8532y(double d) {
        this.valueCase_ = 7;
        this.value_ = Double.valueOf(d);
    }

    /* JADX INFO: renamed from: z */
    public final void m8533z(float f) {
        this.valueCase_ = 2;
        this.value_ = Float.valueOf(f);
    }
}
