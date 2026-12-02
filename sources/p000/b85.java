package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b85 implements tl1, n85, na2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2260i;

    public /* synthetic */ b85(ee7 ee7Var) {
        this.f2260i = (byte) 5;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m933a(int i, String str) {
        throw new IllegalStateException(str + i);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m934c(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m935d(Object obj) {
        throw new IllegalStateException(obj.toString());
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m936e(Object obj, Object obj2) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m937f(Object obj, Object obj2, String str) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m938g(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m939h(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException((str + obj + obj2 + obj3).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m940i(String str, Object obj, Object obj2, Object obj3, int i) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3 + ((char) i)).toString());
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m941j(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + obj4).toString());
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m942l(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m943m(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m944n(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m945o(int i, String str) {
        throw new IllegalStateException((str + i).toString());
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m946p(Object obj, Object obj2, String str) {
        throw new sf1(str + obj + obj2);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m947q(Object obj, String str) {
        throw new IllegalArgumentException(str + obj + '.');
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m948r(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m949s(String str, Object obj, Object obj2, Object obj3, int i) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + ((char) i));
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m950t(Object obj, Object obj2, String str) {
        throw new IllegalArgumentException((str + obj + obj2).toString());
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m951u(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m952v(Object obj, Object obj2, String str) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m953w(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    @Override // p000.tl1
    public final void accept(Object obj) {
        kh6 kh6Var = (kh6) obj;
        switch (this.f2260i) {
            case 0:
                kh6Var.mo1038N();
                break;
            case 1:
                kh6Var.mo1035L0();
                break;
            case 2:
                kh6Var.mo1033K0();
                break;
            default:
                kh6Var.stop();
                break;
        }
    }

    @Override // p000.n85
    /* JADX INFO: renamed from: k */
    public final Object mo955k(n65 n65Var, o55 o55Var, int i) {
        l55 l55Var = n65Var.f23342e;
        n65Var.m7442u(o55Var);
        l55Var.getClass();
        return AbstractC0021ak.m351t(new b68(-6));
    }

    public /* synthetic */ b85(byte b) {
        this.f2260i = b;
    }

    @Override // p000.na2
    /* JADX INFO: renamed from: b */
    public final double mo954b(double d) {
        return d;
    }
}
