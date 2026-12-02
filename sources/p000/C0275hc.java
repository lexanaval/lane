package p000;

import java.util.regex.Pattern;

/* JADX INFO: renamed from: hc */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0275hc implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12506i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ y73 f12507j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f12508k;

    public /* synthetic */ C0275hc(y73 y73Var, ef5 ef5Var, byte b) {
        this.f12506i = b;
        this.f12507j = y73Var;
        this.f12508k = ef5Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f12506i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f12508k;
        y73 y73Var = this.f12507j;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                ef5Var.setValue(Boolean.FALSE);
                y73Var.mo37c(str);
                break;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                Pattern patternCompile = Pattern.compile("[^a-zA-Z0-9_]");
                patternCompile.getClass();
                String strReplaceAll = patternCompile.matcher(str2).replaceAll("");
                strReplaceAll.getClass();
                if (strReplaceAll.length() > 25) {
                    strReplaceAll = nl8.m7637J0(25, strReplaceAll);
                }
                ef5Var.setValue(strReplaceAll);
                y73Var.mo37c(strReplaceAll);
                break;
            case 2:
                g80 g80Var = (g80) obj;
                g80Var.getClass();
                ef5Var.setValue(Boolean.TRUE);
                if (y73Var != null) {
                    y73Var.mo37c(g80Var.f10690a);
                }
                break;
            case 3:
                r86 r86Var = (r86) obj;
                r86Var.getClass();
                y73Var.mo37c(r86Var);
                ef5Var.setValue(Boolean.FALSE);
                break;
            case 4:
                String str3 = (String) obj;
                str3.getClass();
                if (!((rq6) ef5Var.getValue()).f31008a) {
                    y73Var.mo37c(str3);
                }
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                yp0 yp0Var = (yp0) obj;
                yp0Var.getClass();
                ef5Var.setValue(Boolean.FALSE);
                y73Var.mo37c(yp0Var);
                break;
            default:
                String str4 = (String) obj;
                str4.getClass();
                if (((Boolean) ef5Var.getValue()).booleanValue()) {
                    y73Var.mo37c(str4);
                }
                break;
        }
        return dc9Var;
    }
}
