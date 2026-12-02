package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kl1 extends to5 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ byte f18233c = 0;

    /* JADX INFO: renamed from: d */
    public final Object f18234d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl1(String str) {
        super(Integer.valueOf(str.length()), "the predefined string ".concat(str));
        str.getClass();
        this.f18234d = str;
    }

    @Override // p000.to5
    /* JADX INFO: renamed from: a */
    public final vo5 mo6326a(tn1 tn1Var, String str, int i, int i2) {
        byte b = this.f18233c;
        Object obj = this.f18234d;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (z14.m12812k(str.subSequence(i, i2).toString(), str2)) {
                    return null;
                }
                return new d55(str2, (byte) 1);
            default:
                int i3 = i2 - i;
                int iCharAt = 0;
                if (i3 < 1) {
                    return new uo5(1, (byte) 0);
                }
                if (i3 > 9) {
                    return new uo5(9, (byte) 1);
                }
                pa7 pa7Var = (pa7) obj;
                while (i < i2) {
                    iCharAt = (iCharAt * 10) + (str.charAt(i) - '0');
                    i++;
                }
                Object objM8344a = pa7Var.m8344a(tn1Var, new lz1(iCharAt, i3));
                if (objM8344a != null) {
                    return new b0a(objM8344a);
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl1(pa7 pa7Var, String str) {
        super(null, str);
        pa7Var.getClass();
        str.getClass();
        this.f18234d = pa7Var;
    }
}
