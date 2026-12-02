package p000;

import java.util.List;

/* JADX INFO: renamed from: ut */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0773ut implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36102i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f36103j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f36104k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f36105l;

    public /* synthetic */ C0773ut(int i, jh4 jh4Var, Object obj) {
        this.f36102i = (byte) 13;
        this.f36104k = jh4Var;
        this.f36103j = i;
        this.f36105l = obj;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f36102i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f36103j;
        Object obj3 = this.f36105l;
        Object obj4 = this.f36104k;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC0810vt.m11104a((C0699st) obj4, (List) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                p30.m8307h((nb3) obj4, (w73) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case 2:
                ((Integer) obj2).intValue();
                bm0.m1218d((cm0) obj4, (w73) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                jo7.m5796c((fu0) obj4, (ob5) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case 4:
                ((Integer) obj2).intValue();
                z14.m12803a((ob5) obj4, (y73) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                ((bh1) obj4).m1163e(obj3, (k93) obj, i15.m4828F(i) | 1);
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                yb4.m12573c((fb7[]) obj4, (bh1) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).intValue();
                yb4.m12572b((fb7) obj4, (m83) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                wa2.m11445d((za2) obj4, (w73) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case 9:
                ((Integer) obj2).intValue();
                sk2.m9883i((fh2) obj4, (Integer) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                xa3.m12008h((za3) obj4, (w73) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                iv3.m5321a((jv3) obj4, (ob5) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                ((tf4) obj4).mo5701d(i, obj3, (k93) obj, i15.m4828F(1));
                break;
            case 13:
                jh4 jh4Var = (jh4) obj4;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    jh4Var.mo5701d(i, obj3, k93Var, 0);
                }
                break;
            case 14:
                ((Integer) obj2).getClass();
                ((ni4) obj4).mo5701d(i, obj3, (k93) obj, i15.m4828F(1));
                break;
            case 15:
                ((Integer) obj2).intValue();
                cq5.m2056d((String) obj4, (y73) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                ((sw5) obj4).mo5701d(i, obj3, (k93) obj, i15.m4828F(1));
                break;
            case 17:
                ((Integer) obj2).intValue();
                xd6.m12096a((s86) obj4, (m83) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                qj6.m8731e((uj6) obj4, (ob5) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case 19:
                ((Integer) obj2).getClass();
                sd5.m9741n((w73) obj4, (bh1) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case 20:
                ((Integer) obj2).intValue();
                c18.m1422d((jz7) obj4, (y73) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case 21:
                ((Integer) obj2).intValue();
                c18.m1431m((j39) obj4, (y73) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                ((b89) obj4).m956a(obj3, (k93) obj, i15.m4828F(i | 1));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0773ut(jh4 jh4Var, int i, Object obj, int i2, byte b) {
        this.f36102i = b;
        this.f36104k = jh4Var;
        this.f36103j = i;
        this.f36105l = obj;
    }

    public /* synthetic */ C0773ut(Object obj, Object obj2, int i, byte b) {
        this.f36102i = b;
        this.f36104k = obj;
        this.f36105l = obj2;
        this.f36103j = i;
    }
}
