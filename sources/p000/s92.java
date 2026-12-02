package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s92 {

    /* JADX INFO: renamed from: a */
    public final r92 f31812a;

    static {
        new s92(0, "", 0);
    }

    public s92(int i, String str, int i2) {
        this.f31812a = new r92(i, str, i2);
    }

    /* JADX INFO: renamed from: a */
    public static s92 m9706a(int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        String string;
        if (z) {
            int i7 = i / 2;
            int i8 = i2 / 2;
            StringBuilder sbM10178u = tc5.m10178u("M0,", i8, " A", i7, ",");
            sbM10178u.append(i8);
            sbM10178u.append(" 0 1,1 ");
            sbM10178u.append(i);
            sbM10178u.append(",");
            sbM10178u.append(i8);
            sbM10178u.append(" A");
            sbM10178u.append(i7);
            sbM10178u.append(",");
            sbM10178u.append(i8);
            sbM10178u.append(" 0 1,1 0,");
            sbM10178u.append(i8);
            sbM10178u.append(" Z");
            string = sbM10178u.toString();
        } else {
            StringBuilder sb = new StringBuilder("M ");
            int iMin = Math.min(i / 2, i2 / 2);
            int iMin2 = Math.min(iMin, i3);
            int iMin3 = Math.min(iMin, i4);
            int iMin4 = Math.min(iMin, i5);
            int iMin5 = Math.min(iMin, i6);
            sb.append(iMin2);
            sb.append(",0 L ");
            sb.append(i - iMin3);
            sb.append(",0");
            if (iMin3 > 0) {
                sb.append(" A ");
                sb.append(iMin3);
                sb.append(",");
                sb.append(iMin3);
                sb.append(" 0 0,1 ");
                sb.append(i);
                sb.append(",");
                sb.append(iMin3);
            }
            sb.append(" L ");
            sb.append(i);
            sb.append(",");
            sb.append(i2 - iMin4);
            if (iMin4 > 0) {
                sb.append(" A ");
                sb.append(iMin4);
                sb.append(",");
                sb.append(iMin4);
                sb.append(" 0 0,1 ");
                sb.append(i - iMin4);
                sb.append(",");
                sb.append(i2);
            }
            sb.append(" L ");
            sb.append(iMin5);
            sb.append(",");
            sb.append(i2);
            if (iMin5 > 0) {
                sb.append(" A ");
                sb.append(iMin5);
                sb.append(",");
                sb.append(iMin5);
                sb.append(" 0 0,1 0,");
                sb.append(i2 - iMin5);
            }
            if (iMin2 > 0) {
                sb.append(" L 0,");
                sb.append(iMin2);
                sb.append(" A ");
                sb.append(iMin2);
                sb.append(",");
                sb.append(iMin2);
                sb.append(" 0 0,1 ");
                sb.append(iMin2);
                sb.append(",0");
            }
            sb.append(" Z");
            string = sb.toString();
        }
        return new s92(i, string, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s92) {
            return this.f31812a.equals(((s92) obj).f31812a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f31812a.hashCode();
    }

    public final String toString() {
        return this.f31812a.toString();
    }
}
