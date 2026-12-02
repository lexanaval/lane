package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vr3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f37482i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f37483j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f37484k;

    public /* synthetic */ vr3(int i, int i2, byte b) {
        this.f37482i = b;
        this.f37483j = i;
        this.f37484k = i2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0084  */
    /* JADX WARN: Code duplicated, block: B:26:0x0095  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c0 A[SYNTHETIC] */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        int length;
        int i;
        long j;
        j81 j81Var;
        char cCharAt;
        byte b = this.f37482i;
        int i2 = this.f37484k;
        int i3 = this.f37483j;
        switch (b) {
            case 0:
                us8 us8Var = (us8) obj;
                if (i3 < 0 || i2 < 0) {
                    vy3.m11157a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i3 + " and " + i2 + " respectively.");
                }
                int iM2614g = 0;
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = iM2614g + 1;
                    long j2 = us8Var.f36095o;
                    j81 j81Var2 = us8Var.f36091k;
                    int iM2614g2 = dx8.m2614g(j2);
                    long j3 = us8Var.f36095o;
                    if (iM2614g2 <= i5) {
                        iM2614g = dx8.m2614g(j3);
                        length = 0;
                        for (int i6 = 0; i6 < i2; i6++) {
                            i = length + 1;
                            j = us8Var.f36095o;
                            j81Var = us8Var.f36091k;
                            if (dx8.m2613f(j) + i < j81Var.length()) {
                                length = j81Var.length() - dx8.m2613f(us8Var.f36095o);
                                ni0.m7521H(us8Var, dx8.m2613f(us8Var.f36095o), dx8.m2613f(us8Var.f36095o) + length);
                                ni0.m7521H(us8Var, dx8.m2614g(us8Var.f36095o) - iM2614g, dx8.m2614g(us8Var.f36095o));
                                return dc9.f5870a;
                            }
                            cCharAt = j81Var.charAt((dx8.m2613f(us8Var.f36095o) + i) - 1);
                            char cCharAt2 = j81Var.charAt(dx8.m2613f(us8Var.f36095o) + i);
                            if (Character.isHighSurrogate(cCharAt) || !Character.isLowSurrogate(cCharAt2)) {
                                length = i;
                            } else {
                                length += 2;
                            }
                        }
                        ni0.m7521H(us8Var, dx8.m2613f(us8Var.f36095o), dx8.m2613f(us8Var.f36095o) + length);
                        ni0.m7521H(us8Var, dx8.m2614g(us8Var.f36095o) - iM2614g, dx8.m2614g(us8Var.f36095o));
                        return dc9.f5870a;
                    }
                    iM2614g = (Character.isHighSurrogate(j81Var2.charAt((dx8.m2614g(j3) - i5) + (-1))) && Character.isLowSurrogate(j81Var2.charAt(dx8.m2614g(us8Var.f36095o) - i5))) ? iM2614g + 2 : i5;
                }
                length = 0;
                while (i6 < i2) {
                    i = length + 1;
                    j = us8Var.f36095o;
                    j81Var = us8Var.f36091k;
                    if (dx8.m2613f(j) + i < j81Var.length()) {
                        length = j81Var.length() - dx8.m2613f(us8Var.f36095o);
                        ni0.m7521H(us8Var, dx8.m2613f(us8Var.f36095o), dx8.m2613f(us8Var.f36095o) + length);
                        ni0.m7521H(us8Var, dx8.m2614g(us8Var.f36095o) - iM2614g, dx8.m2614g(us8Var.f36095o));
                        return dc9.f5870a;
                    }
                    cCharAt = j81Var.charAt((dx8.m2613f(us8Var.f36095o) + i) - 1);
                    char cCharAt3 = j81Var.charAt(dx8.m2613f(us8Var.f36095o) + i);
                    if (Character.isHighSurrogate(cCharAt)) {
                        length = i;
                    } else {
                        length = i;
                    }
                }
                ni0.m7521H(us8Var, dx8.m2613f(us8Var.f36095o), dx8.m2613f(us8Var.f36095o) + length);
                ni0.m7521H(us8Var, dx8.m2614g(us8Var.f36095o) - iM2614g, dx8.m2614g(us8Var.f36095o));
                return dc9.f5870a;
            default:
                ri4 ri4Var = (ri4) obj;
                ri4Var.getClass();
                int i7 = ri4Var.f30567m + i3;
                return Integer.valueOf((((ri4Var.f30568n - i2) - i7) / 2) + i7);
        }
    }
}
