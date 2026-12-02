package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xc9 implements qt2 {

    /* JADX INFO: renamed from: a */
    public final vc9 f40117a;

    /* JADX INFO: renamed from: b */
    public final byte f40118b;

    /* JADX INFO: renamed from: c */
    public final Integer f40119c;

    /* JADX INFO: renamed from: d */
    public final byte f40120d;

    /* JADX WARN: Multi-variable type inference failed */
    public xc9(vc9 vc9Var, int i, Integer num) {
        vc9Var.getClass();
        this.f40117a = vc9Var;
        this.f40118b = i;
        this.f40119c = num;
        byte b = vc9Var.f36870e;
        this.f40120d = b;
        if (i < 0) {
            fr2.m3611j(tc5.m10168k(i, "The minimum number of digits (", ") is negative"));
            throw null;
        }
        if (b < i) {
            fr2.m3608d(b, i, ") is less than the minimum number of digits (", "The maximum number of digits (");
            throw null;
        }
        if (num == null || num.intValue() > i) {
            return;
        }
        throw new IllegalArgumentException(("The space padding (" + num + ") should be more than the minimum number of digits (" + i + ')').toString());
    }

    @Override // p000.qt2
    /* JADX INFO: renamed from: a */
    public final sj1 mo3282a() {
        new s49(1, this.f40117a.f36866a, pa7.class, "getterNotNull", "getterNotNull(Ljava/lang/Object;)Ljava/lang/Object;", 0, (byte) 1);
        sj1 sj1Var = new sj1();
        byte b = this.f40118b;
        if (b < 0) {
            fr2.m3611j(tc5.m10168k(b, "The minimum number of digits (", ") is negative"));
            throw null;
        }
        if (b <= 9) {
            return this.f40119c != null ? new sj1() : sj1Var;
        }
        fr2.m3611j(tc5.m10168k(b, "The minimum number of digits (", ") exceeds the length of an Int"));
        throw null;
    }

    @Override // p000.qt2
    /* JADX INFO: renamed from: b */
    public final vy5 mo3283b() {
        Integer numValueOf = Integer.valueOf(this.f40118b);
        Integer numValueOf2 = Integer.valueOf(this.f40120d);
        vc9 vc9Var = this.f40117a;
        return s05.m9493H(numValueOf, numValueOf2, this.f40119c, vc9Var.f36866a, vc9Var.f36867b, false);
    }

    @Override // p000.qt2
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC0263h0 mo3284c() {
        return this.f40117a;
    }
}
