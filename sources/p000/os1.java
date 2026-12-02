package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class os1 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f26164i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f26165j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f26166k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f26167l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f26168m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f26169n;

    public /* synthetic */ os1(int i, w73 w73Var, ob5 ob5Var, String str, boolean z, boolean z2) {
        this.f26164i = (byte) 4;
        this.f26169n = str;
        this.f26165j = z;
        this.f26166k = z2;
        this.f26167l = w73Var;
        this.f26168m = ob5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f26164i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f26167l;
        Object obj4 = this.f26169n;
        Object obj5 = this.f26168m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(1);
                C0863x8.m11963j((ob5) obj5, (w73) obj3, (w73) obj4, this.f26165j, this.f26166k, (k93) obj, iM4828F);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(1);
                a52.m124c((String) obj5, (String) obj4, this.f26165j, this.f26166k, (w73) obj3, (k93) obj, iM4828F2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iM4828F3 = i15.m4828F(1);
                em2.m3014a((String) obj5, (byte[]) obj4, this.f26165j, this.f26166k, (w73) obj3, (k93) obj, iM4828F3);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iM4828F4 = i15.m4828F(3073);
                az4.m715a((zy4) obj3, this.f26165j, this.f26166k, (ob5) obj5, (bh1) obj4, (k93) obj, iM4828F4);
                break;
            case 4:
                ob5 ob5Var = (ob5) obj5;
                ((Integer) obj2).getClass();
                int iM4828F5 = i15.m4828F(385);
                zn5.m13067b(iM4828F5, (w73) obj3, (k93) obj, ob5Var, (String) obj4, this.f26165j, this.f26166k);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                int iM4828F6 = i15.m4828F(1);
                zy6.m13160a((qz6) obj5, (xe9) obj4, this.f26165j, this.f26166k, (w73) obj3, (k93) obj, iM4828F6);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F7 = i15.m4828F(65);
                u77.m10650a((String) obj5, (b45) obj4, this.f26165j, this.f26166k, (w73) obj3, (k93) obj, iM4828F7);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ os1(zy4 zy4Var, boolean z, boolean z2, ob5 ob5Var, bh1 bh1Var, int i) {
        this.f26164i = (byte) 3;
        this.f26167l = zy4Var;
        this.f26165j = z;
        this.f26166k = z2;
        this.f26168m = ob5Var;
        this.f26169n = bh1Var;
    }

    public /* synthetic */ os1(ob5 ob5Var, w73 w73Var, w73 w73Var2, boolean z, boolean z2, int i) {
        this.f26164i = (byte) 0;
        this.f26168m = ob5Var;
        this.f26167l = w73Var;
        this.f26169n = w73Var2;
        this.f26165j = z;
        this.f26166k = z2;
    }

    public /* synthetic */ os1(Object obj, Object obj2, boolean z, boolean z2, w73 w73Var, int i, byte b) {
        this.f26164i = b;
        this.f26168m = obj;
        this.f26169n = obj2;
        this.f26165j = z;
        this.f26166k = z2;
        this.f26167l = w73Var;
    }
}
