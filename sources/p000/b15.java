package p000;

import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b15 {

    /* JADX INFO: renamed from: a */
    public final Matcher f1950a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f1951b;

    /* JADX INFO: renamed from: c */
    public final a15 f1952c;

    /* JADX INFO: renamed from: d */
    public z05 f1953d;

    public b15(Matcher matcher, CharSequence charSequence) {
        charSequence.getClass();
        this.f1950a = matcher;
        this.f1951b = charSequence;
        this.f1952c = new a15(this, (byte) 0);
    }

    /* JADX INFO: renamed from: a */
    public final List m822a() {
        z05 z05Var = this.f1953d;
        if (z05Var == null) {
            z05Var = new z05(this);
            this.f1953d = z05Var;
        }
        z05Var.getClass();
        return z05Var;
    }

    /* JADX INFO: renamed from: b */
    public final s04 m823b() {
        Matcher matcher = this.f1950a;
        return nv4.m7740D(matcher.start(), matcher.end());
    }

    /* JADX INFO: renamed from: c */
    public final b15 m824c() {
        Matcher matcher = this.f1950a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.f1951b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        matcher2.getClass();
        return xo4.m12276k(matcher2, iEnd, charSequence);
    }
}
