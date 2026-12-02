package p000;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xk7 implements Serializable {

    /* JADX INFO: renamed from: i */
    public final Pattern f40522i;

    public xk7(int i, String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile(str, 66);
        patternCompile.getClass();
        this.f40522i = patternCompile;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12219a(CharSequence charSequence) {
        charSequence.getClass();
        return this.f40522i.matcher(charSequence).find();
    }

    /* JADX INFO: renamed from: b */
    public final b15 m12220b(int i, String str) {
        Matcher matcherRegion = this.f40522i.matcher(str).useAnchoringBounds(false).useTransparentBounds(true).region(i, str.length());
        if (matcherRegion.lookingAt()) {
            return new b15(matcherRegion, str);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final b15 m12221c(String str) {
        str.getClass();
        Matcher matcher = this.f40522i.matcher(str);
        matcher.getClass();
        if (matcher.matches()) {
            return new b15(matcher, str);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12222d(CharSequence charSequence) {
        charSequence.getClass();
        return this.f40522i.matcher(charSequence).matches();
    }

    /* JADX INFO: renamed from: e */
    public final String m12223e(CharSequence charSequence, y73 y73Var) {
        charSequence.getClass();
        Matcher matcher = this.f40522i.matcher(charSequence);
        matcher.getClass();
        int i = 0;
        b15 b15VarM12276k = xo4.m12276k(matcher, 0, charSequence);
        if (b15VarM12276k == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(charSequence, i, b15VarM12276k.m823b().f28185i);
            sb.append((CharSequence) y73Var.mo37c(b15VarM12276k));
            i = b15VarM12276k.m823b().f28186j + 1;
            b15VarM12276k = b15VarM12276k.m824c();
            if (i < length) {
            }
            return sb.toString();
        } while (b15VarM12276k != null);
        sb.append(charSequence, i, length);
        return sb.toString();
    }

    public final String toString() {
        String string = this.f40522i.toString();
        string.getClass();
        return string;
    }

    public xk7(String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        this.f40522i = patternCompile;
    }
}
