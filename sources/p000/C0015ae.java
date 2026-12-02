package p000;

/* JADX INFO: renamed from: ae */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0015ae extends C0567p9 implements w73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f610p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0015ae(ms6 ms6Var) {
        super(0, ms6Var, ms6.class, "retry", "retry()Lkotlin/Unit;", 8);
        this.f610p = (byte) 4;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f610p;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f26959i;
        switch (b) {
            case 0:
                C0795ve c0795ve = ((C0131df) obj).f6027b;
                String str = c0795ve.f36943j;
                if (str != null) {
                    c0795ve.m11004b(str, true);
                }
                break;
            case 1:
                y60 y60Var = (y60) obj;
                String str2 = y60Var.f41403k;
                if (str2 != null) {
                    y60Var.m12451w(str2, true);
                }
                break;
            case 2:
                y60 y60Var2 = (y60) obj;
                String str3 = y60Var2.f41403k;
                if (str3 != null) {
                    y60Var2.m12451w(str3, true);
                }
                break;
            case 3:
                y60 y60Var3 = (y60) obj;
                String str4 = y60Var3.f41403k;
                if (str4 != null) {
                    y60Var3.m12451w(str4, true);
                }
                break;
            default:
                fr6 fr6Var = ((ms6) obj).f22710c;
                String str5 = fr6Var.f9885p;
                if (str5 != null) {
                    fr6Var.m3633h(str5, fr6Var.f9886q, true);
                }
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0015ae(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f610p = b;
    }
}
