package p000;

/* JADX INFO: renamed from: v9 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0790v9 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36777i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f36778j;

    public /* synthetic */ C0790v9(w73 w73Var, byte b) {
        this.f36777i = b;
        this.f36778j = w73Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f36777i;
        dc9 dc9Var = dc9.f5870a;
        w73 w73Var = this.f36778j;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                w73Var.mo240b();
                return dc9Var;
            case 1:
                ((r74) obj).getClass();
                w73Var.mo240b();
                return dc9Var;
            case 2:
                ((r74) obj).getClass();
                w73Var.mo240b();
                return dc9Var;
            case 3:
                ((String) obj).getClass();
                w73Var.mo240b();
                return dc9Var;
            case 4:
                w73Var.mo240b();
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((r74) obj).getClass();
                w73Var.mo240b();
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                w73Var.mo240b();
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((r74) obj).getClass();
                w73Var.mo240b();
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m562c(((Number) w73Var.mo240b()).floatValue());
                return dc9Var;
            case 9:
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                Float fValueOf = Float.valueOf(0.0f);
                long j = bc1.f2451e;
                ox5 ox5Var = new ox5(fValueOf, new bc1(j));
                ox5 ox5Var2 = new ox5(Float.valueOf(0.26f), new bc1(bc1.m1005c(0.15f, j)));
                Float fValueOf2 = Float.valueOf(0.4f);
                long j2 = bc1.f2454h;
                return u41Var.m10605d(new mw4(C0958zt.m13108E(new ox5[]{ox5Var, ox5Var2, new ox5(fValueOf2, new bc1(j2)), new ox5(Float.valueOf(0.72f), new bc1(j2)), new ox5(Float.valueOf(1.0f), new bc1(j))}, 0.0f, 14), w73Var, (byte) 27));
            case 10:
                w73Var.mo240b();
                return dc9Var;
            case 11:
                w73Var.mo240b();
                return dc9Var;
            case 12:
                ((Boolean) obj).booleanValue();
                w73Var.mo240b();
                return dc9Var;
            case 13:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                String strM5641b = jd4.m5641b(mc4.f21489T0, new Object[0]);
                C0346jb c0346jb = new C0346jb(w73Var, (byte) 22);
                z64[] z64VarArr = m38.f20786a;
                o38Var.mo1515a(b38.f2036v, new C0191f2(strM5641b, c0346jb));
                return dc9Var;
            case 14:
                ((r74) obj).getClass();
                w73Var.mo240b();
                return dc9Var;
            case 15:
                ((r74) obj).getClass();
                w73Var.mo240b();
                return dc9Var;
            case 16:
                w73Var.mo240b();
                return dc9Var;
            case 17:
                o38 o38Var2 = (o38) obj;
                Object objMo240b = w73Var.mo240b();
                if (Float.isNaN(((Number) objMo240b).floatValue())) {
                    objMo240b = null;
                }
                Float f = (Float) objMo240b;
                m38.m7096n(o38Var2, new da7(f != null ? f.floatValue() : 0.0f, new fb1(0.0f, 1.0f), 0));
                return dc9Var;
            case 18:
                w73Var.mo240b();
                return dc9Var;
            case 19:
                uz2 uz2Var = (uz2) obj;
                uz2Var.getClass();
                if (uz2Var.m10836b()) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 20:
                ((r74) obj).getClass();
                w73Var.mo240b();
                return dc9Var;
            case 21:
                return (nq5) w73Var.mo240b();
            case 22:
                ((Boolean) obj).booleanValue();
                w73Var.mo240b();
                return dc9Var;
            case 23:
                w73Var.mo240b();
                return dc9Var;
            default:
                w73Var.mo240b();
                return dc9Var;
        }
    }
}
