package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vp5 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f37413i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f37414j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f37415k;

    public /* synthetic */ vp5(String str, ef5 ef5Var, byte b) {
        this.f37413i = b;
        this.f37414j = str;
        this.f37415k = ef5Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f37413i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f37415k;
        String str = this.f37414j;
        switch (b) {
            case 0:
                ((e80) obj).getClass();
                if (str != null) {
                    ef5Var.setValue(Boolean.TRUE);
                }
                break;
            default:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7091i(o38Var, zl5.m13004D(new iu1(new in8(ef5Var, (byte) 10), str)));
                break;
        }
        return dc9Var;
    }
}
