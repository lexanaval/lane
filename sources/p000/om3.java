package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class om3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f25887i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ y73 f25888j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ y73 f25889k;

    public /* synthetic */ om3(y73 y73Var, y73 y73Var2, byte b) {
        this.f25887i = b;
        this.f25888j = y73Var;
        this.f25889k = y73Var2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f25887i;
        dc9 dc9Var = dc9.f5870a;
        y73 y73Var = this.f25889k;
        y73 y73Var2 = this.f25888j;
        switch (b) {
            case 0:
                obj.getClass();
                if (y73Var2 != null) {
                    y73Var2.mo37c(obj);
                }
                y73Var.mo37c(obj);
                return dc9Var;
            case 1:
                h80 h80Var = (h80) obj;
                h80Var.getClass();
                if (h80Var instanceof f80) {
                    return dc9Var;
                }
                if (h80Var instanceof g80) {
                    if (y73Var2 == null) {
                        return dc9Var;
                    }
                    y73Var2.mo37c(h80Var);
                    return dc9Var;
                }
                if (h80Var instanceof e80) {
                    if (y73Var == null) {
                        return dc9Var;
                    }
                    y73Var.mo37c(h80Var);
                    return dc9Var;
                }
                if (h80Var.equals(d80.f5647a)) {
                    return dc9Var;
                }
                fr2.m3615n();
                return null;
            case 2:
                y73Var2.mo37c(obj);
                y73Var.mo37c(obj);
                return dc9Var;
            default:
                y73Var2.mo37c(obj);
                y73Var.mo37c(obj);
                return dc9Var;
        }
    }
}
