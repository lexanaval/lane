package p000;

/* JADX INFO: renamed from: un */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0767un implements y73 {

    /* JADX INFO: renamed from: j */
    public static final C0767un f35895j = new C0767un((byte) 0);

    /* JADX INFO: renamed from: k */
    public static final C0767un f35896k = new C0767un((byte) 1);

    /* JADX INFO: renamed from: l */
    public static final C0767un f35897l = new C0767un((byte) 2);

    /* JADX INFO: renamed from: m */
    public static final C0767un f35898m = new C0767un((byte) 3);

    /* JADX INFO: renamed from: n */
    public static final C0767un f35899n = new C0767un((byte) 4);

    /* JADX INFO: renamed from: o */
    public static final C0767un f35900o = new C0767un((byte) 5);

    /* JADX INFO: renamed from: p */
    public static final C0767un f35901p = new C0767un((byte) 6);

    /* JADX INFO: renamed from: q */
    public static final C0767un f35902q = new C0767un((byte) 7);

    /* JADX INFO: renamed from: r */
    public static final C0767un f35903r = new C0767un((byte) 8);

    /* JADX INFO: renamed from: s */
    public static final C0767un f35904s = new C0767un((byte) 9);

    /* JADX INFO: renamed from: t */
    public static final C0767un f35905t = new C0767un((byte) 10);

    /* JADX INFO: renamed from: u */
    public static final C0767un f35906u = new C0767un((byte) 11);

    /* JADX INFO: renamed from: v */
    public static final C0767un f35907v = new C0767un((byte) 12);

    /* JADX INFO: renamed from: w */
    public static final C0767un f35908w = new C0767un((byte) 13);

    /* JADX INFO: renamed from: x */
    public static final C0767un f35909x = new C0767un((byte) 14);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35910i;

    public /* synthetic */ C0767un(byte b) {
        this.f35910i = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f35910i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return dc9Var;
            case 1:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7084b(o38Var);
                return dc9Var;
            case 2:
                float[] fArr = ((l15) obj).f18932a;
                return dc9Var;
            case 3:
                float[] fArr2 = ((l15) obj).f18932a;
                return dc9Var;
            case 4:
                ((Number) obj).intValue();
                return null;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Number) obj).intValue();
                return null;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Number) obj).intValue();
                return null;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m562c(0.0f);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return Boolean.valueOf(obj instanceof p82);
            case 9:
                if (z14.m12812k(obj, Boolean.FALSE)) {
                    return new bc1(bc1.f2455i);
                }
                obj.getClass();
                return new bc1(jo7.m5799f(((Integer) obj).intValue()));
            case 10:
                return null;
            case 11:
                return Boolean.valueOf(obj instanceof nm2);
            case 12:
                return Boolean.valueOf(obj instanceof nm2);
            case 13:
                return Boolean.valueOf(obj instanceof nm2);
            default:
                return Boolean.valueOf(obj instanceof nm2);
        }
    }
}
