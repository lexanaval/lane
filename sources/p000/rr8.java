package p000;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rr8 extends dv5 {

    /* JADX INFO: renamed from: a */
    public final String f31060a;

    /* JADX INFO: renamed from: b */
    public final an1 f31061b;

    /* JADX INFO: renamed from: c */
    public final byte[] f31062c;

    public rr8(String str, an1 an1Var) {
        str.getClass();
        an1Var.getClass();
        this.f31060a = str;
        this.f31061b = an1Var;
        Charset charsetM2428a = dn1.m2428a(an1Var);
        this.f31062c = v15.m10880L(str, charsetM2428a == null ? z81.f43002a : charsetM2428a);
    }

    @Override // p000.gv5
    /* JADX INFO: renamed from: a */
    public final Long mo4302a() {
        return Long.valueOf(this.f31062c.length);
    }

    @Override // p000.gv5
    /* JADX INFO: renamed from: b */
    public final an1 mo4303b() {
        return this.f31061b;
    }

    @Override // p000.dv5
    /* JADX INFO: renamed from: d */
    public final byte[] mo2578d() {
        return this.f31062c;
    }

    public final String toString() {
        return "TextContent[" + this.f31061b + "] \"" + nl8.m7637J0(30, this.f31060a) + '\"';
    }
}
