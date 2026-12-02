package p000;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u22 extends ev5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f34993a = 0;

    /* JADX INFO: renamed from: b */
    public final Long f34994b;

    /* JADX INFO: renamed from: c */
    public final an1 f34995c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f34996d;

    public u22(b36 b36Var, an1 an1Var, Object obj) {
        this.f34996d = obj;
        String strM5291c1 = ((ho3) b36Var.f2007i).f13110c.m5291c1("Content-Length");
        this.f34994b = strM5291c1 != null ? Long.valueOf(Long.parseLong(strM5291c1)) : null;
        this.f34995c = an1Var == null ? wm1.f38960b : an1Var;
    }

    @Override // p000.gv5
    /* JADX INFO: renamed from: a */
    public final Long mo4302a() {
        switch (this.f34993a) {
            case 0:
                break;
        }
        return this.f34994b;
    }

    @Override // p000.gv5
    /* JADX INFO: renamed from: b */
    public final an1 mo4303b() {
        switch (this.f34993a) {
            case 0:
                break;
        }
        return this.f34995c;
    }

    @Override // p000.ev5
    /* JADX INFO: renamed from: d */
    public final n31 mo3194d() {
        byte b = this.f34993a;
        Object obj = this.f34996d;
        switch (b) {
            case 0:
                return (n31) obj;
            default:
                InputStream inputStream = (InputStream) obj;
                f22 f22Var = p92.f26968a;
                b12 b12Var = b12.f1947k;
                s21 s21Var = t21.f33264a;
                inputStream.getClass();
                b12Var.getClass();
                s21Var.getClass();
                int i = m64.f20941a;
                return new me7(new kz3(inputStream), b12Var);
        }
    }

    public u22(ho3 ho3Var, an1 an1Var, Object obj) {
        this.f34996d = obj;
        String strM5291c1 = ho3Var.f13110c.m5291c1("Content-Length");
        this.f34994b = strM5291c1 != null ? Long.valueOf(Long.parseLong(strM5291c1)) : null;
        this.f34995c = an1Var == null ? wm1.f38960b : an1Var;
    }
}
