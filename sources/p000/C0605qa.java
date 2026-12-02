package p000;

import java.util.List;

/* JADX INFO: renamed from: qa */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0605qa implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28547i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f28548j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f28549k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f28550l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f28551m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0605qa(byte b, int i, Object obj, Object obj2, Object obj3) {
        this.f28547i = b;
        this.f28550l = obj;
        this.f28551m = obj2;
        this.f28548j = obj3;
        this.f28549k = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f28547i;
        byte b2 = this.f28549k;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f28551m;
        Object obj4 = this.f28548j;
        Object obj5 = this.f28550l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC0865xa.m11991c((List) obj5, (w73) obj3, (y73) obj4, (k93) obj, i15.m4828F(b2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                mn1.m7247b((ob5) obj5, (in1) obj3, (y73) obj4, (k93) obj, i15.m4828F(1), this.f28549k);
                break;
            case 2:
                ((Integer) obj2).getClass();
                xi3.m12180b((rg3) obj5, (ob5) obj4, (w73) obj3, (k93) obj, i15.m4828F(b2 | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                bv4.m1335c((zc6) obj5, (y73) obj4, (ob5) obj3, (k93) obj, i15.m4828F(b2 | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                x57.m11891m((z57) obj5, (n57) obj3, (ob5) obj4, (k93) obj, i15.m4828F(b2 | 1));
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                ji7.m5717d((ni7) obj5, (oi7) obj3, (ob5) obj4, (k93) obj, i15.m4828F(b2 | 1));
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                th8.m10307a((eb2) obj5, (w73) obj3, (w73) obj4, (k93) obj, i15.m4828F(b2 | 1));
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                j59.m5508b((String) obj5, (w73) obj3, (ob5) obj4, (k93) obj, i15.m4828F(1), this.f28549k);
                break;
            default:
                ((Integer) obj2).getClass();
                bv4.m1340h((j39) obj5, (d69) obj4, (w73) obj3, (k93) obj, i15.m4828F(b2 | 1));
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0605qa(byte b, int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.f28547i = b;
        this.f28550l = obj;
        this.f28548j = obj2;
        this.f28551m = obj3;
        this.f28549k = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0605qa(Object obj, Object obj2, Object obj3, int i, int i2, byte b) {
        this.f28547i = b;
        this.f28550l = obj;
        this.f28551m = obj2;
        this.f28548j = obj3;
        this.f28549k = i2;
    }
}
