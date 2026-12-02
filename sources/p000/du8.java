package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class du8 extends ug8 {

    /* JADX INFO: renamed from: c */
    public vs8 f6714c;

    /* JADX INFO: renamed from: d */
    public List f6715d;

    /* JADX INFO: renamed from: e */
    public dx8 f6716e;

    /* JADX INFO: renamed from: f */
    public lx8 f6717f;

    /* JADX INFO: renamed from: g */
    public boolean f6718g;

    /* JADX INFO: renamed from: h */
    public boolean f6719h;

    /* JADX INFO: renamed from: i */
    public float f6720i;

    /* JADX INFO: renamed from: j */
    public float f6721j;

    /* JADX INFO: renamed from: k */
    public ce4 f6722k;

    /* JADX INFO: renamed from: l */
    public j03 f6723l;

    /* JADX INFO: renamed from: m */
    public long f6724m;

    /* JADX INFO: renamed from: n */
    public sw8 f6725n;

    public du8() {
        super(sd8.m9761h().mo2857g());
        this.f6720i = Float.NaN;
        this.f6721j = Float.NaN;
        this.f6724m = ol1.m8072b(0, 0, 0, 0, 15);
    }

    @Override // p000.ug8
    /* JADX INFO: renamed from: a */
    public final void mo2575a(ug8 ug8Var) {
        ug8Var.getClass();
        du8 du8Var = (du8) ug8Var;
        this.f6714c = du8Var.f6714c;
        this.f6715d = du8Var.f6715d;
        this.f6716e = du8Var.f6716e;
        this.f6717f = du8Var.f6717f;
        this.f6718g = du8Var.f6718g;
        this.f6719h = du8Var.f6719h;
        this.f6720i = du8Var.f6720i;
        this.f6721j = du8Var.f6721j;
        this.f6722k = du8Var.f6722k;
        this.f6723l = du8Var.f6723l;
        this.f6724m = du8Var.f6724m;
        this.f6725n = du8Var.f6725n;
    }

    @Override // p000.ug8
    /* JADX INFO: renamed from: b */
    public final ug8 mo2576b() {
        return new du8();
    }

    public final String toString() {
        vs8 vs8Var = this.f6714c;
        List list = this.f6715d;
        dx8 dx8Var = this.f6716e;
        lx8 lx8Var = this.f6717f;
        boolean z = this.f6718g;
        boolean z2 = this.f6719h;
        float f = this.f6720i;
        float f2 = this.f6721j;
        ce4 ce4Var = this.f6722k;
        j03 j03Var = this.f6723l;
        String strM7607l = nl1.m7607l(this.f6724m);
        sw8 sw8Var = this.f6725n;
        StringBuilder sb = new StringBuilder("CacheRecord(visualText=");
        sb.append((Object) vs8Var);
        sb.append(", annotations=");
        sb.append(list);
        sb.append(", composition=");
        sb.append(dx8Var);
        sb.append(", textStyle=");
        sb.append(lx8Var);
        sb.append(", singleLine=");
        tc5.m10157B(sb, z, ", softWrap=", z2, ", densityValue=");
        ml1.m7234v(sb, f, ", fontScale=", f2, ", layoutDirection=");
        sb.append(ce4Var);
        sb.append(", fontFamilyResolver=");
        sb.append(j03Var);
        sb.append(", constraints=");
        sb.append(strM7607l);
        sb.append(", layoutResult=");
        sb.append(sw8Var);
        sb.append(")");
        return sb.toString();
    }
}
