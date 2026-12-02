package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uz9 implements InterfaceC0921yt {

    /* JADX INFO: renamed from: k */
    public static final uz9 f36330k;

    /* JADX INFO: renamed from: i */
    public final boolean f36331i;

    /* JADX INFO: renamed from: j */
    public final String f36332j;

    static {
        gm9 gm9Var = new gm9((byte) 2);
        gm9Var.f11497b = Boolean.FALSE;
        f36330k = new uz9(gm9Var);
    }

    public uz9(gm9 gm9Var) {
        this.f36331i = ((Boolean) gm9Var.f11497b).booleanValue();
        this.f36332j = (String) gm9Var.f11498c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uz9)) {
            return false;
        }
        uz9 uz9Var = (uz9) obj;
        return sd5.m9716B(null, null) && this.f36331i == uz9Var.f36331i && sd5.m9716B(this.f36332j, uz9Var.f36332j);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.f36331i), this.f36332j});
    }
}
