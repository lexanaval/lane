package p000;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dq2 implements a74 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f6508a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f6509b;

    /* JADX INFO: renamed from: c */
    public Object f6510c;

    /* JADX INFO: renamed from: d */
    public final kf4 f6511d;

    public dq2(Object obj, String str) {
        obj.getClass();
        this.f6509b = obj;
        this.f6510c = wn2.f38991i;
        this.f6511d = o99.m7840K(hj4.f12910j, new qh5(str, this, (byte) 7));
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        byte b = this.f6508a;
        Object obj = this.f6509b;
        switch (b) {
            case 0:
                Enum[] enumArr = (Enum[]) obj;
                int iMo2675u = rz1Var.mo2675u(mo24e());
                if (iMo2675u >= 0 && iMo2675u < enumArr.length) {
                    return enumArr[iMo2675u];
                }
                throw new m48(iMo2675u + " is not among valid " + mo24e().mo3220a() + " enum values, values size is " + enumArr.length);
            default:
                g48 g48VarMo24e = mo24e();
                yi1 yi1VarMo2661c = rz1Var.mo2661c(g48VarMo24e);
                int iMo3317j = yi1VarMo2661c.mo3317j(mo24e());
                if (iMo3317j == -1) {
                    yi1VarMo2661c.mo2660a(g48VarMo24e);
                    return obj;
                }
                px7.m8574k(ov6.m8185m(iMo3317j, "Unexpected index "));
                return null;
        }
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        switch (this.f6508a) {
            case 0:
                Enum r5 = (Enum) obj;
                r5.getClass();
                Enum[] enumArr = (Enum[]) this.f6509b;
                int iM9067S = r00.m9067S(enumArr, r5);
                if (iM9067S != -1) {
                    eo2Var.mo166u(mo24e(), iM9067S);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(r5);
                String strMo3220a = mo24e().mo3220a();
                String string = Arrays.toString(enumArr);
                string.getClass();
                sb.append(" is not a valid enum ");
                sb.append(strMo3220a);
                sb.append(", must be one of ");
                sb.append(string);
                throw new m48(sb.toString());
            default:
                obj.getClass();
                eo2Var.mo148c(mo24e()).mo146a(mo24e());
                return;
        }
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        switch (this.f6508a) {
            case 0:
                return (g48) ((rp8) this.f6511d).getValue();
            default:
                return (g48) this.f6511d.getValue();
        }
    }

    public final String toString() {
        switch (this.f6508a) {
            case 0:
                return "kotlinx.serialization.internal.EnumSerializer<" + mo24e().mo3220a() + '>';
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public dq2(String str, Object obj, Annotation[] annotationArr) {
        this(obj, str);
        obj.getClass();
        List listAsList = Arrays.asList(annotationArr);
        listAsList.getClass();
        this.f6510c = listAsList;
    }

    public dq2(String str, Enum[] enumArr) {
        enumArr.getClass();
        this.f6509b = enumArr;
        this.f6511d = new rp8(new ee1(this, str, (byte) 12));
    }
}
