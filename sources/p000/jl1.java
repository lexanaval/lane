package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jl1 implements pm5 {

    /* JADX INFO: renamed from: a */
    public final String f16382a;

    public jl1(String str) {
        str.getClass();
        this.f16382a = str;
    }

    @Override // p000.a23
    /* JADX INFO: renamed from: a */
    public final sj1 mo43a() {
        this.f16382a.getClass();
        return new sj1();
    }

    @Override // p000.a23
    /* JADX INFO: renamed from: b */
    public final vy5 mo44b() {
        List listM13034m;
        String strSubstring;
        String strSubstring2 = this.f16382a;
        int length = strSubstring2.length();
        wn2 wn2Var = wn2.f38991i;
        if (length == 0) {
            listM13034m = wn2Var;
        } else {
            bp4 bp4VarM13037p = zl5.m13037p();
            String strSubstring3 = "";
            if (yy4.m12765s(strSubstring2.charAt(0))) {
                int length2 = strSubstring2.length();
                int i = 0;
                while (true) {
                    if (i >= length2) {
                        strSubstring = strSubstring2;
                        break;
                    }
                    if (!yy4.m12765s(strSubstring2.charAt(i))) {
                        strSubstring = strSubstring2.substring(0, i);
                        break;
                    }
                    i++;
                }
                bp4VarM13037p.add(new wo5(zl5.m13004D(new kl1(strSubstring))));
                int length3 = strSubstring2.length();
                int i2 = 0;
                while (true) {
                    if (i2 >= length3) {
                        strSubstring2 = "";
                        break;
                    }
                    if (!yy4.m12765s(strSubstring2.charAt(i2))) {
                        strSubstring2 = strSubstring2.substring(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (strSubstring2.length() > 0) {
                if (yy4.m12765s(strSubstring2.charAt(strSubstring2.length() - 1))) {
                    int length4 = strSubstring2.length();
                    while (true) {
                        length4--;
                        if (-1 >= length4) {
                            break;
                        }
                        if (!yy4.m12765s(strSubstring2.charAt(length4))) {
                            strSubstring3 = strSubstring2.substring(0, length4 + 1);
                            break;
                        }
                    }
                    bp4VarM13037p.add(new p36(strSubstring3));
                    for (int length5 = strSubstring2.length() - 1; -1 < length5; length5--) {
                        if (!yy4.m12765s(strSubstring2.charAt(length5))) {
                            strSubstring2 = strSubstring2.substring(length5 + 1);
                            break;
                        }
                    }
                    bp4VarM13037p.add(new wo5(zl5.m13004D(new kl1(strSubstring2))));
                } else {
                    bp4VarM13037p.add(new p36(strSubstring2));
                }
            }
            listM13034m = zl5.m13034m(bp4VarM13037p);
        }
        return new vy5(listM13034m, wn2Var);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jl1) {
            return z14.m12812k(this.f16382a, ((jl1) obj).f16382a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f16382a.hashCode();
    }

    public final String toString() {
        return tc5.m10172o(new StringBuilder("ConstantFormatStructure("), this.f16382a, ')');
    }
}
