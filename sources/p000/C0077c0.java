package p000;

/* JADX INFO: renamed from: c0 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0077c0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f3492i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ l36 f3493j;

    public /* synthetic */ C0077c0(l36 l36Var, byte b) {
        this.f3492i = b;
        this.f3493j = l36Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f3492i;
        l36 l36Var = this.f3493j;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                k36.m5998j((k36) obj, l36Var, 0, 0);
                break;
            case 1:
                ((k36) obj).m6007f(l36Var, 0, 0, 0.0f);
                break;
            case 2:
                k36.m5998j((k36) obj, l36Var, 0, 0);
                break;
            case 3:
                k36 k36Var = (k36) obj;
                k36Var.getClass();
                k36Var.m6007f(l36Var, 0, 0, 0.0f);
                break;
            case 4:
                k36.m5998j((k36) obj, l36Var, 0, 0);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((k36) obj).m6007f(l36Var, 0, 0, 0.0f);
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                k36 k36Var2 = (k36) obj;
                k36Var2.getClass();
                k36.m5998j(k36Var2, l36Var, 0, 0);
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                k36.m5998j((k36) obj, l36Var, 0, 0);
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                k36 k36Var3 = (k36) obj;
                k36Var3.getClass();
                k36.m5998j(k36Var3, l36Var, 0, 0);
                break;
            case 9:
                k36 k36Var4 = (k36) obj;
                k36Var4.getClass();
                k36.m5998j(k36Var4, l36Var, 0, 0);
                break;
            case 10:
                k36.m5998j((k36) obj, l36Var, 0, 0);
                break;
            case 11:
                k36 k36Var5 = (k36) obj;
                if (k36Var5.mo6004c() == ce4.f4130i || k36Var5.mo6005d() == 0) {
                    k36Var5.m6006e(l36Var);
                    l36Var.mo3183c0(p04.m8248d(0L, l36Var.f19047m), 0.0f, null);
                } else {
                    long jMo6005d = ((long) (k36Var5.mo6005d() - l36Var.f19043i)) << 32;
                    k36Var5.m6006e(l36Var);
                    l36Var.mo3183c0(p04.m8248d(jMo6005d, l36Var.f19047m), 0.0f, null);
                }
                break;
            case 12:
                ((k36) obj).m6007f(l36Var, 0, 0, 0.0f);
                break;
            case 13:
                k36.m6001n((k36) obj, this.f3493j, 0, 0, null, 12);
                break;
            case 14:
                k36.m5998j((k36) obj, l36Var, 0, 0);
                break;
            case 15:
                k36 k36Var6 = (k36) obj;
                k36Var6.getClass();
                k36Var6.m6007f(l36Var, 0, 0, 0.0f);
                break;
            case 16:
                k36 k36Var7 = (k36) obj;
                k36Var7.getClass();
                k36Var7.m6007f(l36Var, 0, 0, 0.0f);
                break;
            case 17:
                k36.m5999k((k36) obj, this.f3493j, 0, 0, null, 12);
                break;
            case 18:
                k36.m5998j((k36) obj, l36Var, 0, 0);
                break;
            case 19:
                ((k36) obj).m6007f(l36Var, 0, 0, 0.0f);
                break;
            case 20:
                ((k36) obj).m6007f(l36Var, 0, 0, 0.0f);
                break;
            case 21:
                k36.m5998j((k36) obj, l36Var, 0, 0);
                break;
            case 22:
                ((k36) obj).m6007f(l36Var, 0, 0, 0.0f);
                break;
            case 23:
                ((k36) obj).m6007f(l36Var, 0, 0, 0.0f);
                break;
            case 24:
                k36 k36Var8 = (k36) obj;
                k36Var8.getClass();
                k36.m5998j(k36Var8, l36Var, 0, 0);
                break;
            default:
                k36.m5998j((k36) obj, l36Var, 0, 0);
                break;
        }
        return dc9Var;
    }
}
