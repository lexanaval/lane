package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p36 implements uy5 {

    /* JADX INFO: renamed from: a */
    public final String f26747a;

    public p36(String str) {
        str.getClass();
        this.f26747a = str;
        if (str.length() <= 0) {
            fr2.m3618q("Empty string is not allowed");
            throw null;
        }
        if (yy4.m12765s(str.charAt(0))) {
            fr2.m3611j(ml1.m7224l("String '", str, "' starts with a digit"));
            throw null;
        }
        if (yy4.m12765s(str.charAt(str.length() - 1))) {
            fr2.m3611j(ml1.m7224l("String '", str, "' ends with a digit"));
            throw null;
        }
    }

    @Override // p000.uy5
    /* JADX INFO: renamed from: a */
    public final Object mo212a(tn1 tn1Var, String str, int i) {
        String str2 = this.f26747a;
        if (str2.length() + i > str.length()) {
            return new py5(i, new zj5(this, (byte) 12));
        }
        int length = str2.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i + i2) != str2.charAt(i2)) {
                return new py5(i, new ll3((Object) this, (Object) str, i, i2, (byte) 1));
            }
        }
        return Integer.valueOf(str2.length() + i);
    }

    public final String toString() {
        return tc5.m10172o(new StringBuilder("'"), this.f26747a, '\'');
    }
}
