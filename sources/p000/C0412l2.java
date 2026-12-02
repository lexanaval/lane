package p000;

import java.text.BreakIterator;

/* JADX INFO: renamed from: l2 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0412l2 extends AbstractC0375k2 {

    /* JADX INFO: renamed from: n */
    public static C0412l2 f18954n;

    /* JADX INFO: renamed from: o */
    public static C0412l2 f18955o;

    /* JADX INFO: renamed from: p */
    public static C0412l2 f18956p;

    /* JADX INFO: renamed from: q */
    public static final co7 f18957q = co7.f4707j;

    /* JADX INFO: renamed from: r */
    public static final co7 f18958r = co7.f4706i;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ byte f18959l;

    /* JADX INFO: renamed from: m */
    public Object f18960m;

    @Override // p000.AbstractC0375k2
    /* JADX INFO: renamed from: Z0 */
    public final int[] mo5972Z0(int i) {
        int iM3456d;
        switch (this.f18959l) {
            case 0:
                int length = m5969S0().length();
                if (length <= 0 || i <= 0) {
                    return null;
                }
                if (i > length) {
                    i = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.f18960m;
                    if (breakIterator == null) {
                        z14.m12800N("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i);
                    BreakIterator breakIterator2 = (BreakIterator) this.f18960m;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            z14.m12800N("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i);
                        if (iPreceding != -1) {
                            return m5974j0(iPreceding, i);
                        }
                        return null;
                    }
                    if (breakIterator2 == null) {
                        z14.m12800N("impl");
                        throw null;
                    }
                    i = breakIterator2.preceding(i);
                } while (i != -1);
                return null;
            case 1:
                int length2 = m5969S0().length();
                if (length2 <= 0 || i <= 0) {
                    return null;
                }
                if (i > length2) {
                    i = length2;
                }
                while (i > 0 && !m6498d1(i - 1) && !m6497c1(i)) {
                    BreakIterator breakIterator3 = (BreakIterator) this.f18960m;
                    if (breakIterator3 == null) {
                        z14.m12800N("impl");
                        throw null;
                    }
                    i = breakIterator3.preceding(i);
                    if (i == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.f18960m;
                if (breakIterator4 == null) {
                    z14.m12800N("impl");
                    throw null;
                }
                int iPreceding2 = breakIterator4.preceding(i);
                if (iPreceding2 == -1 || !m6498d1(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !m6498d1(iPreceding2 - 1)) {
                    return m5974j0(iPreceding2, i);
                }
                return null;
            default:
                if (m5969S0().length() <= 0 || i <= 0) {
                    return null;
                }
                int length3 = m5969S0().length();
                sw8 sw8Var = (sw8) this.f18960m;
                co7 co7Var = f18958r;
                if (i > length3) {
                    if (sw8Var == null) {
                        z14.m12800N("layoutResult");
                        throw null;
                    }
                    iM3456d = sw8Var.f32983b.m3456d(m5969S0().length());
                } else {
                    if (sw8Var == null) {
                        z14.m12800N("layoutResult");
                        throw null;
                    }
                    int iM3456d2 = sw8Var.f32983b.m3456d(i);
                    iM3456d = m6495a1(iM3456d2, co7Var) + 1 == i ? iM3456d2 : iM3456d2 - 1;
                }
                if (iM3456d >= 0) {
                    return m5974j0(m6495a1(iM3456d, f18957q), m6495a1(iM3456d, co7Var) + 1);
                }
                return null;
        }
    }

    @Override // p000.AbstractC0375k2
    /* JADX INFO: renamed from: a */
    public final int[] mo5973a(int i) {
        int iM3456d;
        switch (this.f18959l) {
            case 0:
                int length = m5969S0().length();
                if (length <= 0 || i >= length) {
                    return null;
                }
                if (i < 0) {
                    i = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.f18960m;
                    if (breakIterator == null) {
                        z14.m12800N("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i);
                    BreakIterator breakIterator2 = (BreakIterator) this.f18960m;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            z14.m12800N("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i);
                        if (iFollowing != -1) {
                            return m5974j0(i, iFollowing);
                        }
                        return null;
                    }
                    if (breakIterator2 == null) {
                        z14.m12800N("impl");
                        throw null;
                    }
                    i = breakIterator2.following(i);
                } while (i != -1);
                return null;
            case 1:
                if (m5969S0().length() <= 0 || i >= m5969S0().length()) {
                    return null;
                }
                if (i < 0) {
                    i = 0;
                }
                while (!m6498d1(i) && (!m6498d1(i) || (i != 0 && m6498d1(i - 1)))) {
                    BreakIterator breakIterator3 = (BreakIterator) this.f18960m;
                    if (breakIterator3 == null) {
                        z14.m12800N("impl");
                        throw null;
                    }
                    i = breakIterator3.following(i);
                    if (i == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.f18960m;
                if (breakIterator4 == null) {
                    z14.m12800N("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator4.following(i);
                if (iFollowing2 == -1 || !m6497c1(iFollowing2)) {
                    return null;
                }
                return m5974j0(i, iFollowing2);
            default:
                if (m5969S0().length() <= 0 || i >= m5969S0().length()) {
                    return null;
                }
                sw8 sw8Var = (sw8) this.f18960m;
                co7 co7Var = f18957q;
                if (i < 0) {
                    if (sw8Var == null) {
                        z14.m12800N("layoutResult");
                        throw null;
                    }
                    iM3456d = sw8Var.f32983b.m3456d(0);
                } else {
                    if (sw8Var == null) {
                        z14.m12800N("layoutResult");
                        throw null;
                    }
                    int iM3456d2 = sw8Var.f32983b.m3456d(i);
                    iM3456d = m6495a1(iM3456d2, co7Var) == i ? iM3456d2 : iM3456d2 + 1;
                }
                sw8 sw8Var2 = (sw8) this.f18960m;
                if (sw8Var2 == null) {
                    z14.m12800N("layoutResult");
                    throw null;
                }
                if (iM3456d < sw8Var2.f32983b.f9236f) {
                    return m5974j0(m6495a1(iM3456d, co7Var), m6495a1(iM3456d, f18958r) + 1);
                }
                return null;
        }
    }

    /* JADX INFO: renamed from: a1 */
    public final int m6495a1(int i, co7 co7Var) {
        sw8 sw8Var = (sw8) this.f18960m;
        if (sw8Var == null) {
            z14.m12800N("layoutResult");
            throw null;
        }
        int iM9956i = sw8Var.m9956i(i);
        sw8 sw8Var2 = (sw8) this.f18960m;
        if (sw8Var2 == null) {
            z14.m12800N("layoutResult");
            throw null;
        }
        co7 co7VarM9957j = sw8Var2.m9957j(iM9956i);
        sw8 sw8Var3 = (sw8) this.f18960m;
        if (co7Var != co7VarM9957j) {
            if (sw8Var3 != null) {
                return sw8Var3.m9956i(i);
            }
            z14.m12800N("layoutResult");
            throw null;
        }
        if (sw8Var3 != null) {
            return sw8Var3.f32983b.m3455c(i, false) - 1;
        }
        z14.m12800N("layoutResult");
        throw null;
    }

    /* JADX INFO: renamed from: b1 */
    public final void m6496b1(String str) {
        switch (this.f18959l) {
            case 0:
                this.f17149j = str;
                BreakIterator breakIterator = (BreakIterator) this.f18960m;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    z14.m12800N("impl");
                    throw null;
                }
            default:
                this.f17149j = str;
                BreakIterator breakIterator2 = (BreakIterator) this.f18960m;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    z14.m12800N("impl");
                    throw null;
                }
        }
    }

    /* JADX INFO: renamed from: c1 */
    public final boolean m6497c1(int i) {
        if (i <= 0 || !m6498d1(i - 1)) {
            return false;
        }
        return i == m5969S0().length() || !m6498d1(i);
    }

    /* JADX INFO: renamed from: d1 */
    public final boolean m6498d1(int i) {
        if (i < 0 || i >= m5969S0().length()) {
            return false;
        }
        return Character.isLetterOrDigit(m5969S0().codePointAt(i));
    }
}
