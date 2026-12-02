package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ce1 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f4117i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f4118j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f4119k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f4120l;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ce1(Object obj, Object obj2, int i, byte b) {
        this.f4117i = b;
        this.f4118j = obj;
        this.f4120l = obj2;
        this.f4119k = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f4117i;
        dc9 dc9Var = dc9.f5870a;
        byte b2 = this.f4119k;
        Object obj3 = this.f4120l;
        Object obj4 = this.f4118j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                fe1.m3466b((n19) obj4, (y73) obj3, (k93) obj, i15.m4828F(b2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                fe1.m3470f((n19) obj4, (w73) obj3, (k93) obj, i15.m4828F(b2 | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                q43.m8645c((ob5) obj4, (mt7) obj3, (k93) obj, i15.m4828F(7), b2);
                break;
            case 3:
                ((Integer) obj2).getClass();
                q53.m8654e((List) obj4, (String) obj3, (k93) obj, i15.m4828F(b2 | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(b2 | 1);
                b04.m770h(iM4828F, (w73) obj4, (k93) obj, (ob5) obj3);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                l14.m6455b((byte[]) obj4, (ob5) obj3, (k93) obj, i15.m4828F(b2 | 1));
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                mb3.m7136c((db3) obj4, (ob5) obj3, (k93) obj, i15.m4828F(1), b2);
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                y95.m12536n((o01) obj4, (ob5) obj3, (k93) obj, i15.m4828F(1), b2);
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                g16.m3905f((re9) obj4, (w73) obj3, (k93) obj, i15.m4828F(b2 | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                le9.m6788c((ge9) obj4, (ob5) obj3, (k93) obj, i15.m4828F(1), b2);
                break;
            default:
                ((Integer) obj2).getClass();
                jp9.m5825a((wo9) obj4, (w73) obj3, (k93) obj, i15.m4828F(b2 | 1));
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ce1(Object obj, Object obj2, int i, int i2, byte b) {
        this.f4117i = b;
        this.f4118j = obj;
        this.f4120l = obj2;
        this.f4119k = i2;
    }
}
