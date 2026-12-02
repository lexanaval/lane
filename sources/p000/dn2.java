package p000;

import android.text.InputFilter;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dn2 implements InputFilter {

    /* JADX INFO: renamed from: a */
    public final C0297hy f6395a;

    /* JADX INFO: renamed from: b */
    public cn2 f6396b;

    public dn2(C0297hy c0297hy) {
        this.f6395a = c0297hy;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        if (r1 != 3) goto L24;
     */
    @Override // android.text.InputFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.CharSequence filter(java.lang.CharSequence r4, int r5, int r6, android.text.Spanned r7, int r8, int r9) {
        /*
            r3 = this;
            hy r0 = r3.f6395a
            boolean r1 = r0.isInEditMode()
            if (r1 != 0) goto L45
            vm2 r1 = p000.vm2.m11068a()
            int r1 = r1.m11071c()
            if (r1 == 0) goto L46
            r2 = 1
            if (r1 == r2) goto L19
            r5 = 3
            if (r1 == r5) goto L46
            goto L45
        L19:
            if (r9 != 0) goto L29
            if (r8 != 0) goto L29
            int r3 = r7.length()
            if (r3 != 0) goto L29
            java.lang.CharSequence r3 = r0.getText()
            if (r4 == r3) goto L45
        L29:
            if (r4 == 0) goto L45
            if (r5 != 0) goto L33
            int r3 = r4.length()
            if (r6 == r3) goto L37
        L33:
            java.lang.CharSequence r4 = r4.subSequence(r5, r6)
        L37:
            vm2 r3 = p000.vm2.m11068a()
            int r5 = r4.length()
            r6 = 0
            java.lang.CharSequence r3 = r3.m11074g(r6, r5, r6, r4)
            return r3
        L45:
            return r4
        L46:
            vm2 r5 = p000.vm2.m11068a()
            cn2 r6 = r3.f6396b
            if (r6 != 0) goto L55
            cn2 r6 = new cn2
            r6.<init>(r0, r3)
            r3.f6396b = r6
        L55:
            r5.m11075h(r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.dn2.filter(java.lang.CharSequence, int, int, android.text.Spanned, int, int):java.lang.CharSequence");
    }
}
