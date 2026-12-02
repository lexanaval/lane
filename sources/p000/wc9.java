package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wc9 extends to5 {

    /* JADX INFO: renamed from: c */
    public final Integer f38559c;

    /* JADX INFO: renamed from: d */
    public final Integer f38560d;

    /* JADX INFO: renamed from: e */
    public final pa7 f38561e;

    /* JADX INFO: renamed from: f */
    public final boolean f38562f;

    /* JADX WARN: Illegal instructions before constructor call */
    public wc9(Integer num, Integer num2, pa7 pa7Var, String str, boolean z) {
        Integer num3 = num.equals(num2) ? num : null;
        super(num3, str);
        this.f38559c = num;
        this.f38560d = num2;
        this.f38561e = pa7Var;
        this.f38562f = z;
        if (num3 != null) {
            s04 s04Var = new s04(1, 9, 1);
            int iIntValue = num3.intValue();
            if (1 > iIntValue || iIntValue > s04Var.f28186j) {
                b85.m948r("Invalid length for field ", str, ": ", num3);
                throw null;
            }
        }
    }

    @Override // p000.to5
    /* JADX INFO: renamed from: a */
    public final vo5 mo6326a(tn1 tn1Var, String str, int i, int i2) {
        Integer numValueOf;
        Integer num = this.f38560d;
        if (num != null && i2 - i > num.intValue()) {
            return new uo5(num.intValue(), (byte) 1);
        }
        int i3 = i2 - i;
        Integer num2 = this.f38559c;
        int iCharAt = 0;
        if (i3 < num2.intValue()) {
            return new uo5(num2.intValue(), (byte) 0);
        }
        while (true) {
            if (i >= i2) {
                numValueOf = Integer.valueOf(iCharAt);
                break;
            }
            iCharAt = (iCharAt * 10) + (str.charAt(i) - '0');
            if (iCharAt < 0) {
                numValueOf = null;
                break;
            }
            i++;
        }
        if (numValueOf == null) {
            return hf3.f12672C;
        }
        boolean z = this.f38562f;
        int iIntValue = numValueOf.intValue();
        if (z) {
            iIntValue = -iIntValue;
        }
        Object objM8344a = this.f38561e.m8344a(tn1Var, Integer.valueOf(iIntValue));
        if (objM8344a == null) {
            return null;
        }
        return new b0a(objM8344a);
    }
}
