package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hy3 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13474i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ y73 f13475j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f13476k;

    public /* synthetic */ hy3(String str, y73 y73Var) {
        this.f13474i = (byte) 3;
        this.f13476k = str;
        this.f13475j = y73Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f13474i;
        dc9 dc9Var = dc9.f5870a;
        String str = this.f13476k;
        y73 y73Var = this.f13475j;
        switch (b) {
            case 0:
                y73Var.mo37c(str);
                break;
            case 1:
                y73Var.mo37c(str);
                break;
            case 2:
                y73Var.mo37c(str);
                break;
            case 3:
                if (str != null) {
                    y73Var.mo37c(str);
                }
                break;
            case 4:
                y73Var.mo37c(str);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                y73Var.mo37c(str);
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                y73Var.mo37c(str);
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                y73Var.mo37c(str);
                break;
            default:
                y73Var.mo37c(str);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ hy3(byte b, y73 y73Var, String str) {
        this.f13474i = b;
        this.f13475j = y73Var;
        this.f13476k = str;
    }
}
