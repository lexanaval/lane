package p000;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ko8 implements ku7 {

    /* JADX INFO: renamed from: i */
    public final m33 f18386i;

    public ko8(m33 m33Var) {
        m33Var.getClass();
        this.f18386i = m33Var;
    }

    @Override // p000.ku7
    /* JADX INFO: renamed from: M */
    public final boolean mo2193M() {
        return this.f18386i.m7079M();
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00c0  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000.ku7
    /* JADX INFO: renamed from: W */
    public final qu7 mo2194W(String str) {
        no8 no8Var;
        int i;
        str.getClass();
        m33 m33Var = this.f18386i;
        hf3 hf3Var = null;
        if (!m33Var.isOpen()) {
            rq4.m9407y(21, "connection is closed");
            throw null;
        }
        String upperCase = nl8.m7639L0(str).toString().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        int length = upperCase.length() - 2;
        int i2 = -1;
        if (length >= 0) {
            int iM7651m0 = 0;
            loop0: while (iM7651m0 < length) {
                char cCharAt = upperCase.charAt(iM7651m0);
                if (z14.m12820t(cCharAt, 32) > 0) {
                    if (cCharAt != '-') {
                        if (cCharAt == '/') {
                            int iM7651m1 = iM7651m0 + 1;
                            if (upperCase.charAt(iM7651m1) == '*') {
                                do {
                                    iM7651m1 = nl8.m7651m0(upperCase, '*', iM7651m1 + 1, 4);
                                    if (iM7651m1 < 0) {
                                        break loop0;
                                    }
                                    i = iM7651m1 + 1;
                                    if (i >= length) {
                                        break;
                                    }
                                } while (upperCase.charAt(i) != '/');
                                iM7651m0 = iM7651m1 + 2;
                            }
                        }
                        i2 = iM7651m0;
                        break;
                    }
                    if (upperCase.charAt(iM7651m0 + 1) != '-') {
                        i2 = iM7651m0;
                        break;
                    }
                    iM7651m0 = nl8.m7651m0(upperCase, '\n', iM7651m0 + 2, 4);
                    if (iM7651m0 < 0) {
                        break;
                    }
                }
                iM7651m0++;
            }
        }
        String strSubstring = (i2 < 0 || i2 > upperCase.length()) ? null : upperCase.substring(i2, Math.min(i2 + 3, upperCase.length()));
        if (strSubstring == null) {
            return new oo8(m33Var, str);
        }
        switch (strSubstring.hashCode()) {
            case 65636:
                if (!strSubstring.equals("BEG")) {
                    no8Var = null;
                } else if (!nl8.m7641c0(upperCase, "EXCLUSIVE", false)) {
                    no8Var = !nl8.m7641c0(upperCase, "IMMEDIATE", false) ? no8.f24167m : no8.f24166l;
                } else {
                    no8Var = no8.f24165k;
                }
                break;
            case 66913:
                if (!strSubstring.equals("COM")) {
                    no8Var = null;
                } else {
                    no8Var = no8.f24163i;
                }
                break;
            case 68795:
                if (!strSubstring.equals("END")) {
                    no8Var = null;
                } else {
                    no8Var = no8.f24163i;
                }
                break;
            case 81327:
                no8Var = (strSubstring.equals("ROL") && !nl8.m7641c0(upperCase, " TO ", false)) ? no8.f24164j : null;
                break;
            default:
                no8Var = null;
                break;
        }
        if (no8Var != null) {
            return new oo8(m33Var, str, no8Var);
        }
        if (strSubstring.equals("PRA")) {
            String lowerCase = upperCase.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (nl8.m7641c0(nl8.m7631D0(lowerCase, "journal_mode", ""), "=", false)) {
                hf3Var = hf3.f12679J;
            }
        }
        if (hf3Var != null) {
            return new oo8(m33Var, str, new po8(m33Var, str));
        }
        int iHashCode = strSubstring.hashCode();
        return (iHashCode == 79487 ? !strSubstring.equals("PRA") : iHashCode == 81978 ? !strSubstring.equals("SEL") : !(iHashCode == 85954 && strSubstring.equals("WIT"))) ? new oo8(m33Var, str) : new po8(m33Var, str);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f18386i.close();
    }
}
