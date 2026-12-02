package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mn3 {

    /* JADX INFO: renamed from: a */
    public final l81 f22505a;

    /* JADX INFO: renamed from: b */
    public int f22506b;

    /* JADX INFO: renamed from: c */
    public int f22507c;

    /* JADX INFO: renamed from: d */
    public ef3 f22508d;

    public mn3(l81 l81Var) {
        l81Var.getClass();
        this.f22505a = l81Var;
        this.f22508d = (ef3) pn3.f27544b.mo2441n();
    }

    /* JADX INFO: renamed from: a */
    public final j81 m7249a(String str) {
        if (this.f22506b == 0) {
            return null;
        }
        int i = x81.f39949a;
        int iAbs = Math.abs(x81.m11985a(str, 0, str.length()));
        int i2 = this.f22507c;
        while (true) {
            int i3 = iAbs % i2;
            int i4 = i3 * 6;
            if (this.f22508d.m2889a(i4) == -1) {
                return null;
            }
            if (m7250b(str, i4)) {
                return (j81) this.f22505a.subSequence(this.f22508d.m2889a(i4 + 3), this.f22508d.m2889a(i4 + 4));
            }
            iAbs = i3 + 1;
            i2 = this.f22507c;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7250b(CharSequence charSequence, int i) {
        int iM2889a = this.f22508d.m2889a(i + 1);
        int iM2889a2 = this.f22508d.m2889a(i + 2);
        int i2 = x81.f39949a;
        l81 l81Var = this.f22505a;
        l81Var.getClass();
        if (iM2889a2 - iM2889a != charSequence.length()) {
            return false;
        }
        for (int i3 = iM2889a; i3 < iM2889a2; i3++) {
            int iCharAt = l81Var.charAt(i3);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            int iCharAt2 = charSequence.charAt(i3 - iM2889a);
            if (65 <= iCharAt2 && iCharAt2 < 91) {
                iCharAt2 += 32;
            }
            if (iCharAt != iCharAt2) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m7251c(int i, int i2, int i3, int i4) {
        int i5;
        int i6 = this.f22506b;
        double d = i6;
        int i7 = this.f22507c;
        if (d >= ((double) i7) * 0.75d) {
            ef3 ef3Var = this.f22508d;
            this.f22506b = 0;
            this.f22507c = (i7 << 1) | 128;
            ef3 ef3Var2 = (ef3) pn3.f27544b.mo2441n();
            int size = (ef3Var.f7603a.size() << 1) | 1;
            for (int i8 = 0; i8 < size; i8++) {
                ef3Var2.f7603a.add(pn3.f27543a.mo2441n());
            }
            this.f22508d = ef3Var2;
            b48 b48VarM3764m0 = fy4.m3764m0(new df3(ef3Var, null));
            while (b48VarM3764m0.hasNext()) {
                int iIntValue = ((Number) b48VarM3764m0.next()).intValue();
                m7251c(ef3Var.m2889a(iIntValue + 1), ef3Var.m2889a(iIntValue + 2), ef3Var.m2889a(iIntValue + 3), ef3Var.m2889a(iIntValue + 4));
            }
            pn3.f27544b.mo2439Q(ef3Var);
            if (i6 != this.f22506b) {
                fr2.m3618q("Failed requirement.");
                return;
            }
        }
        l81 l81Var = this.f22505a;
        int iAbs = Math.abs(x81.m11985a(l81Var, i, i2));
        CharSequence charSequenceSubSequence = l81Var.subSequence(i, i2);
        int i9 = iAbs % this.f22507c;
        int i10 = -1;
        while (true) {
            i5 = i9 * 6;
            if (this.f22508d.m2889a(i5) == -1) {
                break;
            }
            if (m7250b(charSequenceSubSequence, i5)) {
                i10 = i9;
            }
            i9 = (i9 + 1) % this.f22507c;
        }
        this.f22508d.m2890b(i5, iAbs);
        this.f22508d.m2890b(i5 + 1, i);
        this.f22508d.m2890b(i5 + 2, i2);
        this.f22508d.m2890b(i5 + 3, i3);
        this.f22508d.m2890b(i5 + 4, i4);
        this.f22508d.m2890b(i5 + 5, -1);
        if (i10 != -1) {
            this.f22508d.m2890b((i10 * 6) + 5, i9);
        }
        this.f22506b++;
    }

    /* JADX INFO: renamed from: d */
    public final void m7252d() {
        this.f22506b = 0;
        this.f22507c = 0;
        nn3 nn3Var = pn3.f27544b;
        nn3Var.mo2439Q(this.f22508d);
        this.f22508d = (ef3) nn3Var.mo2441n();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        on3 on3Var = pn3.f27543a;
        ef3 ef3Var = this.f22508d;
        ef3Var.getClass();
        b48 b48VarM3764m0 = fy4.m3764m0(new df3(ef3Var, null));
        while (b48VarM3764m0.hasNext()) {
            int iIntValue = ((Number) b48VarM3764m0.next()).intValue();
            sb.append((CharSequence) "");
            int iM2889a = this.f22508d.m2889a(iIntValue + 1);
            int iM2889a2 = this.f22508d.m2889a(iIntValue + 2);
            l81 l81Var = this.f22505a;
            sb.append(l81Var.subSequence(iM2889a, iM2889a2));
            sb.append((CharSequence) " => ");
            sb.append(l81Var.subSequence(this.f22508d.m2889a(iIntValue + 3), this.f22508d.m2889a(iIntValue + 4)));
            sb.append((CharSequence) "\n");
        }
        return sb.toString();
    }
}
