package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ah1 extends C0567p9 implements m83 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f773p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ah1(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f773p = b;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f773p;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f26959i;
        switch (b) {
            case 0:
                bh1 bh1Var = (bh1) obj3;
                bh1Var.m1162a(((Number) obj2).intValue(), (k93) obj);
                break;
            case 1:
                ty7 ty7Var = (ty7) obj3;
                e65.m2776G(ty7Var.f34859R.m1799c(), null, null, new C0819w1(ty7Var, ((wi9) obj).f38829a, null, (byte) 2), 3);
                break;
            default:
                ty7 ty7Var2 = (ty7) obj3;
                e65.m2776G(ty7Var2.f34859R.m1799c(), null, null, new C0819w1(ty7Var2, ((wi9) obj).f38829a, null, (byte) 3), 3);
                break;
        }
        return dc9Var;
    }
}
