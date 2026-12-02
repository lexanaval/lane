package p000;

import java.util.List;

/* JADX INFO: renamed from: w9 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0827w9 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f38377i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f38378j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f38379k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f38380l;

    public /* synthetic */ C0827w9(boolean z, w73 w73Var, y73 y73Var, int i) {
        this.f38377i = (byte) 1;
        this.f38378j = z;
        this.f38379k = w73Var;
        this.f38380l = y73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f38377i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f38379k;
        Object obj4 = this.f38380l;
        boolean z = this.f38378j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC0310ia.m4921a((C0716t9) obj4, z, (w73) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                jm0.m5743a(z, (w73) obj3, (y73) obj4, (k93) obj, i15.m4828F(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                is0.m5257a((lx5) obj4, (ob5) obj3, z, (k93) obj, i15.m4828F(9));
                break;
            case 3:
                ((Integer) obj2).getClass();
                jo7.m5797d((fu0) obj4, (ob5) obj3, z, (k93) obj, i15.m4828F(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                q53.m8652c(z, (m83) obj4, (bh1) obj3, (k93) obj, i15.m4828F(385));
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                xi3.m12183e((rg3) obj4, (ob5) obj3, z, (k93) obj, i15.m4828F(385));
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                ck3.m1795c((el9) obj4, z, (y73) obj3, (k93) obj, i15.m4828F(385));
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                ar4.m553d((br4) obj4, z, (w73) obj3, (k93) obj, i15.m4828F(9));
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                y95.m12537o((List) obj4, (o01) obj3, z, (k93) obj, i15.m4828F(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                y95.m12523a((ls5) obj4, z, (w73) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                cy6.m2168e((dy6) obj4, (ob5) obj3, z, (k93) obj, i15.m4828F(1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                m15.m7044e((a07) obj4, (ob5) obj3, z, (k93) obj, i15.m4828F(1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                rn8.m9367h((sn8) obj4, (w73) obj3, z, (k93) obj, i15.m4828F(1));
                break;
            default:
                ((Integer) obj2).getClass();
                v15.m10896g(z, (co7) obj4, (yu8) obj3, (k93) obj, i15.m4828F(7));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0827w9(Object obj, boolean z, i83 i83Var, int i, byte b) {
        this.f38377i = b;
        this.f38380l = obj;
        this.f38378j = z;
        this.f38379k = i83Var;
    }

    public /* synthetic */ C0827w9(Object obj, Object obj2, boolean z, int i, byte b) {
        this.f38377i = b;
        this.f38380l = obj;
        this.f38379k = obj2;
        this.f38378j = z;
    }

    public /* synthetic */ C0827w9(boolean z, Object obj, Object obj2, int i, byte b) {
        this.f38377i = b;
        this.f38378j = z;
        this.f38380l = obj;
        this.f38379k = obj2;
    }
}
